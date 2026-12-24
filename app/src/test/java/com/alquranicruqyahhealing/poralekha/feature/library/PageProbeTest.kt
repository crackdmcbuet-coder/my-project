package com.alquranicruqyahhealing.poralekha.feature.library

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** How the offscreen WebView decides that the real catalog page (not the checkpoint) is loaded. */
class PageProbeTest {
    @Test
    fun `the finished home page is recognised`() {
        val probe = PageProbe.parse("""{"title":"পড়ালেখা — ভর্তি প্রস্তুতির রিভিশন সাইট","pages":560,"sections":32,"ready":"complete"}""")
        assertEquals(PageProbe("পড়ালেখা — ভর্তি প্রস্তুতির রিভিশন সাইট", 560, 32, "complete"), probe)
        assertTrue(probe!!.isCatalog)
        assertFalse(probe.isCheckpoint)
    }

    @Test
    fun `the checkpoint, a half loaded page and an empty page are not the catalog`() {
        val checkpoint = PageProbe.parse("""{"title":"Vercel Security Checkpoint","pages":0,"sections":0,"ready":"complete"}""")!!
        assertTrue(checkpoint.isCheckpoint)
        assertFalse(checkpoint.isCatalog)

        assertFalse(PageProbe(title = "পড়ালেখা", pages = 120, sections = 9, ready = "interactive").isCatalog)
        assertFalse(PageProbe(title = "পড়ালেখা", pages = 0, sections = 0, ready = "complete").isCatalog)
        assertFalse(PageProbe(title = "vercel security checkpoint", pages = 5, sections = 1, ready = "complete").isCatalog)
        assertFalse(PageProbe().isCatalog)
    }

    @Test
    fun `unusable answers of evaluateJavascript are null`() {
        assertNull(PageProbe.parse(null))
        assertNull(PageProbe.parse(""))
        assertNull(PageProbe.parse("null"))
        assertNull(PageProbe.parse("\"a string\""))
        assertNull(PageProbe.parse("{broken"))
        assertEquals(PageProbe(pages = 3), PageProbe.parse("""{"pages":3,"extra":true}"""))
    }

    @Test
    fun `a javascript string result is unwrapped`() {
        val raw = "\"\\u003Chtml lang=\\\"bn\\\">\\n\\u003Ca class=\\\"page\\\" href=\\\"gk/GK-OneLine.html\\\">জিকে\\u003C/a>\""
        assertEquals("<html lang=\"bn\">\n<a class=\"page\" href=\"gk/GK-OneLine.html\">জিকে</a>", PageProbe.decodeJsString(raw))
        assertNull(PageProbe.decodeJsString("null"))
        assertNull(PageProbe.decodeJsString(null))
        assertNull(PageProbe.decodeJsString("{\"not\":\"a string\"}"))
    }

    @Test
    fun `the probe script reads what the parser needs`() {
        assertTrue("a.page" in PageProbe.SCRIPT)
        assertTrue("section.subject" in PageProbe.SCRIPT)
        assertTrue("readyState" in PageProbe.SCRIPT)
    }
}
