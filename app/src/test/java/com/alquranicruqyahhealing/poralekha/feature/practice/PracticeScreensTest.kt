package com.alquranicruqyahhealing.poralekha.feature.practice

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.NoOpAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.TopLevelTab
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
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
import org.robolectric.annotation.GraphicsMode

/** The practice hub and the results screen rendered for real (tall screen so the lists are composed). */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h1600dp-xhdpi")
class PracticeScreensTest {
    @get:Rule
    val compose = createAndroidComposeRule<ComponentActivity>()

    private lateinit var container: AppContainer
    private val nav = RecordingNavigator()

    private class RecordingNavigator : NoOpAppNavigator() {
        val opened = ArrayList<Pair<String, String>>()
        val tabs = ArrayList<TopLevelTab>()
        var examHistory = 0
        var backs = 0

        override fun openReader(url: String, title: String) {
            opened += url to title
        }

        override fun openTab(tab: TopLevelTab) {
            tabs += tab
        }

        override fun openExamHistory() {
            examHistory++
        }

        override fun back(): Boolean {
            backs++
            return true
        }
    }

    @Before
    fun setUp() {
        container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
    }

    @After
    fun tearDown() = container.database.close()

    /** Draws the whole window into a bitmap, which runs every Canvas block of the screen. */
    private fun draw(): Bitmap {
        compose.waitForIdle()
        val view = compose.activity.window.decorView
        val bitmap = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
        compose.runOnUiThread { view.draw(Canvas(bitmap)) }
        return bitmap
    }

    private fun show(themeMode: ThemeMode = ThemeMode.LIGHT, screen: @Composable () -> Unit) {
        compose.setContent {
            CompositionLocalProvider(LocalAppContainer provides container, LocalAppNavigator provides nav) {
                PoralekhaTheme(themeMode) { screen() }
            }
        }
    }

    private fun waitForText(text: String, substring: Boolean = false) {
        compose.waitUntil(10_000) {
            compose.onAllNodes(hasText(text, substring = substring)).fetchSemanticsNodes().isNotEmpty()
        }
    }

    private fun attempts() = runBlocking { container.database.examAttemptDao().getAll() }

    private fun record(href: String, score: Double, total: Double = 100.0, title: String = "") = runBlocking {
        container.studyRepository.recordExamAttempt(SiteUrls.resolve(href), title, score, total)
    }

    @Test
    fun `the hub shows today's suggestion and the shelves and opens a test in the reader`() {
        show { PracticeScreen() }
        waitForText("আজকের অনুশীলন")

        compose.onNodeWithText("১৯৮টির মধ্যে ০টি শেষ").assertIsDisplayed()
        compose.onNodeWithText("সব অনুশীলন").assertIsDisplayed()
        compose.onNodeWithText("সব বিষয়").assertIsSelected()
        compose.onAllNodesWithText("পূর্ণাঙ্গ মডেল টেস্ট").onFirst().assertIsDisplayed() // the first shelf
        compose.onNodeWithText("আরও ২৫টি দেখাও").assertIsDisplayed() // 28 full tests, 3 shown
        draw() // draws the whole screen

        compose.onNodeWithText("শুরু করো").performClick()
        assertEquals(
            listOf(SiteUrls.resolve("class8-admission/bangla-01.html") to "বাংলা · মডেল টেস্ট ১"),
            nav.opened,
        )
        compose.onNodeWithContentDescription("আগের ফলাফল দেখো").performClick()
        assertEquals(1, nav.examHistory)
    }

