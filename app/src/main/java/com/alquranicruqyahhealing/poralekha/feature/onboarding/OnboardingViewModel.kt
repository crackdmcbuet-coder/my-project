package com.alquranicruqyahhealing.poralekha.feature.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.today
import com.alquranicruqyahhealing.poralekha.feature.settings.SettingsOptions
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** What the student fills in on the last welcome page. Everything is optional. */
data class SetupForm(
    val name: String = "",
    /** The chosen exam: one of the presets or the student's own text; blank = not chosen. */
    val examName: String = "",
    /** True while "another exam" is selected and its text field is shown. */
    val customExam: Boolean = false,
    val examDate: Long? = null,
    val goalMinutes: Int = 60,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 20,
    val reminderMinute: Int = 0,
) {
    companion object {
        fun from(settings: AppSettings): SetupForm = SetupForm(
            name = settings.userName,
            examName = settings.examName,
            customExam = settings.examName.isNotBlank() && settings.examName !in SettingsOptions.EXAM_PRESETS,
            examDate = settings.examDate,
            goalMinutes = settings.dailyGoalMinutes,
            reminderEnabled = settings.reminderEnabled,
            reminderHour = settings.reminderHour,
            reminderMinute = settings.reminderMinute,
        )
    }
}

/**
 * Holds the setup form of the welcome screens. The screen lives outside the navigation graph, so
 * this ViewModel belongs to the activity and can be met again after "reset all data": [begin]
 * and [end] bracket one run of the welcome screens.
 */
class OnboardingViewModel(
    private val settings: SettingsRepository,
    private val clock: Clock,
    /** Arms or cancels the daily reminder from the stored settings. */
    private val rescheduleReminder: suspend () -> Unit,
) : ViewModel() {
    private val state = MutableStateFlow(SetupForm())
    val form: StateFlow<SetupForm> = state.asStateFlow()

    private var begun = false

    val today: Long get() = clock.today()

    /** Starts a run with the stored values (the defaults on a fresh install). Idempotent within a run. */
    fun begin() {
        if (begun) return
        begun = true
        state.value = SetupForm()
        viewModelScope.launch {
            val stored = SetupForm.from(settings.current())
            // Do not overwrite what was typed while the settings were being read.
            state.update { if (it == SetupForm()) stored else it }
        }
    }

    fun update(transform: (SetupForm) -> SetupForm) = state.update(transform)

    /** Picks an exam preset; tapping the selected one again clears the choice. */
    fun toggleExamPreset(preset: String) = state.update {
        it.copy(examName = if (!it.customExam && it.examName == preset) "" else preset, customExam = false)
    }

    /** Switches the "another exam" text field on or off. */
    fun toggleCustomExam() = state.update { it.copy(customExam = !it.customExam, examName = "") }

    /** Stores the form and brings the reminder alarm in line with it. */
    suspend fun save() {
        val form = state.value
        settings.setUserName(form.name.take(SettingsOptions.MAX_NAME_LENGTH))
        settings.setExamName(form.examName.take(SettingsOptions.MAX_EXAM_NAME_LENGTH))
        settings.setExamDate(form.examDate)
        settings.setDailyGoalMinutes(form.goalMinutes)
        settings.setReminderTime(form.reminderHour, form.reminderMinute)
        settings.setReminderEnabled(form.reminderEnabled)
        rescheduleReminder()
    }

    /** The welcome screens are over (finished or skipped); a later run starts clean. */
    fun end() {
        begun = false
    }
}
