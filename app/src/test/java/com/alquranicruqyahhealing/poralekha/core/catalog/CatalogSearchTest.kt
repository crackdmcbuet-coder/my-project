package com.alquranicruqyahhealing.poralekha.core.catalog

import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogSearchTest {
    private val catalog by lazy { CatalogCodec.decode(File("src/main/assets/catalog.json").readText(Charsets.UTF_8)) }
    private val search by lazy { CatalogSearch(catalog) }

    @Test
    fun `blank query returns everything that passes the filters`() {
        assertEquals(560, search.search("").size)
        assertEquals(560, search.search("   ").size)
        assertEquals(19, search.search("", sectionId = "class8-admission").size)
        assertEquals(53, search.search("", kinds = setOf("পেপার ফাইনাল")).size)
        assertEquals(1, search.search("", types = setOf(ContentType.PDF)).size)
        assertEquals(5, search.search("", limit = 5).size)
    }

    @Test
    fun `every word must match and name matches come first`() {
        val results = search.search("ফুল মডেল টেস্ট")
        assertTrue(results.size >= 22)
        assertEquals("ফুল মডেল টেস্ট ১", results.first().name)
        assertTrue(search.search("ফুল মডেল টেস্ট zzzz").isEmpty())
    }

    @Test
    fun `matches section title kind and description`() {
        assertTrue(search.search("রেটিনা মক").any { it.sectionId == "retina-exam" })
        assertTrue(search.search("ড্রিল").all { it.kind == "ড্রিল" || "ড্রিল" in it.name || "ড্রিল" in it.desc || "ড্রিল" in it.sectionTitle })
        assertTrue(search.search("৬০ মিনিট").isNotEmpty())
    }

    @Test
    fun `latin text is case insensitive`() {
        val lower = search.search("deep work")
        assertEquals(listOf("book-summary/deep-work.html"), lower.map { it.href })
        assertEquals(lower, search.search("DEEP Work"))
    }

    @Test
    fun `bengali and ascii digits are interchangeable`() {
        val bn = search.search("মডেল টেস্ট ১২")
        assertTrue(bn.isNotEmpty())
        assertEquals(bn, search.search("মডেল টেস্ট 12"))
    }

    @Test
    fun `precomposed and decomposed bengali letters match each other`() {
        // য় as one code point (U+09DF) versus য + nukta (U+09AF U+09BC).
        val precomposed = search.search("রসা\u09DFন")
        val decomposed = search.search("রসা\u09AF\u09BCন")
        assertTrue(precomposed.isNotEmpty())
        assertEquals(precomposed, decomposed)
    }

    @Test
    fun `filters combine with the query`() {
        val results = search.search("বাংলা", kinds = setOf("বিষয়ভিত্তিক টেস্ট"), types = setOf(ContentType.TEST))
        assertTrue(results.isNotEmpty())
        assertTrue(results.all { it.kind == "বিষয়ভিত্তিক টেস্ট" && it.type == ContentType.TEST })
        assertTrue(search.search("বাংলা", types = setOf(ContentType.PDF)).isEmpty())
    }

    @Test
    fun `normalise folds punctuation zero width joiners and digits`() {
        assertEquals("মডেল টেস্ট 12", CatalogSearch.normalise("  মডেল-টেস্ট · ১২ "))
        assertEquals("ab", CatalogSearch.normalise("A\u200Db"))
        assertEquals("", CatalogSearch.normalise(""))
    }
}
