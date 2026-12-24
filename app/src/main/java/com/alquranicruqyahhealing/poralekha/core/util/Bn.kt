package com.alquranicruqyahhealing.poralekha.core.util

import java.util.Locale
import java.util.TimeZone
import kotlin.math.abs
import kotlin.math.roundToInt

/** Bengali formatting helpers. Every number shown in the UI goes through these. */
object Bn {
    private const val BN_ZERO = '০'

    val MONTHS = listOf(
        "জানুয়ারি", "ফেব্রুয়ারি", "মার্চ", "এপ্রিল", "মে", "জুন",
        "জুলাই", "আগস্ট", "সেপ্টেম্বর", "অক্টোবর", "নভেম্বর", "ডিসেম্বর",
    )

    /** Index 0 = Sunday, matching [Days.dayOfWeek]. */
    val WEEKDAYS = listOf("রবিবার", "সোমবার", "মঙ্গলবার", "বুধবার", "বৃহস্পতিবার", "শুক্রবার", "শনিবার")
    val WEEKDAYS_SHORT = listOf("রবি", "সোম", "মঙ্গল", "বুধ", "বৃহঃ", "শুক্র", "শনি")

    /** Replaces ASCII digits with Bengali digits; everything else is kept. */
    fun digits(text: String): String {
        if (text.none { it in '0'..'9' }) return text
        val out = StringBuilder(text.length)
        for (c in text) out.append(if (c in '0'..'9') BN_ZERO + (c - '0') else c)
        return out.toString()
    }

    /** Replaces Bengali digits with ASCII digits (used for search and parsing). */
    fun toAsciiDigits(text: String): String {
        if (text.none { it in '০'..'৯' }) return text
        val out = StringBuilder(text.length)
        for (c in text) out.append(if (c in '০'..'৯') '0' + (c - BN_ZERO) else c)
        return out.toString()
    }

    fun num(value: Int): String = digits(value.toString())

    fun num(value: Long): String = digits(value.toString())

    /** Up to [decimals] fraction digits, trailing zeros dropped: 12.5 -> "১২.৫", 12.0 -> "১২". */
    fun num(value: Double, decimals: Int = 1): String {
        val text = String.format(Locale.US, "%.${decimals}f", value)
        val trimmed = if ('.' in text) text.trimEnd('0').trimEnd('.') else text
        return digits(if (trimmed == "-0") "0" else trimmed)
    }

    /** "১২টি পেজ" */
    fun count(value: Int, unit: String): String = "${num(value)}টি $unit"

    fun percent(value: Int): String = "${num(value)}%"

    /** Rounded percentage of [part] in [total]; 0 when total is 0. */
    fun percent(part: Number, total: Number): String {
        val t = total.toDouble()
        return percent(if (t <= 0.0) 0 else (part.toDouble() * 100 / t).roundToInt())
    }

    /** "১৮/২৫" */
    fun fraction(part: Int, total: Int): String = "${num(part)}/${num(total)}"

    /** Compact study duration: "৩০ সে", "৪৫ মি", "২ ঘ ১৫ মি", "২ ঘ". Zero is "০ মি". */
    fun duration(seconds: Long): String {
        val s = seconds.coerceAtLeast(0)
        if (s == 0L) return "০ মি"
        if (s < 60) return "${num(s)} সে"
        val h = s / 3600
        val m = (s % 3600) / 60
        return when {
            h == 0L -> "${num(m)} মি"
            m == 0L -> "${num(h)} ঘ"
            else -> "${num(h)} ঘ ${num(m)} মি"
        }
    }

    fun duration(seconds: Int): String = duration(seconds.toLong())

    /** Spelled-out duration: "২ ঘণ্টা ১৫ মিনিট", "৪৫ মিনিট", "৩০ সেকেন্ড". */
    fun durationLong(seconds: Long): String {
        val s = seconds.coerceAtLeast(0)
        if (s < 60) return "${num(s)} সেকেন্ড"
        val h = s / 3600
        val m = (s % 3600) / 60
        return when {
            h == 0L -> "${num(m)} মিনিট"
            m == 0L -> "${num(h)} ঘণ্টা"
            else -> "${num(h)} ঘণ্টা ${num(m)} মিনিট"
        }
    }

