package com.alquranicruqyahhealing.poralekha.feature.notes

import android.content.Context
import android.os.Looper
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.longClick
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTouchInput
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.NoOpAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import java.time.Duration
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.Shadows.shadowOf

/** The notes list and the editor, rendered for real against an in-memory database. */
// A tall screen (the default is 320x470dp): lazy lists only compose what fits. The width stays at
// 320dp; with a wider one an open dialog never becomes idle under Robolectric.
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "w320dp-h900dp")
class NotesScreensTest {
    @get:Rule
    val compose = createComposeRule()

    private lateinit var container: AppContainer
    private val navigator = RecordingNavigator()
    private val dao get() = container.database.noteDao()
    private val pageUrl = SiteUrls.resolve("biology/Biology-OneLine.html")

    private class RecordingNavigator : NoOpAppNavigator() {
        val calls = mutableListOf<String>()
        override fun openNoteEditor(noteId: Long?, pageUrl: String?, pageTitle: String?) { calls += "editor:$noteId" }
        override fun openReader(url: String, title: String) { calls += "reader:$url|$title" }
        override fun openDeck(deckId: Long) { calls += "deck:$deckId" }
        override fun back(): Boolean {
            calls += "back"
            return true
        }
    }

    @Before
    fun setUp() {
        container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
    }

    @After
    fun tearDown() = container.database.close()

    private fun show(dark: Boolean = false, screen: @Composable () -> Unit) {
        compose.setContent {
            CompositionLocalProvider(LocalAppContainer provides container, LocalAppNavigator provides navigator) {
                PoralekhaTheme(if (dark) ThemeMode.DARK else ThemeMode.LIGHT) { screen() }
            }
        }
    }

    private fun waitForText(text: String) = compose.waitUntil(TIMEOUT) {
        compose.onAllNodes(hasText(text)).fetchSemanticsNodes().isNotEmpty()
    }

    private fun waitForNoText(text: String) = compose.waitUntil(TIMEOUT) {
        compose.onAllNodes(hasText(text)).fetchSemanticsNodes().isEmpty()
    }

    /**
     * Waits for something to reach the database. The main looper is idled on every round:
     * a ViewModel coroutine that touches the database twice resumes on it in between.
     */
    private fun waitUntilDb(condition: suspend () -> Boolean) = compose.waitUntil(TIMEOUT) {
        compose.waitForIdle()
        runBlocking { condition() }
    }

    /** Lets the autosave debounce (a real delay on the main looper) elapse. */
    private fun passDebounce() {
        compose.waitForIdle()
        shadowOf(Looper.getMainLooper()).idleFor(Duration.ofMillis(NoteAutosaver.DEFAULT_DEBOUNCE_MILLIS + 200))
    }

    private fun seed(title: String, body: String, tag: String = "", pageUrl: String? = null, pinned: Boolean = false): Long = runBlocking {
        val now = container.clock.now()
        dao.insert(NoteEntity(title = title, body = body, tag = tag, pageUrl = pageUrl, pageTitle = pageUrl?.let { "জীববিজ্ঞান ওয়ান-লাইন" }, pinned = pinned, createdAt = now, updatedAt = now))
    }

    @Test
    fun `notes screen starts empty and offers to write the first note`() {
        show { NotesScreen() }
        waitForText("এখনো কোনো নোট নেই")
        compose.onNodeWithText("প্রথম নোট লেখো").performClick()
        assertEquals(listOf("editor:null"), navigator.calls)
    }

    @Test
    fun `notes screen lists notes, searches and filters by tag and page`() {
        val cell = seed("কোষ বিভাজন", "মাইটোসিসের ধাপ", tag = "জীববিজ্ঞান")
        seed("নিউটনের সূত্র", "F = ma", tag = "পদার্থ")
        seed("পেজের নোট", "পড়তে পড়তে লেখা", pageUrl = pageUrl)
        show(dark = true) { NotesScreen() }

        waitForText("কোষ বিভাজন")
        compose.onNodeWithText("৩টি নোট").assertExists()
        compose.onNodeWithText("নিউটনের সূত্র").assertExists()
        compose.onNodeWithText("জীববিজ্ঞান ওয়ান-লাইন").assertExists()

        compose.onNode(hasSetTextAction() and hasText("নোট খুঁজো")).performTextInput("মাইটোসিস")
        waitForNoText("নিউটনের সূত্র")
        compose.onNodeWithText("কোষ বিভাজন").assertExists()
        compose.onNodeWithContentDescription("খোঁজা মুছে ফেলো").performClick()
        waitForText("নিউটনের সূত্র")

        // The filter chip, not the tag shown on the note's card.
        compose.onNode(hasText("#পদার্থ") and SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Checkbox)).performClick()
        waitForNoText("কোষ বিভাজন")
        compose.onNodeWithText("সব").performClick()
        waitForText("কোষ বিভাজন")

