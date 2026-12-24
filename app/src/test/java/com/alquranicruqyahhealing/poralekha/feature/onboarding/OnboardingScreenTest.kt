package com.alquranicruqyahhealing.poralekha.feature.onboarding

import android.content.Context
import android.os.Looper
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf

@RunWith(RobolectricTestRunner::class)
class OnboardingScreenTest {
    @get:Rule
    val compose = createComposeRule()

    private val container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
    private var done = 0

    private fun start() {
        compose.setContent {
            CompositionLocalProvider(LocalAppContainer provides container) {
                PoralekhaTheme(ThemeMode.LIGHT) { OnboardingScreen(onDone = { done++ }) }
            }
        }
        compose.waitForIdle()
    }

    /** Waits for work on other threads; Robolectric's main looper only runs when asked to. */
    private fun waitFor(condition: () -> Boolean) = compose.waitUntil(15_000) {
        shadowOf(Looper.getMainLooper()).idle()
        condition()
    }

    private fun waitForText(text: String) = waitFor { compose.onAllNodes(hasText(text)).fetchSemanticsNodes().isNotEmpty() }

    private fun waitUntilDone() = waitFor { done > 0 }

    @Test
    fun `skipping leaves at once and stores nothing`() {
        start()
        compose.onNodeWithText("সব পড়া এক অ্যাপে").assertIsDisplayed()
        compose.onNodeWithText("আগের ধাপ").assertDoesNotExist()

        compose.onNodeWithText("বাদ দাও").performClick()
        waitUntilDone()
        assertEquals(1, done)
        assertEquals(AppSettings(), runBlocking { container.settings.current() })
    }

    @Test
    fun `the four pages lead to the setup, whose answers are stored`() {
        start()
        for (title in listOf("পড়ার পরেই অনুশীলন", "পড়ার সঙ্গী টুলস", "ইন্টারনেট ছাড়াও পড়ো", "চলো একটু গুছিয়ে নিই")) {
            compose.onNodeWithText("পরের ধাপ").performClick()
            compose.waitForIdle()
            compose.onNodeWithText(title).assertIsDisplayed()
        }
        // The last page offers no skip: everything on it is optional anyway.
        compose.onNodeWithText("বাদ দাও").assertDoesNotExist()
        compose.onNodeWithText("পরের ধাপ").assertDoesNotExist()

        compose.onNode(hasSetTextAction()).performScrollTo().performTextInput("সাবিত")
        compose.onNodeWithText("মেডিকেল ভর্তি").performScrollTo().performClick()
        compose.onNodeWithText("২ ঘণ্টা").performScrollTo().performClick()
        compose.onNodeWithText("শুরু করো").performClick()

        waitUntilDone()
        assertEquals(1, done)
        assertEquals(
            AppSettings(userName = "সাবিত", examName = "মেডিকেল ভর্তি পরীক্ষা", dailyGoalMinutes = 120),
            runBlocking { container.settings.current() },
        )
    }

    @Test
    fun `the previous-step button walks back`() {
        start()
        compose.onNodeWithText("পরের ধাপ").performClick()
        compose.waitForIdle()
        compose.onNodeWithText("পড়ার পরেই অনুশীলন").assertIsDisplayed()
        compose.onNodeWithText("আগের ধাপ").performClick()
        compose.waitForIdle()
        compose.onNodeWithText("সব পড়া এক অ্যাপে").assertIsDisplayed()
        assertEquals(0, done)
    }

    @Test
    fun `the first page counts what the bundled catalog holds`() {
        start()
        waitForText("৩২টি বিষয়ে ৫৬০টি পেজ")
    }
}
