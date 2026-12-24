package com.alquranicruqyahhealing.poralekha.feature.flashcards

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.NoOpAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** The three flashcard screens, rendered for real against an in-memory database. */
// A tall screen (the default is 320x470dp): lazy lists only compose what fits. The width stays at
// 320dp; with a wider one an open dialog never becomes idle under Robolectric.
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "w320dp-h900dp")
class FlashcardsScreensTest {
    @get:Rule
    val compose = createComposeRule()

    private lateinit var container: AppContainer
    private val navigator = RecordingNavigator()
    private val dao get() = container.database.flashcardDao()

    private class RecordingNavigator : NoOpAppNavigator() {
        val calls = mutableListOf<String>()
        override fun openDeck(deckId: Long) { calls += "deck:$deckId" }
        override fun openReview(deckId: Long?) { calls += "review:$deckId" }
        override fun openDecks() { calls += "decks" }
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

    /**
     * Waits for something to reach the database. The main looper is idled on every round:
     * a ViewModel coroutine that touches the database twice resumes on it in between.
     */
    private fun waitUntilDb(condition: suspend () -> Boolean) = compose.waitUntil(TIMEOUT) {
        compose.waitForIdle()
        runBlocking { condition() }
    }

    private fun now() = container.clock.now()

    private fun seedDeck(name: String, dueFronts: List<String> = emptyList(), laterFronts: List<String> = emptyList()): Long = runBlocking {
        val deck = dao.insertDeck(DeckEntity(name = name, createdAt = now()))
        dao.insertCards(
            dueFronts.mapIndexed { i, front ->
                CardEntity(deckId = deck, front = front, back = "$front-উত্তর", createdAt = now(), dueAt = now() - 60_000 + i)
            } + laterFronts.map { front ->
                CardEntity(deckId = deck, front = front, back = "$front-উত্তর", createdAt = now(), dueAt = now() + 86_400_000, lastReviewedAt = now())
            },
        )
        deck
    }

    @Test
    fun `decks screen starts empty and creates the first deck`() {
        show { DecksScreen() }
        waitForText("এখনো কোনো ডেক নেই")

        compose.onNodeWithText("প্রথম ডেক বানাও").performClick()
        compose.onNodeWithText("বানাও").assertIsNotEnabled()
        compose.onNode(hasSetTextAction() and hasText("ডেকের নাম")).performTextInput("জীববিজ্ঞান")
        compose.onNodeWithText("বানাও").assertIsEnabled().performClick()

        waitUntilDb { dao.getAllDecks().isNotEmpty() }
        val deck = runBlocking { dao.getAllDecks().single() }
        assertEquals("জীববিজ্ঞান", deck.name)
        compose.waitUntil(TIMEOUT) { navigator.calls.isNotEmpty() }
        assertEquals(listOf("deck:${deck.id}"), navigator.calls)
        waitForText("জীববিজ্ঞান")
    }

    @Test
    fun `decks screen lists decks with counts and starts a review of everything due`() {
        val bio = seedDeck("জীববিজ্ঞান", dueFronts = listOf("ক", "খ"), laterFronts = listOf("গ"))
        seedDeck("রসায়ন")
        show(dark = true) { DecksScreen() }

        waitForText("জীববিজ্ঞান")
        compose.onNodeWithText("এখন ২টি কার্ড রিভিউ বাকি").assertExists()
        compose.onNodeWithText("৩টি কার্ড").assertExists()
        compose.onNodeWithText("  ·  ২টি বাকি").assertExists()
        compose.onNodeWithText("কোনো কার্ড নেই").assertExists()
        compose.onNodeWithText("২টি ডেক · ৩টি কার্ড").assertExists()

        compose.onNodeWithText("সব বাকি কার্ড রিভিউ").assertIsEnabled().performClick()
        compose.onNodeWithText("জীববিজ্ঞান").performClick()
        assertEquals(listOf("review:null", "deck:$bio"), navigator.calls)
    }

