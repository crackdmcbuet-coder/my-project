package com.alquranicruqyahhealing.poralekha.feature.library

import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogSearch
import java.text.Normalizer

/**
 * Finds where the words of a search appear in a text, the way [CatalogSearch] matches them:
 * ignoring case, Bengali/ASCII digit differences, zero-width joiners and the two ways of typing
 * য়, ড় and ঢ়. Positions are in the original text, ready for an AnnotatedString.
 */
object SearchHighlighter {
    /** The words of a query in the folded form [ranges] compares with. */
    fun words(query: String): List<String> =
        CatalogSearch.normalise(query).split(' ').map(::fold).filter { it.isNotEmpty() }.distinct()

    /** Merged, ascending ranges of [text] that match any of [words] (from [SearchHighlighter.words]). */
    fun ranges(text: String, words: List<String>): List<IntRange> {
        if (text.isEmpty() || words.isEmpty()) return emptyList()
        val folded = StringBuilder(text.length + 8)
        val origin = ArrayList<Int>(text.length + 8) // folded index -> index in text
        text.forEachIndexed { index, c ->
            val piece = foldChar(c)
            folded.append(piece)
            repeat(piece.length) { origin.add(index) }
        }
        val found = ArrayList<IntRange>()
        for (word in words) {
            var from = folded.indexOf(word)
            while (from >= 0) {
                found += origin[from]..origin[from + word.length - 1]
                from = folded.indexOf(word, from + word.length)
            }
        }
        if (found.size < 2) return found
        found.sortBy { it.first }
        val merged = ArrayList<IntRange>()
        for (range in found) {
            val last = merged.lastOrNull()
            if (last != null && range.first <= last.last + 1) {
                merged[merged.size - 1] = last.first..maxOf(last.last, range.last)
            } else {
                merged += range
            }
        }
        return merged
    }

    private fun fold(text: String): String = buildString { text.forEach { append(foldChar(it)) } }

    private fun foldChar(c: Char): String = when {
        c in '\u200B'..'\u200D' || c == '\uFEFF' -> ""
        c.code < 0x80 -> c.lowercaseChar().toString()
        c in '০'..'৯' -> ('0' + (c - '০')).toString()
        Character.isSurrogate(c) -> c.toString()
        else -> Normalizer.normalize(c.toString(), Normalizer.Form.NFKC).lowercase()
    }
}
