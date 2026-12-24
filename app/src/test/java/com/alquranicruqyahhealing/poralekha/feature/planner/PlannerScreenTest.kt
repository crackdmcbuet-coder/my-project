package com.alquranicruqyahhealing.poralekha.feature.planner

import android.Manifest
import android.app.Application
import android.content.Context
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.hasScrollToNodeAction
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.PoralekhaApp
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.NoOpAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import kotlinx.coroutines.Job
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf

/** The planner screen driven through its real UI against a test-mode container. */
@RunWith(RobolectricTestRunner::class)
class PlannerScreenTest {
    @get:Rule
    val compose = createComposeRule()

    private val context: Context = ApplicationProvider.getApplicationContext()
    private lateinit var container: AppContainer
    private val opened = mutableListOf<Pair<String, String>>()
    private val navigator = object : NoOpAppNavigator() {
        override fun openReader(url: String, title: String) {
            opened += url to title
        }
    }

    @Before
    fun setUp() = runBlocking {
        val app = context.applicationContext as PoralekhaApp
        app.container.appScope.coroutineContext[Job]!!.children.forEach { it.join() }
        shadowOf(context as Application).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        container = AppContainer(context, testMode = true)
        container.catalogRepository.awaitLoaded()
        Unit
    }

    private fun show(dark: Boolean = false) {
        compose.setContent {
            CompositionLocalProvider(LocalAppContainer provides container, LocalAppNavigator provides navigator) {
                PoralekhaTheme(if (dark) ThemeMode.DARK else ThemeMode.LIGHT) { PlannerScreen() }
            }
        }
        waitFor("আজকের লক্ষ্য") // the list is there, not just the top bar
    }

    private fun waitFor(text: String) {
        compose.waitUntil(15_000) { compose.onAllNodes(hasText(text, substring = true)).fetchSemanticsNodes().isNotEmpty() }
    }

    /**
     * The test screen is a small phone (320 x 470 dp), so most of the plan is below the fold and
     * the lazy list has not composed it: scroll until [text] exists, waiting for it to arrive.
     */
    private fun scrollTo(text: String) {
        compose.waitUntil(15_000) {
            try {
                compose.onNode(hasScrollToNodeAction()).performScrollToNode(hasText(text, substring = true))
                true
            } catch (_: AssertionError) {
                false
            }
        }
    }

    private fun tasksToday() = runBlocking { container.database.plannerDao().forDate(container.clock.todayKey()) }

    @Test
    fun `an empty planner invites the first task and a typed task can be ticked off`() {
        show()
        compose.onNodeWithText("পরীক্ষা কবে?", substring = true).assertIsDisplayed()
        compose.onNodeWithText("আজকের লক্ষ্য", substring = true).assertIsDisplayed()
        scrollTo("আজকের জন্য কোনো কাজ নেই")

        compose.onAllNodes(hasText("কাজ যোগ করো"))[0].performClick()
        waitFor("নতুন কাজ")
        compose.onNode(hasSetTextAction()).performTextInput("জীববিজ্ঞান অধ্যায় ৪ রিভিশন")
        compose.onNodeWithText("যোগ করো").performClick()

        scrollTo("১টি বাকি")
        scrollTo("জীববিজ্ঞান অধ্যায় ৪ রিভিশন")
        assertEquals(listOf("জীববিজ্ঞান অধ্যায় ৪ রিভিশন"), tasksToday().map { it.title })

        compose.onNode(isToggleable() and hasContentDescription("জীববিজ্ঞান অধ্যায় ৪ রিভিশন")).performClick()
        scrollTo("সব শেষ")
        assertTrue(tasksToday().single().done)
    }

    @Test
    fun `pages picked from the catalog become tasks that open in the reader`() {
        show(dark = true)
        compose.onAllNodes(hasText("কাজ যোগ করো"))[0].performClick()
        waitFor("বইয়ের পেজ বেছে নাও")
        compose.onNodeWithText("বইয়ের পেজ বেছে নাও").performClick()
        waitFor("পেজ বেছে নাও")

        val page = container.catalogRepository.catalog.value.pages.first()
        waitFor(page.name)
        compose.onAllNodes(hasText(page.name))[0].performClick()
        waitFor("১টি পেজ প্ল্যানে যোগ করো")
        compose.onNodeWithText("১টি পেজ প্ল্যানে যোগ করো").performClick()

        waitFor("আজকের লক্ষ্য")
        scrollTo("১টি বাকি")
        scrollTo(page.name)
        val task = tasksToday().single()
        assertEquals(page.name, task.title)

        compose.onAllNodes(hasText(page.name))[0].performClick()
        assertEquals(listOf(task.pageUrl to page.name), opened)
    }

    @Test
    fun `the reminder switch turns the daily reminder on and the auto plan opens`() {
        show()
        scrollTo("প্রতিদিনের রিমাইন্ডার")
        val switch = compose.onNode(isToggleable() and hasContentDescription("প্রতিদিনের রিমাইন্ডার"))
        switch.assertIsOff()
        switch.performClick()
        waitFor("পড়তে বসার কথা মনে করিয়ে দেবে")
        assertTrue(runBlocking { container.settings.current().reminderEnabled })
        compose.onNode(isToggleable() and hasContentDescription("প্রতিদিনের রিমাইন্ডার")).assertIsOn()

        compose.onNodeWithContentDescription("অটো প্ল্যান বানাও").performClick()
        waitFor("কোন অধ্যায় পড়বে?")
        compose.onNodeWithText("অধ্যায় বেছে নাও").assertIsDisplayed()
    }
}