        compose.onNodeWithText("পেজের সাথে যুক্ত").performClick()
        waitForNoText("কোষ বিভাজন")
        compose.onNodeWithText("পেজের নোট").assertExists()
        compose.onNodeWithText("পেজের সাথে যুক্ত").performClick()
        waitForText("কোষ বিভাজন")

        compose.onNodeWithText("কোষ বিভাজন").performClick()
        compose.onNodeWithContentDescription("নতুন নোট").performClick()
        assertEquals(listOf("editor:$cell", "editor:null"), navigator.calls)
    }

    @Test
    fun `no search results offers to show everything again`() {
        seed("কোষ বিভাজন", "মাইটোসিসের ধাপ")
        show { NotesScreen() }
        waitForText("কোষ বিভাজন")

        compose.onNode(hasSetTextAction() and hasText("নোট খুঁজো")).performTextInput("নেই এমন কিছু")
        waitForText("কিছু পাওয়া যায়নি")
        compose.onNodeWithText("সব নোট দেখাও").performClick()
        waitForText("কোষ বিভাজন")
    }

    @Test
    fun `long press selects notes and the selection is deleted after confirming`() {
        val cell = seed("কোষ বিভাজন", "মাইটোসিসের ধাপ")
        val newton = seed("নিউটনের সূত্র", "F = ma")
        val keep = seed("থাকবে", "এটা মুছব না")
        show { NotesScreen() }
        waitForText("কোষ বিভাজন")

        compose.onNodeWithText("কোষ বিভাজন").performTouchInput { longClick() }
        waitForText("১টি বাছাই করা")
        compose.onNodeWithText("নিউটনের সূত্র").performClick() // in selection mode a tap selects
        waitForText("২টি বাছাই করা")
        assertTrue(navigator.calls.isEmpty())

        compose.onNodeWithContentDescription("বাছাই করা নোট মুছে ফেলো").performClick()
        compose.onNodeWithText("২টি নোট মুছে ফেলবে?").assertExists()
        assertEquals(3, runBlocking { dao.getAll().size })
        compose.onNodeWithText("মুছে ফেলো").performClick()

        waitUntilDb { dao.getAll().map { it.id } == listOf(keep) }
        waitForNoText("কোষ বিভাজন")
        compose.onNodeWithText("থাকবে").assertExists()
        assertTrue(runBlocking { dao.get(cell) == null && dao.get(newton) == null })
    }

    @Test
    fun `grid and list toggle is remembered`() {
        seed("কোষ বিভাজন", "মাইটোসিসের ধাপ")
        show { NotesScreen() }
        waitForText("কোষ বিভাজন")

        compose.onNodeWithContentDescription("গ্রিড আকারে দেখাও").performClick()
        compose.waitUntil(TIMEOUT) {
            compose.onAllNodes(hasContentDescription("তালিকা আকারে দেখাও")).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("কোষ বিভাজন").assertExists()
        assertEquals(true, runBlocking { container.settings.value(NotesViewModel.GRID, false).first() })
    }

    @Test
    fun `editor opened from a page links the new note and autosaves what is typed`() {
        show { NoteEditorScreen(noteId = null, pageUrl = "$pageUrl#top", pageTitle = "জীববিজ্ঞান ওয়ান-লাইন") }
        waitForText("জীববিজ্ঞান ওয়ান-লাইন")
        compose.onNodeWithText("নতুন নোট").assertExists()
        assertTrue(runBlocking { dao.getAll().isEmpty() })

        compose.onNode(hasSetTextAction() and hasText("শিরোনাম")).performTextInput("কোষ")
        compose.onNode(hasSetTextAction() and hasText("এখানে লেখো…")).performTextInput("কোষ জীবনের একক")
        passDebounce()

        waitUntilDb { dao.getAll().isNotEmpty() }
        val row = runBlocking { dao.getAll().single() }
        assertEquals("কোষ", row.title)
        assertEquals("কোষ জীবনের একক", row.body)
        assertEquals(pageUrl, row.pageUrl)
        assertEquals("জীববিজ্ঞান ওয়ান-লাইন", row.pageTitle)
        waitForText("সেভ হয়েছে")

        compose.onNodeWithText("জীববিজ্ঞান ওয়ান-লাইন").performClick()
        assertEquals(listOf("reader:$pageUrl|জীববিজ্ঞান ওয়ান-লাইন"), navigator.calls)
    }

    @Test
    fun `editor shows an existing note, pins it and sets a tag`() {
        val id = seed("কোষ বিভাজন", "মাইটোসিসের ধাপ")
        seed("অন্য নোট", "অন্য", tag = "জীববিজ্ঞান")
        show { NoteEditorScreen(noteId = id, pageUrl = null, pageTitle = null) }

        waitForText("মাইটোসিসের ধাপ")
        compose.onNodeWithText("কোষ বিভাজন").assertExists()
        compose.onNodeWithText("নোট").assertExists()

        compose.onNodeWithContentDescription("পিন করো").performClick()
        compose.onNodeWithText("ট্যাগ দাও").performClick()
        compose.onNodeWithText("#জীববিজ্ঞান").performClick() // a tag used by another note, offered as a suggestion
        waitForText("#জীববিজ্ঞান")
        passDebounce()

        waitUntilDb { dao.get(id)!!.let { it.pinned && it.tag == "জীববিজ্ঞান" } }
        compose.onNodeWithContentDescription("পিন সরাও").assertExists()
    }

    @Test
    fun `editor turns the note into a flashcard in a new deck`() {
        val id = seed("মাইটোসিসের ধাপ কয়টি?", "৫টি: প্রোফেজ, প্রো-মেটাফেজ, মেটাফেজ, অ্যানাফেজ, টেলোফেজ")
        show { NoteEditorScreen(noteId = id, pageUrl = null, pageTitle = null) }
        waitForText("মাইটোসিসের ধাপ কয়টি?")

        compose.onNodeWithContentDescription("এই নোট থেকে ফ্ল্যাশকার্ড বানাও").assertIsEnabled().performClick()
        waitForText("ফ্ল্যাশকার্ড বানাও")
        compose.onNode(hasSetTextAction() and hasText("নতুন ডেকের নাম")).assertExists()
        compose.onNodeWithText("কার্ড যোগ করো").assertIsEnabled().performClick()

        val cards = container.database.flashcardDao()
        waitUntilDb { cards.getAllCards().isNotEmpty() }
        val card = runBlocking { cards.getAllCards().single() }
        val deck = runBlocking { cards.getAllDecks().single() }
        assertEquals("মাইটোসিসের ধাপ কয়টি?", card.front)
        assertEquals("৫টি: প্রোফেজ, প্রো-মেটাফেজ, মেটাফেজ, অ্যানাফেজ, টেলোফেজ", card.back)
        assertEquals(NoteEditorViewModel.DEFAULT_DECK_NAME, deck.name)
        assertEquals(deck.id, card.deckId)
    }

    @Test
    fun `editor offers the existing decks for a flashcard`() {
        val deckId = runBlocking { container.database.flashcardDao().insertDeck(DeckEntity(name = "জীববিজ্ঞান ডেক", createdAt = 1)) }
        val id = seed("প্রশ্ন", "উত্তর")
        show { NoteEditorScreen(noteId = id, pageUrl = null, pageTitle = null) }
        waitForText("প্রশ্ন")

        compose.onNodeWithContentDescription("এই নোট থেকে ফ্ল্যাশকার্ড বানাও").performClick()
        waitForText("ডেক: জীববিজ্ঞান ডেক")
        compose.onNodeWithText("কার্ড যোগ করো").performClick()

        val cards = container.database.flashcardDao()
        waitUntilDb { cards.getAllCards().isNotEmpty() }
        assertEquals(deckId, runBlocking { cards.getAllCards().single().deckId })
        assertEquals(1, runBlocking { cards.getAllDecks().size })
    }

    @Test
    fun `an empty new note cannot be shared or turned into a card, and a missing note is reported`() {
        show { NoteEditorScreen(noteId = 424242, pageUrl = null, pageTitle = null) }
        waitForText("নোটটা পাওয়া যায়নি")
        compose.onNodeWithText("ফিরে যাও").performClick()
        assertEquals(listOf("back"), navigator.calls)
    }

    @Test
    fun `a blank new note has its card shortcut disabled`() {
        show { NoteEditorScreen(noteId = null, pageUrl = null, pageTitle = null) }
        waitForText("এখানে লেখো…")
        compose.onNodeWithContentDescription("এই নোট থেকে ফ্ল্যাশকার্ড বানাও").assertIsNotEnabled()
        compose.onNodeWithText("ট্যাগ দাও").assertExists()
    }

    @Test
    fun `deleting from the editor removes the note`() {
        val id = seed("মুছব", "এই নোটটা")
        show { NoteEditorScreen(noteId = id, pageUrl = null, pageTitle = null) }
        waitForText("এই নোটটা")

        compose.onNodeWithContentDescription("আরও অপশন").performClick()
        compose.onNodeWithText("মুছে ফেলো").performClick()
        waitUntilDb { dao.get(id) == null }
    }

    private companion object {
        const val TIMEOUT = 10_000L
    }
}
