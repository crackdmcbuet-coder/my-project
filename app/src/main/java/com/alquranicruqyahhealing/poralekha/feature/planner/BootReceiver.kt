package com.alquranicruqyahhealing.poralekha.feature.planner

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.alquranicruqyahhealing.poralekha.core.di.appContainer
import com.alquranicruqyahhealing.poralekha.feature.timer.TimerAction
import com.alquranicruqyahhealing.poralekha.feature.timer.TimerController
import kotlinx.coroutines.launch

/**
 * Alarms do not survive a reboot, and the reminder's alarm is an absolute instant that is wrong
 * once the clock or the time zone changes. After any of these this re-arms the daily reminder and
 * brings the focus timer up to date (a period that ran out while the phone was off is closed, one
 * still running gets its alarm back).
 */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action !in ACTIONS) return
        val container = runCatching { context.appContainer }.getOrNull() ?: return
        val pending: BroadcastReceiver.PendingResult? = goAsync() // null only when called directly, outside a broadcast
        container.appScope.launch {
            try {
                runCatching { container.reminderScheduler.schedule() }
                runCatching { TimerController.from(container).dispatch(TimerAction.Tick) }
            } finally {
                pending?.finish()
            }
        }
    }

    private companion object {
        val ACTIONS = setOf(Intent.ACTION_BOOT_COMPLETED, Intent.ACTION_TIME_CHANGED, Intent.ACTION_TIMEZONE_CHANGED)
    }
}
