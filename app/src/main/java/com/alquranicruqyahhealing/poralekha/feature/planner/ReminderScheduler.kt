package com.alquranicruqyahhealing.poralekha.feature.planner

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.feature.timer.WakeAlarm
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Keeps the daily study reminder alarm in step with the settings (reminderEnabled /
 * reminderHour / reminderMinute). [schedule] is idempotent: it runs at every app start, after any
 * reminder setting changes, after the reminder fired and, through [BootReceiver], after a reboot
 * or a change of the clock or the time zone. The app holds one instance in
 * `AppContainer.reminderScheduler`.
 *
 * It remembers the last day whose reminder is settled (shown, or already past when the student
 * chose the time). So an app start between the reminder time and a late alarm, or a phone that was
 * off at that moment, brings the reminder a little late instead of moving it to tomorrow.
 */
class ReminderScheduler(
    context: Context,
    private val settings: SettingsRepository,
    private val clock: Clock,
) {
    private val context: Context = context.applicationContext ?: context
    private val mutex = Mutex()

    /** Reads the settings and arms the next reminder, or cancels it when reminders are off. */
    suspend fun schedule() = mutex.withLock {
        val current = settings.current()
        if (!current.reminderEnabled) {
            if (settings.valueOrNull(TIME).first() != null) settings.remove(TIME)
            cancel()
            return@withLock
        }
        val now = clock.now()
        val last = ReminderTime.lastTrigger(now, clock.zone(), current.reminderHour, current.reminderMinute)
        var next = ReminderTime.nextTrigger(now, clock.zone(), current.reminderHour, current.reminderMinute)
        val time = current.reminderHour * 60 + current.reminderMinute
        if (settings.valueOrNull(TIME).first() != time) {
            // Switched on or moved just now: a time that has already passed waits for tomorrow.
            settings.set(DAY, dayOf(last))
            settings.set(TIME, time)
        }
        val settled = settings.value(DAY, dayOf(last)).first()
        when {
            settled < dayOf(last) && now - last <= GRACE_MILLIS -> next = now + CATCH_UP_DELAY_MILLIS
            // The clock moved back over a reminder that was already shown.
            settled == dayOf(next) -> next = ReminderTime.nextTrigger(next, clock.zone(), current.reminderHour, current.reminderMinute)
        }
        WakeAlarm.set(context, next, operation())
    }

    /**
     * Called when the alarm fires: whether a reminder is due now, which settles it. False when it
     * was already shown, or when the alarm came at the wrong local time (the clock or the zone
     * changed, or it is hours late).
     */
    suspend fun takeDue(): Boolean = mutex.withLock {
        val current = settings.current()
        if (!current.reminderEnabled) return@withLock false
        val now = clock.now()
        val last = ReminderTime.lastTrigger(now, clock.zone(), current.reminderHour, current.reminderMinute)
        if (now - last > GRACE_MILLIS || settings.valueOrNull(DAY).first() == dayOf(last)) return@withLock false
        settings.set(DAY, dayOf(last))
        true
    }

    private fun dayOf(millis: Long): Long = Days.epochDay(millis, clock.zone())

    /** Cancels any pending reminder. */
    fun cancel() = WakeAlarm.cancel(context, operation())

    private fun operation(): PendingIntent = PendingIntent.getBroadcast(
        context,
        REQUEST_CODE,
        Intent(context, ReminderReceiver::class.java).setAction(ACTION_REMIND),
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
    )

    companion object {
        const val ACTION_REMIND = "com.alquranicruqyahhealing.poralekha.planner.REMIND"
        private const val REQUEST_CODE = 1001

        /** A reminder missed by up to this long is still shown. */
        const val GRACE_MILLIS = 2 * 3_600_000L
        internal const val CATCH_UP_DELAY_MILLIS = 5_000L

        /** The reminder time (minutes after midnight) that [DAY] is about; absent while reminders are off. */
        private val TIME = intPreferencesKey("planner.reminder_time")

        /** Epoch day of the last reminder that needs no showing any more. */
        private val DAY = longPreferencesKey("planner.reminder_day")
    }
}
