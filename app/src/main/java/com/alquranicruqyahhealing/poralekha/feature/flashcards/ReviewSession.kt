package com.alquranicruqyahhealing.poralekha.feature.flashcards

import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.FlashcardDao

/** Where a review session stands. [current] null means the queue is empty. */
data class ReviewProgress(
    val current: CardEntity? = null,
    /** Cards still to answer, the current one included. */
    val remaining: Int = 0,
    /** Answers given so far (undone answers are not counted). */
    val reviewed: Int = 0,
    val gradeCounts: Map<Grade, Int> = emptyMap(),
    val canUndo: Boolean = false,
    /** Time spent answering, with long pauses on one card capped. */
    val studiedSeconds: Int = 0,
) {
    val finished: Boolean get() = current == null
}

/**
 * One sitting of reviews: the due cards of a deck (or of every deck when [deckId] is null),
 * oldest first. Each answer is stored at once, so leaving in the middle loses nothing. A card
 * answered "again" returns at the end of the same sitting. The last answers can be undone.
 *
 * Not thread-safe: call it from one coroutine at a time (the ViewModel serialises calls).
 */
class ReviewSession(
    private val dao: FlashcardDao,
    private val scheduler: Sm2Scheduler,
    private val clock: Clock,
    private val deckId: Long?,
    private val limit: Int = DEFAULT_LIMIT,
) {
    private class Step(val before: CardEntity, val grade: Grade)

    private val queue = ArrayDeque<CardEntity>()
    private val history = ArrayDeque<Step>()
    private val counts = IntArray(Grade.entries.size)
    private var studiedMillis = 0L
    private var shownAt = 0L

    /**
     * Loads the cards due now. Calling it again refills the queue with what has become due
     * meanwhile and keeps the sitting's totals, undo history and study time.
     */
    suspend fun load(): ReviewProgress {
        val now = clock.now()
        val due = if (deckId == null) dao.dueCards(now, limit) else dao.dueCardsForDeck(deckId, now, limit)
        queue.clear()
        queue.addAll(due)
        shownAt = now
        return progress()
    }

    /** Answers the current card and moves on. No-op when the queue is empty. */
    suspend fun grade(grade: Grade): ReviewProgress {
        val card = queue.removeFirstOrNull() ?: return progress()
        val now = clock.now()
        studiedMillis += (now - shownAt).coerceIn(0L, MAX_MILLIS_PER_CARD)

        val updated = scheduler.review(card, grade)
        // 0 rows: the card was deleted elsewhere meanwhile; it simply leaves the sitting.
        val stored = dao.updateCard(updated) > 0
        if (stored && grade == Grade.AGAIN) queue.addLast(updated)
        history.addLast(Step(card, grade))
        if (history.size > MAX_UNDO) history.removeFirst()
        counts[grade.ordinal]++
        shownAt = now
        return progress()
    }

    /** Takes back the last answer: the card gets its previous schedule and is shown again. */
    suspend fun undo(): ReviewProgress {
        val step = history.removeLastOrNull() ?: return progress()
        dao.updateCard(step.before)
        // The card may be waiting again further back (answered "again", or reloaded as due).
        queue.removeAll { it.id == step.before.id }
        queue.addFirst(step.before)
        counts[step.grade.ordinal] = (counts[step.grade.ordinal] - 1).coerceAtLeast(0)
        shownAt = clock.now()
        return progress()
    }

    /** Restarts the timer of the current card (call when the screen comes back to the front). */
    fun resume() {
        shownAt = clock.now()
    }

    fun progress(): ReviewProgress = ReviewProgress(
        current = queue.firstOrNull(),
        remaining = queue.size,
        reviewed = counts.sum(),
        gradeCounts = Grade.entries.associateWith { counts[it.ordinal] },
        canUndo = history.isNotEmpty(),
        studiedSeconds = (studiedMillis / 1000).toInt(),
    )

    /** How many cards are due right now beyond this sitting (more than [limit], or new arrivals). */
    suspend fun dueNow(): Int {
        val now = clock.now()
        return if (deckId == null) dao.dueCount(now) else dao.dueCountForDeck(deckId, now)
    }

    /** When the next card becomes due; null when nothing is scheduled. */
    suspend fun nextDueAt(): Long? {
        val now = clock.now()
        return if (deckId == null) dao.nextDueAt(now) else dao.nextDueAtForDeck(deckId, now)
    }

    companion object {
        const val DEFAULT_LIMIT = 200
        const val MAX_UNDO = 50

        /** Thinking longer than this on one card is not counted as study time. */
        const val MAX_MILLIS_PER_CARD = 120_000L
    }
}
