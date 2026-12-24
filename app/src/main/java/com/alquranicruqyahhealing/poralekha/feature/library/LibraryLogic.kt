package com.alquranicruqyahhealing.poralekha.feature.library

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.model.ContentClassifier
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.model.KindCount
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.ui.components.PageBadges
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

/** The key under which the database stores a catalog page (see [SiteUrls.normalise]). */
val CatalogPage.key: String get() = SiteUrls.normalise(url)

/**
 * Everything the app remembers about pages, as sets of normalised URLs, so a list of catalog
 * pages can be decorated without one database query per row.
 */
data class PageMarks(
    val done: Set<String> = emptySet(),
    val bookmarked: Set<String> = emptySet(),
    val downloaded: Set<String> = emptySet(),
    /** Queued or running downloads. */
    val downloading: Set<String> = emptySet(),
    /** Reading position 1..100 of pages that were scrolled. */
    val scroll: Map<String, Int> = emptyMap(),
) {
    fun isDone(page: CatalogPage): Boolean = page.key in done
    fun isBookmarked(page: CatalogPage): Boolean = page.key in bookmarked
    fun isDownloaded(page: CatalogPage): Boolean = page.key in downloaded
    fun isDownloading(page: CatalogPage): Boolean = page.key in downloading

    fun badges(page: CatalogPage): PageBadges = badges(page.key)

    fun badges(key: String): PageBadges = PageBadges(
        bookmarked = key in bookmarked,
        done = key in done,
        downloaded = key in downloaded,
        scrollPercent = scroll[key] ?: 0,
    )

    companion object {
        val NONE = PageMarks()

        fun from(
            states: List<PageStateEntity>,
            bookmarks: List<BookmarkEntity>,
            downloads: List<DownloadInfo>,
        ): PageMarks = PageMarks(
            done = states.filter { it.done }.mapTo(HashSet()) { it.url },
            bookmarked = bookmarks.mapTo(HashSet()) { it.url },
            downloaded = downloads.filter { it.status == DownloadStatus.DONE }
                .mapTo(HashSet()) { SiteUrls.normalise(it.url) },
            downloading = downloads.filter { it.status == DownloadStatus.QUEUED || it.status == DownloadStatus.RUNNING }
                .mapTo(HashSet()) { SiteUrls.normalise(it.url) },
            scroll = states.filter { it.scrollPercent > 0 }.associate { it.url to it.scrollPercent },
        )
    }
}

/** Live [PageMarks] from the study data and the offline manager. */
fun observePageMarks(study: StudyRepository, offline: OfflineManager): Flow<PageMarks> =
    combine(study.allPageStates(), study.bookmarks(), offline.observeAll()) { states, bookmarks, downloads ->
        PageMarks.from(states, bookmarks, downloads)
    }

data class TypeCount(val type: ContentType, val count: Int)

/**
 * One section as the library lists it. [display] is the section narrowed to the pages that pass
 * the content-type filter (with a note saying so); [done] counts finished pages among them.
 */
data class SectionSummary(
    val section: CatalogSection,
    val display: CatalogSection,
    val done: Int,
) {
    val id: String get() = section.id
    val total: Int get() = display.pages.size
    val fraction: Float get() = if (total == 0) 0f else (done.toFloat() / total).coerceIn(0f, 1f)
}

enum class SectionSort(val label: String) {
    DEFAULT("সাইটের ক্রমে"),
    NOT_DONE_FIRST("বাকিগুলো আগে"),
}

/** Pure list logic of the library and section screens. */
object LibraryLogic {
    /** Content types that exist in the catalog, in enum order, with their page counts. */
    fun typeCounts(pages: List<CatalogPage>): List<TypeCount> {
        val counts = pages.groupingBy { it.type }.eachCount()
        return ContentType.entries.mapNotNull { type -> counts[type]?.let { TypeCount(type, it) } }
    }

    /**
     * The sections to list. With a [type] filter only sections holding such pages are kept and
     * the counts are about those pages only.
     */
    fun summaries(catalog: Catalog, type: ContentType?, done: Set<String>): List<SectionSummary> =
        catalog.sections.mapNotNull { section ->
            val pages = if (type == null) section.pages else section.pages.filter { it.type == type }
            if (pages.isEmpty()) return@mapNotNull null
            val display = if (type == null) section
            else section.copy(pages = pages, note = "${Bn.count(pages.size, type.label)} · মোট ${Bn.num(section.pages.size)}")
            SectionSummary(section = section, display = display, done = pages.count { it.key in done })
        }

    /** Finished catalog pages per section id (sections without any are absent). */
    fun doneBySection(catalog: Catalog, done: Set<String>): Map<String, Int> {
        if (done.isEmpty()) return emptyMap()
        val result = HashMap<String, Int>()
        for (page in catalog.pages) if (page.key in done) result[page.sectionId] = (result[page.sectionId] ?: 0) + 1
        return result
    }

    /** Kinds of [pages], most frequent first; ties keep the order of first appearance. */
    fun kindCounts(pages: List<CatalogPage>): List<KindCount> {
        val counts = LinkedHashMap<String, Int>()
        for (page in pages) if (page.kind.isNotBlank()) counts[page.kind] = (counts[page.kind] ?: 0) + 1
        return counts.map { KindCount(it.key, it.value) }.sortedByDescending { it.count }
    }

    /** The pages a section screen shows for its filters, in the chosen order. */
    fun sectionPages(
        pages: List<CatalogPage>,
        type: ContentType?,
        kind: String?,
        sort: SectionSort,
        done: Set<String>,
    ): List<CatalogPage> {
        val filtered = pages.filter { (type == null || it.type == type) && (kind == null || it.kind == kind) }
        return when (sort) {
            SectionSort.DEFAULT -> filtered
            // sortedBy is stable: inside each group the site's order is kept.
            SectionSort.NOT_DONE_FIRST -> filtered.sortedBy { it.key in done }
        }
    }

    /** The first part of a section note ("২১০টি পেজ · ৭৮.১ MB" → "২১০টি পেজ"), or the catalog count. */
    fun pageCountLabel(section: CatalogSection): String =
        section.note.substringBefore('·').trim().ifEmpty { Bn.count(section.pages.size, "পেজ") }

    /** Content type of a stored page (bookmark, history) that may no longer be in the catalog. */
    fun typeOf(catalog: Catalog, url: String, kind: String, title: String): ContentType =
        catalog.pageByUrl(url)?.type ?: ContentClassifier.classify(kind, SiteUrls.toHref(url).orEmpty(), title)
}

/**
 * The section route carries one string. The library adds its content-type filter to it
 * ("gk?type=TEST") so the section screen opens already filtered; a plain section id still works.
 */
object SectionArgs {
    private const val TYPE = "?type="

    fun encode(sectionId: String, type: ContentType?): String =
        if (type == null) sectionId else sectionId + TYPE + type.name

    fun sectionId(raw: String): String = raw.substringBefore('?')

    fun type(raw: String): ContentType? {
        val name = raw.substringAfter(TYPE, "")
        return ContentType.entries.firstOrNull { it.name == name }
    }
}
