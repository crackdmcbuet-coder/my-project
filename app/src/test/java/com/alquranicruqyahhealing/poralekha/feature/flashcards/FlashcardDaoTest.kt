package com.alquranicruqyahhealing.poralekha.feature.flashcards

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.FlashcardDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** The queries the flashcards feature added to its DAO. */
@RunWith(RobolectricTestRunner::class)
class FlashcardDaoTest {
    private lateinit var db: AppDatabase
    private lateinit var dao: FlashcardDao

    @Before
    fun setUp() {
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
        dao = db.flashcardDao()
    }

    @After
    fun tearDown() = db.close()

    private suspend fun deck(name: String, createdAt: Long = 1) = dao.insertDeck(DeckEntity(name = name, createdAt = createdAt))

    private fun card(deckId: Long, front: String, dueAt: Long) =
        CardEntity(deckId = deckId, front = front, back = "উ", createdAt = 1, dueAt = dueAt)

    @Test
    fun `due counts per deck and overall follow the given moment`() = runTest {
        val bio = deck("জীববিজ্ঞান")
        val chem = deck("রসায়ন", createdAt = 2)
        dao.insertCards(listOf(card(bio, "ক", 100), card(bio, "খ", 200), card(bio, "গ", 900), card(chem, "ঘ", 150)))

        assertEquals(0, dao.observeDueCountForDeck(bio, 99).first())
        assertEquals(1, dao.observeDueCountForDeck(bio, 100).first())
        assertEquals(2, dao.dueCountForDeck(bio, 500))
        assertEquals(1, dao.dueCountForDeck(chem, 500))
        assertEquals(3, dao.observeDueCount(500).first())
        assertEquals(4, dao.observeCardCount().first())
        assertEquals(3, dao.cardCount(bio))
        assertEquals(0, dao.cardCount(9999))
    }

    @Test
    fun `next due moment is the earliest card that is not due yet`() = runTest {
        val bio = deck("জীববিজ্ঞান")
        val chem = deck("রসায়ন", createdAt = 2)
        assertNull(dao.nextDueAt(0))
        dao.insertCards(listOf(card(bio, "ক", 100), card(bio, "খ", 700), card(chem, "গ", 400)))

        assertEquals(100L, dao.nextDueAt(0))
        assertEquals(400L, dao.nextDueAt(100))
        assertEquals(700L, dao.nextDueAtForDeck(bio, 100))
        assertNull(dao.nextDueAtForDeck(chem, 400))
        assertNull(dao.nextDueAt(700))
    }

    @Test
    fun `decks are found by name ignoring ASCII case, oldest first`() = runTest {
        val first = deck("Biology", createdAt = 5)
        deck("biology", createdAt = 9)
        val bangla = deck("আমার নোট থেকে", createdAt = 7)

        assertEquals(first, dao.findDeckByName("BIOLOGY")!!.id)
        assertEquals(bangla, dao.findDeckByName("আমার নোট থেকে")!!.id)
        assertNull(dao.findDeckByName("নেই"))
    }

    @Test
    fun `card fronts and bulk delete work per deck`() = runTest {
        val bio = deck("জীববিজ্ঞান")
        val chem = deck("রসায়ন", createdAt = 2)
        val ids = dao.insertCards(listOf(card(bio, "ক", 1), card(bio, "খ", 1), card(chem, "গ", 1)))

        assertEquals(setOf("ক", "খ"), dao.cardFronts(bio).toSet())
        assertEquals(2, dao.deleteCards(listOf(ids[0], ids[2], 12345L)))
        assertEquals(listOf("খ"), dao.getAllCards().map { it.front })
        assertEquals(0, dao.deleteCards(emptyList()))
    }

    @Test
    fun `a deleted card can be put back with its id and schedule`() = runTest {
        val bio = deck("জীববিজ্ঞান")
        val id = dao.insertCard(card(bio, "ক", 1).copy(intervalDays = 6, repetitions = 2, easeFactor = 2.3, lastReviewedAt = 55))
        val stored = dao.getCard(id)!!

        assertEquals(1, dao.deleteCard(id))
        assertTrue(dao.observeCards(bio).first().isEmpty())
        dao.upsertAllCards(listOf(stored))
        assertEquals(stored, dao.observeCards(bio).first().single())
    }
}
