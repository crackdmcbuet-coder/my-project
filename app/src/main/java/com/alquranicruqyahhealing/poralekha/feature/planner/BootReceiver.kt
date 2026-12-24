package com.alquranicruqyahhealing.poralekha.feature.planner

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** Stub — owned by the planner feature. Receives BOOT_COMPLETED and should re-arm the reminder through `context.appContainer.reminderScheduler`. */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) = Unit
}
