package com.alquranicruqyahhealing.poralekha.feature.timer

import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.RingtoneManager
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ProcessLifecycleOwner
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationChannels
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationIds
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** The words of the "period is over" message; pure so they can be tested. */
object TimerMessages {
    fun title(finished: FinishedPhase): String = when (finished.phase) {
        TimerPhase.FOCUS -> "ফোকাস শেষ!"
        TimerPhase.SHORT_BREAK, TimerPhase.LONG_BREAK -> "বিরতি শেষ"
    }

    fun text(finished: FinishedPhase, next: TimerState, config: TimerConfig): String = when (finished.phase) {
        TimerPhase.FOCUS -> {
            val studied = Bn.durationLong(finished.seconds.toLong())
            val rest = Bn.num((config.millis(next.phase) / 60_000L).toInt())
            if (next.phase == TimerPhase.LONG_BREAK) "দারুণ! $studied মন দিয়ে পড়েছ। এবার $rest মিনিটের বড় বিরতি নাও।"
            else "দারুণ! $studied মন দিয়ে পড়েছ। এবার $rest মিনিট বিরতি নাও।"
        }
        TimerPhase.SHORT_BREAK, TimerPhase.LONG_BREAK -> "বিশ্রাম হলো। এবার পরের ফোকাস শুরু করো।"
    }
}

/**
 * Lets the student know a period ended.
 *
 * - Timer screen on top: the default notification sound and a short vibration, following the
 *   phone's ringer mode (nothing when silent).
 * - Anywhere else: a notification on the timer channel, whose sound and vibration the system
 *   plays according to the user's own settings. Tapping it opens the app.
 * - Notifications blocked but the app is in front: the same in-app sound, so the student reading
 *   a page still hears that the period is over.
 */
class TimerNotifier private constructor(private val context: Context) : TimerFeedback {
    /** Set by the timer screen while it is resumed. */
    @Volatile
    var screenVisible: Boolean = false

    override fun onFinished(finished: FinishedPhase, next: TimerState, config: TimerConfig, now: Long) {
        val late = now - finished.endedAt > LATE_MILLIS
        when {
            screenVisible -> if (!late) playInApp()
            canNotify(context) -> notify(finished, next, config)
            !late && appInForeground() -> playInApp()
        }
    }

    fun cancelNotification() {
        runCatching { NotificationManagerCompat.from(context).cancel(NotificationIds.TIMER) }
    }

    @SuppressLint("MissingPermission") // guarded by canNotify(); a revoked permission is caught
    private fun notify(finished: FinishedPhase, next: TimerState, config: TimerConfig) {
        val text = TimerMessages.text(finished, next, config)
        val notification = NotificationCompat.Builder(context, NotificationChannels.TIMER)
            .setSmallIcon(NotificationChannels.SMALL_ICON)
            .setContentTitle(TimerMessages.title(finished))
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setDefaults(NotificationCompat.DEFAULT_ALL)
            .setAutoCancel(true)
            .setContentIntent(openAppIntent(context, NotificationIds.TIMER))
            .build()
        try {
            NotificationManagerCompat.from(context).notify(NotificationIds.TIMER, notification)
        } catch (_: SecurityException) {
            // Permission revoked in the meantime: the timer itself is unaffected.
        }
    }

    private fun appInForeground(): Boolean = runCatching {
        ProcessLifecycleOwner.get().lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)
    }.getOrDefault(false)

    private fun playInApp() {
        val audio = context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
        when (audio?.ringerMode) {
            AudioManager.RINGER_MODE_NORMAL -> {
                playSound()
                vibrate()
            }
            AudioManager.RINGER_MODE_VIBRATE -> vibrate()
            else -> Unit
        }
    }

    private fun playSound() {
        runCatching {
            val uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION) ?: return
            val ringtone = RingtoneManager.getRingtone(context, uri) ?: return
            ringtone.audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_NOTIFICATION_EVENT)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
            ringtone.play()
        }
    }

    @Suppress("DEPRECATION") // the non-deprecated VibratorManager only exists from API 31
    private fun vibrate() {
        runCatching {
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator ?: return
            if (!vibrator.hasVibrator()) return
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createWaveform(VIBRATION, -1))
            } else {
                vibrator.vibrate(VIBRATION, -1)
            }
        }
    }

    companion object {
        private const val LATE_MILLIS = 60_000L
        private val VIBRATION = longArrayOf(0, 300, 150, 300)

        // Holds the application context only (see from), which lives as long as the process.
        @SuppressLint("StaticFieldLeak")
        @Volatile
        private var instance: TimerNotifier? = null

        /** One notifier per application (tests create a fresh application for every test). */
        fun from(context: Context): TimerNotifier {
            val app = context.applicationContext ?: context
            instance?.takeIf { it.context === app }?.let { return it }
            return synchronized(this) {
                instance?.takeIf { it.context === app } ?: TimerNotifier(app).also { instance = it }
            }
        }

        /** Notifications are allowed for the app and the timer channel is not switched off. */
        fun canNotify(context: Context, channelId: String = NotificationChannels.TIMER): Boolean = runCatching {
            val manager = NotificationManagerCompat.from(context)
            if (!manager.areNotificationsEnabled()) return false
            val channel = manager.getNotificationChannelCompat(channelId)
            channel == null || channel.importance != NotificationManagerCompat.IMPORTANCE_NONE
        }.getOrDefault(false)

        /** Opens (or brings forward) the app, exactly like its launcher icon. */
        fun openAppIntent(context: Context, requestCode: Int): PendingIntent? {
            val launch = context.packageManager.getLaunchIntentForPackage(context.packageName) ?: return null
            launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED)
            return PendingIntent.getActivity(
                context,
                requestCode,
                launch,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
        }
    }
}
