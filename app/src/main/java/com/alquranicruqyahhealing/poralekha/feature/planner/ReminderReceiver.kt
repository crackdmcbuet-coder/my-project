package com.alquranicruqyahhealing.poralekha.feature.planner

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.appContainer
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationChannels
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationIds
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import com.alquranicruqyahhealing.poralekha.feature.timer.TimerNotifier
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/**
 * Fires at the daily reminder time (declared in the manifest, not exported): shows the reminder
 * with today's progress, unless the alarm came at the wrong moment, and arms the next one.
 */
class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val container = runCatching { context.appContainer }.getOrNull() ?: return
        val pending: BroadcastReceiver.PendingResult? = goAsync() // null only when called directly, outside a broadcast
        container.appScope.launch {
            try {
                if (container.reminderScheduler.takeDue()) StudyReminder.show(container)
                container.reminderScheduler.schedule()
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                // A reminder that could not be built is skipped; the app start re-arms the alarm.
            } finally {
                pending?.finish()
            }
        }
    }
}

/** Builds and posts the daily study reminder. */
object StudyReminder {
    /** @return true when a notification was posted. */
    suspend fun show(container: AppContainer): Boolean {
        val context = container.appContext
        val settings = container.settings.current()
        if (!settings.reminderEnabled) return false
        if (!TimerNotifier.canNotify(context, NotificationChannels.REMINDER)) return false
        val todaySeconds = container.studyRepository.todaySeconds().first()
        val pendingTasks = container.database.plannerDao().pendingCount(container.clock.todayKey())
        return post(
            context = context,
            title = ReminderMessages.title(settings.userName),
            text = ReminderMessages.text(todaySeconds, settings.dailyGoalMinutes, pendingTasks),
        )
    }

    @SuppressLint("MissingPermission") // callers check canNotify(); a revoked permission is caught
    private fun post(context: Context, title: String, text: String): Boolean {
        val notification = NotificationCompat.Builder(context, NotificationChannels.REMINDER)
            .setSmallIcon(NotificationChannels.SMALL_ICON)
            .setContentTitle(title)
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setDefaults(NotificationCompat.DEFAULT_ALL)
            .setAutoCancel(true)
            .setContentIntent(TimerNotifier.openAppIntent(context, NotificationIds.REMINDER))
            .build()
        return try {
            NotificationManagerCompat.from(context).notify(NotificationIds.REMINDER, notification)
            true
        } catch (_: SecurityException) {
            false
        }
    }
}
