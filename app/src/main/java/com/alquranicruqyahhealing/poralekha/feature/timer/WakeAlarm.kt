package com.alquranicruqyahhealing.poralekha.feature.timer

import android.annotation.SuppressLint
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.os.Build

/**
 * Wake-up alarms without any extra permission. Shared by the focus timer and the daily reminder.
 *
 * Exact delivery is used where the platform allows it for free (before Android 12, or when the
 * user/system has granted exact alarms); otherwise the alarm is inexact but still fires in Doze.
 * Nothing here can throw: a refused alarm only means a late or missing notification.
 */
object WakeAlarm {
    enum class Mode { EXACT, INEXACT, NONE }

    fun canUseExact(alarms: AlarmManager): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.S || runCatching { alarms.canScheduleExactAlarms() }.getOrDefault(false)

    /** Arms (or re-arms: the same [operation] replaces the earlier alarm) a wake-up at [triggerAtMillis]. */
    // Exact alarms are only attempted when canUseExact says the platform allows them without the
    // permission, and a SecurityException is handled below.
    @SuppressLint("MissingPermission")
    fun set(context: Context, triggerAtMillis: Long, operation: PendingIntent): Mode {
        val alarms = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return Mode.NONE
        if (canUseExact(alarms)) {
            try {
                alarms.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, operation)
                return Mode.EXACT
            } catch (_: SecurityException) {
                // The permission was revoked between the check and the call: fall through.
            } catch (_: RuntimeException) {
                // Some devices cap the number of alarms per app; fall through and try inexact.
            }
        }
        return try {
            alarms.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, operation)
            Mode.INEXACT
        } catch (_: RuntimeException) {
            Mode.NONE
        }
    }

    fun cancel(context: Context, operation: PendingIntent) {
        val alarms = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        runCatching { alarms.cancel(operation) }
    }
}
