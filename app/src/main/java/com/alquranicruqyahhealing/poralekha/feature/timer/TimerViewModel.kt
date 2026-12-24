package com.alquranicruqyahhealing.poralekha.feature.timer

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** A catalog section offered as "what are you studying". */
data class TimerSubject(val id: String, val emoji: String, val title: String)

data class TimerUiState(
    val loading: Boolean = true,
    val state: TimerState = TimerState(),
    val config: TimerConfig = TimerConfig(),
    val now: Long = 0L,
    val stats: TimerDayStats = TimerDayStats(),
    val subjects: List<TimerSubject> = emptyList(),
    val subjectsLoaded: Boolean = false,
    /** The notification permission was already explained once; do not nag again. */
    val permissionAsked: Boolean = true,
) {
    val totalMillis: Long get() = state.totalMillis(config)
    val remainingMillis: Long get() = state.remainingMillis(now, config)

    /** Whole seconds left, rounded up so the display reaches zero only at the very end. */
    val remainingSeconds: Long get() = (remainingMillis + 999L) / 1000L

    /** 1 = full ring, 0 = time is up. */
    val fraction: Float get() = if (totalMillis <= 0L) 0f else (remainingMillis.toFloat() / totalMillis).coerceIn(0f, 1f)
}

class TimerViewModel(
    private val controller: TimerController,
    private val settings: SettingsRepository,
    catalog: CatalogRepository,
    private val clock: Clock,
) : ViewModel() {

    private val configFlow: Flow<TimerConfig> = settings.settings
        .map { TimerConfig(it.timerFocusMinutes, it.timerBreakMinutes, it.timerLongBreakMinutes) }
        .distinctUntilChanged()

    /** The current time, refreshed a few times a second only while a period is running. */
    @OptIn(ExperimentalCoroutinesApi::class)
    private val nowFlow: Flow<Long> = controller.snapshot
        .map { it.state.status to it.state.endAt }
        .distinctUntilChanged()
        .flatMapLatest { (status, _) ->
            flow {
                emit(clock.now())
                while (status == TimerStatus.RUNNING) {
                    delay(TICK_MILLIS)
                    emit(clock.now())
                }
            }
        }

    private val subjectsFlow: Flow<Pair<Boolean, List<TimerSubject>>> =
        combine(catalog.loaded, catalog.catalog) { loaded, value ->
            loaded to value.sections.map { TimerSubject(it.id, it.emoji, it.title) }
        }

    val ui: StateFlow<TimerUiState> = combine(
        controller.snapshot,
        configFlow,
        nowFlow,
        subjectsFlow,
        settings.value(PERMISSION_ASKED, false),
    ) { snapshot, config, now, subjects, asked ->
        TimerUiState(
            loading = false,
            state = snapshot.state,
            config = config,
            now = now,
            stats = snapshot.stats.on(clock.todayKey()),
            subjects = subjects.second,
            subjectsLoaded = subjects.first,
            permissionAsked = asked,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), TimerUiState())

    private val _messages = Channel<String>(Channel.BUFFERED)

    /** One-off messages for the snackbar. */
    val messages: Flow<String> = _messages.receiveAsFlow()

    /**
     * Brings the stored timer up to date: closes a period that ended while the app was away and
     * re-arms the wake-ups after a process restart. Called whenever the screen comes to the front.
     */
    fun refresh() = send(TimerAction.Tick)

    fun start() = send(TimerAction.Start)
    fun pause() = send(TimerAction.Pause)
    fun skip() = send(TimerAction.Skip)
    fun reset() = send(TimerAction.Reset)
    fun select(phase: TimerPhase) = send(TimerAction.Select(phase))
    fun setSubject(subject: TimerSubject?) = send(TimerAction.SetLabel(subject?.title.orEmpty(), subject?.id))

    fun setFocusMinutes(minutes: Int) = save { settings.setTimerFocusMinutes(minutes) }
    fun setBreakMinutes(minutes: Int) = save { settings.setTimerBreakMinutes(minutes) }
    fun setLongBreakMinutes(minutes: Int) = save { settings.setTimerLongBreakMinutes(minutes) }
    fun markPermissionAsked() = save { settings.set(PERMISSION_ASKED, true) }

    private fun send(action: TimerAction) = save { controller.dispatch(action) }

    private fun save(block: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                block()
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _messages.trySend("সেভ করা গেল না। আবার চেষ্টা করো।")
            }
        }
    }

    companion object {
        private const val TICK_MILLIS = 250L
        val PERMISSION_ASKED = booleanPreferencesKey("timer.permission_asked")
    }
}
