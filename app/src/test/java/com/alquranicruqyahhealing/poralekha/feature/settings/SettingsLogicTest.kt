package com.alquranicruqyahhealing.poralekha.feature.settings

import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogParseException
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttpException
import java.net.UnknownHostException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SettingsLogicTest {
    @Test
    fun `steps move to the neighbouring value and stop at the ends`() {
        val goal = SettingsOptions.DAILY_GOAL
        assertEquals(75, goal.up(60))
        assertEquals(45, goal.down(60))
        // A stored value between two steps (set by an older version or a restore) snaps outward.
        assertEquals(60, goal.up(50))
        assertEquals(45, goal.down(50))
        assertEquals(720, goal.up(720))
        assertEquals(10, goal.down(10))
        assertEquals(720, goal.up(5_000))
        assertEquals(10, goal.down(1))
        assertTrue(goal.canGoUp(600))
        assertFalse(goal.canGoUp(720))
        assertFalse(goal.canGoDown(10))
    }

    @Test
    fun `every step list stays inside what the settings repository accepts`() {
        assertEquals(5 to 180, SettingsOptions.TIMER_FOCUS.min to SettingsOptions.TIMER_FOCUS.max)
        assertEquals(1 to 60, SettingsOptions.TIMER_BREAK.min to SettingsOptions.TIMER_BREAK.max)
        assertEquals(5 to 120, SettingsOptions.TIMER_LONG_BREAK.min to SettingsOptions.TIMER_LONG_BREAK.max)
        assertTrue(SettingsOptions.DAILY_GOAL.min >= 5 && SettingsOptions.DAILY_GOAL.max <= 24 * 60)
        // The defaults (25 / 5 / 15 / 60) are steps themselves, so one tap up and one down returns to them.
        assertEquals(25, SettingsOptions.TIMER_FOCUS.down(SettingsOptions.TIMER_FOCUS.up(25)))
        assertEquals(5, SettingsOptions.TIMER_BREAK.down(SettingsOptions.TIMER_BREAK.up(5)))
        assertEquals(15, SettingsOptions.TIMER_LONG_BREAK.down(SettingsOptions.TIMER_LONG_BREAK.up(15)))
        assertEquals(60, SettingsOptions.DAILY_GOAL.down(SettingsOptions.DAILY_GOAL.up(60)))
        assertEquals(15, SettingsOptions.TIMER_BREAK.up(10))
        assertTrue(SettingsOptions.GOAL_PRESETS.all { SettingsOptions.DAILY_GOAL.up(it - 1) == it })
    }

    @Test
    fun `the text size slider snaps to tens inside the allowed range`() {
        assertEquals(100, SettingsOptions.snapTextZoom(100f))
        assertEquals(130, SettingsOptions.snapTextZoom(126.4f))
        assertEquals(120, SettingsOptions.snapTextZoom(124.9f))
        assertEquals(80, SettingsOptions.snapTextZoom(12f))
        assertEquals(200, SettingsOptions.snapTextZoom(260f))
    }

    @Test
    fun `minutes are spelled out in Bengali`() {
        assertEquals("৩০ মিনিট", SettingsOptions.minutesLabel(30))
        assertEquals("১ ঘণ্টা ৩০ মিনিট", SettingsOptions.minutesLabel(90))
        assertEquals("২ ঘণ্টা", SettingsOptions.minutesLabel(120))
    }

    @Test
    fun `refresh failures are told apart`() {
        assertEquals(RefreshFailure.BLOCKED, RefreshFailure.of(SiteBlockedException(403)))
        assertEquals(RefreshFailure.SERVER, RefreshFailure.of(SiteHttpException(500)))
        assertEquals(RefreshFailure.OFFLINE, RefreshFailure.of(UnknownHostException("poralekha")))
        assertEquals(RefreshFailure.UNEXPECTED_PAGE, RefreshFailure.of(CatalogParseException("no sections")))
        assertEquals(RefreshFailure.UNKNOWN, RefreshFailure.of(IllegalStateException()))
        assertEquals(RefreshFailure.UNKNOWN, RefreshFailure.of(null))
        assertTrue(RefreshFailure.entries.all { it.message.isNotBlank() })
    }

    @Test
    fun `notification state names the first thing to fix`() {
        fun decide(sdk: Int, permission: Boolean, app: Boolean = true, channel: Boolean = true) =
            NotificationAccess.decide(sdk, permission, app, channel)

        assertEquals(NotificationState.READY, decide(sdk = 34, permission = true))
        assertEquals(NotificationState.PERMISSION_NEEDED, decide(sdk = 33, permission = false, app = false))
        // Before Android 13 there is no runtime permission to grant.
        assertEquals(NotificationState.READY, decide(sdk = 32, permission = false))
        assertEquals(NotificationState.APP_BLOCKED, decide(sdk = 28, permission = false, app = false, channel = false))
        assertEquals(NotificationState.APP_BLOCKED, decide(sdk = 34, permission = true, app = false))
        assertEquals(NotificationState.CHANNEL_BLOCKED, decide(sdk = 34, permission = true, channel = false))
    }

    @Test
    fun `the licence list credits every bundled library once`() {
        assertEquals(OSS_LIBRARIES.size, OSS_LIBRARIES.map { it.name }.toSet().size)
        assertEquals(listOf("jsoup"), OSS_LIBRARIES.filter { it.license == OssLicense.MIT }.map { it.name })
        assertTrue(OssLicense.entries.all { it.notice.length > 200 && it.url.startsWith("https://") })
        assertTrue(SITE_AUTHOR.contains("ফয়সাল আহমেদ সাবিত") && SITE_AUTHOR.contains("Faisal Ahmed Sabit"))
    }
}
