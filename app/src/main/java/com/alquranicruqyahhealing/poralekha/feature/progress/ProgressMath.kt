package com.alquranicruqyahhealing.poralekha.feature.progress

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.util.Days
import kotlin.math.roundToInt

/** Study time of one local day (epoch day). */
data class DayBar(val day: Long, val seconds: Long)

/** A calendar month laid out in weeks; null cells pad the first and last week. */
data class MonthGrid(
    val year: Int,
    val month: Int,
    val firstDay: Long,
    val lastDay: Long,
    val weeks: List<List<Long?>>,
)

data class SourceShare(val source: StudySource, val seconds: Long, val percent: Int)

data class SectionProgress(
    val sectionId: String,
    val emoji: String,
    val title: String,
    val done: Int,
    val total: Int,
) {
    val fraction: Float get() = if (total <= 0) 0f else (done.toFloat() / total).coerceIn(0f, 1f)
}

data class ExamSummary(
    val count: Int = 0,
    /** Average percentage over every attempt; null without attempts. */
    val averagePercent: Double? = null,
    /** Percentages of the most recent attempts, oldest first. */
    val recentPercents: List<Double> = emptyList(),
    /** Later half minus earlier half of [recentPercents], in percentage points; null with fewer than two. */
    val delta: Double? = null,
)

/** Pure aggregation behind the progress dashboard. All days are local epoch days. */
object ProgressMath {
    /** The study week starts on Saturday, as school routines in Bangladesh do ([Days.dayOfWeek]: 0 = Sunday). */
    const val WEEK_START = 6
    const val EXAM_TREND_SIZE = 10

    /** First day of the week containing [day]. */
    fun weekStart(day: Long, firstDayOfWeek: Int = WEEK_START): Long =
        day - Math.floorMod(Days.dayOfWeek(day) - firstDayOfWeek, 7)

    /** One bar per day for the [days] days ending at [endDay] (inclusive), oldest first; gaps are zero. */
    fun dailyBars(secondsByDay: Map<Long, Long>, endDay: Long, days: Int): List<DayBar> {
        if (days <= 0) return emptyList()
        return (endDay - days + 1..endDay).map { DayBar(it, (secondsByDay[it] ?: 0L).coerceAtLeast(0L)) }
    }

    /** Seconds studied from [fromDay] to [toDay], both inclusive. */
    fun sumRange(secondsByDay: Map<Long, Long>, fromDay: Long, toDay: Long): Long =
        secondsByDay.entries.sumOf { (day, seconds) -> if (day in fromDay..toDay) seconds.coerceAtLeast(0L) else 0L }

    /** Whole percent of the daily goal reached (can exceed 100); 0 when there is no goal. */
    fun goalPercent(seconds: Long, goalMinutes: Int): Int {
        if (goalMinutes <= 0) return 0
        return (seconds.coerceAtLeast(0L) * 100 / (goalMinutes * 60L)).toInt()
    }

    /** How many of the given days reached the daily goal. */
    fun daysGoalMet(bars: List<DayBar>, goalMinutes: Int): Int =
        if (goalMinutes <= 0) 0 else bars.count { it.seconds >= goalMinutes * 60L }

    /** Mean seconds per day over the days that had any study; 0 when there were none. */
    fun averagePerActiveDay(bars: List<DayBar>): Long {
        val active = bars.filter { it.seconds > 0 }
        return if (active.isEmpty()) 0L else active.sumOf { it.seconds } / active.size
    }

    /** Month is 1..12. */
    fun monthGrid(year: Int, month: Int, firstDayOfWeek: Int = WEEK_START): MonthGrid {
        val first = Days.of(year, month, 1)
        val (nextYear, nextMonth) = shiftMonth(year, month, 1)
        val last = Days.of(nextYear, nextMonth, 1) - 1
        val cells = ArrayList<Long?>()
        repeat((first - weekStart(first, firstDayOfWeek)).toInt()) { cells.add(null) }
        for (day in first..last) cells.add(day)
        while (cells.size % 7 != 0) cells.add(null)
        return MonthGrid(year, month, first, last, cells.chunked(7))
    }

