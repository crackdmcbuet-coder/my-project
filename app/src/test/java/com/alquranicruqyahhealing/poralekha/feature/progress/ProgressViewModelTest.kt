package com.alquranicruqyahhealing.poralekha.feature.progress

import android.content.Context
import androidx.lifecycle.viewModelScope
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.Streak
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepositoryImpl
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** The dashboard numbers against a real database, the bundled catalog and a movable clock. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class ProgressViewModelTest {
    private lateinit var container: AppContainer
    private lateinit var clock: TestClock
    private lateinit var study: StudyRepositoryImpl
    private lateinit var vm: ProgressViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
        clock = TestClock() // Thursday 24 December 2026, 10:00 in Dhaka
        study = StudyRepositoryImpl(container.database, clock, pageInfo = { container.catalogRepository.pageByUrl(it) })
    }

    @After
    fun tearDown() {
        if (::vm.isInitialized) vm.viewModelScope.cancel()
        container.database.close()
        Dispatchers.resetMain()
    }

    private fun createVm(): ProgressViewModel =
        ProgressViewModel(study, container.settings, container.catalogRepository, container.database.examAttemptDao(), clock)
            .also { vm = it }

    private suspend fun await(ready: (ProgressUiState) -> Boolean): ProgressUiState = vm.state.first { !it.loading && ready(it) }

    /** Logs study time on the days leading up to "today" (the clock ends where it started). */
    private suspend fun seedWeek() {
        clock.advanceDays(-8) // Wednesday the 16th
        study.logSession(StudySource.READING, 1_000)
        clock.advanceDays(2) // Friday the 18th: last week
        study.logSession(StudySource.TIMER, 1_500)
        clock.advanceDays(1) // Saturday the 19th: this week starts
        study.logSession(StudySource.READING, 3_600)
        clock.advanceDays(3) // Tuesday the 22nd
        study.logSession(StudySource.PRACTICE, 1_800)
        clock.advanceDays(1) // Wednesday the 23rd
        study.logSession(StudySource.FLASHCARD, 600)
        clock.advanceDays(1) // Thursday the 24th: today
        study.logSession(StudySource.READING, 900)
        study.logSession(StudySource.PRACTICE, 1_800)
    }

    @Test
    fun `a new student sees zeros, the default goal and the current month`() = runTest {
        createVm()
        val state = await { true }

        assertFalse(state.error)
        assertEquals(clock.today(), state.today)
        assertEquals(0L, state.todaySeconds)
        assertEquals(0L, state.weekSeconds)
        assertEquals(0L, state.totalSeconds)
        assertEquals(60, state.goalMinutes)
        assertEquals(0, state.goalPercent)
        assertEquals(Streak(), state.streak)
        assertEquals(7, state.chartDays)
        assertEquals(7, state.bars.size)
        assertTrue(state.bars.all { it.seconds == 0L })
        assertEquals(2026 to 12, state.month!!.year to state.month!!.month)
        assertFalse(state.canGoNextMonth)
        assertEquals(0, state.monthStudyDays)
        assertEquals(listOf(0, 0, 0, 0), state.sources.map { it.percent })
        assertEquals(32, state.sections.size)
        assertEquals(0, state.donePages)
        assertEquals(ExamSummary(), state.exams)
        assertNull(state.examDate)
    }

    @Test
    fun `today, this week, the total, the streak and the split come from the logged sessions`() = runTest {
        seedWeek()
        createVm()
        val state = await { it.totalSeconds > 0 }
        val today = Days.of(2026, 12, 24)

        assertEquals(today, state.today)
        assertEquals(2_700L, state.todaySeconds)
        assertEquals(75, state.goalPercent)
        // Saturday the 19th to today; Friday the 18th belongs to last week.
        assertEquals(3_600L + 1_800 + 600 + 2_700, state.weekSeconds)
        assertEquals(1_000L + 1_500 + 3_600 + 1_800 + 600 + 2_700, state.totalSeconds)
        // 22nd, 23rd and 24th in a row; the 18th–19th run was shorter.
        assertEquals(Streak(current = 3, longest = 3), state.streak)

        assertEquals(listOf(1_500L, 3_600L, 0L, 0L, 1_800L, 600L, 2_700L), state.bars.map { it.seconds })
        assertEquals(today - 6, state.bars.first().day)
        assertEquals(1, state.goalDaysMet) // only Saturday reached the one-hour goal
        assertEquals((1_500L + 3_600 + 1_800 + 600 + 2_700) / 5, state.averageActiveSeconds)

        assertEquals(6, state.monthStudyDays)
        assertEquals(state.totalSeconds, state.monthTotalSeconds)
        assertEquals(1_000L, state.monthSeconds[Days.of(2026, 12, 16)])

        assertEquals(
            mapOf(StudySource.READING to 5_500L, StudySource.PRACTICE to 3_600L, StudySource.TIMER to 1_500L, StudySource.FLASHCARD to 600L),
            state.sources.associate { it.source to it.seconds },
        )
        assertEquals(100, state.sources.sumOf { it.percent })
    }

    @Test
    fun `the chart switches between seven and thirty days`() = runTest {
        seedWeek()
        createVm()
        await { it.totalSeconds > 0 }

        vm.setChartDays(30)
        val month = await { it.chartDays == 30 }
        assertEquals(30, month.bars.size)
        assertEquals(clock.today() - 29, month.bars.first().day)
        assertEquals(1_000L, month.bars.first { it.day == Days.of(2026, 12, 16) }.seconds)
        assertEquals(6, month.bars.count { it.seconds > 0 })

        vm.setChartDays(12) // anything else falls back to the week
        assertEquals(7, await { it.chartDays == 7 }.bars.size)
    }

    @Test
    fun `the calendar moves back through months but never past the current one`() = runTest {
        clock.advanceDays(-30) // 24 November
        study.logSession(StudySource.READING, 1_200)
        clock.advanceDays(30)
        study.logSession(StudySource.READING, 300)
        createVm()
        val december = await { it.monthStudyDays == 1 }
        assertEquals(12, december.month!!.month)
        assertFalse(december.canGoNextMonth)

        vm.shiftMonth(1) // already at the current month: nothing happens
        vm.shiftMonth(-1)
        val november = await { it.month?.month == 11 }
        assertEquals(2026, november.month!!.year)
        assertTrue(november.canGoNextMonth)
        assertEquals(mapOf(Days.of(2026, 11, 24) to 1_200L), november.monthSeconds)
        assertEquals(1, november.monthStudyDays)

        vm.shiftMonth(-11)
        val lastDecember = await { it.month?.year == 2025 }
        assertEquals(12, lastDecember.month!!.month)
        assertEquals(0, lastDecember.monthStudyDays)

        vm.shiftMonth(40) // clamps to the current month
        val back = await { it.month?.year == 2026 && it.month?.month == 12 }
        assertFalse(back.canGoNextMonth)
        assertEquals(300L, back.monthSeconds[Days.of(2026, 12, 24)])
    }

    @Test
    fun `after midnight a refresh moves today, the bars and the streak`() = runTest {
        study.logSession(StudySource.READING, 3_600)
        createVm()
        val before = await { it.todaySeconds == 3_600L }
        assertEquals(100, before.goalPercent)
        assertEquals(1, before.streak.current)

        clock.advanceDays(1)
        vm.refreshToday()
        val after = await { it.today == Days.of(2026, 12, 25) }
        assertEquals(0L, after.todaySeconds)
        assertEquals(0, after.goalPercent)
        assertEquals(listOf(3_600L, 0L), after.bars.takeLast(2).map { it.seconds })
        // Yesterday's study keeps the streak alive until today is over.
        assertEquals(1, after.streak.current)
        // Friday the 25th still belongs to the week that started on Saturday the 19th.
        assertEquals(3_600L, after.weekSeconds)

        clock.advanceDays(1) // Saturday: a new week, and the streak is broken
        vm.refreshToday()
        val newWeek = await { it.today == Days.of(2026, 12, 26) }
        assertEquals(0L, newWeek.weekSeconds)
        assertEquals(Streak(current = 0, longest = 1), newWeek.streak)
        assertEquals(3_600L, newWeek.totalSeconds)
    }

    @Test
    fun `settings, finished pages and exam results feed the dashboard`() = runTest {
        container.settings.setDailyGoalMinutes(30)
        container.settings.setUserName("সাবিত")
        container.settings.setExamName("মেডিকেল ভর্তি পরীক্ষা")
        container.settings.setExamDate(Days.of(2027, 1, 15))
        study.logSession(StudySource.READING, 1_200)
        study.setDone(SiteUrls.resolve("class8-admission/bangla-01.html"), done = true)
        study.setDone(SiteUrls.resolve("gk/GK-ModelTest.html"), done = true)
        study.setDone(SiteUrls.resolve("retinaqb/some-hub-page.html"), done = true)
        study.setDone(SiteUrls.resolve("gk/GK-OneLine.html"), done = true)
        study.setDone(SiteUrls.resolve("gk/GK-OneLine.html"), done = false) // un-marked again
        study.recordExamAttempt(SiteUrls.resolve("medical-model-test/full-01.html"), "", score = 40.0, total = 100.0)
        clock.advanceSeconds(3_600)
        study.recordExamAttempt(SiteUrls.resolve("medical-model-test/full-02.html"), "", score = 27.0, total = 54.0)
        createVm()

        val state = await { it.exams.count == 2 && it.donePages == 3 && it.goalMinutes == 30 && it.examDate != null }
        assertEquals("সাবিত", state.userName)
        assertEquals("মেডিকেল ভর্তি পরীক্ষা", state.examName)
        assertEquals(Days.of(2027, 1, 15), state.examDate)
        assertEquals(66, state.goalPercent) // 20 of 30 minutes
        assertEquals(0, state.goalDaysMet)

        assertEquals(3, state.donePages) // includes the hub page that is not in the catalog
        assertEquals(setOf("class8-admission", "gk"), state.sections.filter { it.done > 0 }.map { it.sectionId }.toSet())
        assertEquals(2, state.sections.takeWhile { it.done > 0 }.size) // started sections lead the list
        assertEquals(2, state.sections.sumOf { it.done })

        assertEquals(45.0, state.exams.averagePercent!!, 1e-9)
        assertEquals(listOf(40.0, 50.0), state.exams.recentPercents)
        assertEquals(10.0, state.exams.delta!!, 1e-9)
    }
}
