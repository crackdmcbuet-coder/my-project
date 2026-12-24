package com.alquranicruqyahhealing.poralekha.feature.timer

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.util.WeakHashMap
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/** Arms and cancels the "period is over" wake-up. */
interface TimerAlarms {
    fun schedule(endAt: Long)
    fun cancel()
}

/** Tells the student that a period ended (notification, or sound and vibration in the app). */
fun interface TimerFeedback {
    fun onFinished(finished: FinishedPhase, next: TimerState, config: TimerConfig, now: Long)
}

/**
 * The one place that changes the timer. Screen, alarm receiver and boot receiver all call
 * [dispatch]; it is serialised, so a focus period that ran out is closed and logged exactly once
 * no matter who notices first.
 *
 * One instance per [AppContainer] (see [from]); it outlives the screen but holds no UI.
 */
class TimerController(
    private val store: TimerStore,
    private val settings: SettingsRepository,
    private val study: StudyRepository,
    private val clock: Clock,
    private val scope: CoroutineScope,
    private val alarms: TimerAlarms,
    private val feedback: TimerFeedback,
) {
    private val mutex = Mutex()
    private var watcher: Job? = null

    val snapshot: Flow<TimerSnapshot> = store.snapshot

    suspend fun config(): TimerConfig = settings.current().let {
        TimerConfig(it.timerFocusMinutes, it.timerBreakMinutes, it.timerLongBreakMinutes)
    }

    /**
     * Applies [action] and everything that follows from it (study log, wake-ups, feedback). The
     * work runs on the controller's own scope, so it finishes even when the screen that asked for
     * it goes away in the middle.
     */
    suspend fun dispatch(action: TimerAction): TimerSnapshot = scope.async { apply(action) }.await()

    private suspend fun apply(action: TimerAction): TimerSnapshot = mutex.withLock {
        val config = config()
        val now = clock.now()
        var finished = emptyList<FinishedPhase>()
        var snapshot = store.update { old ->
            TimerMachine.reduce(old, action, config, now) { Days.toKey(Days.epochDay(it, clock.zone())) }.also { finished = it.finished }.snapshot
        }
        snapshot = flushPending(snapshot)
        syncWakeUps(snapshot.state)
        for (f in finished) {
            if (f.completed && now - f.endedAt <= FEEDBACK_MILLIS) {
                runCatching { feedback.onFinished(f, snapshot.state, config, now) }
            }
        }
        snapshot
    }

    /**
     * Writes finished focus time to the study log. An entry leaves [TimerSnapshot.pending] only
     * after it was stored, so a failed write is retried by the next [dispatch].
     */
    private suspend fun flushPending(snapshot: TimerSnapshot): TimerSnapshot {
        var current = snapshot
        for (entry in snapshot.pending) {
            try {
                study.logSession(
                    source = StudySource.TIMER,
                    seconds = entry.seconds,
                    title = entry.label.ifBlank { null },
                    startedAt = entry.startedAt,
                )
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                break
            }
            current = store.update { it.copy(pending = it.pending - entry) }
        }
        return current
    }

    /** Keeps the alarm, and a cheaper in-process timer for while the app is alive, in step with the state. */
    private fun syncWakeUps(state: TimerState) {
        watcher?.cancel()
        watcher = null
        if (!state.isRunning) {
            alarms.cancel()
            return
        }
        alarms.schedule(state.endAt)
        val wait = (state.endAt - clock.now()).coerceAtLeast(0L)
        watcher = scope.launch {
            delay(wait + 50L)
            // A sibling coroutine: the check re-arms the wake-ups, which cancels this watcher.
            scope.launch { runCatching { dispatch(TimerAction.Tick) } }
        }
    }

    companion object {
        /**
         * How late "the period is over" is still news. Covers an inexact alarm in Doze, but not a
         * phone that was off: hours later the message would only be confusing.
         */
        const val FEEDBACK_MILLIS = 30 * 60_000L

        private val instances = WeakHashMap<AppContainer, TimerController>()

        fun from(container: AppContainer): TimerController = synchronized(instances) {
            instances.getOrPut(container) {
                TimerController(
                    store = TimerStore(container.settings.store),
                    settings = container.settings,
                    study = container.studyRepository,
                    clock = container.clock,
                    scope = container.appScope,
                    alarms = AndroidTimerAlarms(container.appContext),
                    feedback = TimerNotifier.from(container.appContext),
                )
            }
        }
    }
}

/** The real alarm: a broadcast to [TimerAlarmReceiver]. */
class AndroidTimerAlarms(context: Context) : TimerAlarms {
    private val context = context.applicationContext

    private fun operation(requestCode: Int): PendingIntent = PendingIntent.getBroadcast(
        context,
        requestCode,
        Intent(context, TimerAlarmReceiver::class.java).setAction(ACTION_FINISHED),
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
    )

    override fun schedule(endAt: Long) {
        // An inexact alarm may be deferred by most of the period it waits for. A second one with
        // the shortest window the system grants is on time unless the phone is in Doze. Whichever
        // comes first closes the period, which cancels both.
        if (WakeAlarm.set(context, endAt, operation(REQUEST_CODE)) == WakeAlarm.Mode.EXACT) {
            WakeAlarm.cancel(context, operation(REQUEST_CODE_WINDOW))
        } else {
            WakeAlarm.setWindow(context, endAt, operation(REQUEST_CODE_WINDOW))
        }
    }

    override fun cancel() {
        WakeAlarm.cancel(context, operation(REQUEST_CODE))
        WakeAlarm.cancel(context, operation(REQUEST_CODE_WINDOW))
    }

    companion object {
        const val ACTION_FINISHED = "com.alquranicruqyahhealing.poralekha.timer.FINISHED"
        private const val REQUEST_CODE = 2001
        private const val REQUEST_CODE_WINDOW = 2002
    }
}
