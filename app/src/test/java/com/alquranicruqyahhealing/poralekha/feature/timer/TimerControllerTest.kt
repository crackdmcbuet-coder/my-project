package com.alquranicruqyahhealing.poralekha.feature.timer

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepositoryImpl
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySessionEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import java.io.IOException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** The controller against the real settings store and study log, with a movable clock. */
@RunWith(RobolectricTestRunner::class)
class TimerControllerTest {
    private class FakeAlarms : TimerAlarms {
        var scheduledAt: Long? = null
        var cancels = 0
        override fun schedule(endAt: Long) {
            scheduledAt = endAt
        }

        override fun cancel() {
            scheduledAt = null
            cancels++
        }
    }

    private class RecordingFeedback : TimerFeedback {
        val finished = mutableListOf<FinishedPhase>()
        override fun onFinished(finished: FinishedPhase, next: TimerState, config: TimerConfig, now: Long) {
            synchronized(this.finished) { this.finished += finished }
        }
    }

    /** Fails the first [failures] writes of study time. */
    private class FlakyStudy(private val real: StudyRepository, var failures: Int) : StudyRepository by real {
        override suspend fun logSession(source: StudySource, seconds: Int, url: String?, title: String?, startedAt: Long?) {
            if (failures > 0) {
                failures--
                throw IOException("disk full")
            }
            real.logSession(source, seconds, url, title, startedAt)
        }
    }

    private lateinit var container: AppContainer
    private lateinit var scope: CoroutineScope
    private lateinit var study: StudyRepository
    private val clock = TestClock()
    private val alarms = FakeAlarms()
    private val feedback = RecordingFeedback()
    private val minute = 60_000L

    @Before
    fun setUp() {
        container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
        scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        study = StudyRepositoryImpl(container.database, clock)
    }

    @After
    fun tearDown() {
        scope.cancel()
        container.database.close()
    }

    /** A new controller over the same stored state, like the app process starting again. */
    private fun controller(
        study: StudyRepository = this.study,
        alarms: TimerAlarms = this.alarms,
    ) = TimerController(TimerStore(container.settings.store), container.settings, study, clock, scope, alarms, feedback)

    private suspend fun sessions(): List<StudySessionEntity> = container.database.studySessionDao().getAll()

    @Test
    fun `starting arms the alarm for the absolute end and pausing disarms it`() = runBlocking {
        val timer = controller()
        val t0 = clock.now()

        val running = timer.dispatch(TimerAction.Start)
        assertEquals(t0 + 25 * minute, running.state.endAt)
        assertEquals(t0 + 25 * minute, alarms.scheduledAt)
        assertEquals(running, timer.snapshot.first())

        clock.advanceSeconds(600)
        val paused = timer.dispatch(TimerAction.Pause)
        assertEquals(15 * minute, paused.state.remainingMillis)
        assertNull(alarms.scheduledAt)

        clock.advanceSeconds(3600)
        val resumed = timer.dispatch(TimerAction.Start)
        assertEquals(clock.now() + 15 * minute, resumed.state.endAt)
        assertEquals(resumed.state.endAt, alarms.scheduledAt)

        timer.dispatch(TimerAction.Reset)
        assertNull(alarms.scheduledAt)
        assertTrue(sessions().isEmpty())
    }

    @Test
    fun `the lengths come from the settings at the moment a period starts`() = runBlocking {
        container.settings.setTimerFocusMinutes(50)
        container.settings.setTimerBreakMinutes(10)
        val timer = controller()
        val running = timer.dispatch(TimerAction.Start)
        assertEquals(clock.now() + 50 * minute, running.state.endAt)

        container.settings.setTimerFocusMinutes(20) // does not touch the running period
        clock.advanceSeconds(50 * 60)
        val done = timer.dispatch(TimerAction.Tick)
        assertEquals(TimerPhase.SHORT_BREAK, done.state.phase)
        assertEquals(50 * 60, sessions().single().seconds)
        assertEquals(clock.now() + 10 * minute, timer.dispatch(TimerAction.Start).state.endAt)
    }

    @Test
    fun `a finished focus is logged exactly once however many callers notice it`() = runBlocking {
        val timer = controller()
        val t0 = clock.now()
        timer.dispatch(TimerAction.SetLabel("জীববিজ্ঞান ১ম পত্র", "bio1"))
        timer.dispatch(TimerAction.Start)
        clock.advanceSeconds(25 * 60 + 2)

        // The alarm receiver, the in-process watcher and the screen all report at once.
        List(8) { async(Dispatchers.Default) { timer.dispatch(TimerAction.Tick) } }.awaitAll()
        timer.dispatch(TimerAction.Tick)

        val session = sessions().single()
        assertEquals(StudySource.TIMER, session.source)
        assertEquals(25 * 60, session.seconds)
        assertEquals(t0, session.startedAt)
        assertEquals("জীববিজ্ঞান ১ম পত্র", session.title)
        assertEquals(25 * 60L, study.todaySeconds().first())

        val snapshot = timer.snapshot.first()
        assertTrue(snapshot.pending.isEmpty())
        assertEquals(1, snapshot.stats.focuses)
        assertEquals(TimerPhase.SHORT_BREAK, snapshot.state.phase)
        assertEquals(1, feedback.finished.size)
        assertNull(alarms.scheduledAt)
    }

