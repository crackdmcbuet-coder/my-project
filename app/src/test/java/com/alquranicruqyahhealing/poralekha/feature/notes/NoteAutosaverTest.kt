package com.alquranicruqyahhealing.poralekha.feature.notes

import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Autosave rules, against an in-memory store and virtual time. */
@OptIn(ExperimentalCoroutinesApi::class)
class NoteAutosaverTest {
    private val clock = TestClock()

    /** Counts writes; [writeMillis] makes them slow so overlapping saves can be provoked. */
    private class FakeStore(var writeMillis: Long = 0) : NoteStore {
        val rows = LinkedHashMap<Long, NoteEntity>()
        var inserts = 0
        var updates = 0
        var deletes = 0
        private var nextId = 1L

        fun seed(note: NoteEntity): NoteEntity = note.copy(id = nextId++).also { rows[it.id] = it }

        override suspend fun insert(note: NoteEntity): Long {
            delay(writeMillis)
            inserts++
            val id = nextId++
            rows[id] = note.copy(id = id)
            return id
        }

        override suspend fun update(note: NoteEntity): Int {
            delay(writeMillis)
            if (note.id !in rows) return 0
            updates++
            rows[note.id] = note
            return 1
        }

        override suspend fun delete(id: Long): Int {
            delay(writeMillis)
            deletes++
            return if (rows.remove(id) != null) 1 else 0
        }

        override suspend fun restore(note: NoteEntity) {
            delay(writeMillis)
            rows[note.id] = note
        }
    }

    /** A scope like viewModelScope: on the test scheduler, cancellable independently of the test. */
    private fun TestScope.editorScope() = CoroutineScope(StandardTestDispatcher(testScheduler) + Job())

    private fun existing(store: FakeStore) = store.seed(
        NoteEntity(title = "পুরোনো", body = "আগের লেখা", tag = "জীব", createdAt = 100, updatedAt = 200),
    )

    @Test
    fun `saves once, after typing has paused for the debounce time`() = runTest {
        val store = FakeStore()
        val saver = NoteAutosaver(store, clock, editorScope(), debounceMillis = 800)
        saver.begin(null)
        assertEquals(SaveStatus.IDLE, saver.status.value)

        saver.edit(NoteDraft(body = "ক"))
        assertEquals(SaveStatus.PENDING, saver.status.value)
        advanceTimeBy(799)
        saver.edit(NoteDraft(body = "কখ")) // still typing: the timer starts over
        advanceTimeBy(799)
        runCurrent()
        assertEquals(0, store.inserts)

        advanceTimeBy(1)
        runCurrent()
        assertEquals(1, store.inserts)
        assertEquals("কখ", store.rows.values.single().body)
        assertEquals(SaveStatus.SAVED, saver.status.value)
        assertEquals(store.rows.keys.single(), saver.noteId)

        advanceUntilIdle()
        assertEquals(1, store.inserts)
        assertEquals(0, store.updates)
    }

    @Test
    fun `a new note gets no row while it is empty`() = runTest {
        val store = FakeStore()
        val saver = NoteAutosaver(store, clock, editorScope())
        saver.begin(null, pageUrl = "https://example.com/a.html", pageTitle = "পেজ")

        saver.edit(NoteDraft(title = "  ", body = "\n \n", tag = "ট্যাগ", pinned = true))
        advanceUntilIdle()
        saver.flush()
        saver.close()

        assertTrue(store.rows.isEmpty())
        assertEquals(0, store.inserts + store.updates + store.deletes)
        assertEquals(SaveStatus.IDLE, saver.status.value)
        assertNull(saver.noteId)
    }

