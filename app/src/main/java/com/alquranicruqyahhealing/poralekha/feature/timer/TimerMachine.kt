package com.alquranicruqyahhealing.poralekha.feature.timer

import kotlinx.serialization.Serializable

@Serializable
enum class TimerPhase(val label: String) {
    FOCUS("ফোকাস"),
    SHORT_BREAK("ছোট বিরতি"),
    LONG_BREAK("বড় বিরতি");

    val isBreak: Boolean get() = this != FOCUS
}

@Serializable
enum class TimerStatus { IDLE, RUNNING, PAUSED }

/** Phase lengths, read from the settings each time they are needed. */
data class TimerConfig(
    val focusMinutes: Int = 25,
    val breakMinutes: Int = 5,
    val longBreakMinutes: Int = 15,
    /** A long break follows every this many focus periods. */
    val focusesPerCycle: Int = 4,
) {
    fun millis(phase: TimerPhase): Long = 60_000L * when (phase) {
        TimerPhase.FOCUS -> focusMinutes
        TimerPhase.SHORT_BREAK -> breakMinutes
        TimerPhase.LONG_BREAK -> longBreakMinutes
    }.coerceAtLeast(1)
}

/** A stretch during which a period really ran, between start / resume and pause / end. */
@Serializable
data class TimerSpan(val startedAt: Long, val endedAt: Long)

/**
 * The whole timer, as stored. A running period is an absolute end time ([endAt], epoch millis),
 * so nothing has to tick for it to stay correct across rotation, leaving the screen or process
 * death.
 */
@Serializable
data class TimerState(
    val phase: TimerPhase = TimerPhase.FOCUS,
    val status: TimerStatus = TimerStatus.IDLE,
    /** Length of the current period, fixed when it starts. Unused while idle (the settings decide). */
    val durationMillis: Long = 0L,
    /** RUNNING: when the period ends. */
    val endAt: Long = 0L,
    /** PAUSED: how much was left when it was paused. */
    val remainingMillis: Long = 0L,
    /** When the current period was first started. */
    val startedAt: Long = 0L,
    /** RUNNING: when it was last started or resumed. */
    val runningSince: Long = 0L,
    /** The stretches of the current period before its pauses. */
    val spans: List<TimerSpan> = emptyList(),
    /** Focus periods finished since the last long break. */
    val focusesInCycle: Int = 0,
    /** What the student says they are studying (a catalog section title); blank = not chosen. */
    val label: String = "",
    val labelSectionId: String? = null,
) {
    val isIdle: Boolean get() = status == TimerStatus.IDLE
    val isRunning: Boolean get() = status == TimerStatus.RUNNING
    val isPaused: Boolean get() = status == TimerStatus.PAUSED

    fun totalMillis(config: TimerConfig): Long = if (isIdle) config.millis(phase) else durationMillis

    fun remainingMillis(now: Long, config: TimerConfig): Long = when (status) {
        TimerStatus.IDLE -> config.millis(phase)
        TimerStatus.RUNNING -> (endAt - now).coerceIn(0L, durationMillis)
        TimerStatus.PAUSED -> remainingMillis.coerceIn(0L, durationMillis)
    }
}

/** A period that just ended, either by running out ([completed]) or by being skipped. */
@Serializable
data class FinishedPhase(
    val phase: TimerPhase,
    val completed: Boolean,
    /** Focus time to add to the study log; 0 for breaks and for focus periods skipped too early. */
    val seconds: Int,
    val startedAt: Long,
    val endedAt: Long,
    val label: String = "",
    /** When it really ran; more than one stretch when it was paused. */
    val spans: List<TimerSpan> = emptyList(),
)

/** Today's finished focus work, shown under the timer. */
@Serializable
data class TimerDayStats(
    val dayKey: String = "",
    /** Focus periods that ran to the end. */
    val focuses: Int = 0,
    /** Logged focus seconds, including the part of skipped periods that counted. */
    val seconds: Int = 0,
) {
    fun on(day: String): TimerDayStats = if (dayKey == day) this else TimerDayStats(dayKey = day)
}

