package com.alquranicruqyahhealing.poralekha.feature.flashcards

import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import kotlin.math.max
import kotlin.math.roundToInt

/** The four answers of a review, easiest last. */
enum class Grade(val label: String) {
    AGAIN("আবার"),
    HARD("কঠিন"),
    GOOD("ভালো"),
    EASY("সহজ"),
}

/**
 * Spaced repetition in the SM-2 family, with four grades instead of SM-2's six.
 *
 * - A card that has never been answered correctly (or has just lapsed) starts at 1 day, then
 *   6 days; after that every correct answer multiplies the interval by the card's ease factor.
 * - [Grade.AGAIN] is a lapse: repetitions and interval go back to zero, the ease factor drops and
 *   the card comes back after [RELEARN_DELAY_MINUTES] minutes.
 * - [Grade.HARD] grows the interval slowly (×1.2) and lowers the ease factor; [Grade.EASY] adds a
 *   bonus (×1.3) and raises it. The ease factor never goes below [MIN_EASE].
 * - Cards answered correctly become due at local midnight of their due day, so "today's cards"
 *   are all there in the morning whatever the hour of the last review.
 *
 * Pure: the only input besides the card is the injected [clock].
 */
class Sm2Scheduler(private val clock: Clock) {

    /** The card as it must be stored after answering [grade] now. */
    fun review(card: CardEntity, grade: Grade): CardEntity {
        val now = clock.now()
        val ease = sanitisedEase(card.easeFactor)
        val reps = card.repetitions.coerceAtLeast(0)

        if (grade == Grade.AGAIN) {
            return card.copy(
                dueAt = now + RELEARN_DELAY_MINUTES * 60_000L,
                intervalDays = 0,
                easeFactor = max(MIN_EASE, ease - 0.20),
                repetitions = 0,
                // Failing a card that was never learned is not a lapse.
                lapses = card.lapses + if (reps > 0) 1 else 0,
                lastReviewedAt = now,
            )
        }

        val newEase = when (grade) {
            Grade.HARD -> ease - 0.15
            Grade.EASY -> ease + 0.15
            else -> ease
        }.coerceIn(MIN_EASE, MAX_EASE)
        val interval = nextInterval(card.intervalDays.coerceIn(0, MAX_INTERVAL_DAYS), reps, newEase, grade)
        return card.copy(
            dueAt = Days.startMillis(clock.today() + interval, clock.zone()),
            intervalDays = interval,
            easeFactor = newEase,
            repetitions = reps + 1,
            lastReviewedAt = now,
        )
    }

    /** The label under a grade button: how long until the card returns ("১০ মি", "৬ দিন"…). */
    fun intervalLabel(card: CardEntity, grade: Grade): String {
        val next = review(card, grade)
        return if (next.intervalDays == 0) "${Bn.num(RELEARN_DELAY_MINUTES)} মি" else daysLabel(next.intervalDays)
    }

    fun intervalLabels(card: CardEntity): Map<Grade, String> = Grade.entries.associateWith { intervalLabel(card, it) }

    private fun nextInterval(previous: Int, repetitions: Int, ease: Double, grade: Grade): Int {
        val days = when (repetitions) {
            0 -> if (grade == Grade.EASY) FIRST_EASY_INTERVAL else FIRST_INTERVAL
            else -> {
                val hard = max(previous + 1, (previous * HARD_FACTOR).roundToInt())
                val good = if (repetitions == 1) max(SECOND_INTERVAL, previous + 1)
                else max(previous + 1, (previous * ease).roundToInt())
                when (grade) {
                    Grade.HARD -> hard
                    Grade.EASY -> max(good + 1, (good * EASY_BONUS).roundToInt())
                    else -> good
                }
            }
        }
        return days.coerceIn(1, MAX_INTERVAL_DAYS)
    }

    private fun sanitisedEase(ease: Double): Double =
        if (ease.isNaN() || ease.isInfinite()) DEFAULT_EASE else ease.coerceIn(MIN_EASE, MAX_EASE)

    companion object {
        const val DEFAULT_EASE = 2.5
        const val MIN_EASE = 1.3
        const val MAX_EASE = 3.5
        const val FIRST_INTERVAL = 1
        const val SECOND_INTERVAL = 6
        const val FIRST_EASY_INTERVAL = 4
        const val RELEARN_DELAY_MINUTES = 10
        const val MAX_INTERVAL_DAYS = 3650
        private const val HARD_FACTOR = 1.2
        private const val EASY_BONUS = 1.3

        /** "৬ দিন", "১.৫ মাস", "২ বছর". */
        fun daysLabel(days: Int): String = when {
            days < 30 -> "${Bn.num(days)} দিন"
            days < 365 -> "${Bn.num(days / 30.0, 1)} মাস"
            else -> "${Bn.num(days / 365.0, 1)} বছর"
        }
    }
}

/** Where a card is in its life; the deck statistics count these. */
enum class CardStage(val label: String) {
    NEW("নতুন"),
    LEARNING("শিখছ"),
    MATURE("পাকা"),
    ;

    companion object {
        /** A card whose interval reached this many days is considered well known. */
        const val MATURE_INTERVAL_DAYS = 21

        fun of(card: CardEntity): CardStage = when {
            card.lastReviewedAt == null -> NEW
            card.intervalDays >= MATURE_INTERVAL_DAYS -> MATURE
            else -> LEARNING
        }
    }
}

data class DeckStats(
    val total: Int = 0,
    val new: Int = 0,
    val learning: Int = 0,
    val mature: Int = 0,
    /** Cards to review now (new cards are due immediately). */
    val due: Int = 0,
) {
    companion object {
        fun of(cards: List<CardEntity>, now: Long): DeckStats {
            var new = 0
            var learning = 0
            var mature = 0
            var due = 0
            for (card in cards) {
                when (CardStage.of(card)) {
                    CardStage.NEW -> new++
                    CardStage.LEARNING -> learning++
                    CardStage.MATURE -> mature++
                }
                if (card.dueAt <= now) due++
            }
            return DeckStats(cards.size, new, learning, mature, due)
        }
    }
}
