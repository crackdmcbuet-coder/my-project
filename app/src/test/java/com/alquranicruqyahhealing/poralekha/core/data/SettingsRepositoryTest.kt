package com.alquranicruqyahhealing.poralekha.core.data

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsRepositoryTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private val scope = TestScope(UnconfinedTestDispatcher())

    private fun repository(storeScope: CoroutineScope, name: String = "settings"): SettingsRepository =
        SettingsRepository(
            PreferenceDataStoreFactory.create(scope = storeScope) { tmp.root.resolve("$name.preferences_pb") },
        )

    @Test
    fun `a fresh install has the documented defaults`() = scope.runTest {
        val settings = repository(backgroundScope).current()
        assertEquals(AppSettings(), settings)
        assertEquals(ThemeMode.AUTO, settings.themeMode)
        assertEquals(100, settings.readerTextZoom)
        assertEquals(60, settings.dailyGoalMinutes)
        assertEquals(false, settings.onboardingDone)
        assertEquals(false, settings.reminderEnabled)
        assertEquals(20 to 0, settings.reminderHour to settings.reminderMinute)
        assertNull(settings.examDate)
        assertEquals(true, settings.wifiOnlyDownloads)
        assertEquals(Triple(25, 5, 15), Triple(settings.timerFocusMinutes, settings.timerBreakMinutes, settings.timerLongBreakMinutes))
    }

    @Test
    fun `setters are reflected in the flows`() = scope.runTest {
        val repo = repository(backgroundScope)
        repo.setThemeMode(ThemeMode.DARK)
        repo.setReaderTextZoom(130)
        repo.setKeepScreenOn(true)
        repo.setDailyGoalMinutes(90)
        repo.setReminderEnabled(true)
        repo.setReminderTime(6, 45)
        repo.setOnboardingDone(true)
        repo.setUserName("  সাবিত ")
        repo.setExamName("মেডিকেল ভর্তি পরীক্ষা")
        repo.setExamDate(20_500L)
        repo.setWifiOnlyDownloads(false)
        repo.setLastCatalogRefreshAt(123_456L)
        repo.setTimerFocusMinutes(50)
        repo.setTimerBreakMinutes(10)
        repo.setTimerLongBreakMinutes(30)

        assertEquals(
            AppSettings(
                themeMode = ThemeMode.DARK,
                readerTextZoom = 130,
                keepScreenOn = true,
                dailyGoalMinutes = 90,
                reminderEnabled = true,
                reminderHour = 6,
                reminderMinute = 45,
                onboardingDone = true,
                userName = "সাবিত",
                examName = "মেডিকেল ভর্তি পরীক্ষা",
                examDate = 20_500L,
                wifiOnlyDownloads = false,
                lastCatalogRefreshAt = 123_456L,
                timerFocusMinutes = 50,
                timerBreakMinutes = 10,
                timerLongBreakMinutes = 30,
            ),
            repo.current(),
        )
        assertEquals(ThemeMode.DARK, repo.themeMode.first())
        assertEquals(true, repo.onboardingDone.first())
        assertEquals(20_500L, repo.examDate.first())

        repo.setExamDate(null)
        assertNull(repo.examDate.first())
    }

    @Test
    fun `out of range values are clamped`() = scope.runTest {
        val repo = repository(backgroundScope)
        repo.setReaderTextZoom(1000)
        repo.setReminderTime(99, -4)
        repo.setDailyGoalMinutes(0)
        val settings = repo.current()
        assertEquals(SettingsRepository.MAX_TEXT_ZOOM, settings.readerTextZoom)
        assertEquals(23 to 0, settings.reminderHour to settings.reminderMinute)
        assertEquals(5, settings.dailyGoalMinutes)
    }

    @Test
    fun `features can keep private keys`() = scope.runTest {
        val repo = repository(backgroundScope)
        val key = intPreferencesKey("flashcards.new_per_day")
        assertEquals(20, repo.value(key, 20).first())
        assertNull(repo.valueOrNull(key).first())
        repo.set(key, 35)
        assertEquals(35, repo.value(key, 20).first())
        repo.remove(key)
        assertNull(repo.valueOrNull(key).first())
        assertEquals(AppSettings(), repo.current())
    }
}
