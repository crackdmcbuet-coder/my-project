package com.alquranicruqyahhealing.poralekha.core.model

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** What a catalog page is, derived from its kind / href / name by [ContentClassifier]. */
enum class ContentType(val label: String) {
    READING("পড়া"),
    TEST("টেস্ট"),
    FLASHCARD("ফ্ল্যাশকার্ড"),
    MINDMAP("মাইন্ডম্যাপ"),
    DRILL("ড্রিল"),
    HUB("হাব"),
    PDF("PDF"),
    OTHER("অন্যান্য");

    /** Pages a student practises with (shown under the অনুশীলন tab). */
    val isPractice: Boolean get() = this == TEST || this == DRILL || this == FLASHCARD
}

/** One link of the site catalog. [href] is relative to the site root and is the page's id. */
data class CatalogPage(
    val href: String,
    val url: String,
    val name: String,
    val kind: String,
    val desc: String,
    val sizeLabel: String,
    val sectionId: String,
    val sectionTitle: String,
    val type: ContentType,
) {
    val id: String get() = href
    val isPractice: Boolean get() = type.isPractice

    /** Size parsed from [sizeLabel] ("১.৩ MB", "৮ KB"); null when the site gave none. */
    val approxBytes: Long? get() = parseSizeLabel(sizeLabel)
}

data class CatalogSection(
    val id: String,
    val emoji: String,
    val title: String,
    val note: String,
    val pages: List<CatalogPage>,
)

data class KindCount(val kind: String, val count: Int)

data class Catalog(
    val source: String,
    val sections: List<CatalogSection>,
    /** Epoch millis when a refreshed copy was saved; 0 for the catalog bundled with the app. */
    val savedAt: Long = 0L,
) {
    val pages: List<CatalogPage> by lazy { sections.flatMap { it.pages } }
    val pageCount: Int get() = pages.size
    val isEmpty: Boolean get() = sections.isEmpty()

    private val byHref: Map<String, CatalogPage> by lazy { pages.associateBy { it.href } }
    private val bySectionId: Map<String, CatalogSection> by lazy { sections.associateBy { it.id } }

    /** Distinct kinds, most frequent first. */
    val kinds: List<KindCount> by lazy {
        pages.filter { it.kind.isNotBlank() }
            .groupingBy { it.kind }.eachCount()
            .map { KindCount(it.key, it.value) }
            .sortedWith(compareByDescending<KindCount> { it.count }.thenBy { it.kind })
    }

    fun section(id: String): CatalogSection? = bySectionId[id]

    fun pageByHref(href: String): CatalogPage? = byHref[href.removePrefix("./").removePrefix("/")]

    /** Looks a page up by absolute URL; fragment and query are ignored. */
    fun pageByUrl(url: String): CatalogPage? = SiteUrls.toHref(url)?.let { byHref[it] }

    companion object {
        val EMPTY = Catalog(source = "", sections = emptyList())
    }
}

private val SIZE_REGEX = Regex("""([0-9]+(?:\.[0-9]+)?)\s*(KB|MB|GB|B)""", RegexOption.IGNORE_CASE)

internal fun parseSizeLabel(label: String): Long? {
    val match = SIZE_REGEX.find(Bn.toAsciiDigits(label)) ?: return null
    val value = match.groupValues[1].toDoubleOrNull() ?: return null
    val factor = when (match.groupValues[2].uppercase()) {
        "GB" -> 1_073_741_824.0
        "MB" -> 1_048_576.0
        "KB" -> 1024.0
        else -> 1.0
    }
    return (value * factor).toLong()
}

/** Pure classification of a catalog link. Kind is the strongest signal, then href, then name. */
object ContentClassifier {
    private val HUB_KINDS = listOf("হাব", "রুটিন", "ড্যাশবোর্ড")
    private val TEST_KINDS = listOf("টেস্ট", "পরীক্ষা", "ফাইনাল", "বিগত প্রশ্ন", "এক্সাম", "মক", "কুইজ")
    private val TEST_HREF_PARTS = listOf("model-test", "modeltest", "-exam", "exam/", "/pyq-", "quiz")
    private val TEST_NAME_PARTS = listOf("মডেল টেস্ট", "paper final", "মক এক্সাম")

    fun classify(kind: String, href: String, name: String): ContentType {
        val k = kind.trim().lowercase()
        val path = href.substringBefore('#').substringBefore('?').lowercase()
        val n = name.lowercase()
        val file = path.substringAfterLast('/')
        return when {
            path.endsWith(".pdf") -> ContentType.PDF
            path.isNotEmpty() && !path.endsWith(".html") && !path.endsWith(".htm") &&
                !path.endsWith("/") && '.' in file -> ContentType.OTHER
            HUB_KINDS.any { it in k } -> ContentType.HUB
            "ফ্ল্যাশকার্ড" in k || "flashcard" in k || "flashcard" in file -> ContentType.FLASHCARD
            "মাইন্ডম্যাপ" in k || "মাইন্ড-ম্যাপ" in k || "মাইন্ড ম্যাপ" in k ||
                "mindmap" in file || "mind-map" in file -> ContentType.MINDMAP
            "ড্রিল" in k || file.endsWith("-drill.html") || file == "drill.html" -> ContentType.DRILL
            TEST_KINDS.any { it in k } -> ContentType.TEST
            TEST_HREF_PARTS.any { it in path } -> ContentType.TEST
            TEST_NAME_PARTS.any { it in n } -> ContentType.TEST
            file == "hub.html" || file.endsWith("-hub.html") -> ContentType.HUB
            else -> ContentType.READING
        }
    }
}
