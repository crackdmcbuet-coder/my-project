package com.alquranicruqyahhealing.poralekha.core.catalog

import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.model.ContentClassifier
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/** Raw catalog as written in assets/catalog.json and in the refreshed copy. */
@Serializable
data class RawCatalog(
    val source: String = "",
    val savedAt: Long = 0L,
    val sections: List<RawSection> = emptyList(),
)

@Serializable
data class RawSection(
    val emoji: String = "",
    val title: String = "",
    val note: String = "",
    val pages: List<RawPage> = emptyList(),
)

@Serializable
data class RawPage(
    val href: String,
    val kind: String = "",
    val name: String = "",
    val desc: String = "",
    val size: String = "",
)

/** Turns raw catalog data into the [Catalog] model (ids, absolute URLs, content types) and back. */
object CatalogCodec {
    private val json = Json { ignoreUnknownKeys = true }

    fun decode(text: String): Catalog = build(json.decodeFromString(RawCatalog.serializer(), text))

    fun encode(catalog: Catalog, savedAt: Long = catalog.savedAt): String =
        json.encodeToString(RawCatalog.serializer(), toRaw(catalog, savedAt))

    fun build(raw: RawCatalog): Catalog {
        val usedIds = HashSet<String>()
        val seenHrefs = HashSet<String>()
        val sections = raw.sections.mapNotNull { section ->
            val pages = section.pages
                .map { it.copy(href = it.href.trim().removePrefix("./").trimStart('/')) }
                .filter { it.href.isNotEmpty() && seenHrefs.add(it.href) }
            if (pages.isEmpty()) return@mapNotNull null
            val id = uniqueId(sectionIdFor(pages.first().href), usedIds)
            val title = section.title.trim()
            CatalogSection(
                id = id,
                emoji = section.emoji.trim(),
                title = title,
                note = section.note.trim(),
                pages = pages.map { page ->
                    val name = page.name.trim().ifEmpty { page.href }
                    CatalogPage(
                        href = page.href,
                        url = SiteUrls.resolve(page.href),
                        name = name,
                        kind = page.kind.trim(),
                        desc = page.desc.trim(),
                        sizeLabel = page.size.trim(),
                        sectionId = id,
                        sectionTitle = title,
                        type = ContentClassifier.classify(page.kind, page.href, name),
                    )
                },
            )
        }
        return Catalog(source = raw.source.ifBlank { SiteUrls.SITE_URL }, sections = sections, savedAt = raw.savedAt)
    }

    fun toRaw(catalog: Catalog, savedAt: Long = catalog.savedAt): RawCatalog = RawCatalog(
        source = catalog.source,
        savedAt = savedAt,
        sections = catalog.sections.map { s ->
            RawSection(s.emoji, s.title, s.note, s.pages.map { RawPage(it.href, it.kind, it.name, it.desc, it.sizeLabel) })
        },
    )

    /** A section's id is the top-level directory of its first page ("class8-admission"). */
    private fun sectionIdFor(firstHref: String): String =
        if ('/' in firstHref) firstHref.substringBefore('/') else "root"

    private fun uniqueId(base: String, used: MutableSet<String>): String {
        var id = base
        var n = 2
        while (!used.add(id)) id = "$base-${n++}"
        return id
    }
}