    @Test
    fun `a deck can be renamed and deleted from the list after confirming`() {
        val bio = seedDeck("জীববিজ্ঞান", dueFronts = listOf("ক"))
        show { DecksScreen() }
        waitForText("জীববিজ্ঞান")

        compose.onNodeWithContentDescription("“জীববিজ্ঞান” ডেকের আরও অপশন").performClick()
        compose.onNodeWithText("নাম বদলাও").performClick()
        compose.onNode(hasSetTextAction() and hasText("জীববিজ্ঞান")).performTextReplacement("উচ্চতর জীববিজ্ঞান")
        compose.onNodeWithText("সেভ করো").performClick()
        waitForText("উচ্চতর জীববিজ্ঞান")
        assertEquals("উচ্চতর জীববিজ্ঞান", runBlocking { dao.getDeck(bio)!!.name })

        compose.onNodeWithContentDescription("“উচ্চতর জীববিজ্ঞান” ডেকের আরও অপশন").performClick()
        compose.onNodeWithText("মুছে ফেলো").performClick()
        compose.onNodeWithText("ডেক মুছে ফেলবে?").assertExists()
        assertNotNull(runBlocking { dao.getDeck(bio) }) // nothing happens before confirming
        compose.onNodeWithText("মুছে ফেলো").performClick()

        waitUntilDb { dao.getDeck(bio) == null }
        assertTrue(runBlocking { dao.getAllCards().isEmpty() })
        waitForText("এখনো কোনো ডেক নেই")
    }

    @Test
    fun `deck screen shows statistics and cards, searches, and adds a card`() {
        val bio = seedDeck("জীববিজ্ঞান", dueFronts = listOf("মাইটোসিস কী?"), laterFronts = listOf("মিয়োসিস কী?"))
        show { DeckScreen(bio) }

        waitForText("মাইটোসিস কী?")
        compose.onNodeWithText("রিভিউ শুরু করো · ১টি বাকি").assertIsEnabled().performClick()
        assertEquals(listOf("review:$bio"), navigator.calls)
        compose.onNodeWithContentDescription("নতুন: ১").assertExists()
        compose.onNodeWithContentDescription("শিখছ: ১").assertExists()
        compose.onNodeWithContentDescription("বাকি: ১").assertExists()

        compose.onNode(hasSetTextAction() and hasText("কার্ড খুঁজো")).performTextInput("মিয়োসিস")
        compose.waitUntil(TIMEOUT) { compose.onAllNodes(hasText("মাইটোসিস কী?")).fetchSemanticsNodes().isEmpty() }
        compose.onNodeWithText("মিয়োসিস কী?").assertExists()
        compose.onNodeWithContentDescription("খোঁজা মুছে ফেলো").performClick()
        waitForText("মাইটোসিস কী?")

        compose.onNodeWithContentDescription("কার্ড যোগ করো").performClick()
        compose.onNode(hasSetTextAction() and hasText("প্রশ্ন (সামনের পিঠ)")).performTextInput("DNA কী?")
        compose.onNodeWithText("যোগ করো").assertIsNotEnabled()
        compose.onNode(hasSetTextAction() and hasText("উত্তর (পেছনের পিঠ)")).performTextInput("বংশগতির ধারক")
        compose.onNodeWithText("যোগ করো").performClick()

        waitForText("DNA কী?")
        val added = runBlocking { dao.getAllCards().single { it.front == "DNA কী?" } }
        assertEquals("বংশগতির ধারক", added.back)
        assertEquals(bio, added.deckId)
        assertTrue(added.dueAt <= now())
    }

