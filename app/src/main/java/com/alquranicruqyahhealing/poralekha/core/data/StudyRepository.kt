package com.alquranicruqyahhealing.poralekha.core.data

import androidx.room.withTransaction
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySessionEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

/**
 * Everything the app remembers about studying: page history/progress, bookmarks, study time,
 * streak and exam attempts. URLs may be passed in any form; they are normalised (fragment
 * stripped) before use. Title, section and kind are filled from the catalog when left blank.
 */
interface StudyRepository {
    /** Call when a page is opened in the reader: bumps history (lastOpenedAt, openCount). */
    suspend fun recordPageOpened(url: String, title: String = "", sectionTitle: String = "", kind: String = "")

    /**
     * Saves reading progress of a page. [scrollPercent] (0..100) null keeps the stored value;
     * [addSeconds] is added to the page's total. This does NOT create study time for the day —
     * call [logSession] for that.
     */
    suspend fun updatePageProgress(url: String, scrollPercent: Int?, addSeconds: Int = 0)

    /** Marks a page as finished (or not). Works for pages never opened. */
    suspend fun setDone(url: String, done: Boolean, title: String = "", sectionTitle: String = "", kind: String = "")

    /** @return true when the page is bookmarked after the call. */
    suspend fun toggleBookmark(url: String, title: String = "", sectionTitle: String = "", kind: String = ""): Boolean

    fun isBookmarked(url: String): Flow<Boolean>
    fun bookmarks(): Flow<List<BookmarkEntity>>
    suspend fun removeBookmark(url: String)

    /** Most recently opened pages first. */
    fun recentPages(limit: Int = 20): Flow<List<PageStateEntity>>
    fun pageState(url: String): Flow<PageStateEntity?>
    fun allPageStates(): Flow<List<PageStateEntity>>
    suspend fun clearHistory()

    /**
     * Adds study time (it feeds the day's total, the charts and the streak). Ignored when
     * [seconds] <= 0. [startedAt] defaults to now minus [seconds]; the time counts for the local
     * day on which the period ended, whenever it is written.
     *
     * The same minutes never count twice: while the focus timer runs, the student usually reads or
     * practises in the app, which logs that time as well. Such time stays with the page or cards
     * and only the rest of the focus period is kept as [StudySource.TIMER], whichever of the two is
     * logged first.
     */
    suspend fun logSession(
        source: StudySource,
        seconds: Int,
        url: String? = null,
        title: String? = null,
        startedAt: Long? = null,
    )

    /** Seconds studied today; follows the clock's date at collection time. */
    fun todaySeconds(): Flow<Long>

    /** Seconds per local epoch day for the inclusive range; days without study are absent. */
    fun secondsByDate(fromDay: Long, toDay: Long): Flow<Map<Long, Long>>

    /** All-time seconds per source; sources without time are absent. */
    fun totalsBySource(): Flow<Map<StudySource, Long>>
    fun totalSeconds(): Flow<Long>
    fun streak(): Flow<Streak>

    /**
     * Stores the result of a finished test. Study time is not logged here (the reader already
     * logs the time spent on the page). @return the new attempt's id.
     */
    suspend fun recordExamAttempt(
        url: String,
        title: String,
        score: Double,
        total: Double,
        correct: Int? = null,
        wrong: Int? = null,
        skipped: Int? = null,
        durationSeconds: Int = 0,
        note: String = "",
    ): Long
}

