package com.alquranicruqyahhealing.poralekha.core.nav

import android.content.Context
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** The frame around the features: five tabs, and a bottom bar that hides on inner screens. */
@RunWith(RobolectricTestRunner::class)
class AppShellTest {
    @get:Rule
    val compose = createComposeRule()

    private var pendingUrl by mutableStateOf<String?>(null)
    private var handled = 0

    private fun tab(tab: TopLevelTab) = compose.onNode(isSelectable() and hasText(tab.label))

    private fun start() {
        val container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
        compose.setContent {
            CompositionLocalProvider(LocalAppContainer provides container) {
                PoralekhaTheme(ThemeMode.LIGHT) {
                    AppShell(pendingUrl = pendingUrl, onPendingUrlHandled = { handled++; pendingUrl = null })
                }
            }
        }
        compose.waitForIdle()
    }

    @Test
    fun `shows the five tabs with home selected and switches between them`() {
        start()
        assertEquals(listOf("হোম", "পড়ো", "অনুশীলন", "টুলস", "প্রগ্রেস"), TopLevelTab.entries.map { it.label })
        compose.onAllNodes(isSelectable()).assertCountEquals(5)
        tab(TopLevelTab.HOME).assertIsSelected()

        for (target in listOf(TopLevelTab.LIBRARY, TopLevelTab.PRACTICE, TopLevelTab.TOOLS, TopLevelTab.PROGRESS, TopLevelTab.HOME)) {
            tab(target).performClick()
            compose.waitForIdle()
            tab(target).assertIsSelected()
            TopLevelTab.entries.filter { it != target }.forEach { tab(it).assertIsNotSelected() }
        }
        assertEquals(0, handled)
    }

    @Test
    fun `a pending site link opens the reader, which has no bottom bar`() {
        pendingUrl = "https://poralekha.alquranicruqyahhealing.com/gk/GK-OneLine.html#top"
        start()
        assertEquals(1, handled)
        assertNull(pendingUrl)
        compose.onAllNodes(isSelectable()).assertCountEquals(0)
    }

    @Test
    fun `a link to the site home page just opens the app`() {
        pendingUrl = "https://poralekha.alquranicruqyahhealing.com/"
        start()
        assertEquals(1, handled)
        tab(TopLevelTab.HOME).assertIsSelected()
    }
}