/** Everything the timer persists, read and written in one piece. */
@Serializable
data class TimerSnapshot(
    val state: TimerState = TimerState(),
    val stats: TimerDayStats = TimerDayStats(),
    /** Focus time that still has to be written to the study log (see TimerController). */
    val pending: List<FinishedPhase> = emptyList(),
)

sealed interface TimerAction {
    /** Starts an idle period or resumes a paused one. */
    data object Start : TimerAction
    data object Pause : TimerAction

    /** Ends the current period now and moves to the next one. */
    data object Skip : TimerAction

    /** Rewinds the current period and stops. */
    data object Reset : TimerAction

    /** Only checks whether the running period has ended. */
    data object Tick : TimerAction

    /** Jumps to a phase; only possible while idle. */
    data class Select(val phase: TimerPhase) : TimerAction
    data class SetLabel(val label: String, val sectionId: String?) : TimerAction
}

data class TimerTransition(val state: TimerState, val finished: FinishedPhase? = null)

data class TimerReduction(val snapshot: TimerSnapshot, val finished: List<FinishedPhase>)

/** The Pomodoro rules as pure functions of the state and the current time. */
object TimerMachine {
    /** A skipped focus period counts as study time only from this many seconds. */
    const val MIN_PARTIAL_SECONDS = 60

    /**
     * A period found finished this long after its end (alarm lost after a force stop, a restored
     * backup…) is closed without logging: nobody knows any more whether that time was really spent
     * studying.
     */
    const val STALE_MILLIS = 12 * 3_600_000L

    fun start(state: TimerState, config: TimerConfig, now: Long): TimerState = when (state.status) {
        TimerStatus.RUNNING -> state
        TimerStatus.PAUSED -> state.copy(
            status = TimerStatus.RUNNING,
            endAt = now + state.remainingMillis.coerceIn(0L, state.durationMillis),
            remainingMillis = 0L,
            runningSince = now,
        )
        TimerStatus.IDLE -> {
            val duration = config.millis(state.phase)
            state.copy(
                status = TimerStatus.RUNNING,
                durationMillis = duration,
                endAt = now + duration,
                remainingMillis = 0L,
                startedAt = now,
                runningSince = now,
                spans = emptyList(),
            )
        }
    }

    fun pause(state: TimerState, now: Long): TimerState =
        if (!state.isRunning) state
        else state.copy(
            status = TimerStatus.PAUSED,
            remainingMillis = (state.endAt - now).coerceIn(0L, state.durationMillis),
            endAt = 0L,
            runningSince = 0L,
            spans = spansUntil(state, now),
        )

    /** Every stretch of the current period up to [now]. */
    private fun spansUntil(state: TimerState, now: Long): List<TimerSpan> {
        val end = minOf(now, state.endAt)
        return if (state.isRunning && state.runningSince in 1 until end) state.spans + TimerSpan(state.runningSince, end) else state.spans
    }

    /**
     * The study-log entries of a finished focus: one per stretch it ran, so that a pause does not
     * count as part of it. Their seconds add up to [FinishedPhase.seconds].
     */
    fun logEntries(finished: FinishedPhase): List<FinishedPhase> {
        if (finished.spans.isEmpty()) return listOf(finished)
        var millis = 0L
        var logged = 0
        return finished.spans.map { span ->
            millis += span.endedAt - span.startedAt
            val upTo = minOf(millis / 1000L, finished.seconds.toLong()).toInt()
            val seconds = upTo - logged
            logged = upTo
            finished.copy(seconds = seconds, startedAt = span.startedAt, endedAt = span.endedAt, spans = emptyList())
        }.filter { it.seconds > 0 }
    }

    /** Ends a running period whose time is up; the next period waits idle for the student. */
    fun completeIfDue(state: TimerState, config: TimerConfig, now: Long): TimerTransition {
        if (!state.isRunning || now < state.endAt) return TimerTransition(state)
        val finished = FinishedPhase(
            phase = state.phase,
            completed = true,
            seconds = if (state.phase == TimerPhase.FOCUS) (state.durationMillis / 1000L).toInt() else 0,
            startedAt = state.startedAt,
            endedAt = state.endAt,
            label = state.label,
            spans = spansUntil(state, state.endAt),
        )
        return TimerTransition(next(state, config), finished)
    }

