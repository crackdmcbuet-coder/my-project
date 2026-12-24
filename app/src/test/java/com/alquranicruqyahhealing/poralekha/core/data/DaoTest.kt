package com.alquranicruqyahhealing.poralekha.core.data

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadResourceEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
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

/** The starter queries of the feature-owned DAOs. */
@RunWith(RobolectricTestRunner::class)
class DaoTest {
    private lateinit var db: AppDatabase

    @Before
    fun setUp() {
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
    }

    @After
    fun tearDown() = db.close()

    @Test
    fun `notes are listed pinned first then newest and can be filtered by page`() = runTest {
        val dao = db.noteDao()
        val a = dao.insert(NoteEntity(title = "ক", body = "১", createdAt = 1, updatedAt = 10))
        val b = dao.insert(NoteEntity(title = "খ", body = "২", pageUrl = "u", pageTitle = "পেজ", tag = "জীব", createdAt = 2, updatedAt = 20))
        val c = dao.insert(NoteEntity(title = "গ", body = "৩", pinned = true, createdAt = 3, updatedAt = 5))

        assertEquals(listOf(c, b, a), dao.observeAll().first().map { it.id })
        assertEquals(listOf(b), dao.observeForPage("u").first().map { it.id })
        assertEquals(listOf("জীব"), dao.observeTags().first())
        assertEquals(3, dao.observeCount().first())

        dao.update(dao.get(a)!!.copy(body = "নতুন", updatedAt = 99))
        assertEquals("নতুন", dao.observe(a).first()!!.body)
        assertEquals(1, dao.delete(b))
        assertNull(dao.get(b))
    }

    @Test
    fun `decks report card and due counts and deleting a deck removes its cards`() = runTest {
        val dao = db.flashcardDao()
        val bio = dao.insertDeck(DeckEntity(name = "জীববিজ্ঞান", createdAt = 1))
        val chem = dao.insertDeck(DeckEntity(name = "রসায়ন", createdAt = 2))
        dao.insertCards(
            listOf(
                CardEntity(deckId = bio, front = "ক", back = "খ", createdAt = 1, dueAt = 100),
                CardEntity(deckId = bio, front = "গ", back = "ঘ", createdAt = 2, dueAt = 500),
                CardEntity(deckId = chem, front = "ঙ", back = "চ", createdAt = 3, dueAt = 50),
            ),
        )

        val counts = dao.observeDecksWithCounts(now = 200).first().associateBy { it.deck.id }
        assertEquals(2, counts.getValue(bio).cardCount)
        assertEquals(1, counts.getValue(bio).dueCount)
        assertEquals(1, counts.getValue(chem).dueCount)
        assertEquals(2, dao.observeDueCount(200).first())
        assertEquals(listOf("ঙ", "ক"), dao.dueCards(now = 200, limit = 10).map { it.front })
        assertEquals(listOf("ক"), dao.dueCardsForDeck(bio, now = 200, limit = 10).map { it.front })

        val card = dao.dueCardsForDeck(bio, 200, 1).single()
        assertEquals(2.5, card.easeFactor, 0.0)
        dao.updateCard(card.copy(dueAt = 9_999, intervalDays = 3, repetitions = 1, lastReviewedAt = 200))
        assertEquals(1, dao.dueCount(200))

        assertEquals(1, dao.deleteDeck(bio))
        assertEquals(listOf("ঙ"), dao.getAllCards().map { it.front })
        assertTrue(dao.observeCards(bio).first().isEmpty())
    }

