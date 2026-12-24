package com.alquranicruqyahhealing.poralekha.feature.reader

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LinkPolicyTest {
    private val site = SiteUrls.SITE_URL

    @Test
    fun `pages of the site stay in the reader, including hub sub-pages and anchors`() {
        assertEquals(LinkTarget.Site("${site}class8-admission/index.html"), LinkPolicy.classify("${site}class8-admission/index.html"))
        assertEquals(LinkTarget.Site("${site}class8-admission/bangla-01.html"), LinkPolicy.classify("${site}class8-admission/bangla-01.html"))
        assertEquals(
            LinkTarget.Site("${site}allinone/bio1-ch01.html?x=1#q12"),
            LinkPolicy.classify("  ${site}allinone/bio1-ch01.html?x=1#q12 "),
        )
        // Slide images linked with target=_blank are site content too.
        assertEquals(LinkTarget.Site("${site}allinone/bio1-ch01/s/L1-5.jpg"), LinkPolicy.classify("${site}allinone/bio1-ch01/s/L1-5.jpg"))
    }

    @Test
    fun `cleartext site links are upgraded to https`() {
        val http = "http://${SiteUrls.HOST}/physics/Physics-1st-Mindmap.html#n4"
        assertEquals(LinkTarget.Site("${site}physics/Physics-1st-Mindmap.html#n4"), LinkPolicy.classify(http))
        assertEquals(LinkTarget.External("https://example.com/a?b=c"), LinkPolicy.classify("HTTP://example.com/a?b=c"))
    }

    @Test
    fun `the site home is the app's library`() {
        assertEquals(LinkTarget.SiteHome(site), LinkPolicy.classify(site))
        assertEquals(LinkTarget.SiteHome("${site}index.html#physics"), LinkPolicy.classify("${site}index.html#physics"))
        assertEquals(LinkTarget.SiteHome("https://${SiteUrls.HOST}"), LinkPolicy.classify("https://${SiteUrls.HOST}"))
    }

    @Test
    fun `pdfs go to the pdf viewer wherever they are hosted`() {
        assertEquals(LinkTarget.Pdf("${site}gk/Medical-GK-Master.pdf"), LinkPolicy.classify("${site}gk/Medical-GK-Master.pdf"))
        assertEquals(LinkTarget.Pdf("https://example.org/files/Book.PDF?dl=1#page=3"), LinkPolicy.classify("https://example.org/files/Book.PDF?dl=1#page=3"))
        assertEquals(LinkTarget.Pdf("https://example.org/a.pdf"), LinkPolicy.classify("http://example.org/a.pdf"))
    }

    @Test
    fun `other web pages are external, look-alike hosts included`() {
        assertEquals(LinkTarget.External("https://claude.ai/artifact/CAii1WQ2AfFYXQybTz4dtw"), LinkPolicy.classify("https://claude.ai/artifact/CAii1WQ2AfFYXQybTz4dtw"))
        assertTrue(LinkPolicy.classify("https://${SiteUrls.HOST}.evil.example/") is LinkTarget.External)
        assertTrue(LinkPolicy.classify("https://evil.example/${SiteUrls.HOST}/x.html") is LinkTarget.External)
        assertTrue(LinkPolicy.classify("https://sub.${SiteUrls.HOST}/x.html") is LinkTarget.External)
    }

    @Test
    fun `app links go to the system`() {
        for (url in listOf("mailto:someone@example.com", "tel:+8801700000000", "sms:01700000000", "geo:23.8,90.4", "market://details?id=x", "intent://scan/#Intent;scheme=zxing;end", "whatsapp://send?text=hi")) {
            assertEquals(url, LinkTarget.System(url), LinkPolicy.classify(url))
        }
    }

    @Test
    fun `dangerous and malformed urls are blocked`() {
        val blocked = listOf(
            "", "   ", "javascript:alert(1)", "file:///data/data/x/databases/app.db", "content://com.android.contacts/contacts",
            "FILE:///sdcard/a.html", "android-app://com.example/http/x", "chrome://version", "view-source:https://example.com",
            "relative/page.html", "//example.com/x", ":nope", "ftp://example.com/a",
            "https://", "https:///path", "https://${SiteUrls.HOST}@evil.example/x.html", "https://user:pw@example.com/",
            "https://exa mple.com/", "https://example.com/\nx",
        )
        for (url in blocked) assertEquals(url, LinkTarget.Blocked, LinkPolicy.classify(url))
    }

    @Test
    fun `documents only the webview can resolve are left to it`() {
        for (url in listOf("about:blank", "blob:https://example.com/5f0c", "data:text/html,<p>hi</p>")) {
            assertEquals(url, LinkTarget.Internal, LinkPolicy.classify(url))
        }
    }

    @Test
    fun `only html documents of the site count as study pages`() {
        assertTrue(LinkPolicy.isStudyPage("${site}class8-admission/bangla-01.html#q3"))
        assertTrue(LinkPolicy.isStudyPage("${site}class8-admission/"))
        assertTrue(LinkPolicy.isStudyPage("${site}mcq-byakhya/index.htm?x=1"))
        assertTrue(LinkPolicy.isStudyPage("${site}routine"))
        assertFalse(LinkPolicy.isStudyPage("${site}allinone/bio1-ch01/s/L1-5.jpg"))
        assertFalse(LinkPolicy.isStudyPage("${site}gk/Medical-GK-Master.pdf"))
        assertFalse(LinkPolicy.isStudyPage("${site}assets/study-sync.js?v=715f4aab"))
        assertFalse(LinkPolicy.isStudyPage("https://example.com/page.html"))
        assertFalse(LinkPolicy.isStudyPage("about:blank"))
    }

    @Test
    fun `url parts`() {
        assertEquals("https", LinkPolicy.schemeOf("HTTPS://Example.com"))
        assertEquals("intent", LinkPolicy.schemeOf("intent:#Intent;end"))
        assertNull(LinkPolicy.schemeOf("no scheme here"))
        assertNull(LinkPolicy.schemeOf("1abc:x"))
        assertEquals("example.com", LinkPolicy.hostOf("https://Example.com:8443/a/b?c#d"))
        assertEquals("", LinkPolicy.hostOf("mailto:a@b.c"))
        assertEquals("https://example.com:8443", LinkPolicy.originOf("https://Example.com:8443/a/b"))
        assertNull(LinkPolicy.originOf("tel:123"))
        assertTrue(LinkPolicy.sameDocument("${site}a/b.html#x", "http://${SiteUrls.HOST.uppercase()}/a/b.html#y"))
        assertFalse(LinkPolicy.sameDocument("${site}a/b.html", "${site}a/c.html"))
        assertTrue(LinkPolicy.hasFragment("${site}a.html#q3"))
        assertFalse(LinkPolicy.hasFragment("${site}a.html#"))
        assertFalse(LinkPolicy.hasFragment("${site}a.html"))
    }

    @Test
    fun `the reader's user agent is the webview's plus the app marker, added once`() {
        val base = "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/131.0.0.0 Mobile Safari/537.36"
        val agent = ReaderUserAgent.of(base)
        assertTrue(agent.startsWith("$base PoralekhaApp/"))
        assertTrue(Regex("""PoralekhaApp/\d+(\.\d+)*$""").containsMatchIn(agent))
        assertEquals(agent, ReaderUserAgent.of(agent))
        assertEquals(ReaderUserAgent.SUFFIX, ReaderUserAgent.of(null))
    }

    @Test
    fun `the app opens only well-formed https links of the site`() {
        val site = "https://poralekha.alquranicruqyahhealing.com"
        assertTrue(com.alquranicruqyahhealing.poralekha.isOpenableSiteUrl("$site/gk/GK-OneLine.html"))
        for (bad in listOf("$site:8443/gk/", "$site:99999/", "https://example.com/", "javascript:alert(1)", "")) {
            assertFalse(bad, com.alquranicruqyahhealing.poralekha.isOpenableSiteUrl(bad))
        }
    }
}
