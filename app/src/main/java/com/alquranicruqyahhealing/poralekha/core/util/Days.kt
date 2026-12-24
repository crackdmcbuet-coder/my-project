package com.alquranicruqyahhealing.poralekha.core.util

import java.util.Locale
import java.util.TimeZone

/**
 * Injectable time source. Everything that stores or compares time goes through this so it can be
 * tested. The app has no java.time (minSdk 24 without desugaring): dates are "epoch days" (Long,
 * days since 1970-01-01 in the local zone) or their "yyyy-MM-dd" key, see [Days].
 */
interface Clock {
    /** Epoch milliseconds. */
    fun now(): Long

    fun zone(): TimeZone = TimeZone.getDefault()
}

object DeviceClock : Clock {
    override fun now(): Long = System.currentTimeMillis()
}

/** Today's local epoch day. */
fun Clock.today(): Long = Days.epochDay(now(), zone())

/** Today's local date as "yyyy-MM-dd". */
fun Clock.todayKey(): String = Days.toKey(today())

data class Ymd(val year: Int, val month: Int, val day: Int)

/** Pure calendar arithmetic on epoch days (proleptic Gregorian), usable on every API level. */
object Days {
    const val MILLIS_PER_DAY = 86_400_000L

    fun epochDay(millis: Long, zone: TimeZone): Long =
        Math.floorDiv(millis + zone.getOffset(millis), MILLIS_PER_DAY)

    /** Epoch day of a civil date; month is 1..12. */
    fun of(year: Int, month: Int, day: Int): Long {
        val y = if (month <= 2) year - 1 else year
        val era = Math.floorDiv(y, 400)
        val yoe = y - era * 400
        val doy = (153 * (month + (if (month > 2) -3 else 9)) + 2) / 5 + day - 1
        val doe = yoe * 365 + yoe / 4 - yoe / 100 + doy
        return era * 146_097L + doe - 719_468L
    }

    fun ymd(epochDay: Long): Ymd {
        val z = epochDay + 719_468L
        val era = Math.floorDiv(z, 146_097L)
        val doe = (z - era * 146_097L).toInt()
        val yoe = (doe - doe / 1460 + doe / 36_524 - doe / 146_096) / 365
        val y = yoe + era.toInt() * 400
        val doy = doe - (365 * yoe + yoe / 4 - yoe / 100)
        val mp = (5 * doy + 2) / 153
        val d = doy - (153 * mp + 2) / 5 + 1
        val m = if (mp < 10) mp + 3 else mp - 9
        return Ymd(if (m <= 2) y + 1 else y, m, d)
    }

    /** "yyyy-MM-dd" — the format stored in the database `date` columns. */
    fun toKey(epochDay: Long): String {
        val (y, m, d) = ymd(epochDay)
        return String.format(Locale.US, "%04d-%02d-%02d", y, m, d)
    }

    /** Parses "yyyy-MM-dd"; null when the text is not a valid date. */
    fun fromKey(key: String): Long? {
        val parts = key.trim().split('-')
        if (parts.size != 3) return null
        val y = parts[0].toIntOrNull() ?: return null
        val m = parts[1].toIntOrNull() ?: return null
        val d = parts[2].toIntOrNull() ?: return null
        if (m !in 1..12 || d !in 1..31) return null
        val day = of(y, m, d)
        return if (ymd(day) == Ymd(y, m, d)) day else null
    }

    /** 0 = Sunday … 6 = Saturday. */
    fun dayOfWeek(epochDay: Long): Int = Math.floorMod(epochDay + 4, 7L).toInt()

    /** Epoch millis of local midnight at the start of [epochDay]. */
    fun startMillis(epochDay: Long, zone: TimeZone): Long {
        val utc = epochDay * MILLIS_PER_DAY
        val guess = utc - zone.getOffset(utc)
        return utc - zone.getOffset(guess)
    }
}
