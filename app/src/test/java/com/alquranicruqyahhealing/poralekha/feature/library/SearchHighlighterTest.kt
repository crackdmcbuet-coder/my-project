package com.alquranicruqyahhealing.poralekha.feature.library

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchHighlighterTest {
    private fun marked(text: String, query: String): List<String> =
        SearchHighlighter.ranges(text, SearchHighlighter.words(query)).map { text.substring(it.first, it.last + 1) }

    @Test
    fun `words are folded, split and de-duplicated`() {
        assertEquals(listOf("model", "test", "5"), SearchHighlighter.words("  Model-TEST  ৫ model "))
        assertTrue(SearchHighlighter.words("   ").isEmpty())
        assertTrue(SearchHighlighter.words("").isEmpty())
    }

    @Test
    fun `finds every occurrence ignoring case`() {
        assertEquals(listOf("Model", "model"), marked("Full Model Test (model paper)", "MODEL"))
        assertEquals(listOf(5..9, 17..21), SearchHighlighter.ranges("Full Model Test (model paper)", listOf("model")))
    }

    @Test
    fun `bengali and ascii digits match each other`() {
        assertEquals(listOf("১২"), marked("মডেল টেস্ট ১২", "12"))
        assertEquals(listOf("12"), marked("Chapter 12", "১২"))
    }

    @Test
    fun `both spellings of ya-phala letters match`() {
        val composed = "রসা\u09DFন"          // য় as one code point
        val decomposed = "রসা\u09AF\u09BCন"   // য + nukta
        assertEquals(listOf(composed), marked(composed, decomposed))
        assertEquals(listOf(decomposed), marked(decomposed, composed))
        // A match that ends inside the decomposed letter still covers whole characters of the text.
        assertEquals(listOf("সা\u09DF"), marked(composed, "সা\u09AF\u09BC"))
    }

    @Test
    fun `zero width joiners in the text do not break a match`() {
        val text = "র\u200Dযাব টেস্ট"
        val ranges = SearchHighlighter.ranges(text, SearchHighlighter.words("রযাব"))
        assertEquals(listOf(0..4), ranges)
        assertEquals("র\u200Dযাব", text.substring(0, 5))
    }

    @Test
    fun `overlapping and touching matches are merged in order`() {
        assertEquals(listOf("জীববিজ্ঞান"), marked("জীববিজ্ঞান ১ম পত্র", "জীব বিজ্ঞান জীববি"))
        assertEquals(listOf("পদার্থ", "১ম"), marked("পদার্থবিজ্ঞান ১ম পত্র", "১ম পদার্থ"))
    }

    @Test
    fun `nothing to mark`() {
        assertTrue(SearchHighlighter.ranges("", listOf("ক")).isEmpty())
        assertTrue(SearchHighlighter.ranges("জীববিজ্ঞান", emptyList()).isEmpty())
        assertTrue(marked("জীববিজ্ঞান", "রসায়ন").isEmpty())
    }
}
