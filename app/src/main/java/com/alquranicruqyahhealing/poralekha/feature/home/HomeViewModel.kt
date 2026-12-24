package com.alquranicruqyahhealing.poralekha.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.Streak
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.FlashcardDao
import com.alquranicruqyahhealing.poralekha.feature.library.CatalogUpdater
import com.alquranicruqyahhealing.poralekha.feature.library.LibraryLogic
import com.alquranicruqyahhealing.poralekha.feature.library.PageMarks
import com.alquranicruqyahhealing.poralekha.feature.library.RefreshOutcome
import com.alquranicruqyahhealing.poralekha.feature.library.SavedPage
import com.alquranicruqyahhealing.poralekha.feature.library.SavedPagesLogic
import com.alquranicruqyahhealing.poralekha.feature.library.observePageMarks
import com.alquranicruqyahhealing.poralekha.feature.planner.data.PlannerDao
import java.util.TimeZone
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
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
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class HomeUiState(
    val loading: Boolean = true,
    val userName: String = "",
    /** Local hour 0..23, for the greeting. */
    val hour: Int = 9,
    /** Today's local epoch day. */
    val today: Long = 0L,
    val now: Long = 0L,
    val examName: String = "",
    val examDate: Long? = null,
    val todaySeconds: Long = 0L,
    val goalMinutes: Int = 60,
    val streak: Streak = Streak(),
    /** "যেখানে ছিলে": the most recently opened pages. */
    val recent: List<SavedPage> = emptyList(),
    val dueCards: Int = 0,
    val tasks: List<PlannerTaskEntity> = emptyList(),
    val sections: List<CatalogSection> = emptyList(),
    val doneBySection: Map<String, Int> = emptyMap(),
    val pageCount: Int = 0,
    val bookmarks: List<SavedPage> = emptyList(),
    val bookmarkCount: Int = 0,
    val newPages: List<CatalogPage> = emptyList(),
    val refreshing: Boolean = false,
    val lastRefreshAt: Long = 0L,
) {
    val pendingTasks: Int get() = tasks.count { !it.done }
}

/** Pure wording and maths of the home screen. */
object HomeLogic {
    const val RECENT_LIMIT = 10
    const val BOOKMARK_PREVIEW = 3
    const val TASK_PREVIEW = 4

    fun hourOfDay(now: Long, zone: TimeZone): Int =
        (Math.floorMod(now + zone.getOffset(now), Days.MILLIS_PER_DAY) / 3_600_000L).toInt()

    fun greeting(hour: Int, name: String): String {
        val wish = when (hour) {
            in 4..11 -> "শুভ সকাল"
            in 12..15 -> "শুভ দুপুর"
            in 16..17 -> "শুভ বিকাল"
            in 18..19 -> "শুভ সন্ধ্যা"
            else -> "শুভ রাত্রি"
        }
        val first = name.trim()
        return if (first.isEmpty()) "$wish!" else "$wish, $first!"
    }

    /** Share of the daily goal reached, 0..1. */
    fun goalFraction(todaySeconds: Long, goalMinutes: Int): Float {
        val goal = goalMinutes.coerceAtLeast(1) * 60L
        return (todaySeconds.coerceAtLeast(0).toFloat() / goal).coerceIn(0f, 1f)
    }

    fun goalLine(todaySeconds: Long, goalMinutes: Int): String {
        val left = goalMinutes.coerceAtLeast(1) * 60L - todaySeconds.coerceAtLeast(0)
        return when {
            left <= 0 -> "আজকের লক্ষ্য পূরণ হয়েছে — দারুণ!"
            todaySeconds <= 0 -> "আজকের লক্ষ্য ${Bn.duration(goalMinutes * 60L)} — শুরু করে দাও"
            // Round up, so "০ মি বাকি" never shows while the goal is still open.
            else -> "লক্ষ্য পূরণে আর ${Bn.duration((left + 59) / 60 * 60)} বাকি"
        }
    }

    fun streakLine(streak: Streak): String = when {
        streak.current <= 0 -> "আজ পড়লেই ধারা শুরু"
        streak.current == 1 -> "১ দিনের ধারা"
        else -> "টানা ${Bn.num(streak.current)} দিনের ধারা"
    }

    /** "মেডিকেল ভর্তি পরীক্ষা · আর ১২ দিন"; null without a date or once the exam is a week behind. */
    fun examLine(examName: String, examDate: Long?, today: Long): String? {
        if (examDate == null || examDate - today < -7) return null
        return "${examName.trim().ifEmpty { "পরীক্ষা" }} · ${Bn.daysLeft(examDate, today)}"
    }

