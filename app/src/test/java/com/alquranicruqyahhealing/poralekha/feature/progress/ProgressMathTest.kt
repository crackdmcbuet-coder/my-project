package com.alquranicruqyahhealing.poralekha.feature.progress

import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogCodec
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.io.File
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.temporal.TemporalAdjusters
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressMathTest {
    private fun day(y: Int, m: Int, d: Int) = Days.of(y, m, d)

    @Test
    fun `the week starts on Saturday`() {
        // 24 December 2026 is a Thursday; the Saturday before it is the 19th.
        assertEquals(day(2026, 12, 19), ProgressMath.weekStart(day(2026, 12, 24)))
        assertEquals(day(2026, 12, 19), ProgressMath.weekStart(day(2026, 12, 19))) // a Saturday is its own start
        assertEquals(day(2026, 12, 19), ProgressMath.weekStart(day(2026, 12, 25))) // Friday ends the week
        assertEquals(day(2026, 12, 26), ProgressMath.weekStart(day(2026, 12, 26)))
        // Across a year boundary: 1 January 2027 is a Friday.
        assertEquals(day(2026, 12, 26), ProgressMath.weekStart(day(2027, 1, 1)))
        // Other first days work too (0 = Sunday, 1 = Monday).
        assertEquals(day(2026, 12, 20), ProgressMath.weekStart(day(2026, 12, 24), firstDayOfWeek = 0))
        assertEquals(day(2026, 12, 21), ProgressMath.weekStart(day(2026, 12, 24), firstDayOfWeek = 1))
    }

    @Test
    fun `week start agrees with java time for two years of days`() {
        var date = LocalDate.of(2026, 1, 1)
        repeat(730) {
            val expected = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.SATURDAY)).toEpochDay()
            assertEquals(date.toString(), expected, ProgressMath.weekStart(date.toEpochDay()))
            date = date.plusDays(1)
        }
    }

    @Test
    fun `daily bars cover every day of the range, oldest first, with zeros for gaps`() {
        val today = day(2026, 12, 24)
        val byDay = mapOf(today to 1_800L, today - 2 to 600L, today - 7 to 999L, today + 1 to 50L)
        val bars = ProgressMath.dailyBars(byDay, today, 7)

        assertEquals((today - 6..today).toList(), bars.map { it.day })
        assertEquals(listOf(0L, 0L, 0L, 0L, 600L, 0L, 1_800L), bars.map { it.seconds })
        assertEquals(30, ProgressMath.dailyBars(byDay, today, 30).size)
        assertEquals(999L, ProgressMath.dailyBars(byDay, today, 30).first { it.day == today - 7 }.seconds)
        assertTrue(ProgressMath.dailyBars(byDay, today, 0).isEmpty())
    }

    @Test
    fun `range sums are inclusive on both ends`() {
        val today = day(2026, 12, 24)
        val byDay = mapOf(today to 100L, today - 1 to 20L, today - 5 to 3L, today - 6 to 1_000L)
        assertEquals(123L, ProgressMath.sumRange(byDay, today - 5, today))
        assertEquals(100L, ProgressMath.sumRange(byDay, today, today))
        assertEquals(0L, ProgressMath.sumRange(byDay, today + 1, today + 9))
        // This week (Saturday the 19th to Thursday the 24th) leaves out Friday the 18th.
        assertEquals(123L, ProgressMath.sumRange(byDay, ProgressMath.weekStart(today), today))
    }

    @Test
    fun `goal percentage and goal days`() {
        assertEquals(0, ProgressMath.goalPercent(0, 60))
        assertEquals(75, ProgressMath.goalPercent(45 * 60, 60))
        assertEquals(99, ProgressMath.goalPercent(3_599, 60)) // never rounds up to done
        assertEquals(100, ProgressMath.goalPercent(3_600, 60))
        assertEquals(250, ProgressMath.goalPercent(150 * 60, 60))
        assertEquals(0, ProgressMath.goalPercent(500, 0))

        val bars = listOf(DayBar(1, 3_600), DayBar(2, 3_599), DayBar(3, 0), DayBar(4, 7_200))
        assertEquals(2, ProgressMath.daysGoalMet(bars, 60))
        assertEquals(0, ProgressMath.daysGoalMet(bars, 0))
        assertEquals((3_600L + 3_599 + 7_200) / 3, ProgressMath.averagePerActiveDay(bars))
        assertEquals(0L, ProgressMath.averagePerActiveDay(listOf(DayBar(1, 0))))
    }

    @Test
    fun `the month grid pads the first and last week`() {
        // December 2026 starts on a Tuesday: Saturday, Sunday and Monday are blank.
        val december = ProgressMath.monthGrid(2026, 12)
        assertEquals(day(2026, 12, 1), december.firstDay)
        assertEquals(day(2026, 12, 31), december.lastDay)
        assertEquals(5, december.weeks.size)
        assertTrue(december.weeks.all { it.size == 7 })
        assertEquals(listOf(null, null, null, day(2026, 12, 1)), december.weeks[0].take(4))
        assertEquals(day(2026, 12, 5), december.weeks[1][0]) // the first Saturday
        assertEquals(day(2026, 12, 31), december.weeks[4][5]) // a Thursday
        assertNull(december.weeks[4][6])
        assertEquals((day(2026, 12, 1)..day(2026, 12, 31)).toList(), december.weeks.flatten().filterNotNull())

        // February 2026 starts on a Sunday and has 28 days; with a Sunday start it fills four full weeks.
        val february = ProgressMath.monthGrid(2026, 2, firstDayOfWeek = 0)
        assertEquals(4, february.weeks.size)
        assertTrue(february.weeks.flatten().none { it == null })
        // A leap February.
        assertEquals(29, ProgressMath.monthGrid(2028, 2).weeks.flatten().count { it != null })
    }

    @Test
    fun `month grids agree with java time for six years of months`() {
        var month = YearMonth.of(2024, 1)
        repeat(72) {
            val grid = ProgressMath.monthGrid(month.year, month.monthValue)
            val days = grid.weeks.flatten()
            assertEquals(month.toString(), month.lengthOfMonth(), days.count { it != null })
            assertEquals(month.atDay(1).toEpochDay(), grid.firstDay)
            assertEquals(month.atEndOfMonth().toEpochDay(), grid.lastDay)
            // Column 0 is always a Saturday.
            grid.weeks.mapNotNull { it[0] }.forEach { assertEquals(DayOfWeek.SATURDAY, LocalDate.ofEpochDay(it).dayOfWeek) }
            month = month.plusMonths(1)
        }
    }

    @Test
    fun `months shift across year boundaries`() {
        assertEquals(2027 to 1, ProgressMath.shiftMonth(2026, 12, 1))
        assertEquals(2026 to 12, ProgressMath.shiftMonth(2027, 1, -1))
        assertEquals(2026 to 6, ProgressMath.shiftMonth(2026, 6, 0))
        assertEquals(2025 to 11, ProgressMath.shiftMonth(2026, 12, -13))
        assertEquals(2028 to 3, ProgressMath.shiftMonth(2026, 12, 15))
        assertEquals(listOf(6, 0, 1, 2, 3, 4, 5), ProgressMath.weekdayOrder())
        assertEquals(listOf(0, 1, 2, 3, 4, 5, 6), ProgressMath.weekdayOrder(0))
    }

    @Test
    fun `heat levels are relative to the daily goal`() {
        assertEquals(0, ProgressMath.heatLevel(0, 60))
        assertEquals(1, ProgressMath.heatLevel(60, 60))
        assertEquals(1, ProgressMath.heatLevel(29 * 60 + 59, 60))
        assertEquals(2, ProgressMath.heatLevel(30 * 60, 60))
        assertEquals(2, ProgressMath.heatLevel(59 * 60, 60))
        assertEquals(3, ProgressMath.heatLevel(60 * 60, 60))
        assertEquals(3, ProgressMath.heatLevel(89 * 60, 60))
        assertEquals(4, ProgressMath.heatLevel(90 * 60, 60))
        // A bigger goal makes the same hour count for less; no goal behaves like one hour.
        assertEquals(2, ProgressMath.heatLevel(60 * 60, 120))
        assertEquals(3, ProgressMath.heatLevel(60 * 60, 0))
    }

    @Test
    fun `source shares always add up to one hundred`() {
        val shares = ProgressMath.sourceShares(
            mapOf(StudySource.READING to 1L, StudySource.PRACTICE to 1L, StudySource.TIMER to 1L),
        )
        assertEquals(
            listOf(StudySource.READING, StudySource.PRACTICE, StudySource.TIMER, StudySource.FLASHCARD),
            shares.map { it.source },
        )
        assertEquals(100, shares.sumOf { it.percent })
        assertEquals(listOf(34, 33, 33, 0), shares.map { it.percent })

        val real = ProgressMath.sourceShares(
            mapOf(StudySource.READING to 5_400L, StudySource.PRACTICE to 2_700L, StudySource.FLASHCARD to 900L),
        )
        assertEquals(listOf(60, 30, 0, 10), real.map { it.percent })
        assertEquals(listOf(5_400L, 2_700L, 0L, 900L), real.map { it.seconds })

        for (seed in 1L..60L) {
            val totals = StudySource.entries.associateWith { (seed * (it.ordinal + 3) * 7919) % 5_000 }
            if (totals.values.sum() > 0) assertEquals("seed $seed", 100, ProgressMath.sourceShares(totals).sumOf { it.percent })
        }
        assertEquals(listOf(0, 0, 0, 0), ProgressMath.sourceShares(emptyMap()).map { it.percent })
    }

    @Test
    fun `finished pages are counted per section of the bundled catalog`() {
        val catalog = CatalogCodec.decode(File("src/main/assets/catalog.json").readText(Charsets.UTF_8))
        val done = setOf(
            SiteUrls.normalise(SiteUrls.resolve("class8-admission/bangla-01.html")),
            SiteUrls.normalise(SiteUrls.resolve("class8-admission/full-01.html")),
            SiteUrls.normalise(SiteUrls.resolve("gk/GK-ModelTest.html")),
            SiteUrls.normalise(SiteUrls.resolve("retinaqb/not-in-catalog.html")), // a hub sub-page: not counted
        )
        val progress = ProgressMath.sectionProgress(catalog, done)

        assertEquals(catalog.sections.map { it.id }, progress.map { it.sectionId })
        val class8 = progress.first { it.sectionId == "class8-admission" }
        assertEquals(2, class8.done)
        assertEquals(19, class8.total)
        assertEquals(2f / 19f, class8.fraction, 1e-6f)
        assertEquals(1, progress.first { it.sectionId == "gk" }.done)
        assertEquals(3, progress.sumOf { it.done })
        assertEquals(560, progress.sumOf { it.total })

        val ordered = ProgressMath.startedFirst(progress)
        assertEquals(progress.size, ordered.size)
        // gk has 1 of 9 finished (11%), class 8 has 2 of 19 (10.5%): the fuller section leads.
        assertEquals(listOf("gk", "class8-admission"), ordered.take(2).map { it.sectionId })
        assertEquals(progress.filter { it.done == 0 }, ordered.drop(2))
    }

    @Test
    fun `exam summary averages everything and trends over the latest results`() {
        fun attempt(id: Long, score: Double, total: Double = 100.0) =
            ExamAttemptEntity(id = id, url = "u$id", title = "t", takenAt = id * 1_000, score = score, total = total)

        assertEquals(ExamSummary(), ProgressMath.examSummary(emptyList()))

        val one = ProgressMath.examSummary(listOf(attempt(1, 27.0, 54.0)))
        assertEquals(1, one.count)
        assertEquals(50.0, one.averagePercent!!, 1e-9)
        assertEquals(listOf(50.0), one.recentPercents)
        assertNull(one.delta)

        val shuffled = listOf(attempt(3, 80.0), attempt(1, 40.0), attempt(4, 90.0), attempt(2, 50.0))
        val summary = ProgressMath.examSummary(shuffled)
        assertEquals(4, summary.count)
        assertEquals(65.0, summary.averagePercent!!, 1e-9)
        assertEquals(listOf(40.0, 50.0, 80.0, 90.0), summary.recentPercents)
        assertEquals(40.0, summary.delta!!, 1e-9)

        // Only the latest results feed the trend line; the average still covers all of them.
        val many = (1L..14L).map { attempt(it, it * 5.0) }
        val trimmed = ProgressMath.examSummary(many)
        assertEquals(14, trimmed.count)
        assertEquals(10, trimmed.recentPercents.size)
        assertEquals(25.0, trimmed.recentPercents.first(), 1e-9)
        assertEquals(37.5, trimmed.averagePercent!!, 1e-9)

        assertEquals(0.0, ProgressMath.examPercent(attempt(9, 10.0, 0.0)), 1e-9)
        assertEquals(-10.0, ProgressMath.examPercent(attempt(9, -10.0)), 1e-9)
    }
}
