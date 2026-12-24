package com.alquranicruqyahhealing.poralekha.feature.practice

import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.util.TimeZone
import kotlin.math.roundToInt

/** Which way a series of scores is heading. */
enum class Trend { UP, DOWN, FLAT }

/** Summary of a set of attempts; percentages are 0..100 (negative marking can go below 0). */
data class AttemptStats(
    val count: Int,
    val average: Double,
    val best: Double,
    /** The most recent attempt. */
    val last: Double,
    val lastTakenAt: Long,
)

/** The attempts of one local day, newest first. */
data class AttemptDay(val day: Long, val attempts: List<ExamAttemptEntity>)

/** Pure score maths shared by the practice hub and the results screen. */
object ExamMath {
    /** A change smaller than this many percentage points counts as flat. */
    const val FLAT_BAND = 1.0

    /** Score as a percentage of full marks, kept within -100..100; 0 when full marks is not positive. */
    fun percent(score: Double, total: Double): Double =
        if (total <= 0.0 || score.isNaN() || total.isNaN()) 0.0 else (score / total * 100.0).coerceIn(-100.0, 100.0)

    fun percent(attempt: ExamAttemptEntity): Double = percent(attempt.score, attempt.total)

    /** Null for no attempts. The order of [attempts] does not matter. */
    fun stats(attempts: List<ExamAttemptEntity>): AttemptStats? {
        if (attempts.isEmpty()) return null
        val percents = attempts.map(::percent)
        val latest = attempts.maxWith(compareBy<ExamAttemptEntity> { it.takenAt }.thenBy { it.id })
        return AttemptStats(
            count = attempts.size,
            average = percents.average(),
            best = percents.max(),
            last = percent(latest),
            lastTakenAt = latest.takenAt,
        )
    }

    /** Percentages oldest first — the input of a trend line. */
    fun series(attempts: List<ExamAttemptEntity>): List<Double> =
        attempts.sortedWith(compareBy<ExamAttemptEntity> { it.takenAt }.thenBy { it.id }).map(::percent)

    /**
     * How much the later half of a chronological series beats the earlier half, in percentage
     * points (the middle value of an odd-sized series is left out). Null with fewer than two values.
     */
    fun trendDelta(series: List<Double>): Double? {
        if (series.size < 2) return null
        val half = series.size / 2
        return series.takeLast(half).average() - series.take(half).average()
    }

    fun trend(series: List<Double>): Trend? = trendDelta(series)?.let { delta ->
        when {
            delta > FLAT_BAND -> Trend.UP
            delta < -FLAT_BAND -> Trend.DOWN
            else -> Trend.FLAT
        }
    }

    /** Attempts bucketed by local day: newest day first, newest attempt first inside a day. */
    fun groupByDay(attempts: List<ExamAttemptEntity>, zone: TimeZone): List<AttemptDay> =
        attempts.sortedWith(compareByDescending<ExamAttemptEntity> { it.takenAt }.thenByDescending { it.id })
            .groupBy { Days.epochDay(it.takenAt, zone) }
            .map { (day, list) -> AttemptDay(day, list) }
            .sortedByDescending { it.day }

    /** "৭২.৫/১০০" */
    fun scoreText(score: Double, total: Double): String = "${Bn.num(score, 2)}/${Bn.num(total, 2)}"

    /** "৭৩%" (rounded). */
    fun percentText(percent: Double): String = Bn.percent(percent.roundToInt())
}