    @Test
    fun `bulk import previews the pasted lines and imports only the valid ones`() {
        val bio = seedDeck("জীববিজ্ঞান", laterFronts = listOf("আগে থেকে আছে"))
        show { DeckScreen(bio) }
        waitForText("আগে থেকে আছে")

        compose.onNodeWithContentDescription("একসাথে অনেক কার্ড যোগ করো").performClick()
        waitForText("একসাথে অনেক কার্ড")
        compose.onNodeWithText("যোগ করার মতো কার্ড নেই").assertIsNotEnabled()
        compose.onNode(hasSetTextAction()).performTextInput("কোষের শক্তিঘর | মাইটোকন্ড্রিয়া\nভুল লাইন\nআগে থেকে আছে | আবার\nATP\tশক্তির মুদ্রা")

        waitForText("২টি কার্ড যোগ হবে · ২টি লাইন বাদ যাবে")
        compose.onNodeWithText("লাইন ২ বাদ: ${BulkCardParser.REASON_NO_SEPARATOR}").assertExists()
        compose.onNodeWithText("লাইন ৩ বাদ: ${BulkCardParser.REASON_EXISTS}").assertExists()
        compose.onNodeWithText("২টি কার্ড যোগ করো").assertIsEnabled().performClick()

        waitUntilDb { dao.cardCount(bio) == 3 }
        assertEquals(
            listOf("আগে থেকে আছে", "কোষের শক্তিঘর", "ATP"),
            runBlocking { dao.getAllCards().sortedBy { it.id }.map { it.front } },
        )
        waitForText("কোষের শক্তিঘর") // back on the card list
    }

    @Test
    fun `a missing deck is reported`() {
        show { DeckScreen(987654) }
        waitForText("ডেকটা পাওয়া যায়নি")
        compose.onNodeWithText("সব ডেক দেখো").performClick()
        assertEquals(listOf("back"), navigator.calls)
    }

    @Test
    fun `review shows the question, flips to the answer, grades and ends with a summary`() {
        val bio = seedDeck("জীববিজ্ঞান", dueFronts = listOf("প্রথম প্রশ্ন", "দ্বিতীয় প্রশ্ন"))
        show { ReviewScreen(bio) }

        waitForText("প্রথম প্রশ্ন")
        compose.onNodeWithText("বাকি ২টি কার্ড").assertExists()
        compose.onNodeWithText("ভালো").assertDoesNotExist()

        compose.onNodeWithText("উত্তর দেখো").performClick()
        waitForText("প্রথম প্রশ্ন-উত্তর")
        compose.onNodeWithText("১০ মি").assertExists()
        compose.onNodeWithText("৪ দিন").assertExists()
        compose.onNodeWithText("ভালো").performClick()

        waitForText("দ্বিতীয় প্রশ্ন")
        compose.onNodeWithText("বাকি ১টি কার্ড").assertExists()
        compose.onNodeWithText("দ্বিতীয় প্রশ্ন-উত্তর").assertDoesNotExist() // the new card starts on its front
        compose.onNodeWithContentDescription("শেষ উত্তরটা ফিরিয়ে নাও").assertExists()
        compose.onNodeWithText("উত্তর দেখো").performClick()
        waitForText("দ্বিতীয় প্রশ্ন-উত্তর")
        compose.onNodeWithText("সহজ").performClick()

        waitForText("রিভিউ শেষ!")
        val cards = runBlocking { dao.getAllCards().associateBy { it.front } }
        assertEquals(1, cards.getValue("প্রথম প্রশ্ন").intervalDays)
        assertEquals(4, cards.getValue("দ্বিতীয় প্রশ্ন").intervalDays)
        compose.onNodeWithText("শেষ করো").performClick()
        assertEquals(listOf("back"), navigator.calls)
    }

    @Test
    fun `review with nothing due says so`() {
        val bio = seedDeck("জীববিজ্ঞান", laterFronts = listOf("পরে"))
        show { ReviewScreen(bio) }
        waitForText("এখন রিভিউয়ের কোনো কার্ড নেই")
        compose.onNodeWithText("ফিরে যাও").performClick()
        assertEquals(listOf("back"), navigator.calls)
    }

    private companion object {
        const val TIMEOUT = 10_000L
    }
}
