package com.alquranicruqyahhealing.poralekha.feature.practice

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage

enum class TestStatus(val label: String) {
    NOT_STARTED("শুরু করোনি"),
    OPENED("খুলেছ, শেষ হয়নি"),
    DONE("শেষ"),
}

/** One practice page of the catalog with everything the hub shows about it. */
data class PracticeItem(
    val page: CatalogPage,
    /** The key of the page in the database (normalised URL). */
    val url: String,
    val group: PracticeGroup,
    val subject: PracticeSubject,
    val status: TestStatus,
    val attemptCount: Int = 0,
    val bestPercent: Double? = null,
    val lastPercent: Double? = null,
    val lastAttemptAt: Long? = null,
)

enum class SuggestionReason {
    /** The next unfinished test of the section the student has spent the most time in. */
    MOST_STUDIED,

    /** The next unfinished test for the exam named in the settings. */
    EXAM_TRACK,

    /** Nothing studied yet: the first test of the catalog. */
    START_HERE,

    /** Everything is finished: retry the weakest result. */
    RETRY_WEAKEST,
}

data class Suggestion(val item: PracticeItem, val reason: SuggestionReason)

/** A test whose latest result is low — worth another go. */
data class WeakSpot(
    val url: String,
    val title: String,
    val lastPercent: Double,
    val bestPercent: Double,
    val attemptCount: Int,
    val lastAttemptAt: Long,
)

/** Pure planning logic of the practice hub: statuses, today's suggestion and weak spots. */
object PracticePlanner {
    /** Latest results under this percentage are listed as weak spots. */
    const val WEAK_BELOW = 60.0
    const val WEAK_LIMIT = 5

    /** Every practice page of [catalog], in catalog order, with its status and scores. */
    fun buildItems(
        catalog: Catalog,
        states: Map<String, PageStateEntity>,
        attemptsByUrl: Map<String, List<ExamAttemptEntity>>,
    ): List<PracticeItem> = catalog.pages.mapNotNull { page ->
        val group = PracticeCatalog.groupOf(page) ?: return@mapNotNull null
        val url = SiteUrls.normalise(page.url)
        val stats = ExamMath.stats(attemptsByUrl[url].orEmpty())
        PracticeItem(
            page = page,
            url = url,
            group = group,
            subject = PracticeCatalog.subjectOf(page),
            status = statusOf(states[url], stats != null),
            attemptCount = stats?.count ?: 0,
            bestPercent = stats?.best,
            lastPercent = stats?.last,
            lastAttemptAt = stats?.lastTakenAt,
        )
    }

    fun statusOf(state: PageStateEntity?, hasAttempts: Boolean): TestStatus = when {
        hasAttempts || state?.done == true -> TestStatus.DONE
        state != null && (state.lastOpenedAt > 0 || state.openCount > 0 || state.totalSeconds > 0 || state.scrollPercent > 0) ->
            TestStatus.OPENED
        else -> TestStatus.NOT_STARTED
    }

    /**
     * Seconds spent per catalog section, from the per-page totals. Pages reached through a hub
     * are not in the catalog; they count for the section named by their top-level directory.
     */
    fun secondsBySection(catalog: Catalog, states: Collection<PageStateEntity>): Map<String, Long> {
        val totals = HashMap<String, Long>()
        for (state in states) {
            if (state.totalSeconds <= 0) continue
            val sectionId = catalog.pageByUrl(state.url)?.sectionId
                ?: SiteUrls.toHref(state.url)?.substringBefore('/', missingDelimiterValue = "")?.takeIf { it.isNotEmpty() }
                ?: continue
            totals[sectionId] = (totals[sectionId] ?: 0L) + state.totalSeconds
        }
        return totals
    }

    /**
     * Today's suggestion. Deterministic: the same inputs always give the same test.
     *
     * 1. the first unfinished item of the most-studied section, then the next most studied…;
     * 2. else the first unfinished item of the sections matching the student's exam;
     * 3. else the first unfinished item of the catalog;
     * 4. else (everything finished) the item with the lowest latest score.
     *
     * @param items in catalog order
     */
    fun suggest(
        items: List<PracticeItem>,
        secondsBySection: Map<String, Long>,
        examTrackSections: List<String> = emptyList(),
    ): Suggestion? {
        if (items.isEmpty()) return null
        val pending = items.filter { it.status != TestStatus.DONE }
        val firstPendingBySection = LinkedHashMap<String, PracticeItem>()
        for (item in pending) firstPendingBySection.getOrPut(item.page.sectionId) { item }

        val sectionOrder = items.map { it.page.sectionId }.distinct()
        val studied = sectionOrder
            .filter { (secondsBySection[it] ?: 0L) > 0L }
            .sortedByDescending { secondsBySection.getValue(it) } // stable: ties keep catalog order
        for (sectionId in studied) {
            firstPendingBySection[sectionId]?.let { return Suggestion(it, SuggestionReason.MOST_STUDIED) }
        }
        for (sectionId in examTrackSections) {
            firstPendingBySection[sectionId]?.let { return Suggestion(it, SuggestionReason.EXAM_TRACK) }
        }
        pending.firstOrNull()?.let { return Suggestion(it, SuggestionReason.START_HERE) }

        return items.filter { it.lastPercent != null }
            .minByOrNull { it.lastPercent!! } // first minimum wins: catalog order breaks ties
            ?.let { Suggestion(it, SuggestionReason.RETRY_WEAKEST) }
    }

    /**
     * Tests whose most recent result is below [below] percent, weakest first. Built from the
     * attempts themselves, so tests opened through a hub (not in the catalog) are included.
     */
    fun weakSpots(
        attempts: List<ExamAttemptEntity>,
        below: Double = WEAK_BELOW,
        limit: Int = WEAK_LIMIT,
    ): List<WeakSpot> = attempts.groupBy { it.url }
        .mapNotNull { (url, list) ->
            val stats = ExamMath.stats(list) ?: return@mapNotNull null
            if (stats.last >= below) return@mapNotNull null
            val latest = list.maxWith(compareBy<ExamAttemptEntity> { it.takenAt }.thenBy { it.id })
            WeakSpot(url, latest.title, stats.last, stats.best, stats.count, stats.lastTakenAt)
        }
        .sortedWith(compareBy<WeakSpot> { it.lastPercent }.thenByDescending { it.lastAttemptAt }.thenBy { it.url })
        .take(limit)
}
