package com.alquranicruqyahhealing.poralekha.feature.practice

import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ExamMathTest {
    private val zone = TestClock.DHAKA
    private val dec24 = Days.of(2026, 12, 24)

    /** Millis of a Dhaka wall-clock time on [day]. */
    private fun at(day: Long, hour: Int, minute: Int = 0): Long =
        Days.startMillis(day, zone) + hour * 3_600_000L + minute * 60_000L

    private fun attempt(id: Long, takenAt: Long, score: Double, total: Double = 100.0, url: String = "u") =
        ExamAttemptEntity(id = id, url = url, title = "টেস্ট", takenAt = takenAt, score = score, total = total)

    @Test
    fun `percent handles fractions, negative marking and bad totals`() {
        assertEquals(72.5, ExamMath.percent(72.5, 100.0), 1e-9)
        assertEquals(75.0, ExamMath.percent(40.5, 54.0), 1e-9)
        assertEquals(-5.0, ExamMath.percent(-5.0, 100.0), 1e-9)
        assertEquals(100.0, ExamMath.percent(120.0, 100.0), 1e-9) // never above full marks
        assertEquals(-100.0, ExamMath.percent(-500.0, 100.0), 1e-9)
        assertEquals(0.0, ExamMath.percent(10.0, 0.0), 1e-9)
        assertEquals(0.0, ExamMath.percent(10.0, -5.0), 1e-9)
        assertEquals(0.0, ExamMath.percent(Double.NaN, 100.0), 1e-9)
    }

    @Test
    fun `stats give count, average, best and the latest result whatever the order`() {
        val attempts = listOf(
            attempt(2, at(dec24, 9), 80.0),
            attempt(1, at(dec24 - 3, 9), 50.0),
            attempt(3, at(dec24, 21), 65.0),
        )
        val stats = ExamMath.stats(attempts)!!
        assertEquals(3, stats.count)
        assertEquals(65.0, stats.average, 1e-9)
        assertEquals(80.0, stats.best, 1e-9)
        assertEquals(65.0, stats.last, 1e-9)
        assertEquals(at(dec24, 21), stats.lastTakenAt)
        assertEquals(stats, ExamMath.stats(attempts.reversed()))
        assertNull(ExamMath.stats(emptyList()))
    }

    @Test
    fun `two results stored in the same millisecond are ordered by id`() {
        val t = at(dec24, 9)
        val stats = ExamMath.stats(listOf(attempt(8, t, 90.0), attempt(7, t, 40.0)))!!
        assertEquals(90.0, stats.last, 1e-9)
        assertEquals(listOf(40.0, 90.0), ExamMath.series(listOf(attempt(8, t, 90.0), attempt(7, t, 40.0))))
    }

    @Test
    fun `series is chronological`() {
        val attempts = listOf(attempt(3, 300, 70.0), attempt(1, 100, 50.0), attempt(2, 200, 60.0))
        assertEquals(listOf(50.0, 60.0, 70.0), ExamMath.series(attempts))
    }

    @Test
    fun `trend compares the later half with the earlier half`() {
        assertNull(ExamMath.trendDelta(emptyList()))
        assertNull(ExamMath.trendDelta(listOf(70.0)))
        assertNull(ExamMath.trend(listOf(70.0)))

        assertEquals(20.0, ExamMath.trendDelta(listOf(50.0, 70.0))!!, 1e-9)
        assertEquals(Trend.UP, ExamMath.trend(listOf(50.0, 70.0)))
        // Odd count: the middle value belongs to neither half.
        assertEquals(-30.0, ExamMath.trendDelta(listOf(80.0, 10.0, 50.0))!!, 1e-9)
        assertEquals(Trend.DOWN, ExamMath.trend(listOf(80.0, 10.0, 50.0)))
        assertEquals(10.0, ExamMath.trendDelta(listOf(50.0, 60.0, 60.0, 70.0))!!, 1e-9)
        // Within one point either way counts as flat.
        assertEquals(Trend.FLAT, ExamMath.trend(listOf(70.0, 70.9)))
        assertEquals(Trend.FLAT, ExamMath.trend(listOf(70.0, 69.2)))
        assertEquals(Trend.UP, ExamMath.trend(listOf(70.0, 71.5)))
    }

    @Test
    fun `attempts are grouped by local day, newest first`() {
        val lateNight = attempt(1, at(dec24 - 1, 23, 30), 40.0) // 17:30 UTC on the 23rd
        val earlyMorning = attempt(2, at(dec24, 0, 30), 50.0) // still the 23rd in UTC
        val noon = attempt(3, at(dec24, 12), 60.0)

        val days = ExamMath.groupByDay(listOf(lateNight, noon, earlyMorning), zone)
        assertEquals(listOf(dec24, dec24 - 1), days.map { it.day })
        assertEquals(listOf(3L, 2L), days[0].attempts.map { it.id })
        assertEquals(listOf(1L), days[1].attempts.map { it.id })

        // The same instants fall on different days for a student in another time zone.
        val utc = ExamMath.groupByDay(listOf(lateNight, noon, earlyMorning), TimeZone.getTimeZone("UTC"))
        assertEquals(listOf(dec24, dec24 - 1), utc.map { it.day })
        assertEquals(listOf(2L, 1L), utc[1].attempts.map { it.id })
    }

    @Test
    fun `scores are written in Bengali digits`() {
        assertEquals("৭২.৫/১০০", ExamMath.scoreText(72.5, 100.0))
        assertEquals("৪০.২৫/৫৪", ExamMath.scoreText(40.25, 54.0))
        assertEquals("-৩/১০০", ExamMath.scoreText(-3.0, 100.0))
        assertEquals("৭৩%", ExamMath.percentText(72.5))
        assertEquals("৭২%", ExamMath.percentText(72.4))
    }
}
