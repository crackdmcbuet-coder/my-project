package com.alquranicruqyahhealing.poralekha.feature.practice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.feature.practice.data.ExamAttemptDao
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** One shelf of the hub after filtering. */
data class PracticeGroupUi(
    val group: PracticeGroup,
    val items: List<PracticeItem>,
    val doneCount: Int,
)

data class PracticeFilter(
    val subject: PracticeSubject? = null,
    val pendingOnly: Boolean = false,
    val expanded: Set<PracticeGroup> = emptySet(),
)

data class PracticeUiState(
    val loading: Boolean = true,
    val error: Boolean = false,
    /** The catalog has no practice pages at all. */
    val empty: Boolean = false,
    val filter: PracticeFilter = PracticeFilter(),
    /** Subjects that have at least one practice page, for the filter chips. */
    val subjects: List<PracticeSubject> = emptyList(),
    val groups: List<PracticeGroupUi> = emptyList(),
    val suggestion: Suggestion? = null,
    val weakSpots: List<WeakSpot> = emptyList(),
    val totalCount: Int = 0,
    val doneCount: Int = 0,
    val attemptCount: Int = 0,
    val averagePercent: Double? = null,
)

class PracticeViewModel(
    private val catalogRepository: CatalogRepository,
    private val studyRepository: StudyRepository,
    private val examDao: ExamAttemptDao,
    settings: SettingsRepository,
    private val compute: CoroutineDispatcher = Dispatchers.Default,
) : ViewModel() {
    private val filter = MutableStateFlow(PracticeFilter())
    private val reload = MutableStateFlow(0)

    private val _message = MutableStateFlow<String?>(null)

    /** A one-line confirmation for the snackbar; call [messageShown] after showing it. */
    val message: StateFlow<String?> = _message.asStateFlow()

    private data class Data(
        val loaded: Boolean,
        val catalog: Catalog,
        val states: List<PageStateEntity>,
        val attempts: List<ExamAttemptEntity>,
        val examName: String,
    )

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<PracticeUiState> = reload.flatMapLatest {
        combine(
            combine(
                catalogRepository.loaded,
                catalogRepository.catalog,
                studyRepository.allPageStates(),
                examDao.observeAll(),
                settings.examName,
                ::Data,
            ),
            filter,
            ::buildState,
        ).flowOn(compute).catch { emit(PracticeUiState(loading = false, error = true)) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PracticeUiState())

    private fun buildState(data: Data, filter: PracticeFilter): PracticeUiState {
        if (!data.loaded) return PracticeUiState(loading = true, filter = filter)
        val items = PracticePlanner.buildItems(
            catalog = data.catalog,
            states = data.states.associateBy { it.url },
            attemptsByUrl = data.attempts.groupBy { it.url },
        )
        if (items.isEmpty()) return PracticeUiState(loading = false, empty = true, filter = filter)

        val subjects = PracticeSubject.entries.filter { subject -> items.any { it.subject == subject } }
        val activeFilter = if (filter.subject != null && filter.subject !in subjects) filter.copy(subject = null) else filter
        val visible = items.filter { item ->
            (activeFilter.subject == null || item.subject == activeFilter.subject) &&
                (!activeFilter.pendingOnly || item.status != TestStatus.DONE)
        }
        val groups = PracticeGroup.entries.mapNotNull { group ->
            val all = items.filter { it.group == group && (activeFilter.subject == null || it.subject == activeFilter.subject) }
            val shown = visible.filter { it.group == group }
            if (all.isEmpty()) null else PracticeGroupUi(group, shown, all.count { it.status == TestStatus.DONE })
        }
        val overall = ExamMath.stats(data.attempts)
        return PracticeUiState(
            loading = false,
            filter = activeFilter,
            subjects = subjects,
            groups = groups,
            suggestion = PracticePlanner.suggest(
                items = items,
                secondsBySection = PracticePlanner.secondsBySection(data.catalog, data.states),
                examTrackSections = PracticeCatalog.examTrackSections(data.examName),
            ),
            weakSpots = PracticePlanner.weakSpots(data.attempts).map { spot ->
                spot.copy(title = PracticeCatalog.displayTitle(spot.url, spot.title, data.catalog.pageByUrl(spot.url)))
            },
            totalCount = items.size,
            doneCount = items.count { it.status == TestStatus.DONE },
            attemptCount = data.attempts.size,
            averagePercent = overall?.average,
        )
    }

    fun selectSubject(subject: PracticeSubject?) = filter.update { it.copy(subject = subject) }

    fun setPendingOnly(pendingOnly: Boolean) = filter.update { it.copy(pendingOnly = pendingOnly) }

    fun toggleExpanded(group: PracticeGroup) = filter.update {
        it.copy(expanded = if (group in it.expanded) it.expanded - group else it.expanded + group)
    }

    fun retry() = reload.update { it + 1 }

    /** Stores a manually entered result for a test. */
    fun saveScore(url: String, title: String, entry: ScoreEntry) {
        viewModelScope.launch {
            _message.value = try {
                studyRepository.recordExamAttempt(
                    url = url,
                    title = title,
                    score = entry.score,
                    total = entry.total,
                    correct = entry.correct,
                    wrong = entry.wrong,
                    skipped = entry.skipped,
                    durationSeconds = entry.durationSeconds,
                    note = entry.note,
                )
                "ফলাফল লিখে রাখা হয়েছে"
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                "ফলাফল রাখা গেল না, আবার চেষ্টা করো"
            }
        }
    }

    fun messageShown() {
        _message.value = null
    }
}
