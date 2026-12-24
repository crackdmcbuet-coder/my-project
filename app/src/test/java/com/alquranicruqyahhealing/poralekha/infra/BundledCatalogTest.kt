package com.alquranicruqyahhealing.poralekha.infra

import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogCodec
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Guards the data shipped in the APK: `assets/catalog.json` is what a student sees on first start
 * and whenever the site cannot be reached, so a truncated or hand-edited file must fail the build.
 */
class BundledCatalogTest {
    private val text = RepoFiles.text("app/src/main/assets/catalog.json")

    /** The file as written, before the app's codec tidies anything up. */
    private val rawSections: List<JsonObject> =
        Json.parseToJsonElement(text).jsonObject.getValue("sections").jsonArray.map { it.jsonObject }
    private val rawPages: List<JsonObject> =
        rawSections.flatMap { section -> section.getValue("pages").jsonArray.map { it.jsonObject } }

    private val catalog = CatalogCodec.decode(text)

    private fun JsonObject.string(key: String): String = getValue(key).jsonPrimitive.content

    @Test
    fun `has 32 sections and 560 pages, raw and decoded`() {
        assertEquals(32, rawSections.size)
        assertEquals(560, rawPages.size)
        // The codec drops blank and duplicate hrefs; nothing may be lost on the way in.
        assertEquals(32, catalog.sections.size)
        assertEquals(560, catalog.pageCount)
    }

    @Test
    fun `no page has a blank name or href`() {
        val blank = rawPages.filter { it.string("name").isBlank() || it.string("href").isBlank() }
        assertTrue("pages with a blank name or href: $blank", blank.isEmpty())
        assertTrue(catalog.pages.none { it.name.isBlank() || it.href.isBlank() })
    }

    @Test
    fun `every section has a title, an emoji and at least one page`() {
        for (section in rawSections) {
            val title = section.string("title")
            assertTrue("section without a title: $section", title.isNotBlank())
            assertTrue("section without an emoji: $title", section.string("emoji").isNotBlank())
            assertTrue("empty section: $title", section.getValue("pages").jsonArray.isNotEmpty())
        }
        assertEquals("section ids must be unique", 32, catalog.sections.map { it.id }.toSet().size)
        assertEquals("section titles must be unique", 32, catalog.sections.map { it.title }.toSet().size)
    }

    @Test
    fun `hrefs are unique site-relative paths written exactly as the app keys them`() {
        val hrefs = rawPages.map { it.string("href") }
        assertEquals("duplicate hrefs", hrefs.size, hrefs.toSet().size)
        for (href in hrefs) {
            assertEquals("href with surrounding space: '$href'", href.trim(), href)
            assertFalse("absolute href: $href", "://" in href || href.startsWith("/") || href.startsWith("."))
            assertFalse("href with a query or fragment: $href", '?' in href || '#' in href)
            assertFalse("href with a space or backslash: $href", ' ' in href || '\\' in href)
            assertTrue("unexpected file type: $href", href.endsWith(".html") || href.endsWith(".pdf"))
        }
        // The decoded page ids are the same strings, so bookmarks and history keep matching.
        assertEquals(hrefs, catalog.pages.map { it.href })
    }

    @Test
    fun `every page resolves to an https url on the site and can be found again`() {
        assertEquals(SiteUrls.SITE_URL, catalog.source)
        for (page in catalog.pages) {
            assertTrue(page.url, page.url.startsWith("https://${SiteUrls.HOST}/"))
            assertTrue(page.url, SiteUrls.isSiteUrl(page.url))
            assertEquals(page.href, SiteUrls.toHref(page.url))
            assertEquals(page, catalog.pageByUrl(page.url))
            assertEquals(page, catalog.pageByHref(page.href))
        }
    }

    @Test
    fun `the only pdf is the gk master file`() {
        assertEquals(listOf("gk/Medical-GK-Master.pdf"), rawPages.map { it.string("href") }.filter { it.endsWith(".pdf") })
        assertEquals(ContentType.PDF, catalog.pageByHref("gk/Medical-GK-Master.pdf")?.type)
    }

    @Test
    fun `content types add up to the documented split`() {
        val counts = catalog.pages.groupingBy { it.type }.eachCount()
        assertEquals(
            mapOf(
                ContentType.READING to 347,
                ContentType.TEST to 167,
                ContentType.DRILL to 29,
                ContentType.HUB to 10,
                ContentType.MINDMAP to 4,
                ContentType.FLASHCARD to 2,
                ContentType.PDF to 1,
            ),
            counts,
        )
        assertEquals(198, catalog.pages.count { it.isPractice })
    }

    @Test
    fun `pages belong to their section and size labels are readable`() {
        for (section in catalog.sections) {
            for (page in section.pages) {
                assertEquals(section.id, page.sectionId)
                assertEquals(section.title, page.sectionTitle)
            }
        }
        val unreadable = catalog.pages.filter { it.sizeLabel.isNotBlank() && it.approxBytes == null }
        assertTrue("size labels the app cannot read: ${unreadable.map { it.href to it.sizeLabel }}", unreadable.isEmpty())
        assertTrue("every page should carry a size", catalog.pages.all { (it.approxBytes ?: 0L) > 0L })
    }

    @Test
    fun `the bundled copy is not marked as refreshed`() {
        // savedAt > 0 would make the app treat the asset as a downloaded copy.
        assertEquals(0L, catalog.savedAt)
    }
}