    @Test
    fun `a focus that ended while the process was dead is logged once by the next process`() = runBlocking {
        controller().dispatch(TimerAction.Start)
        clock.advanceSeconds(40 * 60)

        // New process: the alarm receiver and then the screen each build their own view of the store.
        val afterDeath = controller()
        val done = afterDeath.dispatch(TimerAction.Tick)
        assertEquals(TimerStatus.IDLE, done.state.status)
        assertEquals(TimerPhase.SHORT_BREAK, done.state.phase)
        controller().dispatch(TimerAction.Tick)

        assertEquals(25 * 60, sessions().single().seconds)
        assertEquals(1, feedback.finished.size)
    }

    @Test
    fun `a new process re-arms the alarm of a period that is still running`() = runBlocking {
        val running = controller().dispatch(TimerAction.Start)
        clock.advanceSeconds(10 * 60)

        val freshAlarms = FakeAlarms()
        val snapshot = controller(alarms = freshAlarms).dispatch(TimerAction.Tick)
        assertEquals(TimerStatus.RUNNING, snapshot.state.status)
        assertEquals(running.state.endAt, freshAlarms.scheduledAt)
        assertTrue(sessions().isEmpty())
    }

    @Test
    fun `study time that could not be written is kept and written by the next call`() = runBlocking {
        val timer = controller(study = FlakyStudy(study, failures = 1))
        timer.dispatch(TimerAction.Start)
        clock.advanceSeconds(25 * 60)

        val failed = timer.dispatch(TimerAction.Tick)
        assertEquals(1, failed.pending.size)
        assertTrue(sessions().isEmpty())

        val retried = timer.dispatch(TimerAction.Tick)
        assertTrue(retried.pending.isEmpty())
        assertEquals(25 * 60, sessions().single().seconds)
        timer.dispatch(TimerAction.Tick)
        assertEquals(1, sessions().size)
    }

    @Test
    fun `skipping a focus logs the minutes studied so far and gives no finish signal`() = runBlocking {
        val timer = controller()
        timer.dispatch(TimerAction.Start)
        clock.advanceSeconds(7 * 60)
        val skipped = timer.dispatch(TimerAction.Skip)

        assertEquals(TimerPhase.SHORT_BREAK, skipped.state.phase)
        assertEquals(7 * 60, sessions().single().seconds)
        assertEquals(TimerDayStats(skipped.stats.dayKey, focuses = 0, seconds = 420), skipped.stats)
        assertTrue(feedback.finished.isEmpty())
        assertNull(alarms.scheduledAt)
    }

    @Test
    fun `a break ends with a signal but adds no study time`() = runBlocking {
        val timer = controller()
        timer.dispatch(TimerAction.Select(TimerPhase.SHORT_BREAK))
        timer.dispatch(TimerAction.Start)
        clock.advanceSeconds(5 * 60)
        val done = timer.dispatch(TimerAction.Tick)

        assertEquals(TimerPhase.FOCUS, done.state.phase)
        assertTrue(sessions().isEmpty())
        assertEquals(TimerPhase.SHORT_BREAK, feedback.finished.single().phase)
    }

    @Test
    fun `a period found finished long afterwards is closed silently`() = runBlocking {
        val timer = controller()
        timer.dispatch(TimerAction.Start)
        clock.advanceDays(2)
        val done = timer.dispatch(TimerAction.Tick)

        assertEquals(TimerStatus.IDLE, done.state.status)
        assertTrue(sessions().isEmpty())
        assertTrue(feedback.finished.isEmpty())
    }

    @Test
    fun `while the process lives the period is closed without waiting for the alarm`() = runBlocking {
        val timer = controller()
        val running = timer.dispatch(TimerAction.Start)
        // 150 ms before the end: this check re-arms the in-process watcher for the short rest.
        clock.millis = running.state.endAt - 150
        timer.dispatch(TimerAction.Tick)
        clock.millis = running.state.endAt + 1_000

        withTimeout(10_000) { while (sessions().isEmpty()) delay(25) }
        assertEquals(25 * 60, sessions().single().seconds)
        withTimeout(10_000) { while (feedback.finished.isEmpty()) delay(25) }
        assertEquals(TimerPhase.SHORT_BREAK, timer.snapshot.first().state.phase)
    }

    @Test
    fun `a focus found hours later is logged on its own day and gives no signal`() = runBlocking {
        clock.advanceSeconds(13 * 3600L + 1800) // 23:30
        val day = clock.todayKey()
        controller().dispatch(TimerAction.Start)
        clock.advanceSeconds(8 * 3600L)
        controller().dispatch(TimerAction.Tick)
        assertEquals(day, sessions().single().date)
        assertTrue(feedback.finished.isEmpty())
    }

    @Test
    fun `reading during a focus with a pause is counted once and the pause not at all`() = runBlocking {
        val timer = controller()
        timer.dispatch(TimerAction.Start)
        clock.advanceSeconds(600)
        study.logSession(StudySource.READING, 300, url = "https://poralekha.alquranicruqyahhealing.com/a.html")
        timer.dispatch(TimerAction.Pause)
        clock.advanceSeconds(1200)
        study.logSession(StudySource.READING, 600, url = "https://poralekha.alquranicruqyahhealing.com/a.html")
        timer.dispatch(TimerAction.Start)
        clock.advanceSeconds(900)
        timer.dispatch(TimerAction.Tick)
        // 25 minutes of focus (5 of them reading) and 10 minutes of reading during the pause.
        assertEquals(35 * 60, sessions().sumOf { it.seconds })
        assertEquals(20 * 60, sessions().filter { it.source == StudySource.TIMER }.sumOf { it.seconds })
    }
}
