package com.alquranicruqyahhealing.poralekha.feature.timer

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** The Pomodoro rules: pure functions of the stored state and an injected "now". */
class TimerMachineTest {
    private val config = TimerConfig(focusMinutes = 25, breakMinutes = 5, longBreakMinutes = 15)
    private val t0 = 1_800_000_000_000L
    private val minute = 60_000L
    private val day = "2026-12-24"

    private fun reduce(snapshot: TimerSnapshot, action: TimerAction, now: Long, today: String = day) =
        TimerMachine.reduce(snapshot, action, config, now) { today }

    @Test
    fun `an idle timer shows the configured length and follows a changed setting`() {
        val idle = TimerState()
        assertEquals(25 * minute, idle.remainingMillis(t0, config))
        assertEquals(40 * minute, idle.remainingMillis(t0, config.copy(focusMinutes = 40)))
        assertEquals(40 * minute, idle.totalMillis(config.copy(focusMinutes = 40)))
    }

    @Test
    fun `starting fixes an absolute end time that no later setting change moves`() {
        val running = TimerMachine.start(TimerState(), config, t0)
        assertEquals(TimerStatus.RUNNING, running.status)
        assertEquals(t0 + 25 * minute, running.endAt)
        assertEquals(t0, running.startedAt)
        assertEquals(15 * minute, running.remainingMillis(t0 + 10 * minute, config.copy(focusMinutes = 50)))
        assertEquals(25 * minute, running.totalMillis(config.copy(focusMinutes = 50)))
        // Starting again while running changes nothing.
        assertEquals(running, TimerMachine.start(running, config, t0 + minute))
    }

    @Test
    fun `remaining time never leaves the 0 to duration range even if the clock jumps`() {
        val running = TimerMachine.start(TimerState(), config, t0)
        assertEquals(0L, running.remainingMillis(t0 + 26 * minute, config))
        assertEquals(25 * minute, running.remainingMillis(t0 - 3 * minute, config))
    }

    @Test
    fun `pause keeps what was left and resume moves the end time by the pause`() {
        val running = TimerMachine.start(TimerState(), config, t0)
        val paused = TimerMachine.pause(running, t0 + 10 * minute)
        assertEquals(TimerStatus.PAUSED, paused.status)
        assertEquals(15 * minute, paused.remainingMillis)
        assertEquals(15 * minute, paused.remainingMillis(t0 + 99 * minute, config))

        val resumed = TimerMachine.start(paused, config, t0 + 30 * minute)
        assertEquals(TimerStatus.RUNNING, resumed.status)
        assertEquals(t0 + 45 * minute, resumed.endAt)
        assertEquals(t0, resumed.startedAt)
        assertEquals(25 * minute, resumed.durationMillis)
        // Pausing something that is not running is a no-op.
        assertEquals(paused, TimerMachine.pause(paused, t0 + 31 * minute))
    }

    @Test
    fun `a period is not finished one millisecond before its end and is at the end`() {
        val running = TimerMachine.start(TimerState(), config, t0)
        val early = TimerMachine.completeIfDue(running, config, running.endAt - 1)
        assertNull(early.finished)
        assertEquals(running, early.state)

        val done = TimerMachine.completeIfDue(running, config, running.endAt)
        val finished = done.finished!!
        assertTrue(finished.completed)
        assertEquals(TimerPhase.FOCUS, finished.phase)
        assertEquals(25 * 60, finished.seconds)
        assertEquals(t0, finished.startedAt)
        assertEquals(running.endAt, finished.endedAt)
        assertEquals(TimerPhase.SHORT_BREAK, done.state.phase)
        assertEquals(TimerStatus.IDLE, done.state.status)
        assertEquals(1, done.state.focusesInCycle)
    }

    @Test
    fun `a paused focus counts only the time it actually ran`() {
        var state = TimerMachine.start(TimerState(), config, t0)
        state = TimerMachine.pause(state, t0 + 5 * minute)
        state = TimerMachine.start(state, config, t0 + 60 * minute)
        val done = TimerMachine.completeIfDue(state, config, t0 + 80 * minute)
        assertEquals(25 * 60, done.finished!!.seconds)
        assertEquals(t0 + 80 * minute, done.finished!!.endedAt)
    }