    @Test
    fun `downloads track status and resources`() = runTest {
        val dao = db.downloadDao()
        dao.upsert(DownloadEntity(url = "p1", title = "পেজ ১", status = DownloadStatus.QUEUED, createdAt = 1, updatedAt = 1))
        dao.upsert(DownloadEntity(url = "p2", title = "পেজ ২", status = DownloadStatus.QUEUED, createdAt = 2, updatedAt = 2))
        assertEquals(listOf("p1", "p2"), dao.byStatus(DownloadStatus.QUEUED).map { it.url })

        dao.updateStatus("p1", DownloadStatus.RUNNING, updatedAt = 5, error = null)
        dao.upsertResources(
            listOf(
                DownloadResourceEntity("p1", "p1", "/files/p1/index.html", "text/html", 1000),
                DownloadResourceEntity("p1/img.png", "p1", "/files/p1/img.png", "image/png", 500),
            ),
        )
        dao.updateProgress("p1", bytes = 1500, fileCount = 2, updatedAt = 6)
        dao.updateStatus("p1", DownloadStatus.DONE, updatedAt = 7, error = null)
        dao.updateStatus("p2", DownloadStatus.FAILED, updatedAt = 8, error = "নেটওয়ার্ক নেই")

        val done = dao.observe("p1").first()!!
        assertEquals(DownloadStatus.DONE, done.status)
        assertEquals(1500L, done.bytes)
        assertEquals(2, done.fileCount)
        assertEquals("নেটওয়ার্ক নেই", dao.get("p2")!!.error)
        assertEquals(listOf("p2", "p1"), dao.observeAll().first().map { it.url })
        assertEquals(1500L, dao.totalBytes())
        assertEquals("image/png", dao.findResource("p1/img.png")!!.mimeType)
        assertNull(dao.findResource("missing"))

        assertEquals(2, dao.deleteResourcesForPage("p1"))
        assertEquals(1, dao.delete("p1"))
        assertTrue(dao.resourcesForPage("p1").isEmpty())
    }

    @Test
    fun `planner tasks are listed per day with unfinished first`() = runTest {
        val dao = db.plannerDao()
        val a = dao.insert(PlannerTaskEntity(title = "কোষ অধ্যায়", date = "2026-12-24", createdAt = 1))
        val b = dao.insert(PlannerTaskEntity(title = "মডেল টেস্ট ৩", date = "2026-12-24", pageUrl = "u", pageTitle = "টেস্ট", createdAt = 2))
        dao.insert(PlannerTaskEntity(title = "রিভিশন", date = "2026-12-25", createdAt = 3))

        assertEquals(2, dao.pendingCount("2026-12-24"))
        dao.setDone(a, done = true, doneAt = 50)
        assertEquals(listOf(b, a), dao.observeForDate("2026-12-24").first().map { it.id })
        assertEquals(1, dao.observePendingCount("2026-12-24").first())
        assertEquals(50L, dao.get(a)!!.doneAt)
        assertEquals(3, dao.observeRange("2026-12-24", "2026-12-25").first().size)
        assertEquals(1, dao.observeRange("2026-12-25", "2026-12-31").first().size)

        dao.setDone(a, done = false, doneAt = null)
        assertEquals(2, dao.pendingCount("2026-12-24"))
        assertEquals(1, dao.delete(b))
        assertEquals(2, dao.getAll().size)
    }

    @Test
    fun `backup trio restores rows with their ids`() = runTest {
        val notes = db.noteDao()
        val id = notes.insert(NoteEntity(title = "ক", body = "খ", createdAt = 1, updatedAt = 1))
        val dump = notes.getAll()
        notes.deleteAll()
        assertTrue(notes.getAll().isEmpty())
        notes.upsertAll(dump)
        assertEquals(id, notes.getAll().single().id)

        val cards = db.flashcardDao()
        val deck = cards.insertDeck(DeckEntity(name = "ডেক", createdAt = 1))
        cards.insertCard(CardEntity(deckId = deck, front = "ক", back = "খ", createdAt = 1, dueAt = 1))
        val decks = cards.getAllDecks()
        val allCards = cards.getAllCards()
        cards.deleteAll()
        assertTrue(cards.getAllCards().isEmpty())
        cards.upsertAllDecks(decks)
        cards.upsertAllCards(allCards)
        assertEquals(1, cards.observeDecksWithCounts(10).first().single().cardCount)
    }
}
