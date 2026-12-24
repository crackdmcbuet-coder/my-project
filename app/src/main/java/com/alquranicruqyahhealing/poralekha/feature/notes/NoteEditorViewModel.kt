package com.alquranicruqyahhealing.poralekha.feature.notes

import androidx.datastore.preferences.core.longPreferencesKey
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.FlashcardDao
import com.alquranicruqyahhealing.poralekha.feature.notes.data.NoteDao
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NoteEditorUiState(
    val loading: Boolean = true,
    /** The requested note does not exist (any more). */
    val missing: Boolean = false,
    /** Null until the note has a row in the database. */
    val noteId: Long? = null,
    val title: String = "",
    val body: String = "",
    val tag: String = "",
    val pinned: Boolean = false,
    val pageUrl: String? = null,
    val pageTitle: String? = null,
    val updatedAt: Long? = null,
    val saveStatus: SaveStatus = SaveStatus.IDLE,
    /** Deleted from this screen; [canUndoDelete] tells whether there is a row to bring back. */
    val deleted: Boolean = false,
    val canUndoDelete: Boolean = false,
    /** Tags used by other notes, as suggestions. */
    val tags: List<String> = emptyList(),
    /** Every note attached to the same page, this one included once it is saved. */
    val pageNotes: List<NoteEntity> = emptyList(),
    val decks: List<DeckEntity> = emptyList(),
    /** The deck the last flashcard went to, preselected next time. */
    val lastDeckId: Long? = null,
) {
    val draft: NoteDraft get() = NoteDraft(title, body, tag, pinned)

    /** The student's other notes on the same page. */
    val otherPageNotes: List<NoteEntity> get() = pageNotes.filter { it.id != noteId }
}

sealed interface NoteEditorEvent {
    data class CardAdded(val deckId: Long, val deckName: String) : NoteEditorEvent
    data object CardFailed : NoteEditorEvent
}

/**
 * The note editor. Text is autosaved ([NoteAutosaver]); what is on screen is also mirrored into
 * the [SavedStateHandle], together with the id a new note got, so that after process death the
 * editor reopens the same note with the same text and never creates a second row.
 *
 * @param noteId the note to edit, or null for a new one
 * @param pageUrl for a new note: the site page it is taken on
 * @param pageTitleLookup title of a site page from the catalog, used when [pageTitle] is blank
 * @param appScope outlives the screen, for the final save when the ViewModel is cleared
 */
