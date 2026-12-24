package com.alquranicruqyahhealing.poralekha.feature.timer

import android.Manifest
import android.app.AlarmManager
import android.app.Application
import android.content.Context
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.NoOpAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf

/** The timer screen driven through its real UI against a test-mode container. */
@RunWith(RobolectricTestRunner::class)
class TimerScreenTest {
    @get:Rule
    val compose = createComposeRule()

    private val context: Context = ApplicationProvider.getApplicationContext()
    private lateinit var container: AppContainer

    @Before
    fun setUp() {
        shadowOf(context as Application).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        container = AppContainer(context, testMode = true)
    }

    private fun show(dark: Boolean = false) {
        compose.setContent {
            CompositionLocalProvider(LocalAppContainer provides container, LocalAppNavigator provides NoOpAppNavigator()) {
                PoralekhaTheme(if (dark) ThemeMode.DARK else ThemeMode.LIGHT) { TimerScreen() }
            }
        }
        waitForRing("শুরু করতে প্রস্তুত")
    }

    private fun waitFor(text: String) {
        compose.waitUntil(15_000) { compose.onAllNodes(hasText(text, substring = true)).fetchSemanticsNodes().isNotEmpty() }
    }

    /** The countdown ring is one accessibility node: "phase, status, time left". */
    private fun waitForRing(part: String) {
        compose.waitUntil(15_000) {
            compose.onAllNodes(hasContentDescription(part, substring = true)).fetchSemanticsNodes().isNotEmpty()
        }
    }

    private fun stored(): TimerSnapshot = runBlocking { TimerStore(container.settings.store).snapshot.first() }

    @Test
    fun `the timer starts, pauses and resets from the screen and arms its alarm`() {
        show()
        waitForRing("ফোকাস, শুরু করতে প্রস্তুত, বাকি ২৫ মিনিট")
        compose.onNodeWithContentDescription("আজকের ফোকাস: ০টি পর্ব").assertExists()
        compose.onNodeWithText("শুরু করো").assertIsDisplayed() // the main button fits even on a small screen

        compose.onNodeWithText("শুরু করো").performClick()
        waitFor("থামাও")
        waitForRing("ফোকাস চলছে")
        val running = stored().state
        assertEquals(TimerStatus.RUNNING, running.status)
        val alarms = shadowOf(context.getSystemService(Context.ALARM_SERVICE) as AlarmManager).scheduledAlarms
        assertTrue(alarms.any { it.triggerAtMs == running.endAt })

        compose.onNodeWithText("থামাও").performClick()
        waitFor("আবার চালাও")
        assertEquals(TimerStatus.PAUSED, stored().state.status)

        compose.onNodeWithContentDescription("আবার শুরু থেকে").performClick()
        waitFor("শুরু করো")
        assertEquals(TimerStatus.IDLE, stored().state.status)
    }

    @Test
    fun `skip moves to the break and the lengths can be changed`() {
        show(dark = true)
        compose.onNodeWithContentDescription("এই পর্ব বাদ দিয়ে পরেরটায় যাও").performClick()
        waitForRing("ছোট বিরতি, শুরু করতে প্রস্তুত, বাকি ৫ মিনিট")
        assertEquals(TimerPhase.SHORT_BREAK, stored().state.phase)

        compose.onNodeWithContentDescription("সময় ঠিক করো").performClick()
        waitFor("ফোকাসের পর একটা বড় বিরতি আসে") // the dialog is open
        compose.onNodeWithContentDescription("ছোট বিরতি বাড়াও").performClick()
        waitFor("৬ মিনিট")
        assertEquals(6, runBlocking { container.settings.current().timerBreakMinutes })
        compose.onNodeWithText("ঠিক আছে").performClick()
        waitForRing("বাকি ৬ মিনিট")
    }

    @Test
    fun `the subject can be picked from the catalog sections`() {
        val section = runBlocking { container.catalogRepository.awaitLoaded() }.sections.first()
        show()
        compose.onNodeWithText("কী পড়ছ? বেছে নাও").performScrollTo().performClick()
        waitFor("কিছু বাছব না")
        compose.onAllNodes(hasText(section.title, substring = true))[0].performClick()
        waitFor("পড়ছ: ${section.title}")
        assertEquals(section.id, stored().state.labelSectionId)
    }
}