    /** Countdown text: "০৫:০০", or "১:০৫:০০" from one hour up. */
    fun clock(seconds: Long): String {
        val s = seconds.coerceAtLeast(0)
        val h = s / 3600
        val m = (s % 3600) / 60
        val sec = s % 60
        val text = if (h > 0) String.format(Locale.US, "%d:%02d:%02d", h, m, sec)
        else String.format(Locale.US, "%02d:%02d", m, sec)
        return digits(text)
    }

    /** "সকাল ৭:৩০" for a 24-hour clock time. */
    fun timeOfDay(hour: Int, minute: Int): String {
        val period = when (hour) {
            in 4..5 -> "ভোর"
            in 6..11 -> "সকাল"
            in 12..14 -> "দুপুর"
            in 15..17 -> "বিকাল"
            in 18..19 -> "সন্ধ্যা"
            else -> "রাত"
        }
        val h12 = if (hour % 12 == 0) 12 else hour % 12
        return "$period ${num(h12)}:${digits(String.format(Locale.US, "%02d", minute))}"
    }

    /** "২৪ ডিসেম্বর ২০২৬" */
    fun date(epochDay: Long): String {
        val (y, m, d) = Days.ymd(epochDay)
        return "${num(d)} ${MONTHS[m - 1]} ${num(y)}"
    }

    /** "২৪ ডিসেম্বর" */
    fun dateShort(epochDay: Long): String {
        val (_, m, d) = Days.ymd(epochDay)
        return "${num(d)} ${MONTHS[m - 1]}"
    }

    /** "বৃহস্পতিবার, ২৪ ডিসেম্বর" */
    fun dateWithWeekday(epochDay: Long): String = "${weekday(epochDay)}, ${dateShort(epochDay)}"

    fun weekday(epochDay: Long): String = WEEKDAYS[Days.dayOfWeek(epochDay)]

    fun weekdayShort(epochDay: Long): String = WEEKDAYS_SHORT[Days.dayOfWeek(epochDay)]

    /** Date from a stored "yyyy-MM-dd" key; the key itself when it cannot be parsed. */
    fun dateFromKey(key: String): String = Days.fromKey(key)?.let(::date) ?: key

    /** আজ / গতকাল / আগামীকাল / "৩ দিন আগে" / "৫ দিন পর"; a full date beyond 30 days. */
    fun relativeDay(epochDay: Long, today: Long): String {
        val diff = epochDay - today
        return when {
            diff == 0L -> "আজ"
            diff == -1L -> "গতকাল"
            diff == 1L -> "আগামীকাল"
            abs(diff) > 30 -> date(epochDay)
            diff < 0 -> "${num(-diff)} দিন আগে"
            else -> "${num(diff)} দিন পর"
        }
    }

    /** "এইমাত্র", "৫ মিনিট আগে", "২ ঘণ্টা আগে", then [relativeDay]. */
    fun relativeTime(millis: Long, now: Long, zone: TimeZone = TimeZone.getDefault()): String {
        val diff = now - millis
        return when {
            diff < 0 -> relativeDay(Days.epochDay(millis, zone), Days.epochDay(now, zone))
            diff < 60_000L -> "এইমাত্র"
            diff < 3_600_000L -> "${num(diff / 60_000L)} মিনিট আগে"
            diff < 6 * 3_600_000L -> "${num(diff / 3_600_000L)} ঘণ্টা আগে"
            else -> relativeDay(Days.epochDay(millis, zone), Days.epochDay(now, zone))
        }
    }

    /** Days left until an exam: "আজই পরীক্ষা", "আর ১২ দিন", or "পরীক্ষা শেষ" once past. */
    fun daysLeft(examDay: Long, today: Long): String {
        val diff = examDay - today
        return when {
            diff == 0L -> "আজই পরীক্ষা"
            diff > 0 -> "আর ${num(diff)} দিন"
            else -> "পরীক্ষা শেষ"
        }
    }

    /** "১.৩ MB", "৮৭ KB", "৫১২ B" */
    fun bytes(bytes: Long): String {
        val b = bytes.coerceAtLeast(0)
        return when {
            b >= 1_048_576L -> "${num(b / 1_048_576.0, 1)} MB"
            b >= 1024L -> "${num((b / 1024.0).roundToInt())} KB"
            else -> "${num(b)} B"
        }
    }
}
