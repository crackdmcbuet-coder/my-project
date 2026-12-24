package com.alquranicruqyahhealing.poralekha.feature.settings

import android.content.Context
import android.os.Looper
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.NoOpAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupSamples
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf

/** The three settings screens rendered for real against a test-mode container. */
@RunWith(RobolectricTestRunner::class)
class SettingsScreensTest {
    @get:Rule
    val compose = createComposeRule()

    private val container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
    private val opened = ArrayList<String>()
    private val navigator = object : NoOpAppNavigator() {
        override fun openAbout() { opened += "about" }
        override fun openBackup() { opened += "backup" }
        override fun openDownloads() { opened += "downloads" }
        override fun openReader(url: String, title: String) { opened += "reader $url $title" }
        override fun back(): Boolean { opened += "back"; return true }
    }

    private fun show(theme: ThemeMode = ThemeMode.LIGHT, screen: @Composable () -> Unit) {
        compose.setContent {
            CompositionLocalProvider(LocalAppContainer provides container, LocalAppNavigator provides navigator) {
                PoralekhaTheme(theme) { screen() }
            }
        }
    }

    /** Waits for work on other threads; Robolectric's main looper only runs when asked to. */
    private fun waitFor(condition: () -> Boolean) = compose.waitUntil(15_000) {
        shadowOf(Looper.getMainLooper()).idle()
        condition()
    }

    private fun waitForText(text: String) = waitFor {
        compose.onAllNodes(hasText(text, substring = true)).fetchSemanticsNodes().isNotEmpty()
    }

    private fun scrollAndClick(text: String) = compose.onNodeWithText(text).performScrollTo().performClick()

    @Test
    fun `settings shows every group and leads to its sub-screens`() {
        show { SettingsScreen() }
        waitForText("তোমার কথা")
        for (group in listOf("চেহারা", "পড়াশোনা", "রিমাইন্ডার", "ফোকাস টাইমার", "অফলাইন ডাউনলোড", "পেজের তালিকা", "তোমার ডেটা", "ক্লাউড সিঙ্ক", "অ্যাপ")) {
            compose.onNodeWithText(group).performScrollTo().assertIsDisplayed()
        }
        // The honest note about the website's Google sign-in sync.
        compose.onNodeWithText("অ্যাপে এখনো নেই").performScrollTo().assertIsDisplayed()

        scrollAndClick("ব্যাকআপ ও রিস্টোর")
        scrollAndClick("অ্যাপ সম্পর্কে")
        compose.onNodeWithContentDescription("পেছনে যাও").performClick()
        assertEquals(listOf("backup", "about", "back"), opened)
    }

