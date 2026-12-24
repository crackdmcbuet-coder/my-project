package com.alquranicruqyahhealing.poralekha.feature.offline

import okhttp3.HttpUrl.Companion.toHttpUrl
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class OfflineUrlsTest {
    private val site = "https://poralekha.alquranicruqyahhealing.com"

    @Test
    fun `the key ignores fragments, host case, default ports and plain http on the site`() {
        val expected = "$site/allinone/bio1-ch01.html"
        assertEquals(expected, OfflineUrls.key("$site/allinone/bio1-ch01.html"))
        assertEquals(expected, OfflineUrls.key("$site/allinone/bio1-ch01.html#q-12"))
        assertEquals(expected, OfflineUrls.key("  HTTPS://Poralekha.AlQuranicRuqyahHealing.com/allinone/bio1-ch01.html  "))
        assertEquals(expected, OfflineUrls.key("$site:443/allinone/bio1-ch01.html"))
        assertEquals(expected, OfflineUrls.key("http://poralekha.alquranicruqyahhealing.com/allinone/bio1-ch01.html"))
        assertEquals(expected, OfflineUrls.key("$site/allinone/x/../bio1-ch01.html"))
        assertEquals("$site/", OfflineUrls.key(site))
    }

    @Test
    fun `the query is part of the key and other hosts keep their scheme and port`() {
        assertEquals("$site/assets/study-sync.js?v=715f4aab", OfflineUrls.key("$site/assets/study-sync.js?v=715f4aab#x"))
        assertNotEquals(OfflineUrls.key("$site/assets/study-sync.js?v=1"), OfflineUrls.key("$site/assets/study-sync.js?v=2"))
        assertEquals("http://localhost:8080/a.png", OfflineUrls.key("http://LOCALHOST:8080/a.png"))
        assertEquals("http://example.com/a.png", OfflineUrls.key("http://example.com:80/a.png"))
        assertEquals(
            "https://fonts.googleapis.com/css2?family=Hind+Siliguri:wght@400;700&display=swap",
            OfflineUrls.key("https://fonts.googleapis.com/css2?family=Hind+Siliguri:wght@400;700&display=swap"),
        )
    }

    @Test
    fun `spaces and Bengali letters are stored the way a browser requests them`() {
        assertEquals("$site/img/a%20b.png", OfflineUrls.key("$site/img/a b.png"))
        assertEquals(OfflineUrls.key("$site/img/a%20b.png"), OfflineUrls.key("$site/img/a b.png"))
        assertEquals("$site/%E0%A6%95.png", OfflineUrls.key("$site/ক.png"))
    }

    @Test
    fun `things that are not web addresses have no key`() {
        for (url in listOf("", "data:image/png;base64,AAAA", "javascript:void(0)", "about:blank", "blob:$site/1", "mailto:a@b.c", "bio1/x.jpg")) {
            assertNull(url, OfflineUrls.key(url))
        }
    }

    @Test
    fun `the page key is the database key of the rest of the app`() {
        assertEquals("$site/gk/GK-OneLine.html", OfflineUrls.pageKey("gk/GK-OneLine.html"))
        assertEquals("$site/gk/GK-OneLine.html", OfflineUrls.pageKey("$site/gk/GK-OneLine.html#top"))
        assertEquals(OfflineUrls.pageKey("$site/gk/GK-OneLine.html"), OfflineUrls.key("$site/gk/GK-OneLine.html"))
    }

    @Test
    fun `hashes are stable, hex and different for different input`() {
        val hash = OfflineUrls.hash("$site/gk/GK-OneLine.html")
        assertEquals(64, hash.length)
        assertTrue(hash.all { it in "0123456789abcdef" })
        assertEquals(hash, OfflineUrls.hash("$site/gk/GK-OneLine.html"))
        assertNotEquals(hash, OfflineUrls.hash("$site/gk/GK-OneLine.html?x=1"))
        // SHA-256 of the empty string is a well-known constant.
        assertEquals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855", OfflineUrls.hash(""))
    }

    @Test
    fun `directory and file names are safe on any file system`() {
        val dir = OfflineUrls.dirName("$site/allinone/bio1-ch01.html")
        assertEquals(20, dir.length)
        assertNotEquals(dir, OfflineUrls.dirName("$site/allinone/bio1-ch02.html"))

        val jpg = OfflineUrls.fileName("$site/allinone/bio1-ch01/s/L1-5.jpg", "image/jpeg")
        assertTrue(jpg, Regex("[0-9a-f]{32}\\.jpg").matches(jpg))
        assertTrue(OfflineUrls.fileName("$site/assets/study-sync.js?v=715f4aab", "application/javascript").endsWith(".js"))
        assertTrue(OfflineUrls.fileName("https://fonts.googleapis.com/css2?family=Hind+Siliguri", "text/css").endsWith(".css"))
        assertTrue(OfflineUrls.fileName("$site/x/data.xyz?a=/../..", "application/octet-stream").endsWith(".xyz"))
        assertTrue(OfflineUrls.fileName("$site/x/noextension", "application/octet-stream").endsWith(".bin"))
    }

    @Test
    fun `a mirror URL lives on the page origin and can be turned back`() {
        val page = "$site/class8-admission/bangla-01.html".toHttpUrl()
        val font = "https://fonts.gstatic.com/s/hindsiliguri/v12/ijwTs5juQtsyLLR5jN4cxBEoRDf44uE.woff2".toHttpUrl()
        val mirror = OfflineUrls.mirror(page, font)
        assertEquals(
            "$site/.poralekha-offline/https/fonts.gstatic.com/443/s/hindsiliguri/v12/ijwTs5juQtsyLLR5jN4cxBEoRDf44uE.woff2",
            mirror,
        )
        assertTrue(OfflineUrls.sameOrigin(page, mirror.toHttpUrl()))
        assertFalse(OfflineUrls.sameOrigin(page, font))
        assertEquals(font.toString(), OfflineUrls.mirrorSource(mirror.toHttpUrl()))
        assertEquals(font.toString(), OfflineUrls.sourceOf(mirror.toHttpUrl()))

        val withQuery = "http://cdn.example.com:8080/a/b.css?v=3&x=y".toHttpUrl()
        assertEquals(withQuery.toString(), OfflineUrls.mirrorSource(OfflineUrls.mirror(page, withQuery).toHttpUrl()))
    }

    @Test
    fun `ordinary URLs are their own source`() {
        val image = "$site/allinone/bio1-ch01/s/L1-5.jpg".toHttpUrl()
        assertNull(OfflineUrls.mirrorSource(image))
        assertEquals(image.toString(), OfflineUrls.sourceOf(image))
        assertNull(OfflineUrls.mirrorSource("$site/.poralekha-offline/ftp/host/21/x".toHttpUrl()))
    }

    @Test
    fun `content types`() {
        assertEquals("text/html", MimeTypes.resolve("text/html; charset=utf-8", "$site/a.html"))
        assertEquals("utf-8", MimeTypes.charsetOf("text/html; charset=UTF-8"))
        assertNull(MimeTypes.charsetOf("image/png"))
        assertEquals("image/jpeg", MimeTypes.resolve(null, "$site/s/L1-5.jpg"))
        assertEquals("image/jpeg", MimeTypes.resolve("application/octet-stream", "$site/s/L1-5.JPG?x=1"))
        assertEquals("font/woff2", MimeTypes.resolve(null, "https://fonts.gstatic.com/s/a.woff2"))
        assertEquals("application/octet-stream", MimeTypes.resolve(null, "$site/unknown"))
        assertTrue(MimeTypes.isText("text/css"))
        assertTrue(MimeTypes.isText("image/svg+xml"))
        assertTrue(MimeTypes.isText("application/javascript"))
        assertFalse(MimeTypes.isText("image/png"))
        assertTrue(MimeTypes.isHtml("text/html"))
        assertFalse(MimeTypes.isHtml("application/pdf"))
    }
}