    @Test
    fun `every fourth focus is followed by a long break and the cycle starts over`() {
        var state = TimerState()
        var now = t0
        val phases = mutableListOf<TimerPhase>()
        repeat(10) {
            state = TimerMachine.start(state, config, now)
            now = state.endAt
            state = TimerMachine.completeIfDue(state, config, now).state
            phases += state.phase
        }
        assertEquals(
            listOf(
                TimerPhase.SHORT_BREAK, TimerPhase.FOCUS, TimerPhase.SHORT_BREAK, TimerPhase.FOCUS,
                TimerPhase.SHORT_BREAK, TimerPhase.FOCUS, TimerPhase.LONG_BREAK, TimerPhase.FOCUS,
                TimerPhase.SHORT_BREAK, TimerPhase.FOCUS,
            ),
            phases,
        )
        assertEquals(1, state.focusesInCycle)
    }

    @Test
    fun `breaks add no study time`() {
        val idleBreak = TimerMachine.select(TimerState(), TimerPhase.LONG_BREAK)
        val running = TimerMachine.start(idleBreak, config, t0)
        assertEquals(t0 + 15 * minute, running.endAt)
        val done = TimerMachine.completeIfDue(running, config, running.endAt)
        assertEquals(0, done.finished!!.seconds)
        assertFalse(TimerMachine.shouldLog(done.finished!!, running.endAt))
        assertEquals(TimerPhase.FOCUS, done.state.phase)
        assertEquals(0, done.state.focusesInCycle)
    }

    @Test
    fun `skipping a focus keeps the minutes already studied but not a few seconds`() {
        val running = TimerMachine.start(TimerState(), config, t0)

        val late = TimerMachine.skip(running, config, t0 + 12 * minute + 30_000)
        assertFalse(late.finished!!.completed)
        assertEquals(12 * 60 + 30, late.finished!!.seconds)
        assertEquals(TimerPhase.SHORT_BREAK, late.state.phase)
        assertEquals(1, late.state.focusesInCycle)

        val early = TimerMachine.skip(running, config, t0 + 59_000)
        assertEquals(0, early.finished!!.seconds)

        val paused = TimerMachine.pause(running, t0 + 3 * minute)
        assertEquals(3 * 60, TimerMachine.skip(paused, config, t0 + 50 * minute).finished!!.seconds)

        // Skipping while idle just moves on.
        val idle = TimerMachine.skip(TimerState(), config, t0)
        assertNull(idle.finished)
        assertEquals(TimerPhase.SHORT_BREAK, idle.state.phase)
    }

    @Test
    fun `reset rewinds the period and keeps the cycle and the label`() {
        val labelled = TimerState(focusesInCycle = 2, label = "জীববিজ্ঞান", labelSectionId = "bio")
        val running = TimerMachine.start(labelled, config, t0)
        val reset = TimerMachine.reset(TimerMachine.pause(running, t0 + minute))
        assertEquals(labelled, reset)
    }

    @Test
    fun `a phase can only be chosen by hand while idle`() {
        assertEquals(TimerPhase.LONG_BREAK, TimerMachine.select(TimerState(), TimerPhase.LONG_BREAK).phase)
        val running = TimerMachine.start(TimerState(), config, t0)
        assertEquals(running, TimerMachine.select(running, TimerPhase.LONG_BREAK))
    }

    @Test
    fun `whoever notices the end first queues the focus exactly once`() {
        val started = reduce(TimerSnapshot(), TimerAction.Start, t0).snapshot
        val end = started.state.endAt

        val first = reduce(started, TimerAction.Tick, end + 500)
        assertEquals(1, first.finished.size)
        assertEquals(1, first.snapshot.pending.size)
        assertEquals(TimerDayStats(day, focuses = 1, seconds = 25 * 60), first.snapshot.stats)

        // The alarm, the in-process watcher and the screen may all tick again: nothing more happens.
        val second = reduce(first.snapshot, TimerAction.Tick, end + 900)
        assertTrue(second.finished.isEmpty())
        assertEquals(first.snapshot, second.snapshot)
    }

