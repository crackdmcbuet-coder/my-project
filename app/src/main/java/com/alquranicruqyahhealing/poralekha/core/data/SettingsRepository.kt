package com.alquranicruqyahhealing.poralekha.core.data

import androidx.datastore.core.DataStore
import java.io.IOException
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

enum class ThemeMode { AUTO, LIGHT, DARK }

/** Snapshot of every app setting, with the defaults a fresh install starts from. */
data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.AUTO,
    /** Reader text zoom in percent (WebSettings.textZoom), 80..200. */
    val readerTextZoom: Int = 100,
    val keepScreenOn: Boolean = false,
    val dailyGoalMinutes: Int = 60,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 20,
    val reminderMinute: Int = 0,
    val onboardingDone: Boolean = false,
    val userName: String = "",
    val examName: String = "",
    /** Exam date as a local epoch day (see core/util/Days); null when not set. */
    val examDate: Long? = null,
    val wifiOnlyDownloads: Boolean = true,
    /** Epoch millis of the last successful catalog refresh; 0 = never. */
    val lastCatalogRefreshAt: Long = 0L,
    val timerFocusMinutes: Int = 25,
    val timerBreakMinutes: Int = 5,
    val timerLongBreakMinutes: Int = 15,
)

/**
 * Typed settings on top of DataStore. Read [settings] (or one of the single-value flows) and write
 * through the setters. Features that need private keys of their own use [value] / [set] with a
 * key named "<feature>.<name>" instead of editing this class.
 */
class SettingsRepository(val store: DataStore<Preferences>) {

    val settings: Flow<AppSettings> = store.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map(::toSettings)
        .distinctUntilChanged()

    val themeMode: Flow<ThemeMode> = select { it.themeMode }
    val readerTextZoom: Flow<Int> = select { it.readerTextZoom }
    val keepScreenOn: Flow<Boolean> = select { it.keepScreenOn }
    val dailyGoalMinutes: Flow<Int> = select { it.dailyGoalMinutes }
    val reminderEnabled: Flow<Boolean> = select { it.reminderEnabled }
    val onboardingDone: Flow<Boolean> = select { it.onboardingDone }
    val userName: Flow<String> = select { it.userName }
    val examName: Flow<String> = select { it.examName }
    val examDate: Flow<Long?> = select { it.examDate }
    val wifiOnlyDownloads: Flow<Boolean> = select { it.wifiOnlyDownloads }
    val lastCatalogRefreshAt: Flow<Long> = select { it.lastCatalogRefreshAt }

    /** Current values, read once. */
    suspend fun current(): AppSettings = settings.first()

    suspend fun setThemeMode(mode: ThemeMode) = set(Keys.THEME_MODE, mode.name)
    suspend fun setReaderTextZoom(percent: Int) = set(Keys.READER_TEXT_ZOOM, percent.coerceIn(MIN_TEXT_ZOOM, MAX_TEXT_ZOOM))
    suspend fun setKeepScreenOn(enabled: Boolean) = set(Keys.KEEP_SCREEN_ON, enabled)
    suspend fun setDailyGoalMinutes(minutes: Int) = set(Keys.DAILY_GOAL_MINUTES, minutes.coerceIn(5, 24 * 60))
    suspend fun setReminderEnabled(enabled: Boolean) = set(Keys.REMINDER_ENABLED, enabled)

    suspend fun setReminderTime(hour: Int, minute: Int) {
        store.edit {
            it[Keys.REMINDER_HOUR] = hour.coerceIn(0, 23)
            it[Keys.REMINDER_MINUTE] = minute.coerceIn(0, 59)
        }
    }

    suspend fun setOnboardingDone(done: Boolean) = set(Keys.ONBOARDING_DONE, done)
    suspend fun setUserName(name: String) = set(Keys.USER_NAME, name.trim())
    suspend fun setExamName(name: String) = set(Keys.EXAM_NAME, name.trim())

    /** [epochDay] null clears the exam date. */
    suspend fun setExamDate(epochDay: Long?) {
        store.edit { if (epochDay == null) it.remove(Keys.EXAM_DATE) else it[Keys.EXAM_DATE] = epochDay }
    }