class StudyRepositoryImpl(
    private val db: AppDatabase,
    private val clock: Clock,
    /** Catalog lookup used to fill a blank title / section / kind. */
    private val pageInfo: (String) -> CatalogPage? = { null },
) : StudyRepository {
    private val bookmarkDao = db.bookmarkDao()
    private val pageDao = db.pageStateDao()
    private val sessionDao = db.studySessionDao()
    private val examDao = db.examAttemptDao()

    override suspend fun recordPageOpened(url: String, title: String, sectionTitle: String, kind: String) {
        val key = SiteUrls.normalise(url)
        val now = clock.now()
        db.withTransaction {
            val base = pageDao.get(key) ?: newState(key, title, sectionTitle, kind)
            pageDao.upsert(
                base.copy(
                    title = title.ifBlank { base.title },
                    sectionTitle = sectionTitle.ifBlank { base.sectionTitle },
                    kind = kind.ifBlank { base.kind },
                    lastOpenedAt = now,
                    openCount = base.openCount + 1,
                ),
            )
        }
    }

    override suspend fun updatePageProgress(url: String, scrollPercent: Int?, addSeconds: Int) {
        val key = SiteUrls.normalise(url)
        val scroll = scrollPercent?.coerceIn(0, 100)
        val seconds = addSeconds.coerceAtLeast(0)
        db.withTransaction {
            if (pageDao.updateProgress(key, scroll, seconds) == 0) {
                pageDao.upsert(newState(key, "", "", "").copy(scrollPercent = scroll ?: 0, totalSeconds = seconds.toLong()))
            }
        }
    }

    override suspend fun setDone(url: String, done: Boolean, title: String, sectionTitle: String, kind: String) {
        val key = SiteUrls.normalise(url)
        val now = clock.now()
        db.withTransaction {
            val base = pageDao.get(key) ?: newState(key, title, sectionTitle, kind)
            pageDao.upsert(base.copy(done = done, doneAt = if (done) (base.doneAt ?: now) else null))
        }
    }

    override suspend fun toggleBookmark(url: String, title: String, sectionTitle: String, kind: String): Boolean {
        val key = SiteUrls.normalise(url)
        return db.withTransaction {
            if (bookmarkDao.delete(key) > 0) {
                false
            } else {
                val page = pageInfo(key)
                bookmarkDao.upsert(
                    BookmarkEntity(
                        url = key,
                        title = title.ifBlank { page?.name ?: key },
                        sectionTitle = sectionTitle.ifBlank { page?.sectionTitle.orEmpty() },
                        kind = kind.ifBlank { page?.kind.orEmpty() },
                        createdAt = clock.now(),
                    ),
                )
                true
            }
        }
    }

    override fun isBookmarked(url: String): Flow<Boolean> = bookmarkDao.observeIsBookmarked(SiteUrls.normalise(url))

    override fun bookmarks(): Flow<List<BookmarkEntity>> = bookmarkDao.observeAll()

    override suspend fun removeBookmark(url: String) {
        bookmarkDao.delete(SiteUrls.normalise(url))
    }

    override fun recentPages(limit: Int): Flow<List<PageStateEntity>> = pageDao.observeRecent(limit)

    override fun pageState(url: String): Flow<PageStateEntity?> = pageDao.observe(SiteUrls.normalise(url))

    override fun allPageStates(): Flow<List<PageStateEntity>> = pageDao.observeAll()

    override suspend fun clearHistory() = pageDao.clearHistory()

    override suspend fun logSession(source: StudySource, seconds: Int, url: String?, title: String?, startedAt: Long?) {
        if (seconds <= 0) return
        val session = StudySessionEntity(
            date = "",
            startedAt = startedAt ?: (clock.now() - seconds * 1000L),
            seconds = seconds,
            source = source,
            url = url?.let(SiteUrls::normalise),
            title = title,
        )
        db.withTransaction {
            val overlapping = sessionDao.overlapping(session.startedAt, session.endedAt)
            if (source == StudySource.TIMER) {
                val counted = overlapping.filter { it.source != StudySource.TIMER }
                remainder(session, counted).forEach { sessionDao.insert(it.dated()) }
            } else {
                for (focus in overlapping.filter { it.source == StudySource.TIMER }) {
                    sessionDao.delete(focus.id)
                    remainder(focus, listOf(session)).forEach { sessionDao.insert(it.dated()) }
                }
                sessionDao.insert(session.dated())
            }
        }
    }

    private val StudySessionEntity.endedAt: Long get() = startedAt + seconds * 1000L

    private fun StudySessionEntity.dated() = copy(date = Days.toKey(Days.epochDay(endedAt, clock.zone())))

    /** What is left of [session] outside [counted], as new rows; slivers of a few seconds are dropped. */
    private fun remainder(session: StudySessionEntity, counted: List<StudySessionEntity>): List<StudySessionEntity> {
        if (counted.isEmpty()) return listOf(session)
        val rest = ArrayList<StudySessionEntity>()
        fun keep(from: Long, to: Long) {
            val seconds = ((to - from) / 1000L).toInt()
            if (seconds >= MIN_REMAINDER_SECONDS) rest += session.copy(id = 0L, startedAt = from, seconds = seconds)
        }
        var from = session.startedAt
        for (other in counted.sortedBy { it.startedAt }) {
            keep(from, minOf(other.startedAt, session.endedAt))
            from = maxOf(from, other.endedAt)
        }
        keep(from, session.endedAt)
        return rest
    }

    override fun todaySeconds(): Flow<Long> = sessionDao.observeSecondsOn(clock.todayKey())

    override fun secondsByDate(fromDay: Long, toDay: Long): Flow<Map<Long, Long>> =
        sessionDao.observeSecondsByDate(Days.toKey(fromDay), Days.toKey(toDay)).map { rows ->
            buildMap { for (row in rows) Days.fromKey(row.date)?.let { put(it, row.seconds) } }
        }

    override fun totalsBySource(): Flow<Map<StudySource, Long>> =
        sessionDao.observeTotalsBySource().map { rows -> rows.associate { it.source to it.seconds } }

    override fun totalSeconds(): Flow<Long> = sessionDao.observeTotalSeconds()

    override fun streak(): Flow<Streak> =
        sessionDao.observeStudyDates()
            .map { dates -> StreakCalculator.calculate(dates.mapNotNull(Days::fromKey).toSet(), clock.today()) }
            .distinctUntilChanged()

    override suspend fun recordExamAttempt(
        url: String,
        title: String,
        score: Double,
        total: Double,
        correct: Int?,
        wrong: Int?,
        skipped: Int?,
        durationSeconds: Int,
        note: String,
    ): Long {
        val key = SiteUrls.normalise(url)
        return examDao.insert(
            ExamAttemptEntity(
                url = key,
                title = title.ifBlank { pageInfo(key)?.name ?: key },
                takenAt = clock.now(),
                score = score,
                total = total,
                correct = correct,
                wrong = wrong,
                skipped = skipped,
                durationSeconds = durationSeconds.coerceAtLeast(0),
                note = note,
            ),
        )
    }

    private companion object {
        const val MIN_REMAINDER_SECONDS = 5
    }

    private fun newState(key: String, title: String, sectionTitle: String, kind: String): PageStateEntity {
        val page = pageInfo(key)
        return PageStateEntity(
            url = key,
            title = title.ifBlank { page?.name ?: key },
            sectionTitle = sectionTitle.ifBlank { page?.sectionTitle.orEmpty() },
            kind = kind.ifBlank { page?.kind.orEmpty() },
        )
    }
}
