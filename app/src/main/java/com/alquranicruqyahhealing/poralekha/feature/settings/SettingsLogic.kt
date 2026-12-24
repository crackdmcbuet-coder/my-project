package com.alquranicruqyahhealing.poralekha.feature.settings

import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogParseException
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttpException
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import java.io.IOException

/** The values a "−  value  +" control walks through. */
class Steps(private val values: List<Int>) {
    val min: Int get() = values.first()
    val max: Int get() = values.last()

    /** The next larger step, or [current] itself (capped) when there is none. */
    fun up(current: Int): Int = values.firstOrNull { it > current } ?: max

    fun down(current: Int): Int = values.lastOrNull { it < current } ?: min

    fun canGoUp(current: Int): Boolean = current < max

    fun canGoDown(current: Int): Boolean = current > min
}

object SettingsOptions {
    /** Daily goal in minutes: fine steps for short goals, coarse ones for long days. */
    val DAILY_GOAL = Steps(listOf(10, 15, 20, 30, 45, 60, 75, 90, 120, 150, 180, 240, 300, 360, 480, 600, 720))

    /** The goals offered as one-tap chips. */
    val GOAL_PRESETS = listOf(30, 60, 90, 120, 180)

    val TIMER_FOCUS = Steps((5..180 step 5).toList())
    val TIMER_BREAK = Steps((1..10).toList() + (15..60 step 5).toList())
    val TIMER_LONG_BREAK = Steps((5..120 step 5).toList())

    const val TEXT_ZOOM_STEP = 10
    val TEXT_ZOOM_RANGE = SettingsRepository.MIN_TEXT_ZOOM..SettingsRepository.MAX_TEXT_ZOOM

    /** The exams the site prepares for; anything else is typed in. */
    val EXAM_PRESETS = listOf("মেডিকেল ভর্তি পরীক্ষা", "বিশ্ববিদ্যালয় ভর্তি পরীক্ষা", "ক্লাস ৮ ভর্তি পরীক্ষা")

    const val MAX_NAME_LENGTH = 40
    const val MAX_EXAM_NAME_LENGTH = 60

    /** Rounds a slider position to the nearest zoom step inside the allowed range. */
    fun snapTextZoom(value: Float): Int {
        val snapped = Math.round(value / TEXT_ZOOM_STEP) * TEXT_ZOOM_STEP
        return snapped.coerceIn(TEXT_ZOOM_RANGE.first, TEXT_ZOOM_RANGE.last)
    }

    /** "৩০ মিনিট", "১ ঘণ্টা ৩০ মিনিট" */
    fun minutesLabel(minutes: Int): String = Bn.durationLong(minutes * 60L)
}

/** Why "refresh the page list" did not work, in terms the student can act on. */
enum class RefreshFailure(val message: String) {
    BLOCKED("সাইট এখন নিরাপত্তা যাচাই করছে। যেকোনো একটা পেজ খুলে একটু পরে আবার চেষ্টা করো।"),
    OFFLINE("সাইটে পৌঁছানো যাচ্ছে না। ইন্টারনেট সংযোগ দেখে আবার চেষ্টা করো।"),
    SERVER("সাইট থেকে ঠিকমতো উত্তর আসেনি। একটু পরে আবার চেষ্টা করো।"),
    UNEXPECTED_PAGE("সাইটের পেজ তালিকা পড়া যায়নি। আগের তালিকাই থাকছে।"),
    UNKNOWN("তালিকা আপডেট করা যায়নি। আগের তালিকাই থাকছে।");

    companion object {
        fun of(error: Throwable?): RefreshFailure = when (error) {
            is SiteBlockedException -> BLOCKED
            is SiteHttpException -> SERVER
            is IOException -> OFFLINE
            is CatalogParseException -> UNEXPECTED_PAGE
            else -> UNKNOWN
        }
    }
}

sealed interface RefreshState {
    data object Idle : RefreshState
    data object Running : RefreshState
    data class Done(val pageCount: Int) : RefreshState
    data class Failed(val reason: RefreshFailure) : RefreshState
}
