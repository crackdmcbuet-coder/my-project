package com.alquranicruqyahhealing.poralekha.core.data

import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.util.TimeZone

/** A clock tests can move. Starts at 2026-12-24 10:00 in Dhaka. */
class TestClock(
    var millis: Long = Days.startMillis(Days.of(2026, 12, 24), DHAKA) + 10 * HOUR,
) : Clock {
    override fun now(): Long = millis
    override fun zone(): TimeZone = DHAKA

    fun advanceSeconds(seconds: Long) {
        millis += seconds * 1000
    }

    fun advanceDays(days: Long) {
        millis += days * Days.MILLIS_PER_DAY
    }

    companion object {
        val DHAKA: TimeZone = TimeZone.getTimeZone("Asia/Dhaka")
        const val HOUR = 3_600_000L
    }
}
