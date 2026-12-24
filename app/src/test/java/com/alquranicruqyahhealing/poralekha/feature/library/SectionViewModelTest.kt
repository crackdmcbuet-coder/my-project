package com.alquranicruqyahhealing.poralekha.feature.library

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** The pure state builder of the section screen: filters, sorting and progress. */
class SectionViewModelTest {
    private val gk = TestSupport.small().section("gk")!!
    private fun url(href: String) = SiteUrls.resolve(href)

    @Test
    fun `an unknown section is loading until the catalog is there, then missing`() {
        val loading = SectionViewModel.build(null, loaded = false, PageMarks.NONE, SectionFilters())
        assertTrue(loading.loading)
        assertNull(loading.section)

        val missing = SectionViewModel.build(null, loaded = true, PageMarks.NONE, SectionFilters())
        assertFalse(missing.loading)
        assertNull(missing.section)
        assertTrue(missing.pages.isEmpty())
    }

    @Test
    fun `without filters all pages are shown in site order with kind chips`() {
        val state = SectionViewModel.build(gk, loaded = true, PageMarks.NONE, SectionFilters())
        assertFalse(state.loading)
        assertEquals(gk.pages, state.pages)
        assertEquals(listOf("ফুল মডেল টেস্ট", "ওয়ান-লাইন", "রেফারেন্স"), state.kinds.map { it.kind })
        assertEquals(4, state.total)
        assertEquals(0, state.doneCount)
        assertFalse(state.isFiltered)
    }

    @Test
    fun `kind and type filters narrow the list and the chips`() {
        val byKind = SectionViewModel.build(gk, true, PageMarks.NONE, SectionFilters(kind = "ফুল মডেল টেস্ট"))
        assertEquals(listOf("gk/gk-model-test-01.html", "gk/gk-model-test-02.html"), byKind.pages.map { it.href })
        assertEquals(3, byKind.kinds.size)
        assertTrue(byKind.isFiltered)

        val byType = SectionViewModel.build(gk, true, PageMarks.NONE, SectionFilters(type = ContentType.TEST))
        assertEquals(2, byType.pages.size)
        assertEquals(listOf("ফুল মডেল টেস্ট"), byType.kinds.map { it.kind })
        assertEquals(4, byType.total)
    }

    @Test
    fun `filters that match nothing in this section are dropped`() {
        val wrongType = SectionViewModel.build(gk, true, PageMarks.NONE, SectionFilters(type = ContentType.MINDMAP))
        assertNull(wrongType.filters.type)
        assertEquals(4, wrongType.pages.size)

        // "রেফারেন্স" exists in the section but not among its tests.
        val clash = SectionViewModel.build(gk, true, PageMarks.NONE, SectionFilters(type = ContentType.TEST, kind = "রেফারেন্স"))
        assertEquals(ContentType.TEST, clash.filters.type)
        assertNull(clash.filters.kind)
        assertEquals(2, clash.pages.size)

        val gone = SectionViewModel.build(gk, true, PageMarks.NONE, SectionFilters(kind = "আর নেই"))
        assertNull(gone.filters.kind)
        assertEquals(4, gone.pages.size)
    }

    @Test
    fun `progress and the not-done-first order follow the done marks`() {
        val marks = PageMarks(done = setOf(url("gk/GK-OneLine.html"), url("gone/elsewhere.html")))
        val state = SectionViewModel.build(gk, true, marks, SectionFilters(sort = SectionSort.NOT_DONE_FIRST))
        assertEquals(1, state.doneCount)
        assertEquals(4, state.total)
        assertEquals("gk/GK-OneLine.html", state.pages.last().href)
        assertEquals(
            listOf("gk/gk-model-test-01.html", "gk/gk-model-test-02.html", "gk/Medical-GK-Master.pdf"),
            state.pages.dropLast(1).map { it.href },
        )
        assertTrue(state.marks.badges(state.pages.last()).done)
    }
}
