package com.alquranicruqyahhealing.poralekha.feature.notes

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.job
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class NoteEditorViewModelTest {
    private lateinit var container: AppContainer
    private val clock = TestClock()
    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
    private val pageUrl = SiteUrls.resolve("class8-admission/bangla-01.html")

    private val notes get() = container.database.noteDao()
    private val cards get() = container.database.flashcardDao()

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        container.database.close()
    }

    private fun editor(
        noteId: Long? = null,
        pageUrl: String? = null,
        pageTitle: String? = null,
        handle: SavedStateHandle = SavedStateHandle(),
    ) = NoteEditorViewModel(
        handle = handle,
        noteId = noteId,
        pageUrl = pageUrl,
        pageTitle = pageTitle,
        notes = notes,
        cards = cards,
        settings = container.settings,
        clock = clock,
        appScope = appScope,
        pageTitleLookup = { url -> "বাংলা মডেল টেস্ট ১".takeIf { url == this.pageUrl } },
        debounceMillis = 800,
    )

    /** Waits for everything launched on the "application" scope (flushes, the final save). */
    private suspend fun awaitAppScope() = appScope.coroutineContext.job.children.toList().joinAll()

    private suspend fun NoteEditorViewModel.saved() = state.first { it.saveStatus == SaveStatus.SAVED }

    /**
     * The view model's collectors are started from the database thread that finishes loading, so
     * the state can trail an edit by a moment. Waits in real time, without suspending (a suspended
     * test body would skip the debounce delay).
     */
    private fun NoteEditorViewModel.awaitPending() {
        val deadline = System.nanoTime() + 5_000_000_000L
        while (state.value.saveStatus != SaveStatus.PENDING && System.nanoTime() < deadline) Thread.sleep(5)
    }

    @Test
    fun `opened from a page it creates a note linked to that page once something is typed`() = runTest {
        val vm = editor(pageUrl = "$pageUrl#q5", pageTitle = null)
        vm.loaded.join()

        val start = vm.state.value
        assertFalse(start.loading)
        assertNull(start.noteId)
        assertEquals(pageUrl, start.pageUrl) // normalised: no fragment
        assertEquals("বাংলা মডেল টেস্ট ১", start.pageTitle) // from the catalog
        assertEquals(SaveStatus.IDLE, start.saveStatus)
        vm.flush().join()
        assertTrue(notes.getAll().isEmpty())

        vm.onBodyChange("সন্ধি: স্বরসন্ধি ও ব্যঞ্জনসন্ধি")
        vm.awaitPending()
        assertEquals(SaveStatus.PENDING, vm.state.value.saveStatus)
        vm.flush().join()

        val row = notes.getAll().single()
        assertEquals("সন্ধি: স্বরসন্ধি ও ব্যঞ্জনসন্ধি", row.body)
        assertEquals(pageUrl, row.pageUrl)
        assertEquals("বাংলা মডেল টেস্ট ১", row.pageTitle)
        assertEquals(clock.now(), row.createdAt)
        assertEquals(row.id, vm.state.first { it.noteId != null }.noteId)
        assertEquals(listOf(row.id), notes.observeForPage(pageUrl).first().map { it.id })
    }

    @Test
    fun `a title passed by the reader wins over the catalog`() = runTest {
        val vm = editor(pageUrl = pageUrl, pageTitle = " রিডারের শিরোনাম ")
        vm.loaded.join()
        assertEquals("রিডারের শিরোনাম", vm.state.value.pageTitle)

        val plain = editor()
        plain.loaded.join()
        assertNull(plain.state.value.pageUrl)
        assertNull(plain.state.value.pageTitle)
    }

    @Test
    fun `typing is saved by itself after the debounce, without leaving the screen`() = runTest {
        val vm = editor()
        vm.loaded.join()

        vm.onTitleChange("অটোসেভ")
        vm.onBodyChange("লিখছি")
        vm.awaitPending()
        advanceTimeBy(700)
        runCurrent()
        // Not yet: checked without suspending, because a suspended test body skips delays.
        assertEquals(SaveStatus.PENDING, vm.state.value.saveStatus)
        assertNull(vm.state.value.noteId)

        advanceTimeBy(101)
        runCurrent()
        vm.saved()
        val row = notes.getAll().single()
        assertEquals("অটোসেভ", row.title)
        assertEquals("লিখছি", row.body)
    }

    @Test
    fun `an existing note is loaded and edited in place`() = runTest {
        val id = notes.insert(
            NoteEntity(title = "পুরোনো", body = "লেখা", tag = "জীব", pinned = true, pageUrl = pageUrl, pageTitle = "পেজ", createdAt = 5, updatedAt = 6),
        )
        val vm = editor(noteId = id)
        vm.loaded.join()

        val state = vm.state.value
        assertEquals(id, state.noteId)
        assertEquals(NoteDraft("পুরোনো", "লেখা", "জীব", true), state.draft)
        assertEquals(pageUrl, state.pageUrl)
        assertEquals("পেজ", state.pageTitle)
        assertEquals(6L, state.updatedAt)
        assertEquals(SaveStatus.SAVED, vm.saved().saveStatus)

        vm.onTitleChange("নতুন\nশিরোনাম")
        vm.togglePinned()
        vm.setTag("  #রসায়ন ")
        vm.flush().join()

        val row = notes.getAll().single()
        assertEquals(id, row.id)
        assertEquals("নতুন শিরোনাম", row.title)
        assertEquals("রসায়ন", row.tag)
        assertFalse(row.pinned)
        assertEquals(5L, row.createdAt)
        assertEquals(clock.now(), row.updatedAt)
    }

    @Test
    fun `a note that no longer exists is reported, not recreated`() = runTest {
        val vm = editor(noteId = 4242)
        vm.loaded.join()
        assertTrue(vm.state.value.missing)

        vm.onBodyChange("লেখা যাবে না")
        vm.flush().join()
        assertTrue(notes.getAll().isEmpty())
    }

    @Test
    fun `after process death the editor comes back with the typed text and no second row`() = runTest {
        val handle = SavedStateHandle()
        val first = editor(pageUrl = pageUrl, handle = handle)
        first.loaded.join()
        first.onBodyChange("প্রথম অংশ")
        first.flush().join()
        val id = notes.getAll().single().id
        first.state.first { it.noteId == id }

        first.onTitleChange("শিরোনাম")
        first.onBodyChange("প্রথম অংশ, আর সেভ না হওয়া অংশ")
        first.viewModelScope.cancel() // the process dies before the debounce fires
        assertEquals("প্রথম অংশ", notes.get(id)!!.body)

        // The system recreates the screen with the same route arguments and saved state.
        val second = editor(pageUrl = pageUrl, handle = handle)
        second.loaded.join()
        val restored = second.state.value
        assertEquals(id, restored.noteId)
        assertEquals("শিরোনাম", restored.title)
        assertEquals("প্রথম অংশ, আর সেভ না হওয়া অংশ", restored.body)

        second.flush().join()
        val row = notes.getAll().single()
        assertEquals(id, row.id)
        assertEquals("শিরোনাম", row.title)
        assertEquals("প্রথম অংশ, আর সেভ না হওয়া অংশ", row.body)
        assertEquals(pageUrl, row.pageUrl)
    }

    @Test
    fun `a draft that never reached the database is restored and then saved once`() = runTest {
        val handle = SavedStateHandle()
        val first = editor(handle = handle)
        first.loaded.join()
        first.onBodyChange("শুধু মেমরিতে ছিল")
        first.togglePinned()
        first.viewModelScope.cancel()
        assertTrue(notes.getAll().isEmpty())

        val second = editor(handle = handle)
        second.loaded.join()
        assertEquals("শুধু মেমরিতে ছিল", second.state.value.body)
        assertTrue(second.state.value.pinned)
        second.flush().join()
        assertEquals("শুধু মেমরিতে ছিল", notes.getAll().single().body)
    }

    @Test
    fun `very long notes are not mirrored into the saved state`() = runTest {
        val handle = SavedStateHandle()
        val vm = editor(handle = handle)
        vm.loaded.join()

        vm.onBodyChange("ছোট")
        assertEquals(true, handle.get<Boolean>(NoteEditorViewModel.KEY_HAS_DRAFT))
        assertEquals("ছোট", handle.get<String>(NoteEditorViewModel.KEY_BODY))

        vm.onBodyChange("ক".repeat(NoteEditorViewModel.MAX_STATE_CHARS + 1))
        assertEquals(false, handle.get<Boolean>(NoteEditorViewModel.KEY_HAS_DRAFT))
        assertNull(handle.get<String>(NoteEditorViewModel.KEY_BODY))

        vm.flush().join() // the database still gets all of it
        assertEquals(NoteEditorViewModel.MAX_STATE_CHARS + 1, notes.getAll().single().body.length)
        assertEquals(notes.getAll().single().id, vm.state.first { it.noteId != null }.noteId)
        assertEquals(notes.getAll().single().id, handle.get<Long>(NoteEditorViewModel.KEY_ID))
    }

    @Test
    fun `delete removes the note and undo restores it with the text on screen`() = runTest {
        val id = notes.insert(NoteEntity(title = "মুছব", body = "লেখা", createdAt = 5, updatedAt = 6))
        val vm = editor(noteId = id)
        vm.loaded.join()
        vm.onBodyChange("লেখা + নতুন")

        vm.delete().join()
        assertTrue(vm.state.value.deleted)
        assertTrue(vm.state.value.canUndoDelete)
        assertNull(notes.get(id))

        vm.onBodyChange("মুছে ফেলার পর লেখা যাবে না")
        vm.flush().join()
        assertTrue(notes.getAll().isEmpty())

        vm.undoDelete().join()
        assertFalse(vm.state.value.deleted)
        assertEquals("লেখা + নতুন", notes.get(id)!!.body)
        assertEquals("লেখা + নতুন", vm.state.value.body)
    }

    @Test
    fun `deleting an unsaved note leaves nothing to undo`() = runTest {
        val vm = editor()
        vm.loaded.join()
        vm.onBodyChange("সেভ হওয়ার আগেই মুছে ফেলা")
        vm.delete().join()

        assertTrue(vm.state.value.deleted)
        assertFalse(vm.state.value.canUndoDelete)
        awaitAppScope()
        assertTrue(notes.getAll().isEmpty())
    }

    @Test
    fun `leaving the editor saves the last words, and discards a note that was emptied`() = runTest {
        val store = ViewModelStore()
        val vm = ViewModelProvider(store, viewModelFactory { initializer { editor() } })[NoteEditorViewModel::class.java]
        vm.loaded.join()
        vm.onBodyChange("ব্যাক চাপার ঠিক আগে")
        store.clear() // back pressed: onCleared
        awaitAppScope()
        val id = notes.getAll().single().id
        assertEquals("ব্যাক চাপার ঠিক আগে", notes.get(id)!!.body)

        val store2 = ViewModelStore()
        val again = ViewModelProvider(store2, viewModelFactory { initializer { editor(noteId = id) } })[NoteEditorViewModel::class.java]
        again.loaded.join()
        again.onBodyChange("")
        store2.clear()
        awaitAppScope()
        assertTrue(notes.getAll().isEmpty())
    }

    @Test
    fun `other notes of the same page are offered, without the note itself`() = runTest {
        val other = notes.insert(NoteEntity(title = "আগের নোট", body = "ক", pageUrl = pageUrl, createdAt = 1, updatedAt = 1))
        notes.insert(NoteEntity(title = "অন্য পেজ", body = "খ", pageUrl = SiteUrls.resolve("gk/GK-OneLine.html"), createdAt = 1, updatedAt = 1))

        val vm = editor(pageUrl = pageUrl)
        vm.loaded.join()
        assertEquals(listOf(other), vm.state.first { it.pageNotes.isNotEmpty() }.otherPageNotes.map { it.id })

        vm.onBodyChange("এই পেজের দ্বিতীয় নোট")
        vm.flush().join()
        val state = vm.state.first { it.pageNotes.size == 2 && it.noteId != null }
        assertEquals(listOf(other), state.otherPageNotes.map { it.id })
    }

    @Test
    fun `a flashcard goes to the chosen deck, or to a new deck made on the spot`() = runTest {
        val vm = editor()
        vm.loaded.join()

        vm.addFlashcard(" মাইটোসিসের ধাপ কয়টি? ", " ৫টি ", deckId = null, newDeckName = " জীববিজ্ঞান ").join()
        val deck = cards.getAllDecks().single()
        assertEquals("জীববিজ্ঞান", deck.name)
        val card = cards.getAllCards().single()
        assertEquals(deck.id, card.deckId)
        assertEquals("মাইটোসিসের ধাপ কয়টি?", card.front)
        assertEquals("৫টি", card.back)
        assertEquals(clock.now(), card.dueAt) // due at once
        assertNull(card.lastReviewedAt)
        assertEquals(NoteEditorEvent.CardAdded(deck.id, "জীববিজ্ঞান"), vm.events.first())
        assertEquals(deck.id, vm.state.value.lastDeckId)
        assertEquals(deck.id, container.settings.valueOrNull(NoteEditorViewModel.LAST_DECK).first())

        // Same name again: the existing deck is reused. A given deck id is used as is.
        val chem = cards.insertDeck(DeckEntity(name = "রসায়ন", createdAt = 9))
        vm.addFlashcard("ক", "খ", deckId = null, newDeckName = "জীববিজ্ঞান").join()
        vm.addFlashcard("গ", "ঘ", deckId = chem, newDeckName = "").join()
        assertEquals(2, cards.getAllDecks().size)
        assertEquals(listOf(deck.id, deck.id, chem), cards.getAllCards().sortedBy { it.id }.map { it.deckId })

        // The remembered deck is offered first the next time the editor opens.
        val later = editor()
        later.loaded.join()
        assertEquals(chem, later.state.value.lastDeckId)
    }

    @Test
    fun `a flashcard without a question or answer is refused and creates no deck`() = runTest {
        val vm = editor()
        vm.loaded.join()
        vm.addFlashcard("  ", "উত্তর", deckId = null, newDeckName = "ডেক").join()
        assertEquals(NoteEditorEvent.CardFailed, vm.events.first())
        assertTrue(cards.getAllDecks().isEmpty())
        assertTrue(cards.getAllCards().isEmpty())

        vm.addFlashcard("প্রশ্ন", "উত্তর", deckId = null, newDeckName = "  ").join()
        assertEquals(NoteEditorViewModel.DEFAULT_DECK_NAME, cards.getAllDecks().single().name)
    }
}
