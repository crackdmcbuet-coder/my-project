package com.alquranicruqyahhealing.poralekha.core.catalog

import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import org.jsoup.Jsoup

class CatalogParseException(message: String) : Exception(message)

/**
 * Parses the site's home page (the catalog) into a [Catalog].
 *
 * Expected structure: `section.subject > h2 (span.emoji, title text, span.note)` followed by
 * `a.page[href][data-kind]` links holding `span.name`, `span.kind`, `span.size`, `span.desc`.
 */
class CatalogParser {
    /**
     * @throws CatalogParseException when the HTML is not the catalog (for example the Vercel
     * checkpoint interstitial), so a bad download can never replace a good catalog.
     */
    fun parse(html: String, source: String = SiteUrls.SITE_URL): Catalog {
        val doc = Jsoup.parse(html, source)
        val sections = doc.select("section.subject").map { section ->
            val heading = section.selectFirst("h2")
            RawSection(
                emoji = heading?.selectFirst(".emoji")?.text().orEmpty(),
                title = heading?.ownText().orEmpty().trim(),
                note = heading?.selectFirst(".note")?.text().orEmpty(),
                pages = section.select("a.page[href]").mapNotNull { a ->
                    val href = relativeHref(a.attr("href")) ?: return@mapNotNull null
                    RawPage(
                        href = href,
                        kind = a.attr("data-kind").ifBlank { a.selectFirst(".kind")?.text().orEmpty() },
                        name = a.selectFirst(".name")?.text().orEmpty(),
                        desc = a.selectFirst(".desc")?.text().orEmpty(),
                        size = a.selectFirst(".size")?.text().orEmpty(),
                    )
                },
            )
        }
        val catalog = CatalogCodec.build(RawCatalog(source = source, sections = sections))
        if (catalog.sections.isEmpty() || catalog.pageCount == 0) {
            throw CatalogParseException("No catalog sections found in the page")
        }
        return catalog
    }

    /** Site-relative href, or null for links that leave the site or are not pages. */
    private fun relativeHref(raw: String): String? {
        val href = raw.trim()
        if (href.isEmpty() || href.startsWith("#")) return null
        val lower = href.lowercase()
        if (lower.startsWith("javascript:") || lower.startsWith("mailto:") || lower.startsWith("tel:")) return null
        if ("://" in href || href.startsWith("//")) {
            val absolute = SiteUrls.resolve(href)
            return SiteUrls.toHref(absolute)?.takeIf { it.isNotEmpty() }
        }
        return href.substringBefore('#').removePrefix("./").trimStart('/').takeIf { it.isNotEmpty() }
    }
}
