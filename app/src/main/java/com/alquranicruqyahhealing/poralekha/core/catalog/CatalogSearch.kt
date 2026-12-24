package com.alquranicruqyahhealing.poralekha.core.catalog

import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import java.text.Normalizer

/** Search over a catalog: every word of the query must appear in name, desc, kind or section. */
class CatalogSearch(catalog: Catalog) {
    private class Entry(val page: CatalogPage, val name: String, val all: String)

    private val entries: List<Entry> = catalog.pages.map { page ->
        val name = normalise(page.name)
        Entry(page, name, "$name ${normalise(page.desc)} ${normalise(page.kind)} ${normalise(page.sectionTitle)}")
    }

    /**
     * @param kinds keep only pages whose kind is one of these (empty = any)
     * @param types keep only pages of these content types (empty = any)
     * @param sectionId keep only pages of this section (null = any)
     * @return matches in catalog order, pages whose name matches first. A blank query returns
     * every page that passes the filters.
     */
    fun search(
        query: String,
        kinds: Set<String> = emptySet(),
        types: Set<ContentType> = emptySet(),
        sectionId: String? = null,
        limit: Int = Int.MAX_VALUE,
    ): List<CatalogPage> {
        val words = normalise(query).split(' ').filter { it.isNotEmpty() }
        val nameHits = ArrayList<CatalogPage>()
        val otherHits = ArrayList<CatalogPage>()
        for (entry in entries) {
            val page = entry.page
            if (kinds.isNotEmpty() && page.kind !in kinds) continue
            if (types.isNotEmpty() && page.type !in types) continue
            if (sectionId != null && page.sectionId != sectionId) continue
            if (words.isEmpty() || words.all { it in entry.name }) nameHits += page
            else if (words.all { it in entry.all }) otherHits += page
        }
        return (nameHits + otherHits).take(limit.coerceAtLeast(0))
    }

    companion object {
        private val ZERO_WIDTH = Regex("[\\u200B-\\u200D\\uFEFF]")
        private val SEPARATORS = Regex("[\\s·•|,;:()\\[\\]{}\"'“”‘’—–_/\\-]+")

        /**
         * Unicode NFKC (so য়/ড়/ঢ় typed either way match), lower-case, Bengali digits folded to
         * ASCII, zero-width joiners removed and punctuation collapsed to single spaces.
         */
        fun normalise(text: String): String {
            if (text.isEmpty()) return ""
            val nfkc = Normalizer.normalize(text, Normalizer.Form.NFKC)
            val folded = Bn.toAsciiDigits(ZERO_WIDTH.replace(nfkc, "")).lowercase()
            return SEPARATORS.replace(folded, " ").trim()
        }
    }
}
