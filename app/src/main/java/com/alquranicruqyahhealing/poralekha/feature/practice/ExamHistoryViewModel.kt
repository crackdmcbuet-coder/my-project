package com.alquranicruqyahhealing.poralekha.feature.practice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.today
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
import kotlinx.coroutines.withContext

/** A test that has results, for the "which test" filter. */
data class TestOption(val url: String, val title: String, val count: Int)

data class HistoryFilter(val subject: PracticeSubject? = null, val testUrl: String? = null)

data class ExamHistoryUiState(
    val loading: Boolean = true,
    val error: Boolean = false,
    /** No result has ever been stored. */
    val empty: Boolean = false,
    val filter: HistoryFilter = HistoryFilter(),
    /** Subjects that have results. */
    val subjects: List<PracticeSubject> = emptyList(),
    /** Tests that have results (within the selected subject), most recently taken first. */
    val tests: List<TestOption> = emptyList(),
    val selectedTest: TestOption? = null,
    /** Summary of the filtered results; null when the filter matches nothing. */
    val stats: AttemptStats? = null,
    /** Percentages of the filtered results, oldest first. */
    val series: List<Double> = emptyList(),
    val trend: Trend? = null,
    val trendDelta: Double? = null,
    val days: List<AttemptDay> = emptyList(),
    val today: Long = 0L,
)

class ExamHistoryViewModel(
    private val examDao: ExamAttemptDao,
    private val catalogRepository: CatalogRepository,
    private val studyRepository: StudyRepository,
    private val clock: Clock,
    private val compute: CoroutineDispatcher = Dispatchers.Default,
) : ViewModel() {
    private val filter = MutableStateFlow(HistoryFilter())
    private val reload = MutableStateFlow(0)

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<ExamHistoryUiState> = reload.flatMapLatest {
        combine(catalogRepository.loaded, catalogRepository.catalog, examDao.observeAll(), filter, ::buildState)
            .flowOn(compute)
            .catch { emit(ExamHistoryUiState(loading = false, error = true)) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ExamHistoryUiState())

    private fun buildState(
        loaded: Boolean,
        catalog: Catalog,
        stored: List<ExamAttemptEntity>,
        filter: HistoryFilter,
    ): ExamHistoryUiState {
        val today = clock.today()
        if (!loaded) return ExamHistoryUiState(loading = true, filter = filter, today = today)
        if (stored.isEmpty()) return ExamHistoryUiState(loading = false, empty = true, today = today)
        // Show the catalog's name for a test (attempts logged with a blank title carry the URL).
        val attempts = stored.map { attempt ->
            val title = PracticeCatalog.displayTitle(attempt.url, attempt.title, catalog.pageByUrl(attempt.url))
            if (title == attempt.title) attempt else attempt.copy(title = title)
        }

        val subjectByUrl = attempts.groupBy { it.url }.mapValues { (url, list) ->
            PracticeCatalog.subjectOf(url, list.first().title, catalog.pageByUrl(url))
        }
        val subjects = PracticeSubject.entries.filter { it in subjectByUrl.values }
        val subject = filter.subject?.takeIf { it in subjects }
        val inSubject = if (subject == null) attempts else attempts.filter { subjectByUrl[it.url] == subject }

        val tests = inSubject.groupBy { it.url }
            .map { (url, list) ->
                val latest = list.maxBy { it.takenAt }
                Triple(TestOption(url, latest.title, list.size), latest.takenAt, url)
            }
            .sortedWith(compareByDescending<Triple<TestOption, Long, String>> { it.second }.thenBy { it.third })
            .map { it.first }
        val selectedTest = tests.firstOrNull { it.url == filter.testUrl }
        val shown = if (selectedTest == null) inSubject else inSubject.filter { it.url == selectedTest.url }
        val series = ExamMath.series(shown)

        return ExamHistoryUiState(
            loading = false,
            filter = HistoryFilter(subject, selectedTest?.url),
            subjects = subjects,
            tests = tests,
            selectedTest = selectedTest,
            stats = ExamMath.stats(shown),
            series = series,
            trend = ExamMath.trend(series),
            trendDelta = ExamMath.trendDelta(series),
            days = ExamMath.groupByDay(shown, clock.zone()),
            today = today,
        )
    }

    /** Changing the subject clears the test filter (the test may not belong to the new subject). */
    fun selectSubject(subject: PracticeSubject?) = filter.update { HistoryFilter(subject = subject) }

    fun selectTest(url: String?) = filter.update { it.copy(testUrl = url) }

    fun retry() = reload.update { it + 1 }

    /** Practice pages matching [query], for the test picker of the score sheet. */
    suspend fun searchTests(query: String): List<CatalogPage> = withContext(compute) {
        catalogRepository.awaitLoaded()
        catalogRepository.search(query = query, types = PRACTICE_TYPES, limit = PICKER_LIMIT)
    }

    /** Stores a new result, or rewrites [editing] when it is given (its date is kept). */
    fun save(url: String, title: String, entry: ScoreEntry, editing: ExamAttemptEntity?) {
        viewModelScope.launch {
            _message.value = try {
                if (editing == null) {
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
                } else {
                    val changed = examDao.update(
                        editing.copy(
                            score = entry.score,
                            total = entry.total,
                            correct = entry.correct,
                            wrong = entry.wrong,
                            skipped = entry.skipped,
                            durationSeconds = entry.durationSeconds,
                            note = entry.note,
                        ),
                    )
                    if (changed > 0) "ফলাফল ঠিক করা হয়েছে" else "ফলাফলটা আর নেই"
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                "ফলাফল রাখা গেল না, আবার চেষ্টা করো"
            }
        }
    }

    fun delete(attempt: ExamAttemptEntity) {
        viewModelScope.launch {
            _message.value = try {
                examDao.delete(attempt.id)
                "ফলাফল মুছে ফেলা হয়েছে"
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                "মোছা গেল না, আবার চেষ্টা করো"
            }
        }
    }

    fun messageShown() {
        _message.value = null
    }

    private companion object {
        val PRACTICE_TYPES = setOf(ContentType.TEST, ContentType.DRILL, ContentType.FLASHCARD)
        const val PICKER_LIMIT = 6
    }
}