    fun build(
        settings: AppSettings,
        catalog: Catalog,
        loaded: Boolean,
        marks: PageMarks,
        study: StudyPart,
        tools: ToolsPart,
        newPages: List<CatalogPage>,
        refreshing: Boolean,
        now: Long,
        zone: TimeZone,
    ): HomeUiState = HomeUiState(
        loading = !loaded,
        userName = settings.userName,
        hour = hourOfDay(now, zone),
        today = Days.epochDay(now, zone),
        now = now,
        examName = settings.examName,
        examDate = settings.examDate,
        todaySeconds = study.todaySeconds,
        goalMinutes = settings.dailyGoalMinutes,
        streak = study.streak,
        recent = SavedPagesLogic.fromHistory(study.recent, catalog, marks).take(RECENT_LIMIT),
        dueCards = tools.dueCards,
        tasks = tools.tasks,
        sections = catalog.sections,
        doneBySection = LibraryLogic.doneBySection(catalog, marks.done),
        pageCount = catalog.pageCount,
        bookmarks = SavedPagesLogic.fromBookmarks(study.bookmarks.take(BOOKMARK_PREVIEW), catalog, marks),
        bookmarkCount = study.bookmarks.size,
        newPages = newPages,
        refreshing = refreshing,
        lastRefreshAt = settings.lastCatalogRefreshAt,
    )
}

data class StudyPart(
    val todaySeconds: Long,
    val streak: Streak,
    val recent: List<PageStateEntity>,
    val bookmarks: List<BookmarkEntity>,
)

data class ToolsPart(val dueCards: Int, val tasks: List<PlannerTaskEntity>)

class HomeViewModel(
    private val settings: SettingsRepository,
    private val catalogRepository: CatalogRepository,
    private val study: StudyRepository,
    private val offline: OfflineManager,
    private val flashcardDao: FlashcardDao,
    private val plannerDao: PlannerDao,
    private val updater: CatalogUpdater,
    private val clock: Clock,
    computation: CoroutineDispatcher = Dispatchers.Default,
    autoRefreshDelayMs: Long = 1_500L,
) : ViewModel() {
    private val _messages = Channel<String>(Channel.BUFFERED)

    /** One-off lines for a snackbar (what a refresh found). */
    val messages: Flow<String> = _messages.receiveAsFlow()

    /** The time, sampled once a minute while the screen is visible: due cards, greeting and "today" move with it. */
    private val minuteTicks: Flow<Long> = flow {
        while (true) {
            emit(clock.now())
            delay(TICK_MILLIS)
        }
    }

    val state: StateFlow<HomeUiState> = observe()
        .flowOn(computation)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    init {
        // Once a day, quietly look for new content; only real news is announced.
        viewModelScope.launch {
            delay(autoRefreshDelayMs)
            val outcome = updater.autoRefreshIfDue()
            if (outcome is RefreshOutcome.Updated && outcome.newPages.isNotEmpty()) _messages.send(outcome.message)
        }
    }

    fun refresh() {
        if (updater.refreshing.value) return
        viewModelScope.launch { _messages.send(updater.refresh().message) }
    }

    fun dismissNewPages() {
        viewModelScope.launch { updater.dismissNewPages() }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun observe(): Flow<HomeUiState> {
        // Queries about "today" are started again when the date changes.
        val today = minuteTicks.map { clock.todayKey() }.distinctUntilChanged()
        val studyPart = combine(
            today.flatMapLatest { study.todaySeconds() },
            today.flatMapLatest { study.streak() },
            study.recentPages(HomeLogic.RECENT_LIMIT),
            study.bookmarks(),
        ) { seconds, streak, recent, bookmarks -> StudyPart(seconds, streak, recent, bookmarks) }
        val toolsPart = combine(
            minuteTicks.flatMapLatest { flashcardDao.observeDueCount(it) },
            today.flatMapLatest { plannerDao.observeForDate(it) },
        ) { due, tasks -> ToolsPart(due, tasks) }
        val catalogPart = combine(
            catalogRepository.catalog,
            catalogRepository.loaded,
            observePageMarks(study, offline),
            updater.newPages(),
        ) { catalog, loaded, marks, newPages -> CatalogPart(catalog, loaded, marks, newPages) }
        val personal = combine(studyPart, toolsPart, ::Pair)
        return combine(settings.settings, personal, catalogPart, updater.refreshing, minuteTicks) { s, (st, tools), cat, refreshing, now ->
            HomeLogic.build(s, cat.catalog, cat.loaded, cat.marks, st, tools, cat.newPages, refreshing, now, clock.zone())
        }
    }

    private companion object {
        const val TICK_MILLIS = 60_000L
    }

    private class CatalogPart(
        val catalog: Catalog,
        val loaded: Boolean,
        val marks: PageMarks,
        val newPages: List<CatalogPage>,
    )
}
