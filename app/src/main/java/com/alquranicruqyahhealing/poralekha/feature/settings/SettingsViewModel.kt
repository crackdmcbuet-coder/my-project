package com.alquranicruqyahhealing.poralekha.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRefresher
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.today
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class SettingsUiState(
    /** False until the stored settings have been read. */
    val loaded: Boolean = false,
    val settings: AppSettings = AppSettings(),
    val today: Long = 0L,
    val downloadCount: Int = 0,
    val downloadBytes: Long = 0L,
    val catalogPages: Int = 0,
    val now: Long = 0L,
    val refresh: RefreshState = RefreshState.Idle,
    /** A destructive action is running; its buttons are disabled meanwhile. */
    val working: Boolean = false,
)

class SettingsViewModel(
    private val settings: SettingsRepository,
    private val studyRepository: StudyRepository,
    private val offlineManager: OfflineManager,
    private val catalogRefresher: CatalogRefresher,
    catalogPages: Flow<Int>,
    private val clock: Clock,
    /** Re-arms or cancels the daily reminder from the stored settings. */
    private val rescheduleReminder: suspend () -> Unit,
    /** Deletes everything the app stores (see [AppDataReset]). */
    private val wipeEverything: suspend () -> Unit,
) : ViewModel() {

    private data class Downloads(val count: Int = 0, val bytes: Long = 0L)

    private data class Transient(val refresh: RefreshState = RefreshState.Idle, val working: Boolean = false)

    private val transient = MutableStateFlow(Transient())
    private val stepLock = Mutex()

    private val downloads: Flow<Downloads> = offlineManager.observeAll()
        .map { list ->
            val bytes = try {
                offlineManager.totalBytes()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                list.sumOf { it.bytes }
            }
            Downloads(list.size, bytes)
        }
        .catch { emit(Downloads()) }

    val uiState: StateFlow<SettingsUiState> =
        combine(settings.settings, downloads, catalogPages, transient) { stored, saved, pages, extra ->
            SettingsUiState(
                loaded = true,
                settings = stored,
                today = clock.today(),
                downloadCount = saved.count,
                downloadBytes = saved.bytes,
                catalogPages = pages,
                now = clock.now(),
                refresh = extra.refresh,
                working = extra.working,
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SettingsUiState())

    private val messageChannel = Channel<String>(Channel.BUFFERED)

    /** One-off confirmations for the snackbar. */
    val messages: Flow<String> = messageChannel.receiveAsFlow()

    fun setUserName(name: String) = save { setUserName(name.take(SettingsOptions.MAX_NAME_LENGTH)) }

    fun setExamName(name: String) = save { setExamName(name.take(SettingsOptions.MAX_EXAM_NAME_LENGTH)) }

    fun setExamDate(epochDay: Long?) = save { setExamDate(epochDay) }

    fun setThemeMode(mode: ThemeMode) = save { setThemeMode(mode) }

    fun setReaderTextZoom(percent: Int) = save { setReaderTextZoom(percent) }

    fun setKeepScreenOn(enabled: Boolean) = save { setKeepScreenOn(enabled) }

    fun setDailyGoal(minutes: Int) = save { setDailyGoalMinutes(minutes) }

    fun stepDailyGoal(up: Boolean) = step(SettingsOptions.DAILY_GOAL, up, { dailyGoalMinutes }) { setDailyGoalMinutes(it) }

    fun stepTimerFocus(up: Boolean) = step(SettingsOptions.TIMER_FOCUS, up, { timerFocusMinutes }) { setTimerFocusMinutes(it) }

    fun stepTimerBreak(up: Boolean) = step(SettingsOptions.TIMER_BREAK, up, { timerBreakMinutes }) { setTimerBreakMinutes(it) }

    fun stepTimerLongBreak(up: Boolean) =
        step(SettingsOptions.TIMER_LONG_BREAK, up, { timerLongBreakMinutes }) { setTimerLongBreakMinutes(it) }

    fun setWifiOnlyDownloads(enabled: Boolean) = save { setWifiOnlyDownloads(enabled) }

    fun setReminderEnabled(enabled: Boolean) {
        store {
            settings.setReminderEnabled(enabled)
            rescheduleReminder()
        }
    }

    fun setReminderTime(hour: Int, minute: Int) {
        store {
            settings.setReminderTime(hour, minute)
            rescheduleReminder()
            messageChannel.send("রিমাইন্ডার ${Bn.timeOfDay(hour.coerceIn(0, 23), minute.coerceIn(0, 59))}-এ বাজবে")
        }
    }

    fun refreshCatalog() {
        if (transient.value.refresh == RefreshState.Running) return
        transient.update { it.copy(refresh = RefreshState.Running) }
        viewModelScope.launch {
            val result = catalogRefresher.refresh()
            val state = result.fold(
                onSuccess = { RefreshState.Done(it.pageCount) },
                onFailure = { RefreshState.Failed(RefreshFailure.of(it)) },
            )
            transient.update { it.copy(refresh = state) }
        }
    }

    fun clearDownloads() = destructive("অফলাইনে সেভ করা সব পেজ মুছে ফেলা হয়েছে") { offlineManager.removeAll() }

    fun clearHistory() = destructive("পড়ার ইতিহাস মুছে ফেলা হয়েছে") { studyRepository.clearHistory() }

    /** Wipes everything; the app then restarts from the welcome screens. */
    fun resetEverything() = destructive(doneMessage = null) { wipeEverything() }

    private fun save(write: suspend SettingsRepository.() -> Unit) {
        store { settings.write() }
    }

    /** Runs a settings write; full or failing storage is reported instead of crashing the app. */
    private fun store(block: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                block()
            } catch (_: IOException) {
                messageChannel.send("সেভ করা গেল না। আবার চেষ্টা করো।")
            }
        }
    }

    /** Read-then-write, one at a time: two quick taps must move two steps, not read the same value twice. */
    private fun step(steps: Steps, up: Boolean, read: AppSettings.() -> Int, write: suspend SettingsRepository.(Int) -> Unit) {
        store {
            stepLock.withLock {
                val current = settings.current().read()
                settings.write(if (up) steps.up(current) else steps.down(current))
            }
        }
    }

    private fun destructive(doneMessage: String?, action: suspend () -> Unit) {
        if (transient.value.working) return
        transient.update { it.copy(working = true) }
        viewModelScope.launch {
            try {
                action()
                doneMessage?.let { messageChannel.send(it) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                messageChannel.send("কাজটা করা যায়নি। আবার চেষ্টা করো।")
            } finally {
                transient.update { it.copy(working = false) }
            }
        }
    }
}