    @Test
    fun `a result is written down from a test row and the row then shows it`() {
        show { PracticeScreen() }
        waitForText("আজকের অনুশীলন")

        // The first row is class 8's "পূর্ণাঙ্গ মডেল টেস্ট ১": the site says 100 questions, so 100 is pre-filled.
        compose.onAllNodesWithContentDescription("ফলাফল লিখে রাখো").onFirst().performClick()
        waitForText("প্রাপ্ত নম্বর")
        compose.onNodeWithText("লিখে রাখো").performClick()
        waitForText("কত পেয়েছ লেখো") // validation: nothing saved yet
        assertTrue(attempts().isEmpty())

        compose.onNodeWithText("প্রাপ্ত নম্বর").performTextInput("৮২.৫")
        waitForText("মানে ৮৩% নম্বর")
        compose.onNodeWithText("সঠিক").performTextInput("85")
        compose.onNodeWithText("লিখে রাখো").performClick()

        compose.waitUntil(10_000) { attempts().size == 1 }
        val stored = attempts().single()
        assertEquals(SiteUrls.resolve("class8-admission/full-01.html"), stored.url)
        assertEquals("পূর্ণাঙ্গ মডেল টেস্ট ১", stored.title)
        assertEquals(82.5, stored.score, 1e-9)
        assertEquals(100.0, stored.total, 1e-9)
        assertEquals(85, stored.correct)

        waitForText("শেষ · পেয়েছ ৮৩%")
        waitForText("১৯৮টির মধ্যে ১টি শেষ · গড় ৮৩%")
        compose.waitUntil(10_000) { compose.onAllNodesWithText("প্রাপ্ত নম্বর").fetchSemanticsNodes().isEmpty() } // sheet gone
    }

    @Test
    fun `weak spots list low results with a retry button and work in the dark theme`() {
        record("medical-model-test/full-02.html", 35.0)
        show(ThemeMode.DARK) { PracticeScreen() }
        waitForText("দুর্বল জায়গা")

        compose.onNodeWithText("শেষবার ৩৫% · ১ বার দিয়েছ").assertIsDisplayed()
        // The result was stored without a title; the catalog's name is shown, never the URL.
        compose.onAllNodesWithText("ফুল মডেল টেস্ট ২").onFirst().assertIsDisplayed()
        assertTrue(compose.onAllNodes(hasText("https://", substring = true)).fetchSemanticsNodes().isEmpty())
        draw()
        compose.onNodeWithText("আবার দাও").performClick()
        assertEquals(SiteUrls.resolve("medical-model-test/full-02.html"), nav.opened.single().first)
    }

    @Test
    fun `the results screen starts empty and points to the practice tab`() {
        show { ExamHistoryScreen() }
        waitForText("এখনো কোনো ফলাফল নেই")

        compose.onNodeWithText("অনুশীলনে যাও").performClick()
        assertEquals(listOf(TopLevelTab.PRACTICE), nav.tabs)
        compose.onNodeWithContentDescription("পেছনে যাও").performClick()
        assertEquals(1, nav.backs)
        // A result can still be added by hand: the sheet asks which test it is for.
        compose.onNodeWithText("ফলাফল লিখে রাখো").performClick()
        waitForText("কোন টেস্টের ফলাফল?")
        compose.onNodeWithText("লিখে রাখো").performClick()
        waitForText("আগে নিচের তালিকা থেকে একটা টেস্ট বেছে নাও")
        assertTrue(attempts().isEmpty())
    }

    @Test
    fun `results are listed with their summary and a single one can be deleted`() {
        record("medical-model-test/full-01.html", 50.0)
        record("medical-model-test/full-01.html", 70.0)
        record("class8-admission/math-01.html", 40.0, total = 51.0)
        show { ExamHistoryScreen() }
        waitForText("সব ফলাফল মিলিয়ে")

        compose.onNodeWithText("৩টি ফলাফল দেখাচ্ছে").assertIsDisplayed()
        compose.onNodeWithText("গণিত · মডেল টেস্ট ১").assertIsDisplayed()
        compose.onNodeWithText("৪০/৫১ নম্বর").assertIsDisplayed()
        compose.onNodeWithText("গণিত").assertIsDisplayed() // subject chip
        draw() // draws the trend line

        compose.onNodeWithText("গণিত").performClick()
        waitForText("১টি ফলাফল দেখাচ্ছে")
        compose.onNodeWithContentDescription("এই ফলাফলের আরও কাজ").performClick()
        compose.onNodeWithText("মুছে ফেলো").performClick()
        waitForText("ফলাফলটা মুছে ফেলবে?")
        compose.onNodeWithText("মুছে ফেলো").performClick()

        compose.waitUntil(10_000) { attempts().size == 2 }
        assertTrue(attempts().none { it.url.endsWith("math-01.html") })
        waitForText("২টি ফলাফল দেখাচ্ছে") // the subject filter fell back to everything
    }
}
