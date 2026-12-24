package com.alquranicruqyahhealing.poralekha.feature.flashcards

import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class FlashcardsCommonTest {
    private val clock = TestClock()
    private val zone = clock.zone()

    private fun card(id: Long, front: String, back: String) =
        CardEntity(id = id, deckId = 1, front = front, back = back, createdAt = 0, dueAt = 0)

    @Test
    fun `card search matches every word in question or answer, ignoring case and digit script`() {
        val cards = listOf(
            card(1, "মাইটোসিসের ধাপ কয়টি?", "৫টি"),
            card(2, "DNA এর পূর্ণরূপ", "Deoxyribonucleic acid"),
            card(3, "মিয়োসিসের ধাপ", "২টি বিভাজন"),
        )
        assertEquals(cards, filterCards(cards, "  "))
        assertEquals(listOf(1L, 3L), filterCards(cards, "ধাপ").map { it.id })
        assertEquals(listOf(2L), filterCards(cards, "dna ACID").map { it.id })
        assertEquals(listOf(1L), filterCards(cards, "ধাপ 5").map { it.id })
        assertEquals(listOf(3L), filterCards(cards, "২টি").map { it.id })
        assertEquals(emptyList<CardEntity>(), filterCards(cards, "ধাপ acid"))
    }

    @Test
    fun `future moments are described in minutes, hours, then days`() {
        val now = clock.now() // 10:00
        assertEquals("১ মিনিট পর", whenLabel(now + 1, now, zone))
        assertEquals("১০ মিনিট পর", whenLabel(now + 10 * 60_000L, now, zone))
        assertEquals("৫৯ মিনিট পর", whenLabel(now + 59 * 60_000L, now, zone))
        assertEquals("২ ঘণ্টা পর", whenLabel(now + 2 * TestClock.HOUR + 5, now, zone))
        val tomorrow = Days.startMillis(clock.today() + 1, zone)
        assertEquals("আগামীকাল", whenLabel(tomorrow, now, zone))
        assertEquals("৬ দিন পর", whenLabel(Days.startMillis(clock.today() + 6, zone), now, zone))
    }

    @Test
    fun `a card in a list says whether it is new, due or when it returns`() {
        val now = clock.now()
        val fresh = card(1, "ক", "খ")
        assertEquals("নতুন", dueLabel(fresh, now, zone))
        assertEquals("এখন রিভিউ বাকি", dueLabel(fresh.copy(lastReviewedAt = now - 5, dueAt = now), now, zone))
        assertEquals("১০ মিনিট পর", dueLabel(fresh.copy(lastReviewedAt = now, dueAt = now + 600_000L), now, zone))
        assertEquals(
            "আগামীকাল",
            dueLabel(fresh.copy(lastReviewedAt = now, dueAt = Days.startMillis(clock.today() + 1, zone)), now, zone),
        )
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `ticks re-emit the clock on the given period`() = runTest {
        val times = clock.ticks(periodMillis = 30_000L).take(3).toList()
        assertEquals(listOf(clock.now(), clock.now(), clock.now()), times)
        assertEquals(60_000L, currentTime)
    }
}
