package com.alquranicruqyahhealing.poralekha.feature.timer

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.alquranicruqyahhealing.poralekha.core.di.appContainer
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.launch

/**
 * Fires when a focus or break period ends (declared in the manifest, not exported). The work is
 * the same idempotent "is the period over?" check the screen does, so it does not matter which of
 * them gets there first, or whether the app was running at all.
 */
class TimerAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val container = runCatching { context.appContainer }.getOrNull() ?: return
        val pending: BroadcastReceiver.PendingResult? = goAsync() // null only when called directly, outside a broadcast
        container.appScope.launch {
            try {
                TimerController.from(container).dispatch(TimerAction.Tick)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                // Nothing to show an error on; the screen repeats the check when it is opened.
            } finally {
                pending?.finish()
            }
        }
    }
}
