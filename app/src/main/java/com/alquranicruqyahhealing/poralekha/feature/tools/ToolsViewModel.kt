package com.alquranicruqyahhealing.poralekha.feature.tools

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/** The live numbers shown on the tool cards. */
data class ToolsUiState(
    val loaded: Boolean = false,
    val noteCount: Int = 0,
    val deckCount: Int = 0,
    /** Flashcards due for review right now, over all decks. */
    val dueCards: Int = 0,
    val timerFocusMinutes: Int = 25,
    /** Unfinished planner tasks dated today. */
    val tasksLeftToday: Int = 0,
    val downloadCount: Int = 0,
    val downloadBytes: Long = 0L,
    val bookmarkCount: Int = 0,
    /** Title of the page opened most recently; null when the history is empty. */
    val lastPageTitle: String? = null,
    val examCount: Int = 0,
)

@OptIn(ExperimentalCoroutinesApi::class)
class ToolsViewModel(
    database: AppDatabase,
    studyRepository: StudyRepository,
    private val offlineManager: OfflineManager,
    settings: SettingsRepository,
    private val clock: Clock,
) : ViewModel() {

    /** The clock, sampled once a minute while the screen is visible: due cards and "today" move with it. */
    private val minuteTicks: Flow<Long> = flow {
        while (true) {
            emit(clock.now())
            delay(TICK_MILLIS)
        }
    }

    private data class Cards(val decks: Int, val due: Int)

    private data class Downloads(val count: Int, val bytes: Long)

    private data class Library(val notes: Int, val bookmarks: Int, val exams: Int, val lastPageTitle: String?)

    private val cards: Flow<Cards> = combine(
        database.flashcardDao().observeDecks().map { it.size },
        minuteTicks.flatMapLatest { now -> database.flashcardDao().observeDueCount(now) },
        ::Cards,
    )

    private val tasksLeftToday: Flow<Int> = minuteTicks
        .map { clock.todayKey() }
        .distinctUntilChanged()
        .flatMapLatest { today -> database.plannerDao().observePendingCount(today) }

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
        .catch { emit(Downloads(0, 0L)) }

    private val library: Flow<Library> = combine(
        database.noteDao().observeCount(),
        database.bookmarkDao().observeCount(),
        database.examAttemptDao().observeCount(),
        studyRepository.recentPages(limit = 1).map { pages -> pages.firstOrNull()?.title?.takeIf { it.isNotBlank() } },
        ::Library,
    )

    val uiState: StateFlow<ToolsUiState> =
        combine(library, cards, tasksLeftToday, downloads, settings.settings) { library, cards, tasks, downloads, stored ->
            ToolsUiState(
                loaded = true,
                noteCount = library.notes,
                deckCount = cards.decks,
                dueCards = cards.due,
                timerFocusMinutes = stored.timerFocusMinutes,
                tasksLeftToday = tasks,
                downloadCount = downloads.count,
                downloadBytes = downloads.bytes,
                bookmarkCount = library.bookmarks,
                lastPageTitle = library.lastPageTitle,
                examCount = library.exams,
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ToolsUiState())

    private companion object {
        const val TICK_MILLIS = 60_000L
    }
}
