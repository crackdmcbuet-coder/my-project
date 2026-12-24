package com.alquranicruqyahhealing.poralekha.core.catalog

import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogParserTest {
    private fun fixture(name: String): String =
        checkNotNull(javaClass.getResource("/fixtures/$name")) { "missing fixture $name" }.readText(Charsets.UTF_8)

    private val catalog by lazy { CatalogParser().parse(fixture("site-index.html")) }

    @Test
    fun `parses every section and page of the home page`() {
        assertEquals(32, catalog.sections.size)
        assertEquals(560, catalog.pageCount)
        assertEquals(560, catalog.pages.map { it.href }.toSet().size)
        assertEquals(SiteUrls.SITE_URL, catalog.source)
    }

    @Test
    fun `first section and its pages have the exact fields of the site`() {
        val section = catalog.sections.first()
        assertEquals("class8-admission", section.id)
        assertEquals("🏫", section.emoji)
        assertEquals("অষ্টম শ্রেণি ভর্তি পরীক্ষা", section.title)
        assertEquals("১৯টি পেজ · ১.৬ MB", section.note)
        assertEquals(19, section.pages.size)

        val hub = section.pages[0]
        assertEquals("class8-admission/index.html", hub.href)
        assertEquals("class8-admission/index.html", hub.id)
        assertEquals("https://poralekha.alquranicruqyahhealing.com/class8-admission/index.html", hub.url)
        assertEquals("রুটিন ও সব টেস্ট (শুরু এখান থেকে)", hub.name)
        assertEquals("রুটিন", hub.kind)
        assertEquals("৮ KB", hub.sizeLabel)
        assertEquals(8L * 1024, hub.approxBytes)
        assertEquals(ContentType.HUB, hub.type)

        val test = section.pages[1]
        assertEquals("class8-admission/bangla-01.html", test.href)
        assertEquals("বাংলা · মডেল টেস্ট ১", test.name)
        assertEquals("বিষয়ভিত্তিক টেস্ট", test.kind)
        assertEquals("৫৪ প্রশ্ন; সাবমিটের পর প্রতিটা প্রশ্নের উত্তর ও ব্যাখ্যা", test.desc)
        assertEquals("অষ্টম শ্রেণি ভর্তি পরীক্ষা", test.sectionTitle)
        assertEquals("class8-admission", test.sectionId)
        assertEquals(ContentType.TEST, test.type)
    }

    @Test
    fun `section ids are unique and resolvable`() {
        val ids = catalog.sections.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.all { it.isNotBlank() && it.matches(Regex("[A-Za-z0-9._-]+")) })
        assertEquals("মেডিকেল মডেল টেস্ট", catalog.section("medical-model-test")?.title)
        assertEquals(98, catalog.section("medical-model-test")?.pages?.size)
    }

    @Test
    fun `the single pdf link is classified as a pdf`() {
        val pdfs = catalog.pages.filter { it.type == ContentType.PDF }
        assertEquals(listOf("gk/Medical-GK-Master.pdf"), pdfs.map { it.href })
        assertTrue(catalog.pages.filter { it.type != ContentType.PDF }.all { it.href.endsWith(".html") })
    }

    @Test
    fun `lookups work by href and by url with fragment or query`() {
        val page = catalog.pageByHref("medical-model-test/full-01.html")
        assertNotNull(page)
        assertEquals("ফুল মডেল টেস্ট ১", page!!.name)
        assertEquals(page, catalog.pageByUrl("https://poralekha.alquranicruqyahhealing.com/medical-model-test/full-01.html#q12"))
        assertEquals(page, catalog.pageByUrl("https://poralekha.alquranicruqyahhealing.com/medical-model-test/full-01.html?x=1"))
        assertEquals(null, catalog.pageByUrl("https://example.com/medical-model-test/full-01.html"))
    }

    @Test
    fun `the bundled catalog json matches the parsed home page`() {
        val bundled = CatalogCodec.decode(File("src/main/assets/catalog.json").readText(Charsets.UTF_8))
        assertEquals(catalog.sections.map { Triple(it.id, it.emoji, it.title) }, bundled.sections.map { Triple(it.id, it.emoji, it.title) })
        assertEquals(catalog.sections.map { it.note }, bundled.sections.map { it.note })
        assertEquals(catalog.pages, bundled.pages)
    }

    @Test
    fun `json round trip keeps the catalog`() {
        val decoded = CatalogCodec.decode(CatalogCodec.encode(catalog, savedAt = 1234L))
        assertEquals(1234L, decoded.savedAt)
        assertEquals(catalog.sections, decoded.sections)
    }

    @Test
    fun `kinds are distinct and sorted by frequency`() {
        val kinds = catalog.kinds
        assertEquals("পেপার ফাইনাল", kinds.first().kind)
        assertEquals(53, kinds.first().count)
        assertEquals(kinds.size, kinds.map { it.kind }.toSet().size)
        assertEquals(560, kinds.sumOf { it.count })
    }

    @Test
    fun `the vercel checkpoint page is rejected`() {
        assertThrows(CatalogParseException::class.java) { CatalogParser().parse(fixture("vercel-checkpoint.html")) }
        assertThrows(CatalogParseException::class.java) { CatalogParser().parse("<html><body><p>hello</p></body></html>") }
    }

    @Test
    fun `external and duplicate links are dropped and absolute site links become relative`() {
        val html = """
            <main><section class="subject"><h2><span class="emoji">📘</span> নমুনা <span class="note">৩টি পেজ</span></h2>
            <a class="page" href="https://poralekha.alquranicruqyahhealing.com/a/one.html" data-kind="রেফারেন্স"><span class="name">এক</span></a>
            <a class="page" href="./a/one.html" data-kind="রেফারেন্স"><span class="name">এক আবার</span></a>
            <a class="page" href="https://example.com/x.html" data-kind="রেফারেন্স"><span class="name">বাইরে</span></a>
            <a class="page" href="/a/two.html"><span class="name">দুই</span><span class="kind">ড্রিল</span></a>
            </section></main>
        """.trimIndent()
        val parsed = CatalogParser().parse(html)
        assertEquals(listOf("a/one.html", "a/two.html"), parsed.pages.map { it.href })
        assertEquals("নমুনা", parsed.sections.single().title)
        assertEquals("a", parsed.sections.single().id)
        assertEquals(ContentType.DRILL, parsed.pages[1].type)
    }
}
