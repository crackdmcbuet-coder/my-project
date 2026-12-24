package com.alquranicruqyahhealing.poralekha.feature.flashcards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.FlashcardDao
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class ReviewUiState(
    val loading: Boolean = true,
    val error: String? = null,
    val title: String = "রিভিউ",
    /** The card on screen; null once loaded means there is nothing (left) to review. */
    val card: CardEntity? = null,
    /** Deck of the current card, shown when reviewing every deck at once. */
    val cardDeckName: String? = null,
    val flipped: Boolean = false,
    /** Changes with every card shown, so the UI can reset the flip without animating. */
    val step: Int = 0,
    val remaining: Int = 0,
    val reviewed: Int = 0,
    val gradeCounts: Map<Grade, Int> = emptyMap(),
    /** Next-interval label per grade for the current card. */
    val labels: Map<Grade, String> = emptyMap(),
    val canUndo: Boolean = false,
    val seconds: Int = 0,
    /** Set when finished: when the next card becomes due. */
    val nextDueAt: Long? = null,
    /** Set when finished: cards that are due right now beyond this sitting. */
    val moreDue: Int = 0,
    val now: Long = 0L,
) {
    val finished: Boolean get() = !loading && error == null && card == null
}

/**
 * Drives a review sitting. Every answer is saved immediately; the time spent is logged as
 * FLASHCARD study time when the sitting ends, the screen stops or the ViewModel is cleared.
 */
class ReviewViewModel(
    private val deckId: Long?,
    private val dao: FlashcardDao,
    private val study: StudyRepository,
    private val clock: Clock,
    /** Outlives the screen: the last time log must not be cancelled with the ViewModel. */
    private val appScope: CoroutineScope,
) : ViewModel() {
    private val scheduler = Sm2Scheduler(clock)
    private val session = ReviewSession(dao, scheduler, clock, deckId)
    private val mutex = Mutex()
    private val _state = MutableStateFlow(ReviewUiState())
    val state: StateFlow<ReviewUiState> = _state.asStateFlow()

    private var deckNames: Map<Long, String> = emptyMap()
    private var title = "রিভিউ"
    private var loggedSeconds = 0
    private var step = 0

    /** The [ReviewUiState.step] already answered or being taken back; its card takes no grade. */
    private var settledStep = -1

    init {
        load()
    }

    /** Loads the due cards; also used for "review more" after finishing. */
    fun load(): Job = run {
        _state.update { it.copy(loading = true, error = null) }
        serial {
            deckNames = dao.getAllDecks().associate { it.id to it.name }
            title = if (deckId == null) "সব ডেকের রিভিউ" else deckNames[deckId] ?: "রিভিউ"
            session.load()
        }
    }

    fun flip() {
        _state.update { if (it.card != null) it.copy(flipped = !it.flipped) else it }
    }

    /**
     * Answers the current card. Ignored until its answer side has been shown, and while an earlier
     * tap is still being saved: a double tap would otherwise grade the next card unseen.
     */
    fun grade(grade: Grade): Job {
        val shown = _state.value
        if (!shown.flipped || shown.step == settledStep) return Job().apply { complete() }
        settledStep = shown.step
        return serial { session.grade(grade) }
    }

    fun undo(): Job {
        settledStep = _state.value.step
        return serial { session.undo() }
    }

    /** The screen is in front again: time away is not study time. */
    fun onResume() = session.resume()

    /** Logs the study time that has not been logged yet. Safe to call any number of times. */
    fun flushTime() {
        val total = session.progress().studiedSeconds
        val delta = total - loggedSeconds
        if (delta <= 0) return
        loggedSeconds = total
        val label = if (deckId == null) "ফ্ল্যাশকার্ড রিভিউ" else "ফ্ল্যাশকার্ড: $title"
        appScope.launch { runCatching { study.logSession(StudySource.FLASHCARD, delta, title = label) } }
    }

    override fun onCleared() {
        flushTime()
    }

    private fun serial(action: suspend () -> ReviewProgress): Job = viewModelScope.launch {
        mutex.withLock {
            try {
                publish(action())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.update { it.copy(loading = false, error = "কার্ডগুলো আনা গেল না।") }
            }
        }
    }

    private suspend fun publish(progress: ReviewProgress) {
        val card = progress.current
        val finished = card == null
        step++
        _state.value = ReviewUiState(
            loading = false,
            title = title,
            card = card,
            cardDeckName = if (deckId == null && card != null) deckNames[card.deckId] else null,
            flipped = false,
            step = step,
            remaining = progress.remaining,
            reviewed = progress.reviewed,
            gradeCounts = progress.gradeCounts,
            labels = card?.let(scheduler::intervalLabels).orEmpty(),
            canUndo = progress.canUndo,
            seconds = progress.studiedSeconds,
            nextDueAt = if (finished) session.nextDueAt() else null,
            moreDue = if (finished) session.dueNow() else 0,
            now = clock.now(),
        )
        if (finished) flushTime()
    }
}
