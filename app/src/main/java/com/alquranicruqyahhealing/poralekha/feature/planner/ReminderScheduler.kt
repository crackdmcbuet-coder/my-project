package com.alquranicruqyahhealing.poralekha.feature.planner

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import androidx.core.content.ContextCompat
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.feature.timer.WakeAlarm
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Keeps the daily study reminder alarm in step with the settings (reminderEnabled /
 * reminderHour / reminderMinute). [schedule] is idempotent: it runs at every app start, after any
 * reminder setting changes, after the reminder fired, after a reboot ([BootReceiver]) and — while
 * the app process is alive — after the clock or the time zone changed. The app holds one instance
 * in `AppContainer.reminderScheduler`.
 */
class ReminderScheduler(
    context: Context,
    private val settings: SettingsRepository,
    private val clock: Clock,
) {
    private val context: Context = context.applicationContext ?: context
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val watchingClock = AtomicBoolean(false)

    /** Reads the settings and arms the next reminder, or cancels it when reminders are off. */
    suspend fun schedule() {
        watchClockChanges()
        val current = settings.current()
        if (!current.reminderEnabled) {
            cancel()
            return
        }
        val triggerAt = ReminderTime.nextTrigger(clock.now(), clock.zone(), current.reminderHour, current.reminderMinute)
        WakeAlarm.set(context, triggerAt, operation())
    }

    /** Cancels any pending reminder. */
    fun cancel() = WakeAlarm.cancel(context, operation())

    private fun operation(): PendingIntent = PendingIntent.getBroadcast(
        context,
        REQUEST_CODE,
        Intent(context, ReminderReceiver::class.java).setAction(ACTION_REMIND),
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
    )

    /**
     * The alarm is an absolute instant, so "8 pm" moves when the clock or the zone does. The
     * manifest (frozen) declares no receiver for those broadcasts, so they are caught with a
     * runtime receiver, i.e. only while the process lives; a dead process re-arms at its next
     * start anyway.
     */
    private fun watchClockChanges() {
        if (!watchingClock.compareAndSet(false, true)) return
        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_TIMEZONE_CHANGED)
            addAction(Intent.ACTION_TIME_CHANGED)
        }
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                scope.launch { runCatching { schedule() } }
            }
        }
        runCatching {
            ContextCompat.registerReceiver(context, receiver, filter, ContextCompat.RECEIVER_NOT_EXPORTED)
        }.onFailure { watchingClock.set(false) }
    }

    companion object {
        const val ACTION_REMIND = "com.alquranicruqyahhealing.poralekha.planner.REMIND"
        private const val REQUEST_CODE = 1001
    }
}
