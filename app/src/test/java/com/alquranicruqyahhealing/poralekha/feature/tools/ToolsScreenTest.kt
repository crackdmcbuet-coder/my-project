package com.alquranicruqyahhealing.poralekha.feature.tools

import android.content.Context
import android.os.Looper
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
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
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf

@RunWith(RobolectricTestRunner::class)
class ToolsScreenTest {
    @get:Rule
    val compose = createComposeRule()

    private val container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
    private val opened = ArrayList<String>()
    private val navigator = object : NoOpAppNavigator() {
        override fun openNotes() { opened += "notes" }
        override fun openDecks() { opened += "decks" }
        override fun openReview(deckId: Long?) { opened += "review $deckId" }
        override fun openTimer() { opened += "timer" }
        override fun openPlanner() { opened += "planner" }
        override fun openDownloads() { opened += "downloads" }
        override fun openBookmarks() { opened += "bookmarks" }
        override fun openHistory() { opened += "history" }
        override fun openExamHistory() { opened += "exams" }
        override fun openSettings() { opened += "settings" }
    }

    private fun start(theme: ThemeMode = ThemeMode.LIGHT) {
        compose.setContent {
            CompositionLocalProvider(LocalAppContainer provides container, LocalAppNavigator provides navigator) {
                PoralekhaTheme(theme) { ToolsScreen() }
            }
        }
        compose.waitForIdle()
    }

    private fun card(title: String) = run {
        compose.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(title))
        compose.onNodeWithText(title)
    }

    @Test
    fun `every tool has a card that opens it`() {
        start()
        val tools = listOf(
            "নোট" to "notes", "ফ্ল্যাশকার্ড" to "decks", "টাইমার" to "timer", "পরিকল্পনা" to "planner",
            "অফলাইন সেভ" to "downloads", "বুকমার্ক" to "bookmarks", "ইতিহাস" to "history", "পরীক্ষার ফলাফল" to "exams",
        )
        for ((title, _) in tools) card(title).assertIsDisplayed().performClick()
        compose.onNodeWithContentDescription("সেটিংস").performClick()
        assertEquals(tools.map { it.second } + "settings", opened)
        compose.onNodeWithText("রিভিউ করো").assertDoesNotExist()
    }

    @Test
    fun `due flashcards get a review shortcut`() {
        runBlocking {
            val now = container.clock.now()
            val deck = container.database.flashcardDao().insertDeck(DeckEntity(name = "জীব", createdAt = now))
            container.database.flashcardDao().insertCards(
                (1..3).map { CardEntity(deckId = deck, front = "প্রশ্ন $it", back = "উত্তর", createdAt = now, dueAt = now - 1_000) },
            )
        }
        start(ThemeMode.DARK)
        compose.waitUntil(15_000) {
            shadowOf(Looper.getMainLooper()).idle() // Robolectric's main looper only runs when asked to
            compose.onAllNodes(hasText("রিভিউ করো")).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("৩টি ফ্ল্যাশকার্ড রিভিউয়ের অপেক্ষায়").assertIsDisplayed()
        compose.onNodeWithText("৩টি কার্ড রিভিউ বাকি").assertIsDisplayed()

        compose.onNodeWithText("রিভিউ করো").performClick()
        assertEquals(listOf("review null"), opened)
    }
}
