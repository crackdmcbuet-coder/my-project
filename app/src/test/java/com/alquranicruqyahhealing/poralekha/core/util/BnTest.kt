package com.alquranicruqyahhealing.poralekha.core.util

import java.time.LocalDate
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BnTest {
    private val dhaka = TimeZone.getTimeZone("Asia/Dhaka")

    @Test
    fun digits() {
        assertEquals("০১২৩৪৫৬৭৮৯", Bn.digits("0123456789"))
        assertEquals("১.৩ MB", Bn.digits("1.3 MB"))
        assertEquals("কোনো সংখ্যা নেই", Bn.digits("কোনো সংখ্যা নেই"))
        assertEquals("2026-12-24", Bn.toAsciiDigits("২০২৬-১২-২৪"))
        assertEquals("১২", Bn.num(12))
        assertEquals("-৫", Bn.num(-5))
        assertEquals("১২৩৪৫৬৭৮৯০১", Bn.num(12345678901L))
    }

    @Test
    fun decimals() {
        assertEquals("১২.৫", Bn.num(12.5))
        assertEquals("১২", Bn.num(12.0))
        assertEquals("৭২.২৫", Bn.num(72.25, decimals = 2))
        assertEquals("০", Bn.num(-0.01))
    }

    @Test
    fun `counts percents and fractions`() {
        assertEquals("১২টি পেজ", Bn.count(12, "পেজ"))
        assertEquals("৭৫%", Bn.percent(75))
        assertEquals("৬৭%", Bn.percent(2, 3))
        assertEquals("০%", Bn.percent(5, 0))
        assertEquals("১৮/২৫", Bn.fraction(18, 25))
    }

    @Test
    fun durations() {
        assertEquals("০ মি", Bn.duration(0))
        assertEquals("০ মি", Bn.duration(-20))
        assertEquals("৩০ সে", Bn.duration(30))
        assertEquals("১ মি", Bn.duration(60))
        assertEquals("৪৫ মি", Bn.duration(45 * 60 + 59))
        assertEquals("২ ঘ ১৫ মি", Bn.duration(2 * 3600 + 15 * 60))
        assertEquals("২ ঘ", Bn.duration(2 * 3600L))
        assertEquals("২ ঘণ্টা ১৫ মিনিট", Bn.durationLong(2 * 3600 + 15 * 60L))
        assertEquals("৪৫ মিনিট", Bn.durationLong(45 * 60L))
        assertEquals("৩০ সেকেন্ড", Bn.durationLong(30))
    }

    @Test
    fun `countdown clock`() {
        assertEquals("০০:০০", Bn.clock(0))
        assertEquals("০৫:০০", Bn.clock(300))
        assertEquals("২৪:৫৯", Bn.clock(24 * 60 + 59))
        assertEquals("১:০৫:০৯", Bn.clock(3600 + 5 * 60 + 9))
    }

    @Test
    fun `time of day`() {
        assertEquals("সকাল ৭:৩০", Bn.timeOfDay(7, 30))
        assertEquals("রাত ৮:০০", Bn.timeOfDay(20, 0))
        assertEquals("দুপুর ১২:০৫", Bn.timeOfDay(12, 5))
        assertEquals("রাত ১২:০০", Bn.timeOfDay(0, 0))
        assertEquals("বিকাল ৪:১৫", Bn.timeOfDay(16, 15))
    }

    @Test
    fun dates() {
        val day = Days.of(2026, 12, 24)
        assertEquals("২৪ ডিসেম্বর ২০২৬", Bn.date(day))
        assertEquals("২৪ ডিসেম্বর", Bn.dateShort(day))
        assertEquals("বৃহস্পতিবার", Bn.weekday(day))
        assertEquals("বৃহঃ", Bn.weekdayShort(day))
        assertEquals("বৃহস্পতিবার, ২৪ ডিসেম্বর", Bn.dateWithWeekday(day))
        assertEquals("১ জানুয়ারি ২০২৭", Bn.dateFromKey("2027-01-01"))
        assertEquals("not-a-date", Bn.dateFromKey("not-a-date"))
    }

    @Test
    fun `relative days`() {
        val today = Days.of(2026, 12, 24)
        assertEquals("আজ", Bn.relativeDay(today, today))
        assertEquals("গতকাল", Bn.relativeDay(today - 1, today))
        assertEquals("আগামীকাল", Bn.relativeDay(today + 1, today))
        assertEquals("৩ দিন আগে", Bn.relativeDay(today - 3, today))
        assertEquals("৫ দিন পর", Bn.relativeDay(today + 5, today))
        assertEquals("১ নভেম্বর ২০২৬", Bn.relativeDay(Days.of(2026, 11, 1), today))
    }

    @Test
    fun `relative time`() {
        val now = Days.startMillis(Days.of(2026, 12, 24), dhaka) + 15 * 3_600_000L
        assertEquals("এইমাত্র", Bn.relativeTime(now - 20_000, now, dhaka))
        assertEquals("৫ মিনিট আগে", Bn.relativeTime(now - 5 * 60_000, now, dhaka))
        assertEquals("২ ঘণ্টা আগে", Bn.relativeTime(now - 2 * 3_600_000L, now, dhaka))
        assertEquals("আজ", Bn.relativeTime(now - 10 * 3_600_000L, now, dhaka))
        assertEquals("গতকাল", Bn.relativeTime(now - 20 * 3_600_000L, now, dhaka))
    }

    @Test
    fun `exam countdown and bytes`() {
        assertEquals("আর ১২ দিন", Bn.daysLeft(112, 100))
        assertEquals("আজই পরীক্ষা", Bn.daysLeft(100, 100))
        assertEquals("পরীক্ষা শেষ", Bn.daysLeft(99, 100))
        assertEquals("১.৩ MB", Bn.bytes(1_363_149))
        assertEquals("৮৭ KB", Bn.bytes(87 * 1024L))
        assertEquals("৫১২ B", Bn.bytes(512))
    }

    @Test
    fun `epoch days agree with java time`() {
        var date = LocalDate.of(1969, 12, 20)
        val end = LocalDate.of(2032, 3, 2)
        while (date.isBefore(end)) {
            val day = date.toEpochDay()
            assertEquals(day, Days.of(date.year, date.monthValue, date.dayOfMonth))
            assertEquals(Ymd(date.year, date.monthValue, date.dayOfMonth), Days.ymd(day))
            assertEquals(date.toString(), Days.toKey(day))
            assertEquals(day, Days.fromKey(date.toString()))
            assertEquals(date.dayOfWeek.value % 7, Days.dayOfWeek(day))
            date = date.plusDays(1)
        }
    }

    @Test
    fun `invalid date keys are rejected`() {
        assertNull(Days.fromKey("2026-02-30"))
        assertNull(Days.fromKey("2026-13-01"))
        assertNull(Days.fromKey("2026-1"))
        assertNull(Days.fromKey("abcd-ef-gh"))
        assertEquals(Days.of(2028, 2, 29), Days.fromKey("2028-02-29"))
    }

    @Test
    fun `the local day follows the time zone`() {
        // 2026-12-24 19:30 UTC is already 2026-12-25 01:30 in Dhaka (UTC+6).
        val millis = LocalDate.of(2026, 12, 24).toEpochDay() * Days.MILLIS_PER_DAY + 19 * 3_600_000L + 30 * 60_000L
        assertEquals(Days.of(2026, 12, 25), Days.epochDay(millis, dhaka))
        assertEquals(Days.of(2026, 12, 24), Days.epochDay(millis, TimeZone.getTimeZone("UTC")))
        val clock = object : Clock {
            override fun now() = millis
            override fun zone() = dhaka
        }
        assertEquals("2026-12-25", clock.todayKey())
        val start = Days.startMillis(Days.of(2026, 12, 25), dhaka)
        assertEquals(Days.of(2026, 12, 25), Days.epochDay(start, dhaka))
        assertEquals(Days.of(2026, 12, 24), Days.epochDay(start - 1, dhaka))
    }
}
