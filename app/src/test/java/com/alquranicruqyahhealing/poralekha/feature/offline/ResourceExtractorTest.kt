package com.alquranicruqyahhealing.poralekha.feature.offline

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ResourceExtractorTest {
    private val site = "https://poralekha.alquranicruqyahhealing.com"

    private fun fixture(name: String): String =
        checkNotNull(javaClass.getResource("/fixtures/$name")) { name }.readText(Charsets.UTF_8)

    @Test
    fun `the all-in-one chapter page yields its slide images, the sync script and the font stylesheet`() {
        val scan = ResourceExtractor.scanHtml(fixture("offline_allinone_bio1-ch01.html"), "$site/allinone/bio1-ch01.html")

        assertEquals("জীববিজ্ঞান ১ম পত্র · অধ্যায় ১: কোষ ও এর গঠন · অল-ইন-ওয়ান", scan.title)
        val images = scan.refs.filter { it.url.endsWith(".jpg") }
        assertEquals(192, images.size)
        assertTrue(images.all { it.url.startsWith("$site/allinone/bio1-ch01/s/L") && !it.stylesheet && !it.cors })
        assertEquals("$site/allinone/bio1-ch01/s/L1-5.jpg", images.first().url)

        val others = scan.refs - images.toSet()
        assertEquals(
            listOf(
                ResourceRef("$site/assets/study-sync.js?v=715f4aab"),
                ResourceRef(
                    "https://fonts.googleapis.com/css2?family=Hind+Siliguri:wght@400;500;600;700&family=Noto+Serif+Bengali:wght@600;700&display=swap",
                    stylesheet = true,
                ),
            ),
            others,
        )
    }

    @Test
    fun `a timed test page needs only the script and the fonts, preconnect hints are not files`() {
        val scan = ResourceExtractor.scanHtml(fixture("offline_class8_bangla-01.html"), "$site/class8-admission/bangla-01.html")
        assertTrue(scan.title.isNotBlank())
        assertEquals(2, scan.refs.size)
        assertEquals("$site/assets/study-sync.js?v=715f4aab", scan.refs[0].url)
        assertTrue(scan.refs[1].stylesheet)
        assertTrue(scan.refs[1].url.startsWith("https://fonts.googleapis.com/css2?family=Hind+Siliguri"))
    }

    @Test
    fun `the checkpoint page has nothing worth saving`() {
        val scan = ResourceExtractor.scanHtml(fixture("vercel-checkpoint.html"), "$site/gk/GK-OneLine.html")
        assertTrue(scan.refs.none { it.url.contains("poralekha") })
    }

    @Test
    fun `every kind of sub-resource is found once, in document order`() {
        val html = """
            <!doctype html><html><head><title> পরীক্ষা </title>
            <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
            <link rel="stylesheet" href="css/main.css">
            <link rel="icon" href="/favicon.png">
            <link rel="preload" as="font" href="/fonts/a.woff2" crossorigin>
            <link rel="alternate" href="/feed.xml">
            <style>body{background:url("img/bg.png")} @import url(css/extra.css);</style>
            <script src="/assets/app.js?v=2"></script>
            <script>var inline = "x.png";</script>
            </head><body>
            <img src="img/a.png"><img src="img/a.png#again"><img src="">
            <img src="data:image/png;base64,AAAA">
            <img data-src="img/lazy.webp" srcset="img/a-2x.png 2x, img/a-3x.png 3x">
            <picture><source srcset="img/wide.avif 800w"></picture>
            <video src="media/clip.mp4" poster="media/poster.jpg"></video>
            <div style="background-image:url('img/inline.gif')"></div>
            <svg><image href="img/vector.svg"/><use href="#icon"/></svg>
            <a href="next.html">পরের পেজ</a><iframe src="frame.html"></iframe>
            <script type="module" src="https://cdn.example.com/mod.js"></script>
            </body></html>
        """.trimIndent()
        val scan = ResourceExtractor.scanHtml(html, "$site/dir/page.html")

        assertEquals("পরীক্ষা", scan.title)
        assertEquals(
            listOf(
                "$site/dir/css/main.css",
                "$site/favicon.png",
                "$site/fonts/a.woff2",
                "$site/dir/img/bg.png",
                "$site/dir/css/extra.css",
                "$site/assets/app.js?v=2",
                "$site/dir/img/a.png",
                "$site/dir/img/lazy.webp",
                "$site/dir/img/a-2x.png",
                "$site/dir/img/a-3x.png",
                "$site/dir/img/wide.avif",
                "$site/dir/media/clip.mp4",
                "$site/dir/media/poster.jpg",
                "$site/dir/img/inline.gif",
                "$site/dir/img/vector.svg",
                "https://cdn.example.com/mod.js",
            ),
            scan.refs.map { it.url },
        )
        assertEquals(listOf("$site/dir/css/main.css", "$site/dir/css/extra.css"), scan.refs.filter { it.stylesheet }.map { it.url })
        assertEquals(listOf("$site/fonts/a.woff2", "https://cdn.example.com/mod.js"), scan.refs.filter { it.cors }.map { it.url })
    }

    @Test
    fun `a base element changes where relative links point`() {
        val html = """<html><head><base href="/assets/"><link rel=stylesheet href="a.css"></head><body><img src="b.png"></body></html>"""
        val scan = ResourceExtractor.scanHtml(html, "$site/deep/dir/page.html")
        assertEquals(listOf("$site/assets/a.css", "$site/assets/b.png"), scan.refs.map { it.url })
    }

    @Test
    fun `stylesheets give their imports, fonts and images`() {
        val css = """
            @charset "utf-8";
            @import "reset.css";
            @import url('https://fonts.googleapis.com/css2?family=Tiro+Bangla');
            /* url(commented-out.png) */
            @font-face { font-family: 'Hind Siliguri'; src: url(https://fonts.gstatic.com/s/hs/v12/a.woff2) format('woff2'), url("../fonts/b.woff") format("woff"); }
            .hero { background: URL( "../img/hero.jpg" ) no-repeat; }
            .dot { background: url(data:image/png;base64,AAAA); mask: url(#clip); }
            .x { background: url(); }
        """.trimIndent()
        val refs = ResourceExtractor.scanCss(css, "$site/assets/css/main.css")

        assertEquals(
            listOf(
                ResourceRef("$site/assets/css/reset.css", stylesheet = true),
                ResourceRef("https://fonts.googleapis.com/css2?family=Tiro+Bangla", stylesheet = true),
                ResourceRef("https://fonts.gstatic.com/s/hs/v12/a.woff2", cors = true),
                ResourceRef("$site/assets/fonts/b.woff", cors = true),
                ResourceRef("$site/assets/img/hero.jpg"),
            ),
            refs,
        )
    }

    @Test
    fun `rewriting replaces exactly the references and nothing else`() {
        val css = """
            /* latin */
            @font-face { font-family: 'Hind Siliguri'; font-weight: 400;
              src: url(https://fonts.gstatic.com/s/hs/v12/latin.woff2) format('woff2'); unicode-range: U+0000-00FF; }
            @import "other.css";
            .a { background: url('pic.png'), url(data:image/gif;base64,R0lG); }
        """.trimIndent()
        val rewritten = ResourceExtractor.rewriteCss(css, "https://fonts.googleapis.com/css2?family=Hind+Siliguri") { absolute ->
            if (absolute.endsWith("pic.png")) null else "MIRROR[$absolute]"
        }

        assertTrue("src: url(MIRROR[https://fonts.gstatic.com/s/hs/v12/latin.woff2]) format('woff2')" in rewritten)
        assertTrue("""@import "MIRROR[https://fonts.googleapis.com/other.css]";""" in rewritten)
        assertTrue("url('pic.png'), url(data:image/gif;base64,R0lG)" in rewritten)
        assertTrue("unicode-range: U+0000-00FF" in rewritten)
        assertFalse("url(https://fonts.gstatic.com" in rewritten)
        // What was rewritten is what a later scan finds.
        assertEquals(
            listOf("MIRROR[https://fonts.gstatic.com/s/hs/v12/latin.woff2]"),
            Regex("""MIRROR\[[^]]*woff2]""").findAll(rewritten).map { it.value }.toList(),
        )
    }

    @Test
    fun `a huge inline image does not stop the scan`() {
        val blob = "A".repeat(3_000_000)
        val html = """<html><body><img src="data:image/jpeg;base64,$blob"><img src="after.png"><script>var d="$blob";</script><img src="last.png"></body></html>"""
        val scan = ResourceExtractor.scanHtml(html, "$site/retina-exam/pf-botany.html")
        assertEquals(listOf("$site/retina-exam/after.png", "$site/retina-exam/last.png"), scan.refs.map { it.url })
    }
}
