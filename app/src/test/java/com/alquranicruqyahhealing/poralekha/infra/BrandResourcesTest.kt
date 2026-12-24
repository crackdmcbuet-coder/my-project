package com.alquranicruqyahhealing.poralekha.infra

import android.content.Context
import android.graphics.drawable.AdaptiveIconDrawable
import androidx.core.content.ContextCompat
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.R
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationChannels
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** The icons as Android inflates them from the built resources (not just as XML text). */
@RunWith(RobolectricTestRunner::class)
class BrandResourcesTest {
    private val context: Context = ApplicationProvider.getApplicationContext()

    @Test
    fun `the manifest icons are adaptive icons with all three layers`() {
        val info = context.applicationInfo
        assertEquals(R.mipmap.ic_launcher, info.icon)
        for (id in listOf(R.mipmap.ic_launcher, R.mipmap.ic_launcher_round)) {
            val icon = ContextCompat.getDrawable(context, id)
            assertTrue("expected an adaptive icon, got $icon", icon is AdaptiveIconDrawable)
            icon as AdaptiveIconDrawable
            assertNotNull(icon.background)
            assertNotNull(icon.foreground)
            assertNotNull("themed icons need the monochrome layer", icon.monochrome)
        }
    }

    @Test
    fun `the notification small icon inflates at 24dp`() {
        assertEquals(R.drawable.ic_stat_poralekha, NotificationChannels.SMALL_ICON)
        val icon = ContextCompat.getDrawable(context, NotificationChannels.SMALL_ICON)
        assertNotNull(icon)
        val expected = (24 * context.resources.displayMetrics.density).toInt()
        assertEquals(expected, icon!!.intrinsicWidth)
        assertEquals(expected, icon.intrinsicHeight)
    }
}