    @Test
    fun `a stepper and a switch write through to the stored settings`() {
        show(ThemeMode.DARK) { SettingsScreen() }
        waitForText("প্রতিদিনের লক্ষ্য")

        compose.onNodeWithContentDescription("প্রতিদিনের লক্ষ্য বাড়াও").performScrollTo().performClick()
        scrollAndClick("পড়ার সময় স্ক্রিন জ্বালিয়ে রাখো")
        compose.onNodeWithContentDescription("একটানা পড়া কমাও").performScrollTo().performClick()

        waitFor {
            val stored = runBlocking { container.settings.current() }
            stored.dailyGoalMinutes == 75 && stored.keepScreenOn && stored.timerFocusMinutes == 20
        }
        // The value text carries its own description ("title: value") instead of plain text.
        waitFor {
            compose.onAllNodes(hasContentDescription("প্রতিদিনের লক্ষ্য: ১ ঘ ১৫ মি")).fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun `reset needs two confirmations and then wipes the app`() {
        runBlocking {
            container.database.bookmarkDao().upsertAll(BackupSamples.full.bookmarks)
            container.database.noteDao().upsertAll(BackupSamples.full.notes)
            container.settings.setUserName("সাবিত")
            container.settings.setOnboardingDone(true)
        }
        show { SettingsScreen() }
        waitForText("সব ডেটা রিসেট করো")

        scrollAndClick("সব ডেটা রিসেট করো")
        compose.onNodeWithText("সব ডেটা রিসেট করবে?").assertIsDisplayed()
        compose.onNodeWithText("এগিয়ে যাও").performClick()

        compose.onNodeWithText("শেষবার জিজ্ঞেস করছি").assertIsDisplayed()
        compose.onNodeWithText("সব মুছে ফেলো").assertIsNotEnabled()
        runBlocking { assertEquals(2, container.database.bookmarkDao().getAll().size) }
        compose.onNodeWithText("বুঝেছি, আমার সব ডেটা মুছে যাবে").performClick()
        compose.onNodeWithText("সব মুছে ফেলো").assertIsEnabled().performClick()

        waitFor { runBlocking { !container.settings.current().onboardingDone } }
        runBlocking {
            assertEquals("", container.settings.current().userName)
            assertTrue(container.database.bookmarkDao().getAll().isEmpty())
            assertTrue(container.database.noteDao().getAll().isEmpty())
        }
    }

    @Test
    fun `cancelling the first reset question changes nothing`() {
        runBlocking { container.settings.setUserName("সাবিত") }
        show { SettingsScreen() }
        waitForText("সব ডেটা রিসেট করো")
        scrollAndClick("সব ডেটা রিসেট করো")
        compose.onNodeWithText("থাক").performClick()
        compose.onNodeWithText("সব ডেটা রিসেট করবে?").assertDoesNotExist()
        runBlocking { assertEquals("সাবিত", container.settings.current().userName) }
    }

    @Test
    fun `about credits the author, opens the site in the reader and lists the licences`() {
        show { AboutScreen() }
        compose.onNodeWithText(SITE_AUTHOR).performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("ভার্সন", substring = true).assertIsDisplayed()
        compose.onNodeWithText("তোমার ডেটা তোমার ফোনেই").performScrollTo().assertIsDisplayed()

        scrollAndClick("ওয়েবসাইট খোলো")
        assertEquals(listOf("reader ${SiteUrls.SITE_URL} পড়ালেখা"), opened)

        compose.onNodeWithText("jsoup").assertDoesNotExist()
        scrollAndClick("অ্যাপে ব্যবহৃত লাইব্রেরি")
        for (library in OSS_LIBRARIES) compose.onNodeWithText(library.name).performScrollTo().assertIsDisplayed()
        scrollAndClick("jsoup")
        compose.onNodeWithText(OssLicense.MIT.title).assertIsDisplayed()
        compose.onNodeWithText("পুরো লাইসেন্স").assertIsDisplayed()
        compose.onNodeWithText("বন্ধ করো").performClick()
        compose.onNodeWithText("পুরো লাইসেন্স").assertDoesNotExist()
    }

    @Test
    fun `backup shows what is on the device and offers save, share and restore`() {
        runBlocking {
            container.database.bookmarkDao().upsertAll(BackupSamples.full.bookmarks)
            container.database.noteDao().upsertAll(BackupSamples.full.notes)
        }
        show { BackupScreen() }
        waitForText("এই ফোনে এখন যা আছে")
        compose.onNodeWithText("বুকমার্ক").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("এই ফোন থেকে এখনো ব্যাকআপ নেওয়া হয়নি", substring = true).performScrollTo().assertIsDisplayed()
        for (action in listOf("ফাইলে সেভ করো", "শেয়ার করো", "ব্যাকআপ ফাইল বাছো")) {
            compose.onNodeWithText(action).performScrollTo().assertIsDisplayed().assertIsEnabled()
        }
        compose.onNodeWithText("যা ব্যাকআপে আসে না", substring = true).performScrollTo().assertIsDisplayed()
    }

    @Test
    fun `an empty device says so and can still restore`() {
        show { BackupScreen() }
        waitForText("এখনো ব্যাকআপ নেওয়ার মতো কিছু জমেনি")
        // Restoring is what an empty (new) phone is for, and the settings alone can still be saved.
        compose.onNodeWithText("ব্যাকআপ ফাইল বাছো").performScrollTo().assertIsEnabled()
        compose.onNodeWithText("ফাইলে সেভ করো").performScrollTo().assertIsEnabled()
    }
}