class NoteEditorViewModel(
    private val handle: SavedStateHandle,
    private val noteId: Long?,
    pageUrl: String?,
    pageTitle: String?,
    private val notes: NoteDao,
    private val cards: FlashcardDao,
    private val settings: SettingsRepository,
    private val clock: Clock,
    private val appScope: CoroutineScope,
    private val pageTitleLookup: (String) -> String? = { null },
    debounceMillis: Long = NoteAutosaver.DEFAULT_DEBOUNCE_MILLIS,
) : ViewModel() {
    private val saver = NoteAutosaver(notes.asStore(), clock, viewModelScope, debounceMillis)
    private val argPageUrl = pageUrl?.takeIf { it.isNotBlank() }?.let(SiteUrls::normalise)
    private val argPageTitle = pageTitle?.trim()?.takeIf { it.isNotEmpty() }

    private val _state = MutableStateFlow(NoteEditorUiState())
    val state: StateFlow<NoteEditorUiState> = _state.asStateFlow()

    private val _events = Channel<NoteEditorEvent>(Channel.BUFFERED)
    val events: Flow<NoteEditorEvent> = _events.receiveAsFlow()

    /** Completes when the note has been loaded and the editor is usable. */
    val loaded: Job = viewModelScope.launch { load() }

    private suspend fun load() {
        val id = handle.get<Long>(KEY_ID) ?: noteId
        val row = try {
            id?.let { notes.get(it) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            null
        }
        val restored = restoredDraft()
        if (id != null && row == null && (restored == null || restored.isBlank)) {
            _state.update { it.copy(loading = false, missing = true) }
            return
        }
        // A new note; or one whose row vanished while a typed draft survived: it is saved afresh.
        val url = row?.pageUrl ?: argPageUrl
        val title = row?.pageTitle ?: argPageTitle ?: url?.let(pageTitleLookup)
        saver.begin(row, url, title)
        val draft = restored ?: row?.toDraft() ?: NoteDraft()
        val lastDeck = runCatching { settings.valueOrNull(LAST_DECK).first() }.getOrNull()
        _state.update {
            it.copy(
                loading = false,
                noteId = row?.id,
                title = draft.title,
                body = draft.body,
                tag = draft.tag,
                pinned = draft.pinned,
                pageUrl = url,
                pageTitle = title,
                updatedAt = row?.updatedAt,
                lastDeckId = lastDeck,
            )
        }
        if (restored != null) saver.edit(draft)

        viewModelScope.launch {
            saver.saved.collect { saved ->
                if (saved != null) handle[KEY_ID] = saved.id
                _state.update { it.copy(noteId = saved?.id, updatedAt = saved?.updatedAt ?: it.updatedAt) }
            }
        }
        viewModelScope.launch { saver.status.collect { status -> _state.update { it.copy(saveStatus = status) } } }
        viewModelScope.launch {
            notes.observeTags().catch { emit(emptyList()) }.collect { tags -> _state.update { it.copy(tags = tags) } }
        }
        viewModelScope.launch {
            cards.observeDecks().catch { emit(emptyList()) }.collect { decks -> _state.update { it.copy(decks = decks) } }
        }
        if (url != null) {
            viewModelScope.launch {
                notes.observeForPage(url).catch { emit(emptyList()) }.collect { list ->
                    _state.update { it.copy(pageNotes = list) }
                }
            }
        }
    }

    fun onTitleChange(text: String) = change { it.copy(title = text.replace('\n', ' ').take(MAX_NOTE_TITLE)) }

    fun onBodyChange(text: String) = change { it.copy(body = text.take(MAX_NOTE_BODY)) }

    fun setTag(tag: String) = change { it.copy(tag = tag.trim().trimStart('#').trim().take(MAX_NOTE_TAG)) }

    fun togglePinned() = change { it.copy(pinned = !it.pinned) }

    private fun change(transform: (NoteDraft) -> NoteDraft) {
        val current = _state.value
        if (current.loading || current.missing || current.deleted) return
        val draft = transform(current.draft)
        if (draft == current.draft) return
        _state.update { it.copy(title = draft.title, body = draft.body, tag = draft.tag, pinned = draft.pinned) }
        persistDraft(draft)
        saver.edit(draft)
    }

    /** Saves now, without waiting for the debounce (screen stopped or left). */
    fun flush(): Job = appScope.launch { runCatching { saver.flush() } }

    /** Deletes the note; the screen offers undo while [NoteEditorUiState.canUndoDelete]. */
    fun delete(): Job = viewModelScope.launch {
        val hadRow = saver.delete()
        clearDraft()
        _state.update { it.copy(deleted = true, canUndoDelete = hadRow) }
    }

    fun undoDelete(): Job = viewModelScope.launch {
        saver.undoDelete()
        _state.update { it.copy(deleted = false, canUndoDelete = false) }
        persistDraft(_state.value.draft)
    }

    /**
     * Adds a flashcard made from this note to [deckId], or to a deck called [newDeckName]
     * (created when there is none with that name) when [deckId] is null.
     */
    fun addFlashcard(front: String, back: String, deckId: Long?, newDeckName: String): Job = viewModelScope.launch {
        try {
            if (front.isBlank() || back.isBlank()) {
                _events.send(NoteEditorEvent.CardFailed)
                return@launch
            }
            val now = clock.now()
            val name = newDeckName.trim().ifEmpty { DEFAULT_DECK_NAME }
            val deck = deckId?.let { cards.getDeck(it) }
                ?: cards.findDeckByName(name)
                ?: DeckEntity(name = name, createdAt = now).let { it.copy(id = cards.insertDeck(it)) }
            cards.insertCard(
                CardEntity(
                    deckId = deck.id,
                    front = front.trim().take(MAX_CARD_TEXT),
                    back = back.trim().take(MAX_CARD_TEXT),
                    createdAt = now,
                    dueAt = now,
                ),
            )
            settings.set(LAST_DECK, deck.id)
            _state.update { it.copy(lastDeckId = deck.id) }
            _events.send(NoteEditorEvent.CardAdded(deck.id, deck.name))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _events.send(NoteEditorEvent.CardFailed)
        }
    }

    override fun onCleared() {
        // The editor is gone for good: last save, and an emptied note is discarded.
        appScope.launch { runCatching { saver.close() } }
    }

    private fun restoredDraft(): NoteDraft? {
        if (handle.get<Boolean>(KEY_HAS_DRAFT) != true) return null
        return NoteDraft(
            title = handle.get<String>(KEY_TITLE).orEmpty(),
            body = handle.get<String>(KEY_BODY).orEmpty(),
            tag = handle.get<String>(KEY_TAG).orEmpty(),
            pinned = handle.get<Boolean>(KEY_PINNED) ?: false,
        )
    }

    /**
     * Mirrors the text into the saved instance state. Very long notes are left out (the bundle
     * has a size limit); they still reach the database through the flush when the screen stops.
     */
    private fun persistDraft(draft: NoteDraft) {
        if (draft.title.length + draft.body.length > MAX_STATE_CHARS) {
            clearDraft()
            return
        }
        handle[KEY_TITLE] = draft.title
        handle[KEY_BODY] = draft.body
        handle[KEY_TAG] = draft.tag
        handle[KEY_PINNED] = draft.pinned
        handle[KEY_HAS_DRAFT] = true
    }

    private fun clearDraft() {
        handle[KEY_HAS_DRAFT] = false
        handle.remove<String>(KEY_TITLE)
        handle.remove<String>(KEY_BODY)
    }

    companion object {
        // Prefixed: the handle of a navigation entry also holds the route arguments (noteId, …).
        const val KEY_ID = "editor.id"
        const val KEY_HAS_DRAFT = "editor.hasDraft"
        const val KEY_TITLE = "editor.title"
        const val KEY_BODY = "editor.body"
        const val KEY_TAG = "editor.tag"
        const val KEY_PINNED = "editor.pinned"
        const val MAX_STATE_CHARS = 20_000
        const val DEFAULT_DECK_NAME = "আমার নোট থেকে"
        val LAST_DECK = longPreferencesKey("notes.last_deck")
    }
}
