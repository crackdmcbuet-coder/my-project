package com.alquranicruqyahhealing.poralekha.feature.library

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.printToString
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.NoOpAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.feature.home.HomeScreen
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * The screens composed for real (Robolectric) on top of a test-mode container: they must show
 * the catalog, react to taps and send the student to the right place.
 */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "w411dp-h1600dp")
class LibraryScreensTest {
    @get:Rule
    val compose = createComposeRule()

    private lateinit var container: AppContainer
    private val navigator = RecordingNavigator()

    private class RecordingNavigator : NoOpAppNavigator() {
        val readers = ArrayList<String>()
        val sections = ArrayList<String>()
        val searches = ArrayList<String?>()
        override fun openReader(url: String, title: String) { readers += url }
        override fun openSection(sectionId: String) { sections += sectionId }
        override fun openSearch(query: String?) { searches += query }
    }

    @Before
    fun setUp() {
        container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
        // The daily content check must never reach for the network from a test.
        runBlocking { container.settings.setLastCatalogRefreshAt(container.clock.now()) }
    }

    private fun show(content: @Composable () -> Unit) {
        compose.setContent {
            CompositionLocalProvider(LocalAppContainer provides container, LocalAppNavigator provides navigator) {
                PoralekhaTheme(ThemeMode.LIGHT) { content() }
            }
        }
    }

    private fun waitForText(text: String, substring: Boolean = false) {
        try {
            compose.waitUntil(10_000) {
                compose.onAllNodes(hasText(text, substring = substring)).fetchSemanticsNodes().isNotEmpty()
            }
        } catch (e: androidx.compose.ui.test.ComposeTimeoutException) {
            throw AssertionError("No \"$text\" in:\n" + compose.onAllNodes(androidx.compose.ui.test.isRoot()).fetchSemanticsNodes().size + " roots\n" +
                compose.onAllNodes(androidx.compose.ui.test.isRoot())[0].printToString(maxDepth = 30), e)
        }
    }

    private fun url(href: String) = SiteUrls.resolve(href)

    @Test
    fun `the library lists the sections and opens one with the chosen type filter`() {
        show { LibraryScreen() }
        waitForText("অষ্টম শ্রেণি ভর্তি পরীক্ষা")
        compose.onNodeWithText("সব (৫৬০)").assertIsDisplayed()

        compose.onNodeWithText("অষ্টম শ্রেণি ভর্তি পরীক্ষা").performClick()
        assertEquals(listOf("class8-admission"), navigator.sections)

        compose.onNodeWithText("টেস্ট (১৬৭)").performClick()
        // The filtered list is built off the main thread; tap until the filter has arrived.
        compose.waitUntil(10_000) {
            compose.onNodeWithText("অষ্টম শ্রেণি ভর্তি পরীক্ষা").performClick()
            navigator.sections.last() == "class8-admission?type=TEST"
        }
    }

    @Test
    fun `a section lists its pages, opens them and bookmarks from the action sheet`() {
        show { SectionScreen("gk") }
        val name = "সাধারণ জ্ঞান — বাংলাদেশ"
        waitForText(name)

        compose.onNodeWithText(name).performClick()
        assertEquals(listOf(url("gk/GK-Bangladesh.html")), navigator.readers)

        compose.onNodeWithContentDescription("$name: আরও অপশন").performClick()
        waitForText("বুকমার্কে রাখো")
        compose.onNodeWithText("বুকমার্কে রাখো").performClick()
        compose.waitUntil(10_000) {
            runBlocking { container.studyRepository.bookmarks().first() }.any { it.url == url("gk/GK-Bangladesh.html") }
        }
    }

    @Test
    fun `a section opened with a type filter shows only that type`() {
        show { SectionScreen(SectionArgs.encode("gk", ContentType.PDF)) }
        waitForText("মেডিকেল GK মাস্টার বুক — PDF (৫৪৫ পাতা)")
        assertTrue(compose.onAllNodes(hasText("সাধারণ জ্ঞান — বাংলাদেশ")).fetchSemanticsNodes().isEmpty())
    }

    @Test
    fun `an unknown section says so instead of staying empty`() {
        show { SectionScreen("no-such-section") }
        waitForText("এই বিষয়টা তালিকায় নেই")
    }

    @Test
    fun `search shows the results of the query it was opened with and remembers an opened one`() {
        show { SearchScreen("ফুল মডেল টেস্ট ২২") }
        val name = "ফুল মডেল টেস্ট ২২ · বেশি আসা টপিক"
        waitForText(name)

        compose.onNodeWithText(name).performClick()
        assertEquals(listOf(url("medical-model-test/full-22.html")), navigator.readers)
        compose.waitUntil(10_000) {
            // The store writes on the main thread's dispatcher: let its queue run between checks.
            compose.waitForIdle()
            runBlocking { RecentSearchStore(container.settingsStore).recent.first() } == listOf("ফুল মডেল টেস্ট ২২")
        }
    }

    @Test
    fun `search without a query offers suggestions, and without results says so`() {
        show { SearchScreen("") }
        waitForText("যা খুঁজে দেখতে পারো")
        // The type filter chip carries the same word; the suggestion is the one that is not selectable.
        val suggestion = hasText("ফ্ল্যাশকার্ড") and hasClickAction() and
            SemanticsMatcher.keyNotDefined(SemanticsProperties.Selected)
        compose.onNode(suggestion).performClick()
        waitForText("প্রাণিবিজ্ঞান ফ্ল্যাশকার্ড", substring = true)
        compose.onNodeWithContentDescription("লেখা মুছো").performClick()
        waitForText("যা খুঁজে দেখতে পারো")

        compose.onNodeWithText("বিষয়, অধ্যায় বা টেস্টের নাম লিখে খুঁজো").performTextInput("qzxqzx")
        waitForText("“qzxqzx” দিয়ে কিছু পাওয়া যায়নি")
    }

    @Test
    fun `bookmarks start empty and list what was bookmarked`() {
        show { BookmarksScreen() }
        waitForText("এখনো কোনো বুকমার্ক নেই")

        runBlocking { container.studyRepository.toggleBookmark(url("gk/GK-OneLine.html")) }
        val name = "সাধারণ জ্ঞান ওয়ান-লাইন (৫,১৮১ প্রশ্ন)"
        waitForText(name)
        compose.onNodeWithText(name).performClick()
        assertEquals(listOf(url("gk/GK-OneLine.html")), navigator.readers)
    }

    @Test
    fun `history starts empty and lists what was opened`() {
        show { HistoryScreen() }
        waitForText("এখনো কিছু পড়া হয়নি")

        runBlocking { container.studyRepository.recordPageOpened(url("biology/Biology-1st.html")) }
        waitForText("জীববিজ্ঞান ১ম পত্র (উদ্ভিদ)")
        compose.onNodeWithText("আজ").assertIsDisplayed()
    }

    @Test
    fun `home greets the student and leads to search and the subjects`() {
        runBlocking { container.settings.setUserName("সাবিত") }
        show { HomeScreen() }
        waitForText("সাবিত", substring = true)
        waitForText("অষ্টম শ্রেণি ভর্তি পরীক্ষা")

        compose.onNodeWithText("বিষয়, অধ্যায় বা টেস্ট খুঁজো").performClick()
        assertEquals(listOf<String?>(null), navigator.searches)
        compose.onNodeWithText("অষ্টম শ্রেণি ভর্তি পরীক্ষা").performClick()
        assertEquals(listOf("class8-admission"), navigator.sections)
    }
}
