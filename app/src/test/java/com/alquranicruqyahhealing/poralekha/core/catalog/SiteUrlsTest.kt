package com.alquranicruqyahhealing.poralekha.core.catalog

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SiteUrlsTest {
    private val site = "https://poralekha.alquranicruqyahhealing.com/"

    @Test
    fun `site url and host`() {
        assertEquals(site, SiteUrls.SITE_URL)
        assertEquals("poralekha.alquranicruqyahhealing.com", SiteUrls.HOST)
    }

    @Test
    fun `resolve makes hrefs absolute`() {
        assertEquals("${site}gk/GK-OneLine.html", SiteUrls.resolve("gk/GK-OneLine.html"))
        assertEquals("${site}gk/GK-OneLine.html", SiteUrls.resolve("/gk/GK-OneLine.html"))
        assertEquals("${site}gk/GK-OneLine.html", SiteUrls.resolve("./gk/GK-OneLine.html"))
        assertEquals(site, SiteUrls.resolve(""))
        assertEquals("https://example.com/a.html", SiteUrls.resolve("https://example.com/a.html"))
        assertEquals("https://example.com/a.html", SiteUrls.resolve("//example.com/a.html"))
        assertEquals("mailto:a@b.c", SiteUrls.resolve("mailto:a@b.c"))
    }

    @Test
    fun `isSiteUrl checks scheme and host only`() {
        assertTrue(SiteUrls.isSiteUrl(site))
        assertTrue(SiteUrls.isSiteUrl("https://poralekha.alquranicruqyahhealing.com"))
        assertTrue(SiteUrls.isSiteUrl("https://PORALEKHA.alquranicruqyahhealing.com/gk/x.html?a=1#b"))
        assertTrue(SiteUrls.isSiteUrl("http://poralekha.alquranicruqyahhealing.com:80/x.html"))
        assertFalse(SiteUrls.isSiteUrl("https://alquranicruqyahhealing.com/"))
        assertFalse(SiteUrls.isSiteUrl("https://poralekha.alquranicruqyahhealing.com.evil.example/x.html"))
        assertFalse(SiteUrls.isSiteUrl("https://evil.example/poralekha.alquranicruqyahhealing.com/"))
        assertFalse(SiteUrls.isSiteUrl("https://poralekha.alquranicruqyahhealing.com@evil.example/x.html"))
        assertFalse(SiteUrls.isSiteUrl("gk/x.html"))
        assertFalse(SiteUrls.isSiteUrl("javascript:alert(1)"))
        assertFalse(SiteUrls.isSiteUrl("intent://poralekha.alquranicruqyahhealing.com/"))
    }

    @Test
    fun `toHref strips query and fragment`() {
        assertEquals("gk/GK-OneLine.html", SiteUrls.toHref("${site}gk/GK-OneLine.html"))
        assertEquals("gk/GK-OneLine.html", SiteUrls.toHref("${site}gk/GK-OneLine.html?x=1#top"))
        assertEquals("", SiteUrls.toHref(site))
        assertEquals("", SiteUrls.toHref("https://poralekha.alquranicruqyahhealing.com"))
        assertNull(SiteUrls.toHref("https://example.com/gk/GK-OneLine.html"))
    }

    @Test
    fun `isPdf looks at the path`() {
        assertTrue(SiteUrls.isPdf("${site}gk/Medical-GK-Master.pdf"))
        assertTrue(SiteUrls.isPdf("${site}gk/Medical-GK-Master.PDF#page=4"))
        assertTrue(SiteUrls.isPdf("gk/Medical-GK-Master.pdf?download=1"))
        assertFalse(SiteUrls.isPdf("${site}gk/Medical-GK-Master.html"))
        assertFalse(SiteUrls.isPdf("${site}gk/page.html?file=a.pdf"))
    }

    @Test
    fun `isHome recognises the site catalog page`() {
        assertTrue(SiteUrls.isHome(site))
        assertTrue(SiteUrls.isHome("${site}index.html#top"))
        assertFalse(SiteUrls.isHome("${site}class8-admission/index.html"))
        assertFalse(SiteUrls.isHome("https://example.com/"))
    }

    @Test
    fun `normalise strips the fragment and canonicalises site urls`() {
        assertEquals("${site}a/b.html", SiteUrls.normalise("${site}a/b.html#q5"))
        assertEquals("${site}a/b.html?x=1", SiteUrls.normalise("${site}a/b.html?x=1#q5"))
        assertEquals("${site}a/b.html", SiteUrls.normalise("a/b.html"))
        assertEquals("${site}a/b.html", SiteUrls.normalise("http://Poralekha.AlQuranicRuqyahHealing.com/a/b.html"))
        assertEquals(site, SiteUrls.normalise("https://poralekha.alquranicruqyahhealing.com"))
        assertEquals("https://example.com/a.html", SiteUrls.normalise("https://example.com/a.html#x"))
    }
}