    /** Moves a (year, month) pair by [delta] months. */
    fun shiftMonth(year: Int, month: Int, delta: Int): Pair<Int, Int> {
        val index = year * 12L + (month - 1) + delta
        return Math.floorDiv(index, 12L).toInt() to (Math.floorMod(index, 12L).toInt() + 1)
    }

    /** Short weekday order for a calendar starting on [firstDayOfWeek]: indices into Bn.WEEKDAYS_SHORT. */
    fun weekdayOrder(firstDayOfWeek: Int = WEEK_START): List<Int> = (0 until 7).map { (firstDayOfWeek + it) % 7 }

    /**
     * Heat-map intensity 0..4 of a day: 0 nothing, 1 under half the goal, 2 half, 3 the goal,
     * 4 one and a half times the goal or more. Without a goal an hour counts as the goal.
     */
    fun heatLevel(seconds: Long, goalMinutes: Int): Int {
        if (seconds <= 0) return 0
        val goal = (if (goalMinutes > 0) goalMinutes else 60) * 60L
        return when {
            seconds * 2 < goal -> 1
            seconds < goal -> 2
            seconds * 2 < goal * 3 -> 3
            else -> 4
        }
    }

    /**
     * Every source in a fixed order with its share of the total. Percentages are whole numbers
     * that add up to exactly 100 (largest remainder), or all 0 when nothing was studied.
     */
    fun sourceShares(totals: Map<StudySource, Long>): List<SourceShare> {
        val order = listOf(StudySource.READING, StudySource.PRACTICE, StudySource.TIMER, StudySource.FLASHCARD)
        val seconds = order.map { (totals[it] ?: 0L).coerceAtLeast(0L) }
        val sum = seconds.sum()
        if (sum <= 0L) return order.map { SourceShare(it, 0L, 0) }
        val exact = seconds.map { it * 100.0 / sum }
        val percents = exact.map { it.toInt() }.toMutableList()
        val byRemainder = exact.indices.sortedByDescending { exact[it] - percents[it] }
        repeat(100 - percents.sum()) { i -> percents[byRemainder[i % byRemainder.size]]++ }
        return order.indices.map { SourceShare(order[it], seconds[it], percents[it]) }
    }

    /**
     * Pages marked done per catalog section, in catalog order. [doneUrls] holds page keys
     * (normalised URLs); pages outside the catalog are ignored here.
     */
    fun sectionProgress(catalog: Catalog, doneUrls: Set<String>): List<SectionProgress> =
        catalog.sections.map { section ->
            SectionProgress(
                sectionId = section.id,
                emoji = section.emoji,
                title = section.title,
                done = section.pages.count { SiteUrls.normalise(it.url) in doneUrls },
                total = section.pages.size,
            )
        }

    /** Sections with something finished first (fullest first), then the untouched ones in catalog order. */
    fun startedFirst(sections: List<SectionProgress>): List<SectionProgress> =
        sections.filter { it.done > 0 }.sortedByDescending { it.fraction } + sections.filter { it.done == 0 }

    fun examPercent(attempt: ExamAttemptEntity): Double =
        if (attempt.total <= 0.0) 0.0 else (attempt.score / attempt.total * 100.0).coerceIn(-100.0, 100.0)

    fun examSummary(attempts: List<ExamAttemptEntity>, trendSize: Int = EXAM_TREND_SIZE): ExamSummary {
        if (attempts.isEmpty()) return ExamSummary()
        val chronological = attempts.sortedWith(compareBy<ExamAttemptEntity> { it.takenAt }.thenBy { it.id })
        val recent = chronological.takeLast(trendSize).map(::examPercent)
        val half = recent.size / 2
        return ExamSummary(
            count = attempts.size,
            averagePercent = attempts.map(::examPercent).average(),
            recentPercents = recent,
            delta = if (half == 0) null else recent.takeLast(half).average() - recent.take(half).average(),
        )
    }

    /** Rounded whole percent for display. */
    fun round(percent: Double): Int = percent.roundToInt()
}