    @Test
    fun `the first save creates the row linked to the page, later saves update it`() = runTest {
        val store = FakeStore()
        val saver = NoteAutosaver(store, clock, editorScope())
        saver.begin(null, pageUrl = "https://example.com/bio.html", pageTitle = "জীববিজ্ঞান")

        saver.edit(NoteDraft(title = " শিরোনাম ", body = "লেখা", tag = " জীব "))
        saver.flush()
        val created = store.rows.values.single()
        assertEquals("শিরোনাম", created.title)
        assertEquals("লেখা", created.body)
        assertEquals("জীব", created.tag)
        assertEquals("https://example.com/bio.html", created.pageUrl)
        assertEquals("জীববিজ্ঞান", created.pageTitle)
        assertEquals(clock.now(), created.createdAt)
        assertEquals(clock.now(), created.updatedAt)
        assertEquals(created, saver.saved.value)

        clock.advanceSeconds(60)
        saver.edit(NoteDraft(title = " শিরোনাম ", body = "লেখা আরও", tag = " জীব "))
        saver.flush()
        val updated = store.rows.values.single()
        assertEquals(created.id, updated.id)
        assertEquals("লেখা আরও", updated.body)
        assertEquals(created.createdAt, updated.createdAt)
        assertEquals(clock.now(), updated.updatedAt)
        assertEquals(1, store.inserts)
        assertEquals(1, store.updates)
    }

    @Test
    fun `nothing is written when nothing changed`() = runTest {
        val store = FakeStore()
        val note = existing(store)
        val saver = NoteAutosaver(store, clock, editorScope())
        saver.begin(note)
        assertEquals(SaveStatus.SAVED, saver.status.value)

        saver.edit(note.toDraft())
        assertEquals(SaveStatus.SAVED, saver.status.value)
        advanceUntilIdle()
        saver.flush()
        saver.close()

        assertEquals(0, store.updates)
        assertEquals(note, store.rows[note.id])
    }

    @Test
    fun `pinning does not change the last edited time but editing does`() = runTest {
        val store = FakeStore()
        val note = existing(store)
        val saver = NoteAutosaver(store, clock, editorScope())
        saver.begin(note)

        saver.edit(note.toDraft().copy(pinned = true))
        saver.flush()
        assertTrue(store.rows.getValue(note.id).pinned)
        assertEquals(200L, store.rows.getValue(note.id).updatedAt)

        saver.edit(note.toDraft().copy(pinned = true, tag = "রসায়ন"))
        saver.flush()
        assertEquals("রসায়ন", store.rows.getValue(note.id).tag)
        assertEquals(clock.now(), store.rows.getValue(note.id).updatedAt)
        assertEquals(100L, store.rows.getValue(note.id).createdAt)
    }

    @Test
    fun `flush saves at once and cancels the pending timer`() = runTest {
        val store = FakeStore()
        val saver = NoteAutosaver(store, clock, editorScope())
        saver.begin(null)

        saver.edit(NoteDraft(body = "তাড়াহুড়ো"))
        saver.flush()
        assertEquals(1, store.inserts)

        advanceUntilIdle()
        assertEquals(1, store.inserts)
        assertEquals(0, store.updates)
    }

    @Test
    fun `overlapping saves never create two rows`() = runTest {
        val store = FakeStore(writeMillis = 500)
        val saver = NoteAutosaver(store, clock, editorScope(), debounceMillis = 800)
        saver.begin(null)

        saver.edit(NoteDraft(body = "প্রথম"))
        advanceTimeBy(900) // the debounced insert is now in flight
        assertEquals(0, store.inserts)

        saver.edit(NoteDraft(body = "প্রথম দ্বিতীয়"))
        val flush = launch { saver.flush() }
        val close = launch { saver.close() }
        advanceUntilIdle()
        assertTrue(flush.isCompleted && close.isCompleted)

        assertEquals(1, store.inserts)
        assertEquals(1, store.rows.size)
        assertEquals("প্রথম দ্বিতীয়", store.rows.values.single().body)
        assertEquals(SaveStatus.SAVED, saver.status.value)
    }

