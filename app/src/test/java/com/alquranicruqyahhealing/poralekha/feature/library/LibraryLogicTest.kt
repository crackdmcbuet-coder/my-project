package com.alquranicruqyahhealing.poralekha.feature.library

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.model.KindCount
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.ui.components.PageBadges
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LibraryLogicTest {
    private val catalog = TestSupport.bundled
    private val small = TestSupport.small()

    private fun url(href: String) = SiteUrls.resolve(href)

    @Test
    fun `type counts of the bundled catalog follow the enum order`() {
        val counts = LibraryLogic.typeCounts(catalog.pages)
        assertEquals(
            listOf(
                TypeCount(ContentType.READING, 347),
                TypeCount(ContentType.TEST, 167),
                TypeCount(ContentType.FLASHCARD, 2),
                TypeCount(ContentType.MINDMAP, 4),
                TypeCount(ContentType.DRILL, 29),
                TypeCount(ContentType.HUB, 10),
                TypeCount(ContentType.PDF, 1),
            ),
            counts,
        )
        assertEquals(560, counts.sumOf { it.count })
        assertTrue(LibraryLogic.typeCounts(emptyList()).isEmpty())
    }

    @Test
    fun `without a filter every section is listed with its own pages`() {
        val summaries = LibraryLogic.summaries(catalog, type = null, done = emptySet())
        assertEquals(32, summaries.size)
        assertEquals(catalog.sections.map { it.id }, summaries.map { it.id })
        assertTrue(summaries.all { it.display === it.section && it.done == 0 })
        assertEquals(560, summaries.sumOf { it.total })
    }

    @Test
    fun `a type filter keeps only sections with such pages and counts only those`() {
        val done = setOf(url("gk/gk-model-test-01.html"), url("gk/GK-OneLine.html"), url("biology/Biology-Flashcards.html"))

        val tests = LibraryLogic.summaries(small, ContentType.TEST, done)
        assertEquals(listOf("gk"), tests.map { it.id })
        val gk = tests.single()
        assertEquals(2, gk.total)
        assertEquals(1, gk.done)
        assertEquals(0.5f, gk.fraction, 0.0001f)
        assertEquals(4, gk.section.pages.size)
        assertEquals("২টি টেস্ট · মোট ৪", gk.display.note)
        assertTrue(gk.display.pages.all { it.type == ContentType.TEST })

        val all = LibraryLogic.summaries(small, null, done)
        assertEquals(listOf(2, 1), all.map { it.done })
        assertEquals(listOf("biology"), LibraryLogic.summaries(small, ContentType.FLASHCARD, done).map { it.id })
        assertTrue(LibraryLogic.summaries(small, ContentType.MINDMAP, done).isEmpty())
    }

    @Test
    fun `done pages are counted per section and unknown urls are ignored`() {
        val done = setOf(url("gk/GK-OneLine.html"), url("gk/Medical-GK-Master.pdf"), url("biology/Biology-OneLine.html"), url("gone/page.html"))
        assertEquals(mapOf("gk" to 2, "biology" to 1), LibraryLogic.doneBySection(small, done))
        assertTrue(LibraryLogic.doneBySection(small, emptySet()).isEmpty())
    }

    @Test
    fun `kind chips are ordered by frequency then first appearance`() {
        val gk = small.section("gk")!!
        assertEquals(
            listOf(KindCount("ফুল মডেল টেস্ট", 2), KindCount("ওয়ান-লাইন", 1), KindCount("রেফারেন্স", 1)),
            LibraryLogic.kindCounts(gk.pages),
        )
    }

    @Test
    fun `section pages are filtered by kind and type`() {
        val pages = small.section("gk")!!.pages
        assertEquals(pages, LibraryLogic.sectionPages(pages, null, null, SectionSort.DEFAULT, emptySet()))
        assertEquals(
            listOf("gk/gk-model-test-01.html", "gk/gk-model-test-02.html"),
            LibraryLogic.sectionPages(pages, null, "ফুল মডেল টেস্ট", SectionSort.DEFAULT, emptySet()).map { it.href },
        )
        assertEquals(
            listOf("gk/Medical-GK-Master.pdf"),
            LibraryLogic.sectionPages(pages, ContentType.PDF, null, SectionSort.DEFAULT, emptySet()).map { it.href },
        )
        assertTrue(LibraryLogic.sectionPages(pages, ContentType.PDF, "ফুল মডেল টেস্ট", SectionSort.DEFAULT, emptySet()).isEmpty())
    }

    @Test
    fun `not-done-first keeps the site order inside each group`() {
        val pages = small.section("gk")!!.pages
        val done = setOf(url("gk/GK-OneLine.html"), url("gk/gk-model-test-02.html"))
        assertEquals(
            listOf("gk/gk-model-test-01.html", "gk/Medical-GK-Master.pdf", "gk/GK-OneLine.html", "gk/gk-model-test-02.html"),
            LibraryLogic.sectionPages(pages, null, null, SectionSort.NOT_DONE_FIRST, done).map { it.href },
        )
        assertEquals(pages, LibraryLogic.sectionPages(pages, null, null, SectionSort.DEFAULT, done))
    }

    @Test
    fun `the page count label prefers the site's own count`() {
        assertEquals("৪টি পেজ", LibraryLogic.pageCountLabel(small.section("gk")!!))
        assertEquals("২টি পেজ", LibraryLogic.pageCountLabel(small.section("biology")!!))
        // The site counts sub-pages of hubs too: 210 pages behind 5 catalog links.
        assertEquals("২১০টি পেজ", LibraryLogic.pageCountLabel(catalog.section("physics-memory")!!))
    }

    @Test
    fun `stored pages get their type from the catalog or from their own data`() {
        assertEquals(ContentType.PDF, LibraryLogic.typeOf(small, url("gk/Medical-GK-Master.pdf") + "#page=3", "", ""))
        assertEquals(ContentType.TEST, LibraryLogic.typeOf(small, url("old/removed.html"), "ফুল মডেল টেস্ট", "পুরনো টেস্ট"))
        assertEquals(ContentType.READING, LibraryLogic.typeOf(small, "https://example.com/x.html", "", "বাইরের পেজ"))
    }

    @Test
    fun `page marks are built from stored rows and downloads`() {
        val one = url("gk/GK-OneLine.html")
        val test = url("gk/gk-model-test-01.html")
        val pdf = url("gk/Medical-GK-Master.pdf")
        val marks = PageMarks.from(
            states = listOf(
                PageStateEntity(url = one, title = "ক", scrollPercent = 40),
                PageStateEntity(url = test, title = "খ", done = true, scrollPercent = 100),
                PageStateEntity(url = pdf, title = "গ"),
            ),
            bookmarks = listOf(BookmarkEntity(url = pdf, title = "গ", createdAt = 1)),
            downloads = listOf(
                DownloadInfo(one + "#top", "ক", DownloadStatus.DONE, 1, 1, 1),
                DownloadInfo(test, "খ", DownloadStatus.RUNNING, 1, 1, 1),
                DownloadInfo(pdf, "গ", DownloadStatus.FAILED, 0, 0, 1),
            ),
        )
        val gk = small.section("gk")!!.pages.associateBy { it.href }
        assertEquals(PageBadges(downloaded = true, scrollPercent = 40), marks.badges(gk.getValue("gk/GK-OneLine.html")))
        assertEquals(PageBadges(done = true, scrollPercent = 100), marks.badges(gk.getValue("gk/gk-model-test-01.html")))
        assertEquals(PageBadges(bookmarked = true), marks.badges(gk.getValue("gk/Medical-GK-Master.pdf")))
        assertEquals(PageBadges.None, marks.badges(gk.getValue("gk/gk-model-test-02.html")))
        assertTrue(marks.isDownloading(gk.getValue("gk/gk-model-test-01.html")))
        assertFalse(marks.isDownloading(gk.getValue("gk/Medical-GK-Master.pdf")))
        assertFalse(marks.isDownloaded(gk.getValue("gk/Medical-GK-Master.pdf")))
        assertEquals(PageBadges.None, PageMarks.NONE.badges(gk.getValue("gk/GK-OneLine.html")))
    }

    @Test
    fun `section arguments carry an optional type filter`() {
        assertEquals("gk", SectionArgs.encode("gk", null))
        assertEquals("gk?type=TEST", SectionArgs.encode("gk", ContentType.TEST))
        assertEquals("gk", SectionArgs.sectionId("gk?type=TEST"))
        assertEquals(ContentType.TEST, SectionArgs.type("gk?type=TEST"))
        assertEquals("class8-admission", SectionArgs.sectionId("class8-admission"))
        assertNull(SectionArgs.type("class8-admission"))
        assertNull(SectionArgs.type("gk?type=NOPE"))
        for (type in ContentType.entries) {
            val raw = SectionArgs.encode("bio-ch9-deep", type)
            assertEquals("bio-ch9-deep", SectionArgs.sectionId(raw))
            assertEquals(type, SectionArgs.type(raw))
        }
    }
}
