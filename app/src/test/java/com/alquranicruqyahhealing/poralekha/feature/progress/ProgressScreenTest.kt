package com.alquranicruqyahhealing.poralekha.feature.progress

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.activity.ComponentActivity
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.NoOpAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.TopLevelTab
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** The dashboard rendered for real, charts included (tall screen so every card is composed). */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w411dp-h2600dp-xhdpi")
class ProgressScreenTest {
    @get:Rule
    val compose = createAndroidComposeRule<ComponentActivity>()

    private lateinit var container: AppContainer
    private val nav = RecordingNavigator()

    private class RecordingNavigator : NoOpAppNavigator() {
        val calls = ArrayList<String>()

        override fun openSettings() {
            calls += "settings"
        }

        override fun openExamHistory() {
            calls += "exams"
        }

        override fun openSection(sectionId: String) {
            calls += "section:$sectionId"
        }

        override fun openTab(tab: TopLevelTab) {
            calls += "tab:$tab"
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

    private fun show(themeMode: ThemeMode = ThemeMode.LIGHT) {
        compose.setContent {
            CompositionLocalProvider(LocalAppContainer provides container, LocalAppNavigator provides nav) {
                PoralekhaTheme(themeMode) { ProgressScreen() }
            }
        }
    }

    private fun waitFor(text: String, substring: Boolean = false) {
        compose.waitUntil(10_000) {
            compose.onAllNodes(hasText(text, substring = substring)).fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun `a new student gets a working dashboard with friendly empty cards`() {
        show()
        waitFor("প্রতিদিনের পড়া")

        compose.onNodeWithText("আজকের লক্ষ্য ১ ঘ। শুরু করে দাও!").assertIsDisplayed()
        compose.onNodeWithText("৭ দিন").assertIsSelected()
        compose.onNodeWithText("পড়ার দিনগুলো").assertIsDisplayed()
        compose.onNodeWithText("এই মাসে এখনো পড়া হয়নি।").assertIsDisplayed()
        compose.onNodeWithText("সময়টা কোথায় গেল").assertIsDisplayed()
        compose.onNodeWithText("পরীক্ষার তারিখ দাওনি").assertIsDisplayed()
        compose.onNodeWithText("কোন অংশের কতটা শেষ").assertIsDisplayed()
        draw() // draws every chart with no data

        compose.onNodeWithText("তারিখ দাও").performClick()
        compose.onNodeWithText("টেস্ট দাও").performClick()
        compose.onNodeWithText("পড়া শুরু করো").performClick()
        compose.onNodeWithContentDescription("সেটিংস").performClick()
        assertEquals(listOf("settings", "tab:PRACTICE", "tab:LIBRARY", "settings"), nav.calls)
    }

    @Test
    fun `study time, results and finished pages show up, in the dark theme too`() {
        val clock = container.clock
        runBlocking {
            container.settings.setUserName("সাবিত")
            container.settings.setExamName("মেডিকেল ভর্তি")
            container.settings.setExamDate(clock.today() + 12)
            container.studyRepository.logSession(StudySource.READING, 30 * 60)
            container.studyRepository.logSession(StudySource.PRACTICE, 15 * 60)
            container.studyRepository.setDone(SiteUrls.resolve("gk/GK-ModelTest.html"), done = true)
            container.studyRepository.recordExamAttempt(SiteUrls.resolve("medical-model-test/full-01.html"), "", 40.0, 100.0)
            container.studyRepository.recordExamAttempt(SiteUrls.resolve("medical-model-test/full-02.html"), "", 70.0, 100.0)
        }
        show(ThemeMode.DARK)
        waitFor("২টি পরীক্ষা · গড় ৫৫%")

        compose.onNodeWithText("সাবিত, এই হলো তোমার হিসাব").assertIsDisplayed()
        compose.onNodeWithText("লক্ষ্য ১ ঘ · আর ১৫ মি বাকি").assertIsDisplayed()
        compose.onNode(hasContentDescription("আজকের লক্ষ্যের ৭৫% হয়েছে")).assertIsDisplayed()
        compose.onNode(hasContentDescription("টানা পড়ছ: ১ দিন")).assertIsDisplayed()
        compose.onNodeWithText("আর ১২ দিন").assertIsDisplayed()
        compose.onNodeWithText("শেষের পরীক্ষাগুলোয় গড়ে ৩০ পয়েন্ট বেড়েছে").assertIsDisplayed()
        compose.onNode(hasContentDescription("পড়া: ৩০ মি, ৬৭%")).assertIsDisplayed()
        compose.onNode(hasContentDescription("অনুশীলন: ১৫ মি, ৩৩%")).assertIsDisplayed()
        compose.onNodeWithText("মোট ১টি পেজ শেষ হিসেবে দাগিয়েছ").assertIsDisplayed()
        val month = Days.ymd(clock.today())
        compose.onNodeWithText("${Bn.MONTHS[month.month - 1]} ${Bn.num(month.year)}").assertIsDisplayed()
        draw() // draws every chart with data

        compose.onNodeWithText("৩০ দিন").performClick()
        compose.waitUntil(10_000) {
            compose.onAllNodes(hasContentDescription("গত ৩০ দিনের পড়ার সময়", substring = true)).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("৩০ দিন").assertIsSelected()
        compose.onNodeWithContentDescription("আগের মাস").performClick()
        val previous = ProgressMath.shiftMonth(month.year, month.month, -1)
        waitFor("${Bn.MONTHS[previous.second - 1]} ${Bn.num(previous.first)}")
        draw()

        compose.onNodeWithText("সব ফলাফল দেখো").performClick()
        // The section with a finished page leads the list.
        compose.onNode(hasContentDescription("সাধারণ জ্ঞান: ৯টির মধ্যে ১টি পেজ শেষ")).performClick()
        assertEquals(listOf("exams", "section:gk"), nav.calls)
    }
}
