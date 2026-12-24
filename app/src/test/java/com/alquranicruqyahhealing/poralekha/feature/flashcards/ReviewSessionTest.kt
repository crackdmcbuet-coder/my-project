package com.alquranicruqyahhealing.poralekha.feature.flashcards

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.FlashcardDao
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ReviewSessionTest {
    private lateinit var db: AppDatabase
    private lateinit var dao: FlashcardDao
    private val clock = TestClock()
    private val scheduler = Sm2Scheduler(clock)
    private var bio = 0L
    private var chem = 0L

    @Before
    fun setUp() = runTest {
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
        dao = db.flashcardDao()
        bio = dao.insertDeck(DeckEntity(name = "জীববিজ্ঞান", createdAt = 1))
        chem = dao.insertDeck(DeckEntity(name = "রসায়ন", createdAt = 2))
    }

    @After
    fun tearDown() = db.close()

    private suspend fun add(deckId: Long, front: String, dueInSeconds: Long): Long =
        dao.insertCard(
            CardEntity(deckId = deckId, front = front, back = "উত্তর", createdAt = clock.now(), dueAt = clock.now() + dueInSeconds * 1000),
        )

    private fun session(deckId: Long? = null, limit: Int = ReviewSession.DEFAULT_LIMIT) =
        ReviewSession(dao, scheduler, clock, deckId, limit)

    @Test
    fun `loads only due cards, oldest first, for one deck or all`() = runTest {
        add(bio, "গতকালের", -86_400)
        add(bio, "এখনকার", 0)
        add(bio, "আগামীর", 3_600)
        add(chem, "রসায়নের", -10)

        val all = session().load()
        assertEquals("গতকালের", all.current!!.front)
        assertEquals(3, all.remaining)
        assertEquals(0, all.reviewed)
        assertFalse(all.canUndo)
        assertFalse(all.finished)

        assertEquals(2, session(bio).load().remaining)
        assertEquals("রসায়নের", session(chem).load().current!!.front)
    }

    @Test
    fun `an empty sitting is finished at once`() = runTest {
        add(bio, "পরে", 3_600)
        val session = session()
        val progress = session.load()
        assertTrue(progress.finished)
        assertNull(progress.current)
        assertEquals(clock.now() + 3_600_000, session.nextDueAt())
        assertEquals(0, session.dueNow())
        // Grading or undoing with nothing on screen changes nothing.
        assertTrue(session.grade(Grade.GOOD).finished)
        assertEquals(0, session.undo().reviewed)
    }

    @Test
    fun `each answer is stored immediately with the scheduler's result`() = runTest {
        val first = add(bio, "ক", -20)
        val second = add(bio, "খ", -10)
        val session = session(bio)
        session.load()

        val before = dao.getCard(first)!!
        val afterFirst = session.grade(Grade.GOOD)
        assertEquals(scheduler.review(before, Grade.GOOD), dao.getCard(first))
        assertEquals("খ", afterFirst.current!!.front)
        assertEquals(1, afterFirst.remaining)
        assertEquals(1, afterFirst.reviewed)
        assertTrue(afterFirst.canUndo)

        val done = session.grade(Grade.EASY)
        assertTrue(done.finished)
        assertEquals(4, dao.getCard(second)!!.intervalDays)
        assertEquals(mapOf(Grade.AGAIN to 0, Grade.HARD to 0, Grade.GOOD to 1, Grade.EASY to 1), done.gradeCounts)
        assertEquals(0, session.dueNow())
        assertEquals(dao.getCard(first)!!.dueAt, session.nextDueAt())
    }

    @Test
    fun `a card answered again comes back at the end of the same sitting`() = runTest {
        val hardOne = add(bio, "কঠিনটা", -20)
        add(bio, "সহজটা", -10)
        val session = session(bio)
        session.load()

        val afterAgain = session.grade(Grade.AGAIN)
        assertEquals("সহজটা", afterAgain.current!!.front)
        assertEquals(2, afterAgain.remaining)

        val afterGood = session.grade(Grade.GOOD)
        assertEquals(hardOne, afterGood.current!!.id)
        assertEquals(0, afterGood.current!!.repetitions)
        assertEquals(1, afterGood.remaining)

        val done = session.grade(Grade.GOOD)
        assertTrue(done.finished)
        assertEquals(3, done.reviewed)
        assertEquals(1, done.gradeCounts[Grade.AGAIN])
        assertEquals(2, done.gradeCounts[Grade.GOOD])
        assertEquals(1, dao.getCard(hardOne)!!.intervalDays)
    }

    @Test
    fun `undo restores the card's schedule and shows it again`() = runTest {
        val id = add(bio, "ক", -20)
        add(bio, "খ", -10)
        val session = session(bio)
        session.load()
        val original = dao.getCard(id)!!

        session.grade(Grade.EASY)
        assertEquals(4, dao.getCard(id)!!.intervalDays)

        val undone = session.undo()
        assertEquals(original, dao.getCard(id))
        assertEquals(original, undone.current)
        assertEquals(2, undone.remaining)
        assertEquals(0, undone.reviewed)
        assertEquals(0, undone.gradeCounts[Grade.EASY])
        assertFalse(undone.canUndo)
    }

    @Test
    fun `undoing an again removes the repeat from the queue`() = runTest {
        val id = add(bio, "ক", -20)
        add(bio, "খ", -10)
        val session = session(bio)
        session.load()
        val original = dao.getCard(id)!!

        assertEquals(2, session.grade(Grade.AGAIN).remaining)
        val undone = session.undo()
        assertEquals(original, undone.current)
        assertEquals(2, undone.remaining)
        assertEquals(original, dao.getCard(id))

        session.grade(Grade.GOOD)
        assertTrue(session.grade(Grade.GOOD).finished)
    }

    @Test
    fun `several answers can be undone in reverse order, even after finishing`() = runTest {
        val a = add(bio, "ক", -30)
        val b = add(bio, "খ", -20)
        val session = session(bio)
        session.load()
        val originalA = dao.getCard(a)!!
        val originalB = dao.getCard(b)!!

        session.grade(Grade.GOOD)
        assertTrue(session.grade(Grade.HARD).finished)

        assertEquals(b, session.undo().current!!.id)
        assertEquals(originalB, dao.getCard(b))
        val back = session.undo()
        assertEquals(a, back.current!!.id)
        assertEquals(2, back.remaining)
        assertEquals(originalA, dao.getCard(a))
        assertFalse(back.canUndo)
    }

    @Test
    fun `study time counts thinking time but caps a long pause on one card`() = runTest {
        add(bio, "ক", -30)
        add(bio, "খ", -20)
        add(bio, "গ", -10)
        val session = session(bio)
        session.load()

        clock.advanceSeconds(8)
        assertEquals(8, session.grade(Grade.GOOD).studiedSeconds)

        clock.advanceSeconds(3_600) // phone left on the table
        assertEquals(8 + 120, session.grade(Grade.GOOD).studiedSeconds)

        clock.advanceSeconds(600)
        session.resume() // screen came back: the pause is not study time
        clock.advanceSeconds(5)
        assertEquals(8 + 120 + 5, session.grade(Grade.GOOD).studiedSeconds)
    }

    @Test
    fun `a card deleted during the sitting just leaves it`() = runTest {
        val gone = add(bio, "ক", -20)
        add(bio, "খ", -10)
        val session = session(bio)
        session.load()
        dao.deleteCard(gone)

        val next = session.grade(Grade.AGAIN)
        assertEquals("খ", next.current!!.front)
        assertEquals(1, next.remaining) // not requeued: there is no row any more
        assertNull(dao.getCard(gone))
    }

    @Test
    fun `the limit keeps a sitting short and loading again continues with the rest`() = runTest {
        repeat(5) { add(bio, "কার্ড $it", -100L + it) }
        val session = session(bio, limit = 3)
        assertEquals(3, session.load().remaining)
        repeat(3) { session.grade(Grade.GOOD) }
        assertTrue(session.progress().finished)
        assertEquals(2, session.dueNow())

        val more = session.load()
        assertEquals(2, more.remaining)
        assertEquals(3, more.reviewed) // totals of the sitting are kept
        repeat(2) { session.grade(Grade.GOOD) }
        assertEquals(5, session.progress().reviewed)
        assertEquals(0, session.dueNow())
    }
}
