package com.alquranicruqyahhealing.poralekha.feature.progress

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.Streak
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import com.alquranicruqyahhealing.poralekha.feature.practice.data.ExamAttemptDao
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class ProgressUiState(
    val loading: Boolean = true,
    val error: Boolean = false,
    val today: Long = 0L,
    val userName: String = "",
    val todaySeconds: Long = 0L,
    /** From the Saturday that started this week up to today. */
    val weekSeconds: Long = 0L,
    val totalSeconds: Long = 0L,
    val goalMinutes: Int = 0,
    /** Whole percent of today's goal; may exceed 100. */
    val goalPercent: Int = 0,
    val streak: Streak = Streak(),
    /** 7 or 30. */
    val chartDays: Int = ProgressViewModel.WEEK_CHART,
    val bars: List<DayBar> = emptyList(),
    val goalDaysMet: Int = 0,
    val averageActiveSeconds: Long = 0L,
    val month: MonthGrid? = null,
    val monthSeconds: Map<Long, Long> = emptyMap(),
    /** False while the calendar already shows the current month. */
    val canGoNextMonth: Boolean = false,
    val sources: List<SourceShare> = emptyList(),
    /** Sections with finished pages first. */
    val sections: List<SectionProgress> = emptyList(),
    val donePages: Int = 0,
    val exams: ExamSummary = ExamSummary(),
    val examName: String = "",
    val examDate: Long? = null,
) {
    val monthStudyDays: Int get() = monthSeconds.count { it.value > 0 }
    val monthTotalSeconds: Long get() = monthSeconds.values.sum()
}

class ProgressViewModel(
    private val studyRepository: StudyRepository,
    private val settings: SettingsRepository,
    private val catalogRepository: CatalogRepository,
    private val examDao: ExamAttemptDao,
    private val clock: Clock,
    private val compute: CoroutineDispatcher = Dispatchers.Default,
) : ViewModel() {
    private val today = MutableStateFlow(clock.today())
    private val chartDays = MutableStateFlow(WEEK_CHART)

    /** (year, month) shown by the calendar; null follows the current month. */
    private val shownMonth = MutableStateFlow<Pair<Int, Int>?>(null)
    private val reload = MutableStateFlow(0)

    private data class TimeData(
        val today: Long,
        val byDay: Map<Long, Long>,
        val totals: Map<StudySource, Long>,
        val streak: Streak,
        val settings: AppSettings,
    )

    private data class MonthData(val grid: MonthGrid, val seconds: Map<Long, Long>, val isCurrent: Boolean)

    private data class ContentData(
        val loaded: Boolean,
        val sections: List<SectionProgress>,
        val donePages: Int,
        val exams: ExamSummary,
    )

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun timeFlow(): Flow<TimeData> = today.flatMapLatest { day ->
        combine(
            studyRepository.secondsByDate(day - (MONTH_CHART - 1), day),
            studyRepository.totalsBySource(),
            studyRepository.streak(),
            settings.settings,
        ) { byDay, totals, streak, appSettings -> TimeData(day, byDay, totals, streak, appSettings) }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun monthFlow(): Flow<MonthData> = combine(today, shownMonth) { day, shown ->
        val current = Days.ymd(day).let { it.year to it.month }
        val (year, month) = shown ?: current
        ProgressMath.monthGrid(year, month) to ((year to month) == current)
    }.distinctUntilChanged().flatMapLatest { (grid, isCurrent) ->
        studyRepository.secondsByDate(grid.firstDay, grid.lastDay).map { MonthData(grid, it, isCurrent) }
    }

    private fun contentFlow(): Flow<ContentData> = combine(
        catalogRepository.loaded,
        catalogRepository.catalog,
        studyRepository.allPageStates(),
        examDao.observeAll(),
    ) { loaded, catalog, states, attempts ->
        val doneUrls = states.filter { it.done }.mapTo(HashSet()) { it.url }
        ContentData(
            loaded = loaded,
            sections = ProgressMath.startedFirst(ProgressMath.sectionProgress(catalog, doneUrls)),
            donePages = doneUrls.size,
            exams = ProgressMath.examSummary(attempts),
        )
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<ProgressUiState> = reload.flatMapLatest {
        combine(timeFlow(), monthFlow(), contentFlow(), chartDays, ::buildState)
            .flowOn(compute)
            .catch { emit(ProgressUiState(loading = false, error = true)) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProgressUiState())

    private fun buildState(time: TimeData, month: MonthData, content: ContentData, days: Int): ProgressUiState {
        val day = time.today
        val bars = ProgressMath.dailyBars(time.byDay, day, days)
        val todaySeconds = time.byDay[day] ?: 0L
        val goal = time.settings.dailyGoalMinutes
        return ProgressUiState(
            loading = !content.loaded,
            today = day,
            userName = time.settings.userName,
            todaySeconds = todaySeconds,
            weekSeconds = ProgressMath.sumRange(time.byDay, ProgressMath.weekStart(day), day),
            totalSeconds = time.totals.values.sum(),
            goalMinutes = goal,
            goalPercent = ProgressMath.goalPercent(todaySeconds, goal),
            streak = time.streak,
            chartDays = days,
            bars = bars,
            goalDaysMet = ProgressMath.daysGoalMet(bars, goal),
            averageActiveSeconds = ProgressMath.averagePerActiveDay(bars),
            month = month.grid,
            monthSeconds = month.seconds,
            canGoNextMonth = !month.isCurrent,
            sources = ProgressMath.sourceShares(time.totals),
            sections = content.sections,
            donePages = content.donePages,
            exams = content.exams,
            examName = time.settings.examName,
            examDate = time.settings.examDate,
        )
    }

    /** Call when the screen comes back to the foreground: the date may have changed. */
    fun refreshToday() {
        today.value = clock.today()
    }

    fun setChartDays(days: Int) {
        chartDays.value = if (days == MONTH_CHART) MONTH_CHART else WEEK_CHART
    }

    /** Moves the calendar by [delta] months, never past the current month. */
    fun shiftMonth(delta: Int) {
        val current = Days.ymd(today.value).let { it.year to it.month }
        shownMonth.update { shown ->
            val (year, month) = shown ?: current
            val moved = ProgressMath.shiftMonth(year, month, delta)
            val pastCurrent = moved.first > current.first || (moved.first == current.first && moved.second > current.second)
            if (pastCurrent || moved == current) null else moved
        }
    }

    fun retry() = reload.update { it + 1 }

    companion object {
        const val WEEK_CHART = 7
        const val MONTH_CHART = 30
    }
}
