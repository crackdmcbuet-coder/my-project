package com.alquranicruqyahhealing.poralekha.feature.notes

import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.feature.notes.data.NoteDao
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/** What the student can change in the editor. */
data class NoteDraft(
    val title: String = "",
    val body: String = "",
    val tag: String = "",
    val pinned: Boolean = false,
) {
    /** A note with neither title nor text is not worth a row. */
    val isBlank: Boolean get() = title.isBlank() && body.isBlank()
}

fun NoteEntity.toDraft(): NoteDraft = NoteDraft(title = title, body = body, tag = tag, pinned = pinned)

/** The few storage operations the autosaver needs (the DAO in the app, a fake in tests). */
interface NoteStore {
    suspend fun insert(note: NoteEntity): Long
    suspend fun update(note: NoteEntity): Int
    suspend fun delete(id: Long): Int

    /** Puts a deleted row back with its old id. */
    suspend fun restore(note: NoteEntity)
}

fun NoteDao.asStore(): NoteStore = object : NoteStore {
    override suspend fun insert(note: NoteEntity): Long = this@asStore.insert(note)
    override suspend fun update(note: NoteEntity): Int = this@asStore.update(note)
    override suspend fun delete(id: Long): Int = this@asStore.delete(id)
    override suspend fun restore(note: NoteEntity) = this@asStore.upsertAll(listOf(note))
}

enum class SaveStatus {
    /** Nothing to save: an untouched or still empty new note. */
    IDLE,

    /** There are changes that have not reached the database yet. */
    PENDING,
    SAVED,
}

/**
 * Saves a note while it is being written.
 *
 * - [edit] is called on every change; the note is written [debounceMillis] after the last one.
 * - [flush] writes at once (screen stops, editor leaves the composition).
 * - [close] is the final flush when the editor goes away; a note left completely empty is
 *   discarded instead of being kept as a blank row.
 * - A new note gets its row on the first save that has any text, never before, and exactly once:
 *   writes are serialised and cannot be cancelled half-way.
 * - [delete] removes the row and blocks further saves until [undoDelete].
 *
 * @param scope where the debounce timer runs (the ViewModel's scope); [flush], [close] and
 * [delete] run in the caller's coroutine and finish even if that is cancelled
 */
class NoteAutosaver(
    private val store: NoteStore,
    private val clock: Clock,
    private val scope: CoroutineScope,
    private val debounceMillis: Long = DEFAULT_DEBOUNCE_MILLIS,
) {
    private val mutex = Mutex()

    @Volatile private var draft = NoteDraft()
    @Volatile private var pending: Job? = null
    @Volatile private var deleted = false
    private var pageUrl: String? = null
    private var pageTitle: String? = null
    private var trash: NoteEntity? = null

    private val _saved = MutableStateFlow<NoteEntity?>(null)

    /** The row as it was last written; null while the note has no row. */
    val saved: StateFlow<NoteEntity?> = _saved.asStateFlow()

    private val _status = MutableStateFlow(SaveStatus.IDLE)
    val status: StateFlow<SaveStatus> = _status.asStateFlow()

    val noteId: Long? get() = _saved.value?.id

    /**
     * Sets the starting point, once, before any [edit]: an [existing] row, or a new note that
     * will be attached to [pageUrl] / [pageTitle] when it is first saved.
     */
    fun begin(existing: NoteEntity?, pageUrl: String? = null, pageTitle: String? = null) {
        _saved.value = existing
        draft = existing?.toDraft() ?: NoteDraft()
        this.pageUrl = existing?.pageUrl ?: pageUrl
        this.pageTitle = existing?.pageTitle ?: pageTitle
        _status.value = if (existing != null) SaveStatus.SAVED else SaveStatus.IDLE
    }

    /** The latest content of the editor; schedules a save. Ignored while the note is deleted. */
    fun edit(draft: NoteDraft) {
        if (deleted) return
        this.draft = draft
        _status.value = statusFor(draft, _saved.value)
        pending?.cancel()
        pending = scope.launch {
            delay(debounceMillis)
            save()
        }
    }

    /** Writes pending changes now. */
    suspend fun flush() {
        pending?.cancel()
        save()
    }

    /** Final flush; an existing note that was emptied out is removed. */
    suspend fun close() {
        pending?.cancel()
        withContext(NonCancellable) {
            mutex.withLock {
                saveLocked()
                val row = _saved.value
                if (row != null && draft.isBlank && !deleted) {
                    store.delete(row.id)
                    _saved.value = null
                    _status.value = SaveStatus.IDLE
                }
            }
        }
    }

    /**
     * Deletes the note. @return true when a stored row was removed (so [undoDelete] can bring it
     * back); false when the note had never been saved.
     */
    suspend fun delete(): Boolean {
        pending?.cancel()
        return withContext(NonCancellable) {
            mutex.withLock {
                deleted = true
                val row = _saved.value ?: return@withLock false
                // Undo must bring back what was on screen, including edits not yet written.
                trash = merge(row, draft)
                store.delete(row.id)
                _saved.value = null
                _status.value = SaveStatus.IDLE
                true
            }
        }
    }

    /** Restores the note removed by [delete] and resumes saving. */
    suspend fun undoDelete() {
        withContext(NonCancellable) {
            mutex.withLock {
                val row = trash
                if (row != null) {
                    store.restore(row)
                    _saved.value = row
                    trash = null
                }
                deleted = false
                _status.value = statusFor(draft, _saved.value)
            }
        }
    }

    private suspend fun save() {
        withContext(NonCancellable) { mutex.withLock { saveLocked() } }
    }

    private suspend fun saveLocked() {
        if (deleted) return
        val current = draft
        val row = _saved.value
        if (row == null) {
            if (current.isBlank) {
                _status.value = SaveStatus.IDLE
                return
            }
            val now = clock.now()
            val note = merge(
                NoteEntity(title = "", body = "", pageUrl = pageUrl, pageTitle = pageTitle, createdAt = now, updatedAt = now),
                current,
            )
            _saved.value = note.copy(id = store.insert(note))
        } else {
            val next = merge(row, current)
            if (next != row) {
                // 0 rows: the note vanished underneath us (e.g. a backup was restored); keep the text.
                _saved.value = if (store.update(next) > 0) next else next.copy(id = store.insert(next.copy(id = 0)))
            }
        }
        _status.value = statusFor(draft, _saved.value)
    }

    /** [row] with the draft applied. "Last edited" moves only when the words changed, not on pin/unpin. */
    private fun merge(row: NoteEntity, draft: NoteDraft): NoteEntity {
        val title = draft.title.trim()
        val tag = draft.tag.trim()
        val textChanged = row.title != title || row.body != draft.body || row.tag != tag
        return row.copy(
            title = title,
            body = draft.body,
            tag = tag,
            pinned = draft.pinned,
            updatedAt = if (textChanged) clock.now() else row.updatedAt,
        )
    }

    private fun statusFor(draft: NoteDraft, row: NoteEntity?): SaveStatus = when {
        row == null -> if (draft.isBlank) SaveStatus.IDLE else SaveStatus.PENDING
        row.title == draft.title.trim() && row.body == draft.body && row.tag == draft.tag.trim() && row.pinned == draft.pinned ->
            SaveStatus.SAVED
        else -> SaveStatus.PENDING
    }

    companion object {
        const val DEFAULT_DEBOUNCE_MILLIS = 800L
    }
}
