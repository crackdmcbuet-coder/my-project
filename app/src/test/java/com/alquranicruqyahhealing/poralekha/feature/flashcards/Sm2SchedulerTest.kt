package com.alquranicruqyahhealing.poralekha.feature.flashcards

import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class Sm2SchedulerTest {
    private val clock = TestClock()
    private val scheduler = Sm2Scheduler(clock)

    private fun newCard() = CardEntity(id = 1, deckId = 1, front = "প্রশ্ন", back = "উত্তর", createdAt = clock.now(), dueAt = clock.now())

    /** Local midnight of the day [days] after today. */
    private fun dayStart(days: Int): Long = Days.startMillis(clock.today() + days, clock.zone())

    /** Answers [grade] on the day the card is due, [times] times in a row. */
    private fun CardEntity.answered(grade: Grade, times: Int): CardEntity {
        var card = this
        repeat(times) {
            clock.millis = maxOf(clock.millis, card.dueAt)
            card = scheduler.review(card, grade)
        }
        return card
    }

    @Test
    fun `good answers go 1 day, 6 days, then multiply by the ease factor`() {
        val first = scheduler.review(newCard(), Grade.GOOD)
        assertEquals(1, first.intervalDays)
        assertEquals(1, first.repetitions)
        assertEquals(2.5, first.easeFactor, 1e-9)
        assertEquals(dayStart(1), first.dueAt)
        assertEquals(clock.now(), first.lastReviewedAt)

        clock.millis = first.dueAt
        val second = scheduler.review(first, Grade.GOOD)
        assertEquals(6, second.intervalDays)
        assertEquals(2, second.repetitions)

        clock.millis = second.dueAt
        val third = scheduler.review(second, Grade.GOOD)
        assertEquals(15, third.intervalDays) // 6 × 2.5
        clock.millis = third.dueAt
        val fourth = scheduler.review(third, Grade.GOOD)
        assertEquals(38, fourth.intervalDays) // round(15 × 2.5)
        assertEquals(0, fourth.lapses)
        assertEquals(2.5, fourth.easeFactor, 1e-9)
    }

    @Test
    fun `a correct answer is due at local midnight of the due day whatever the hour`() {
        clock.millis = dayStart(0) + 23 * TestClock.HOUR + 59 * 60_000L
        val late = scheduler.review(newCard(), Grade.GOOD)
        assertEquals(dayStart(1), late.dueAt)
        assertEquals(60_000L, late.dueAt - clock.now())

        clock.millis = dayStart(0) + 1
        assertEquals(dayStart(1), scheduler.review(newCard(), Grade.GOOD).dueAt)
    }

    @Test
    fun `again is a lapse that resets the interval and returns in ten minutes`() {
        val learned = newCard().answered(Grade.GOOD, 3)
        assertEquals(15, learned.intervalDays)

        clock.millis = learned.dueAt + 5 * TestClock.HOUR
        val lapsed = scheduler.review(learned, Grade.AGAIN)
        assertEquals(0, lapsed.intervalDays)
        assertEquals(0, lapsed.repetitions)
        assertEquals(1, lapsed.lapses)
        assertEquals(2.3, lapsed.easeFactor, 1e-9)
        assertEquals(clock.now() + 10 * 60_000L, lapsed.dueAt)
        assertEquals(clock.now(), lapsed.lastReviewedAt)

        // Relearning starts over: 1 day, then 6 days, with the lowered ease afterwards.
        clock.millis = lapsed.dueAt
        val relearned = scheduler.review(lapsed, Grade.GOOD)
        assertEquals(1, relearned.intervalDays)
        clock.millis = relearned.dueAt
        val again6 = scheduler.review(relearned, Grade.GOOD)
        assertEquals(6, again6.intervalDays)
        clock.millis = again6.dueAt
        assertEquals(14, scheduler.review(again6, Grade.GOOD).intervalDays) // round(6 × 2.3)
        assertEquals(1, again6.lapses)
    }

    @Test
    fun `failing a card that was never learned is not counted as a lapse`() {
        val failed = scheduler.review(newCard(), Grade.AGAIN)
        assertEquals(0, failed.lapses)
        assertEquals(0, failed.repetitions)
        assertEquals(0, failed.intervalDays)
        clock.advanceSeconds(600)
        assertEquals(0, scheduler.review(failed, Grade.AGAIN).lapses)
    }

    @Test
    fun `the ease factor never drops below 1_3`() {
        var card = newCard()
        repeat(20) {
            card = scheduler.review(card, Grade.AGAIN)
            clock.advanceSeconds(600)
        }
        assertEquals(1.3, card.easeFactor, 1e-9)

        var hard = newCard()
        repeat(20) {
            clock.millis = maxOf(clock.millis, hard.dueAt)
            hard = scheduler.review(hard, Grade.HARD)
        }
        assertEquals(1.3, hard.easeFactor, 1e-9)
        assertTrue(hard.intervalDays > 1)
    }

    @Test
    fun `hard grows slowly and lowers the ease, easy adds a bonus and raises it`() {
        val base = newCard().answered(Grade.GOOD, 2)
        assertEquals(6, base.intervalDays)
        clock.millis = base.dueAt

        val hard = scheduler.review(base, Grade.HARD)
        val good = scheduler.review(base, Grade.GOOD)
        val easy = scheduler.review(base, Grade.EASY)

        assertEquals(7, hard.intervalDays) // max(6 + 1, round(6 × 1.2))
        assertEquals(2.35, hard.easeFactor, 1e-9)
        assertEquals(15, good.intervalDays)
        assertEquals(2.5, good.easeFactor, 1e-9)
        assertEquals(21, easy.intervalDays) // round(round(6 × 2.65) × 1.3)
        assertEquals(2.65, easy.easeFactor, 1e-9)
        assertTrue(hard.intervalDays < good.intervalDays && good.intervalDays < easy.intervalDays)
        assertEquals(3, hard.repetitions)
        assertEquals(0, hard.lapses)
    }

    @Test
    fun `first answers on a new card - easy skips ahead, hard and good start at one day`() {
        val card = newCard()
        assertEquals(1, scheduler.review(card, Grade.HARD).intervalDays)
        assertEquals(1, scheduler.review(card, Grade.GOOD).intervalDays)
        assertEquals(4, scheduler.review(card, Grade.EASY).intervalDays)
        assertEquals(dayStart(4), scheduler.review(card, Grade.EASY).dueAt)

        // The second step keeps the order hard < good < easy, also after an easy start.
        val afterEasy = scheduler.review(card, Grade.EASY)
        clock.millis = afterEasy.dueAt
        assertEquals(5, scheduler.review(afterEasy, Grade.HARD).intervalDays)
        assertEquals(6, scheduler.review(afterEasy, Grade.GOOD).intervalDays)
        assertEquals(8, scheduler.review(afterEasy, Grade.EASY).intervalDays)
    }

    @Test
    fun `every correct answer moves the card at least one day further`() {
        // Ease at the floor and a tiny interval: rounding alone would not grow it.
        val stuck = newCard().copy(intervalDays = 1, repetitions = 5, easeFactor = 1.3, lastReviewedAt = 0)
        assertEquals(2, scheduler.review(stuck, Grade.HARD).intervalDays)
        assertEquals(2, scheduler.review(stuck, Grade.GOOD).intervalDays)
        assertEquals(3, scheduler.review(stuck, Grade.EASY).intervalDays)
    }

    @Test
    fun `intervals are capped and broken stored values are repaired`() {
        val huge = newCard().copy(intervalDays = 3000, repetitions = 12, lastReviewedAt = 0)
        val next = scheduler.review(huge, Grade.EASY)
        assertEquals(Sm2Scheduler.MAX_INTERVAL_DAYS, next.intervalDays)
        assertEquals(dayStart(Sm2Scheduler.MAX_INTERVAL_DAYS), next.dueAt)

        val overflow = newCard().copy(intervalDays = Int.MAX_VALUE, repetitions = 3, easeFactor = 99.0)
        val capped = scheduler.review(overflow, Grade.GOOD)
        assertEquals(Sm2Scheduler.MAX_INTERVAL_DAYS, capped.intervalDays)
        assertEquals(Sm2Scheduler.MAX_EASE, capped.easeFactor, 1e-9)

        val broken = newCard().copy(intervalDays = -5, repetitions = -2, easeFactor = Double.NaN)
        val repaired = scheduler.review(broken, Grade.GOOD)
        assertEquals(1, repaired.intervalDays)
        assertEquals(1, repaired.repetitions)
        assertEquals(2.5, repaired.easeFactor, 1e-9)

        val tooLow = newCard().copy(easeFactor = 0.2)
        assertEquals(1.3, scheduler.review(tooLow, Grade.GOOD).easeFactor, 1e-9)
    }

    @Test
    fun `reviewing changes only the schedule, never the text or identity`() {
        val card = newCard()
        val next = scheduler.review(card, Grade.GOOD)
        assertEquals(card.id, next.id)
        assertEquals(card.deckId, next.deckId)
        assertEquals(card.front, next.front)
        assertEquals(card.back, next.back)
        assertEquals(card.createdAt, next.createdAt)
        assertNull(card.lastReviewedAt)
    }

    @Test
    fun `button labels preview exactly what each grade will do`() {
        val fresh = newCard()
        assertEquals(
            mapOf(Grade.AGAIN to "১০ মি", Grade.HARD to "১ দিন", Grade.GOOD to "১ দিন", Grade.EASY to "৪ দিন"),
            scheduler.intervalLabels(fresh),
        )

        val second = scheduler.review(fresh, Grade.GOOD)
        clock.millis = second.dueAt
        assertEquals(
            mapOf(Grade.AGAIN to "১০ মি", Grade.HARD to "২ দিন", Grade.GOOD to "৬ দিন", Grade.EASY to "৮ দিন"),
            scheduler.intervalLabels(second),
        )

        val mature = fresh.copy(intervalDays = 40, repetitions = 4, lastReviewedAt = 0)
        assertEquals("১.৬ মাস", scheduler.intervalLabel(mature, Grade.HARD)) // 48 days
        assertEquals("৩.৩ মাস", scheduler.intervalLabel(mature, Grade.GOOD)) // 100 days
        assertEquals("৪.৬ মাস", scheduler.intervalLabel(mature, Grade.EASY)) // 138 days

        // The label always matches the interval the review really stores.
        for (grade in Grade.entries) {
            val stored = scheduler.review(mature, grade)
            val expected = if (stored.intervalDays == 0) "১০ মি" else Sm2Scheduler.daysLabel(stored.intervalDays)
            assertEquals(expected, scheduler.intervalLabel(mature, grade))
        }
    }

    @Test
    fun `day labels switch to months and years`() {
        assertEquals("১ দিন", Sm2Scheduler.daysLabel(1))
        assertEquals("২৯ দিন", Sm2Scheduler.daysLabel(29))
        assertEquals("১ মাস", Sm2Scheduler.daysLabel(30))
        assertEquals("১.৫ মাস", Sm2Scheduler.daysLabel(45))
        assertEquals("১২.১ মাস", Sm2Scheduler.daysLabel(364))
        assertEquals("১ বছর", Sm2Scheduler.daysLabel(365))
        assertEquals("১০ বছর", Sm2Scheduler.daysLabel(3650))
    }

    @Test
    fun `stages and deck statistics`() {
        val now = clock.now()
        val fresh = newCard()
        val learning = fresh.copy(id = 2, intervalDays = 6, repetitions = 2, lastReviewedAt = now - 1, dueAt = now + 1)
        val relearning = fresh.copy(id = 3, intervalDays = 0, repetitions = 0, lapses = 1, lastReviewedAt = now - 1, dueAt = now)
        val mature = fresh.copy(id = 4, intervalDays = 21, repetitions = 4, lastReviewedAt = now - 1, dueAt = now - 5)
        val older = fresh.copy(id = 5, intervalDays = 200, repetitions = 7, lastReviewedAt = now - 1, dueAt = now + 99)

        assertEquals(CardStage.NEW, CardStage.of(fresh))
        assertEquals(CardStage.LEARNING, CardStage.of(learning))
        assertEquals(CardStage.LEARNING, CardStage.of(relearning))
        assertEquals(CardStage.MATURE, CardStage.of(mature))

        assertEquals(
            DeckStats(total = 5, new = 1, learning = 2, mature = 2, due = 3),
            DeckStats.of(listOf(fresh, learning, relearning, mature, older), now),
        )
        assertEquals(DeckStats(), DeckStats.of(emptyList(), now))
    }
}