    suspend fun setWifiOnlyDownloads(enabled: Boolean) = set(Keys.WIFI_ONLY_DOWNLOADS, enabled)
    suspend fun setLastCatalogRefreshAt(millis: Long) = set(Keys.LAST_CATALOG_REFRESH_AT, millis)
    suspend fun setTimerFocusMinutes(minutes: Int) = set(Keys.TIMER_FOCUS_MINUTES, minutes.coerceIn(1, 180))
    suspend fun setTimerBreakMinutes(minutes: Int) = set(Keys.TIMER_BREAK_MINUTES, minutes.coerceIn(1, 60))
    suspend fun setTimerLongBreakMinutes(minutes: Int) = set(Keys.TIMER_LONG_BREAK_MINUTES, minutes.coerceIn(1, 120))

    /** Flow of a feature-private key. */
    fun <T> value(key: Preferences.Key<T>, default: T): Flow<T> =
        store.data
            .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
            .map { it[key] ?: default }
            .distinctUntilChanged()

    /** Nullable flow of a feature-private key. */
    fun <T> valueOrNull(key: Preferences.Key<T>): Flow<T?> =
        store.data
            .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
            .map { it[key] }
            .distinctUntilChanged()

    suspend fun <T> set(key: Preferences.Key<T>, value: T) {
        store.edit { it[key] = value }
    }

    suspend fun <T> remove(key: Preferences.Key<T>) {
        store.edit { it.remove(key) }
    }

    private fun <T> select(pick: (AppSettings) -> T): Flow<T> = settings.map(pick).distinctUntilChanged()

    private fun toSettings(p: Preferences): AppSettings {
        val d = DEFAULTS
        return AppSettings(
            themeMode = p[Keys.THEME_MODE]?.let { name -> ThemeMode.entries.firstOrNull { it.name == name } } ?: d.themeMode,
            readerTextZoom = p[Keys.READER_TEXT_ZOOM] ?: d.readerTextZoom,
            keepScreenOn = p[Keys.KEEP_SCREEN_ON] ?: d.keepScreenOn,
            dailyGoalMinutes = p[Keys.DAILY_GOAL_MINUTES] ?: d.dailyGoalMinutes,
            reminderEnabled = p[Keys.REMINDER_ENABLED] ?: d.reminderEnabled,
            reminderHour = p[Keys.REMINDER_HOUR] ?: d.reminderHour,
            reminderMinute = p[Keys.REMINDER_MINUTE] ?: d.reminderMinute,
            onboardingDone = p[Keys.ONBOARDING_DONE] ?: d.onboardingDone,
            userName = p[Keys.USER_NAME] ?: d.userName,
            examName = p[Keys.EXAM_NAME] ?: d.examName,
            examDate = p[Keys.EXAM_DATE],
            wifiOnlyDownloads = p[Keys.WIFI_ONLY_DOWNLOADS] ?: d.wifiOnlyDownloads,
            lastCatalogRefreshAt = p[Keys.LAST_CATALOG_REFRESH_AT] ?: d.lastCatalogRefreshAt,
            timerFocusMinutes = p[Keys.TIMER_FOCUS_MINUTES] ?: d.timerFocusMinutes,
            timerBreakMinutes = p[Keys.TIMER_BREAK_MINUTES] ?: d.timerBreakMinutes,
            timerLongBreakMinutes = p[Keys.TIMER_LONG_BREAK_MINUTES] ?: d.timerLongBreakMinutes,
        )
    }

    /** The stored key names (stable: they are part of backups). */
    object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val READER_TEXT_ZOOM = intPreferencesKey("reader_text_zoom")
        val KEEP_SCREEN_ON = booleanPreferencesKey("keep_screen_on")
        val DAILY_GOAL_MINUTES = intPreferencesKey("daily_goal_minutes")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val USER_NAME = stringPreferencesKey("user_name")
        val EXAM_NAME = stringPreferencesKey("exam_name")
        val EXAM_DATE = longPreferencesKey("exam_date")
        val WIFI_ONLY_DOWNLOADS = booleanPreferencesKey("wifi_only_downloads")
        val LAST_CATALOG_REFRESH_AT = longPreferencesKey("last_catalog_refresh_at")
        val TIMER_FOCUS_MINUTES = intPreferencesKey("timer_focus_minutes")
        val TIMER_BREAK_MINUTES = intPreferencesKey("timer_break_minutes")
        val TIMER_LONG_BREAK_MINUTES = intPreferencesKey("timer_long_break_minutes")
    }

    companion object {
        const val FILE_NAME = "settings"
        const val MIN_TEXT_ZOOM = 80
        const val MAX_TEXT_ZOOM = 200
        val DEFAULTS = AppSettings()
    }
}
