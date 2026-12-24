package com.alquranicruqyahhealing.poralekha.core.notify

import android.content.Context
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationManagerCompat
import com.alquranicruqyahhealing.poralekha.R

/** Notification channel ids. The channels are created at app start by [ensure]. */
object NotificationChannels {
    /** Daily study reminder (planner). */
    const val REMINDER = "study_reminder"

    /** Focus timer finished / break finished. */
    const val TIMER = "timer"

    /** Offline download progress and results. */
    const val DOWNLOADS = "downloads"

    /** "You have flashcards due" nudges. */
    const val FLASHCARDS = "flashcards_due"

    /** Small icon every notification of the app uses. */
    val SMALL_ICON: Int = R.drawable.ic_stat_poralekha

    /** Creates the channels; safe to call any number of times (a no-op before Android 8). */
    fun ensure(context: Context) {
        NotificationManagerCompat.from(context).createNotificationChannelsCompat(
            listOf(
                channel(REMINDER, "পড়ার রিমাইন্ডার", "প্রতিদিন পড়তে বসার সময় মনে করিয়ে দেয়", NotificationManagerCompat.IMPORTANCE_DEFAULT),
                channel(TIMER, "ফোকাস টাইমার", "টাইমার শেষ হলে জানায়", NotificationManagerCompat.IMPORTANCE_HIGH),
                channel(DOWNLOADS, "ডাউনলোড", "অফলাইনে পড়ার জন্য পেজ নামানোর অবস্থা", NotificationManagerCompat.IMPORTANCE_LOW),
                channel(FLASHCARDS, "ফ্ল্যাশকার্ড রিভিউ", "রিভিউ করার কার্ড জমলে জানায়", NotificationManagerCompat.IMPORTANCE_DEFAULT),
            ),
        )
    }

    private fun channel(id: String, name: String, description: String, importance: Int): NotificationChannelCompat =
        NotificationChannelCompat.Builder(id, importance).setName(name).setDescription(description).build()
}

/** Fixed notification ids, one per feature, so features never overwrite each other. */
object NotificationIds {
    const val REMINDER = 1001
    const val TIMER = 2001
    const val DOWNLOADS = 3001
    const val FLASHCARDS = 4001
}