    fun skip(state: TimerState, config: TimerConfig, now: Long): TimerTransition {
        if (state.isIdle) return TimerTransition(next(state, config))
        val left = if (state.isRunning) (state.endAt - now).coerceIn(0L, state.durationMillis)
        else state.remainingMillis.coerceIn(0L, state.durationMillis)
        val elapsedSeconds = ((state.durationMillis - left) / 1000L).toInt()
        val finished = FinishedPhase(
            phase = state.phase,
            completed = false,
            seconds = if (state.phase == TimerPhase.FOCUS && elapsedSeconds >= MIN_PARTIAL_SECONDS) elapsedSeconds else 0,
            startedAt = state.startedAt,
            endedAt = now,
            label = state.label,
            spans = spansUntil(state, now),
        )
        return TimerTransition(next(state, config), finished)
    }

    fun reset(state: TimerState): TimerState = idle(state, state.phase, state.focusesInCycle)

    fun select(state: TimerState, phase: TimerPhase): TimerState =
        if (state.isIdle) idle(state, phase, state.focusesInCycle) else state

    /** The idle state that follows the current period. */
    fun next(state: TimerState, config: TimerConfig): TimerState = when (state.phase) {
        TimerPhase.FOCUS -> {
            val done = state.focusesInCycle + 1
            if (done >= config.focusesPerCycle.coerceAtLeast(1)) idle(state, TimerPhase.LONG_BREAK, done)
            else idle(state, TimerPhase.SHORT_BREAK, done)
        }
        TimerPhase.SHORT_BREAK -> idle(state, TimerPhase.FOCUS, state.focusesInCycle)
        TimerPhase.LONG_BREAK -> idle(state, TimerPhase.FOCUS, 0)
    }

    /** Whether a finished period adds study time. */
    fun shouldLog(finished: FinishedPhase, now: Long): Boolean =
        finished.phase == TimerPhase.FOCUS && finished.seconds > 0 && now - finished.endedAt <= STALE_MILLIS

    /**
     * Applies [action] to the stored snapshot. Whatever the action, a running period whose time is
     * up is closed first, so every caller (screen, alarm, boot) converges on the same result and a
     * finished focus period enters [TimerSnapshot.pending] exactly once.
     * @param dayKey the local day of a moment; a period counts for the day it ended on
     */
    fun reduce(snapshot: TimerSnapshot, action: TimerAction, config: TimerConfig, now: Long, dayKey: (Long) -> String): TimerReduction {
        val finished = mutableListOf<FinishedPhase>()
        val due = completeIfDue(snapshot.state, config, now)
        due.finished?.let(finished::add)
        var state = due.state
        when (action) {
            TimerAction.Tick -> Unit
            TimerAction.Start -> state = start(state, config, now)
            TimerAction.Pause -> state = pause(state, now)
            TimerAction.Reset -> state = reset(state)
            is TimerAction.Select -> state = select(state, action.phase)
            is TimerAction.SetLabel -> state = state.copy(label = action.label.trim(), labelSectionId = action.sectionId)
            // Skipping right as the period runs out must not skip the next one as well.
            TimerAction.Skip -> if (due.finished == null) {
                val skipped = skip(state, config, now)
                skipped.finished?.let(finished::add)
                state = skipped.state
            }
        }
        val today = dayKey(now)
        var stats = snapshot.stats.on(today)
        var pending = snapshot.pending
        for (f in finished) {
            if (!shouldLog(f, now)) continue
            pending = pending + logEntries(f)
            if (dayKey(f.endedAt) != today) continue // found after midnight: not today's work
            stats = stats.copy(focuses = stats.focuses + if (f.completed) 1 else 0, seconds = stats.seconds + f.seconds)
        }
        return TimerReduction(TimerSnapshot(state, stats, pending), finished)
    }

    private fun idle(state: TimerState, phase: TimerPhase, focusesInCycle: Int): TimerState = TimerState(
        phase = phase,
        status = TimerStatus.IDLE,
        focusesInCycle = focusesInCycle,
        label = state.label,
        labelSectionId = state.labelSectionId,
    )
}