    @Test
    fun `a save in flight survives the editor scope being cancelled, and close does not repeat it`() = runTest {
        val store = FakeStore(writeMillis = 500)
        val scope = editorScope()
        val saver = NoteAutosaver(store, clock, scope, debounceMillis = 800)
        saver.begin(null)

        saver.edit(NoteDraft(body = "লেখা"))
        advanceTimeBy(900) // insert started
        scope.cancel() // the ViewModel is cleared in the middle of it
        saver.close() // final save from the application scope
        advanceUntilIdle()

        assertEquals(1, store.inserts)
        assertEquals("লেখা", store.rows.values.single().body)
        assertEquals(store.rows.keys.single(), saver.noteId)
    }

    @Test
    fun `close saves text that was still waiting for the timer`() = runTest {
        val store = FakeStore()
        val scope = editorScope()
        val saver = NoteAutosaver(store, clock, scope)
        saver.begin(null)

        saver.edit(NoteDraft(title = "শেষ মুহূর্তে", body = "ব্যাক চাপার আগে লেখা"))
        scope.cancel()
        saver.close()

        assertEquals("ব্যাক চাপার আগে লেখা", store.rows.values.single().body)
    }

    @Test
    fun `closing a note that was emptied out removes it`() = runTest {
        val store = FakeStore()
        val note = existing(store)
        val saver = NoteAutosaver(store, clock, editorScope())
        saver.begin(note)

        saver.edit(NoteDraft(title = "", body = "  ", tag = "জীব"))
        saver.flush() // a flush alone keeps the (now empty) row: the student may still be typing
        assertEquals("  ", store.rows.getValue(note.id).body)

        saver.close()
        assertTrue(store.rows.isEmpty())
        assertNull(saver.noteId)
    }

    @Test
    fun `delete removes the row, blocks saving, and undo brings back what was on screen`() = runTest {
        val store = FakeStore()
        val note = existing(store)
        val saver = NoteAutosaver(store, clock, editorScope())
        saver.begin(note)

        saver.edit(note.toDraft().copy(body = "আগের লেখা + না-সেভ-হওয়া অংশ"))
        assertTrue(saver.delete())
        assertTrue(store.rows.isEmpty())
        assertNull(saver.noteId)

        // Nothing typed, flushed or timed after the delete may bring the note back.
        saver.edit(note.toDraft().copy(body = "ভূত"))
        advanceUntilIdle()
        saver.flush()
        saver.close()
        assertTrue(store.rows.isEmpty())
        assertEquals(0, store.inserts)

        saver.undoDelete()
        val restored = store.rows.getValue(note.id)
        assertEquals("আগের লেখা + না-সেভ-হওয়া অংশ", restored.body)
        assertEquals(note.createdAt, restored.createdAt)
        assertEquals(note.id, saver.noteId)

        // Saving works again after the undo.
        saver.edit(note.toDraft().copy(body = "ফিরে এসে লেখা"))
        saver.flush()
        assertEquals("ফিরে এসে লেখা", store.rows.getValue(note.id).body)
    }

    @Test
    fun `deleting a note that was never saved has nothing to undo and creates nothing`() = runTest {
        val store = FakeStore()
        val saver = NoteAutosaver(store, clock, editorScope())
        saver.begin(null)

        saver.edit(NoteDraft(body = "এখনো সেভ হয়নি"))
        assertFalse(saver.delete())
        advanceUntilIdle()
        saver.close()
        assertTrue(store.rows.isEmpty())
        assertEquals(0, store.inserts + store.deletes)
    }

    @Test
    fun `text is kept when the row disappeared underneath the editor`() = runTest {
        val store = FakeStore()
        val note = existing(store)
        val saver = NoteAutosaver(store, clock, editorScope())
        saver.begin(note)
        store.rows.clear() // e.g. a backup was restored while the editor was open

        saver.edit(note.toDraft().copy(body = "হারাবে না"))
        saver.flush()

        val saved = store.rows.values.single()
        assertEquals("হারাবে না", saved.body)
        assertEquals(saved.id, saver.noteId)
        assertEquals(note.createdAt, saved.createdAt)
    }
}