    @Test
    fun `an action arriving after the end closes the period before it applies`() {
        val started = reduce(TimerSnapshot(), TimerAction.Start, t0).snapshot
        val end = started.state.endAt

        // "Pause" pressed a moment too late: the focus is complete, nothing is paused.
        val paused = reduce(started, TimerAction.Pause, end + 10)
        assertEquals(1, paused.snapshot.pending.size)
        assertEquals(TimerStatus.IDLE, paused.snapshot.state.status)
        assertEquals(TimerPhase.SHORT_BREAK, paused.snapshot.state.phase)

        // "Skip" pressed a moment too late must not also skip the break.
        val skipped = reduce(started, TimerAction.Skip, end + 10)
        assertEquals(1, skipped.finished.size)
        assertTrue(skipped.finished.single().completed)
        assertEquals(TimerPhase.SHORT_BREAK, skipped.snapshot.state.phase)

        // "Start" pressed after the end starts the break that follows.
        val restarted = reduce(started, TimerAction.Start, end + 10)
        assertEquals(TimerPhase.SHORT_BREAK, restarted.snapshot.state.phase)
        assertEquals(end + 10 + 5 * minute, restarted.snapshot.state.endAt)
    }

    @Test
    fun `a skipped focus adds its minutes to the day but not to the finished count`() {
        val started = reduce(TimerSnapshot(), TimerAction.Start, t0).snapshot
        val skipped = reduce(started, TimerAction.Skip, t0 + 10 * minute)
        assertEquals(TimerDayStats(day, focuses = 0, seconds = 600), skipped.snapshot.stats)
        assertEquals(600, skipped.snapshot.pending.single().seconds)
    }

    @Test
    fun `the day's numbers start from zero on a new day`() {
        val yesterday = TimerSnapshot(stats = TimerDayStats("2026-12-23", focuses = 6, seconds = 9000))
        val started = reduce(yesterday, TimerAction.Start, t0).snapshot
        assertEquals(TimerDayStats(day), started.stats)
        val done = reduce(started, TimerAction.Tick, started.state.endAt)
        assertEquals(TimerDayStats(day, focuses = 1, seconds = 1500), done.snapshot.stats)
    }

    @Test
    fun `a focus found finished half a day late is closed without being logged`() {
        val started = reduce(TimerSnapshot(), TimerAction.Start, t0).snapshot
        val late = reduce(started, TimerAction.Tick, started.state.endAt + TimerMachine.STALE_MILLIS + 1)
        assertEquals(1, late.finished.size)
        assertTrue(late.snapshot.pending.isEmpty())
        assertEquals(0, late.snapshot.stats.focuses)
        assertEquals(TimerStatus.IDLE, late.snapshot.state.status)

        val inTime = reduce(started, TimerAction.Tick, started.state.endAt + TimerMachine.STALE_MILLIS)
        assertEquals(1, inTime.snapshot.pending.size)
    }

    @Test
    fun `the label is trimmed, kept across periods and can be cleared`() {
        val labelled = reduce(TimerSnapshot(), TimerAction.SetLabel("  রসায়ন ১ম পত্র ", "chem1"), t0).snapshot
        assertEquals("রসায়ন ১ম পত্র", labelled.state.label)
        val started = reduce(labelled, TimerAction.Start, t0).snapshot
        val done = reduce(started, TimerAction.Tick, started.state.endAt)
        assertEquals("রসায়ন ১ম পত্র", done.snapshot.pending.single().label)
        assertEquals("chem1", done.snapshot.state.labelSectionId)
        val cleared = reduce(done.snapshot, TimerAction.SetLabel("", null), t0).snapshot
        assertEquals("", cleared.state.label)
        assertNull(cleared.state.labelSectionId)
    }

