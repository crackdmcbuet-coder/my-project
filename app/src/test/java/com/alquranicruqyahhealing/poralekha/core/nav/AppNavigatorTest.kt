package com.alquranicruqyahhealing.poralekha.core.nav

import androidx.compose.material3.Text
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** Route arguments must survive navigation unchanged, whatever characters they contain. */
@RunWith(RobolectricTestRunner::class)
class AppNavigatorTest {
    @get:Rule
    val compose = createComposeRule()

    private lateinit var navigator: AppNavigator

    private fun start() {
        compose.setContent {
            val nav = rememberNavController()
            navigator = NavControllerAppNavigator(nav)
            NavHost(nav, startDestination = Routes.Home) {
                composable<Routes.Home> { Text("home") }
                composable<Routes.Library> { Text("library") }
                composable<Routes.Reader> { Text(it.toRoute<Routes.Reader>().let { r -> "reader|${r.url}|${r.title}" }) }
                composable<Routes.Pdf> { Text(it.toRoute<Routes.Pdf>().let { r -> "pdf|${r.url}|${r.title}" }) }
                composable<Routes.Section> { Text("section|${it.toRoute<Routes.Section>().sectionId}") }
                composable<Routes.Search> { Text("search|${it.toRoute<Routes.Search>().query}|") }
                composable<Routes.NoteEditor> {
                    Text(it.toRoute<Routes.NoteEditor>().let { r -> "note|${r.noteId}|${r.pageUrl}|${r.pageTitle}|" })
                }
                composable<Routes.Deck> { Text("deck|${it.toRoute<Routes.Deck>().deckId}") }
                composable<Routes.Review> { Text("review|${it.toRoute<Routes.Review>().deckId}") }
            }
        }
        compose.waitForIdle()
    }

    private fun go(action: AppNavigator.() -> Unit) {
        compose.runOnUiThread { navigator.action() }
        compose.waitForIdle()
    }

    @Test
    fun `reader keeps a url with query fragment and bengali title`() {
        start()
        val url = "https://poralekha.alquranicruqyahhealing.com/medical-model-test/full-01.html?a=1&b=২#q/5 %20"
        val title = "ফুল মডেল টেস্ট ১ — ১০০% / \"সেরা\" & আরও?"
        go { openReader(url, title) }
        compose.onNodeWithText("reader|$url|$title").assertIsDisplayed()
    }

    @Test
    fun `reader works without a title and pdf urls go to the pdf viewer`() {
        start()
        go { openReader("https://poralekha.alquranicruqyahhealing.com/gk/GK-OneLine.html") }
        compose.onNodeWithText("reader|https://poralekha.alquranicruqyahhealing.com/gk/GK-OneLine.html|").assertIsDisplayed()

        go { openReader("https://poralekha.alquranicruqyahhealing.com/gk/Medical-GK-Master.pdf", "মাস্টার বুক") }
        compose.onNodeWithText("pdf|https://poralekha.alquranicruqyahhealing.com/gk/Medical-GK-Master.pdf|মাস্টার বুক").assertIsDisplayed()
    }

    @Test
    fun `optional arguments have their no-value form`() {
        start()
        go { openSearch() }
        compose.onNodeWithText("search||").assertIsDisplayed()
        go { openSearch("কোষ বিভাজন & মাইটোসিস") }
        compose.onNodeWithText("search|কোষ বিভাজন & মাইটোসিস|").assertIsDisplayed()

        go { openNoteEditor() }
        compose.onNodeWithText("note|${Routes.NO_ID}|||").assertIsDisplayed()
        go { openNoteEditor(noteId = 7, pageUrl = "https://poralekha.alquranicruqyahhealing.com/a/b.html#x", pageTitle = "অধ্যায় ১") }
        compose.onNodeWithText("note|7|https://poralekha.alquranicruqyahhealing.com/a/b.html#x|অধ্যায় ১|").assertIsDisplayed()

        go { openReview() }
        compose.onNodeWithText("review|${Routes.NO_ID}").assertIsDisplayed()
        go { openReview(42) }
        compose.onNodeWithText("review|42").assertIsDisplayed()
    }

    @Test
    fun `section deck tabs and back`() {
        start()
        go { openSection("class8-admission") }
        compose.onNodeWithText("section|class8-admission").assertIsDisplayed()
        go { openDeck(9) }
        compose.onNodeWithText("deck|9").assertIsDisplayed()

        var wentBack = false
        go { wentBack = back() }
        assertTrue(wentBack)
        compose.onNodeWithText("section|class8-admission").assertIsDisplayed()

        go { wentBack = back() }
        assertTrue(wentBack)
        compose.onNodeWithText("home").assertIsDisplayed()

        go { openTab(TopLevelTab.LIBRARY) }
        compose.onNodeWithText("library").assertIsDisplayed()
        go { openTab(TopLevelTab.HOME) }
        compose.onNodeWithText("home").assertIsDisplayed()

        // Nothing left to go back to: the start destination must stay on screen.
        go { wentBack = back() }
        assertFalse(wentBack)
        compose.onNodeWithText("home").assertIsDisplayed()
    }

    @Test
    fun `tabs keep their screens but tapping the open tab or asking for its root returns to it`() {
        start()
        go { openTab(TopLevelTab.LIBRARY) }
        go { openSection("bio") }
        go { openTab(TopLevelTab.HOME) }
        compose.onNodeWithText("home").assertIsDisplayed()
        go { openTab(TopLevelTab.LIBRARY) }
        compose.onNodeWithText("section|bio").assertIsDisplayed()

        go { openTab(TopLevelTab.LIBRARY) } // again, while it is open
        compose.onNodeWithText("library").assertIsDisplayed()

        go { openSection("bio") }
        go { openTab(TopLevelTab.HOME) }
        go { openTabRoot(TopLevelTab.LIBRARY) } // a button that promises the library itself
        compose.onNodeWithText("library").assertIsDisplayed()
    }
}
