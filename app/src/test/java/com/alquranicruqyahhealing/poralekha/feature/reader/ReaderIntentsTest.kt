package com.alquranicruqyahhealing.poralekha.feature.reader

import android.content.Intent
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ReaderIntentsTest {
    @Test
    fun `mail and phone links become plain view intents`() {
        val mail = checkNotNull(ReaderIntents.systemIntent("mailto:someone@example.com?subject=hi"))
        assertEquals(Intent.ACTION_VIEW, mail.action)
        assertEquals("mailto", mail.data?.scheme)
        assertTrue(mail.hasCategory(Intent.CATEGORY_BROWSABLE))
        assertNull(mail.component)

        val tel = checkNotNull(ReaderIntents.systemIntent("tel:+8801700000000"))
        assertEquals("tel:+8801700000000", tel.dataString)
    }

    @Test
    fun `an intent link cannot name a component, a selector or grant uri access`() {
        val url = "intent://example.com/path#Intent;scheme=https;package=com.example.app;" +
            "component=com.alquranicruqyahhealing.poralekha/.MainActivity;launchFlags=0x3;S.extra=1;end"
        val intent = checkNotNull(ReaderIntents.systemIntent(url))
        assertEquals(Intent.ACTION_VIEW, intent.action)
        assertEquals("https://example.com/path", intent.dataString)
        assertNull(intent.component)
        assertNull(intent.selector)
        assertEquals(0, intent.flags and (Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION))
        assertTrue(intent.hasCategory(Intent.CATEGORY_BROWSABLE))
    }

    @Test
    fun `intent links for other actions or local data are refused`() {
        val refused = listOf(
            "intent:#Intent;action=android.intent.action.CALL;end",
            "intent:#Intent;action=android.intent.action.SEND;type=text/plain;end",
            "intent:///data/data/com.example/files/x#Intent;scheme=file;end",
            "intent://com.example.provider/secret#Intent;scheme=content;end",
            "intent:#Intent;end", // nothing to view
            "intent:#Intent;component=com.example/.Private;end",
        )
        for (url in refused) assertNull(url, ReaderIntents.systemIntent(url))
    }

    @Test
    fun `only app links are handed to the system`() {
        assertNull(ReaderIntents.systemIntent("https://example.com/"))
        assertNull(ReaderIntents.systemIntent("file:///sdcard/x.html"))
        assertNull(ReaderIntents.systemIntent("javascript:alert(1)"))
        assertNull(ReaderIntents.systemIntent("content://com.example/x"))
        assertNotNull(ReaderIntents.systemIntent("market://details?id=com.example"))
    }
}