    @Test
    fun `phase lengths are at least a minute`() {
        assertEquals(minute, TimerConfig(focusMinutes = 0).millis(TimerPhase.FOCUS))
        assertEquals(5 * minute, TimerConfig().millis(TimerPhase.SHORT_BREAK))
        assertEquals(15 * minute, TimerConfig().millis(TimerPhase.LONG_BREAK))
    }

    @Test
    fun `stored snapshots survive a round trip and garbage decodes to an idle timer`() {
        val started = reduce(TimerSnapshot(), TimerAction.SetLabel("পদার্থবিজ্ঞান", "physics"), t0).snapshot
        val done = reduce(reduce(started, TimerAction.Start, t0).snapshot, TimerAction.Skip, t0 + 5 * minute).snapshot
        val json = kotlinx.serialization.json.Json.encodeToString(TimerSnapshot.serializer(), done)
        assertEquals(done, TimerStore.decode(json))
        assertEquals(TimerSnapshot(), TimerStore.decode(null))
        assertEquals(TimerSnapshot(), TimerStore.decode("not json"))
        assertEquals(TimerSnapshot(), TimerStore.decode("{\"state\":{\"phase\":\"NAP\"}}"))
    }

    @Test
    fun `the finish message names the studied time and the break that follows`() {
        val started = reduce(TimerSnapshot(), TimerAction.Start, t0).snapshot
        val done = reduce(started, TimerAction.Tick, started.state.endAt)
        val finished = done.finished.single()
        assertEquals("ফোকাস শেষ!", TimerMessages.title(finished))
        assertEquals("দারুণ! ২৫ মিনিট মন দিয়ে পড়েছ। এবার ৫ মিনিট বিরতি নাও।", TimerMessages.text(finished, done.snapshot.state, config))

        val fourth = TimerSnapshot(state = TimerState(focusesInCycle = 3))
        val lastFocus = reduce(reduce(fourth, TimerAction.Start, t0).snapshot, TimerAction.Tick, t0 + 25 * minute)
        assertEquals(
            "দারুণ! ২৫ মিনিট মন দিয়ে পড়েছ। এবার ১৫ মিনিটের বড় বিরতি নাও।",
            TimerMessages.text(lastFocus.finished.single(), lastFocus.snapshot.state, config),
        )

        val breakDone = reduce(reduce(done.snapshot, TimerAction.Start, t0).snapshot, TimerAction.Tick, t0 + 5 * minute)
        assertEquals("বিরতি শেষ", TimerMessages.title(breakDone.finished.single()))
    }

    @Test
    fun `a paused focus is logged as the stretches it really ran`() {
        var snapshot = TimerSnapshot()
        snapshot = reduce(snapshot, TimerAction.Start, t0).snapshot
        snapshot = reduce(snapshot, TimerAction.Pause, t0 + 10 * minute + 500).snapshot
        snapshot = reduce(snapshot, TimerAction.Start, t0 + 60 * minute).snapshot
        val end = snapshot.state.endAt
        snapshot = reduce(snapshot, TimerAction.Tick, end + 3_000).snapshot

        assertEquals(listOf(t0, t0 + 60 * minute), snapshot.pending.map { it.startedAt })
        assertEquals(listOf(t0 + 10 * minute + 500, end), snapshot.pending.map { it.endedAt })
        assertEquals("nothing lost to rounding", 25 * 60, snapshot.pending.sumOf { it.seconds })
        assertEquals(1, snapshot.stats.focuses)
        assertEquals(TimerState(phase = TimerPhase.SHORT_BREAK, focusesInCycle = 1), snapshot.state)
    }

    @Test
    fun `a focus found after midnight does not count for the new day`() {
        val dayOf = { millis: Long -> if (millis < t0 + 30 * minute) "2026-12-24" else "2026-12-25" }
        val running = TimerMachine.reduce(TimerSnapshot(), TimerAction.Start, config, t0, dayOf).snapshot
        val found = TimerMachine.reduce(running, TimerAction.Tick, config, t0 + 40 * minute, dayOf).snapshot
        assertEquals(1, found.pending.size)
        assertEquals("2026-12-25", found.stats.dayKey)
        assertEquals(0, found.stats.focuses)
    }
}
