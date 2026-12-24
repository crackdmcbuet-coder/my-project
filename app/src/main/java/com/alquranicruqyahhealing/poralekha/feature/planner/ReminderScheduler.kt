package com.alquranicruqyahhealing.poralekha.feature.planner

import android.content.Context
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.util.Clock

/**
 * Stub — owned by the planner feature. Keeps the daily study reminder alarm in step with the
 * settings (reminderEnabled / reminderHour / reminderMinute). The constructor and the two methods
 * are the contract: [schedule] is called at every app start and by the settings screen after any
 * reminder setting changes; the app holds one instance in `AppContainer.reminderScheduler`.
 */
@Suppress("unused")
class ReminderScheduler(
    private val context: Context,
    private val settings: SettingsRepository,
    private val clock: Clock,
) {
    /** Reads the settings and arms the next reminder, or cancels it when reminders are off. */
    suspend fun schedule() = Unit

    /** Cancels any pending reminder. */
    fun cancel() = Unit
}
