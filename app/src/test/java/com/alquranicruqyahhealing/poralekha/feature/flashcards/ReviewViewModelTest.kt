package com.alquranicruqyahhealing.poralekha.feature.flashcards

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepositoryImpl
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.job
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class ReviewViewModelTest {
    private lateinit var db: AppDatabase
    private val clock = TestClock()
    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
    private var bio = 0L
    private var chem = 0L

    @Before
    fun setUp() = runTest {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
        val dao = db.flashcardDao()
        bio = dao.insertDeck(DeckEntity(name = "জীববিজ্ঞান", createdAt = 1))
        chem = dao.insertDeck(DeckEntity(name = "রসায়ন", createdAt = 2))
        dao.insertCards(
            listOf(
                CardEntity(deckId = bio, front = "ক", back = "ক-উত্তর", createdAt = 1, dueAt = clock.now() - 3000),
                CardEntity(deckId = chem, front = "খ", back = "খ-উত্তর", createdAt = 2, dueAt = clock.now() - 2000),
                CardEntity(deckId = bio, front = "পরে", back = "পরে-উত্তর", createdAt = 3, dueAt = clock.now() + 3_600_000),
            ),
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        db.close()
    }

    private fun viewModel(deckId: Long?) =
        ReviewViewModel(deckId, db.flashcardDao(), StudyRepositoryImpl(db, clock), clock, appScope)

    private suspend fun ReviewViewModel.loaded(): ReviewUiState = state.first { !it.loading }

    private suspend fun flashcardSessions() = run {
        appScope.coroutineContext.job.children.toList().joinAll()
        db.studySessionDao().getAll().filter { it.source == StudySource.FLASHCARD }
    }

    @Test
    fun `reviewing every deck shows the cards oldest first with their deck and interval previews`() = runTest {
        val vm = viewModel(null)
        val state = vm.loaded()
        assertEquals("সব ডেকের রিভিউ", state.title)
        assertEquals("ক", state.card!!.front)
        assertEquals("জীববিজ্ঞান", state.cardDeckName)
        assertEquals(2, state.remaining)
        assertFalse(state.flipped)
        assertFalse(state.finished)
        assertEquals(
            mapOf(Grade.AGAIN to "১০ মি", Grade.HARD to "১ দিন", Grade.GOOD to "১ দিন", Grade.EASY to "৪ দিন"),
            state.labels,
        )
    }

    @Test
    fun `a grade is ignored until the answer has been shown`() = runTest {
        val vm = viewModel(bio)
        val first = vm.loaded()
        assertEquals("জীববিজ্ঞান", first.title)
        assertNull(first.cardDeckName)

        vm.grade(Grade.GOOD).join()
        assertEquals(first.card, vm.state.value.card)
        assertEquals(0, vm.state.value.reviewed)

        vm.flip()
        assertTrue(vm.state.value.flipped)
        vm.grade(Grade.GOOD).join()
        val done = vm.state.value
        assertTrue(done.finished)
        assertEquals(1, done.reviewed)
        assertFalse(done.flipped)
        assertTrue(done.step > first.step)
        assertEquals(0, done.moreDue)
        assertEquals(clock.now() + 3_600_000, done.nextDueAt)
        assertEquals(1, db.flashcardDao().getCard(first.card!!.id)!!.intervalDays)
    }

    @Test
    fun `study time is logged as flashcard time once, when the sitting ends`() = runTest {
        val vm = viewModel(null)
        vm.loaded()

        clock.advanceSeconds(12)
        vm.flip()
        vm.grade(Grade.GOOD).join()
        assertTrue(flashcardSessions().isEmpty())

        clock.advanceSeconds(20)
        vm.flip()
        vm.grade(Grade.EASY).join()
        assertTrue(vm.state.value.finished)
        assertEquals(32, vm.state.value.seconds)

        val logged = flashcardSessions()
        assertEquals(listOf(32), logged.map { it.seconds })
        assertEquals(clock.todayKey(), logged.single().date)
        assertEquals("ফ্ল্যাশকার্ড রিভিউ", logged.single().title)

        // Stopping the screen or clearing the ViewModel afterwards must not log it again.
        vm.flushTime()
        vm.flushTime()
        assertEquals(1, flashcardSessions().size)
    }

    @Test
    fun `leaving in the middle logs the time spent so far and the rest later`() = runTest {
        val vm = viewModel(null)
        vm.loaded()
        clock.advanceSeconds(7)
        vm.flip()
        vm.grade(Grade.GOOD).join()

        vm.flushTime() // screen stopped
        assertEquals(listOf(7), flashcardSessions().map { it.seconds })

        vm.onResume()
        clock.advanceSeconds(5)
        vm.flip()
        vm.grade(Grade.GOOD).join()
        assertEquals(listOf(7, 5), flashcardSessions().map { it.seconds })
    }

    @Test
    fun `undo brings the last card back with its old schedule`() = runTest {
        val vm = viewModel(bio)
        val first = vm.loaded()
        val original = db.flashcardDao().getCard(first.card!!.id)!!
        assertFalse(first.canUndo)

        vm.flip()
        vm.grade(Grade.EASY).join()
        assertTrue(vm.state.value.canUndo)
        assertTrue(vm.state.value.finished)

        vm.undo().join()
        val back = vm.state.value
        assertEquals(original, back.card)
        assertEquals(original, db.flashcardDao().getCard(original.id))
        assertEquals(0, back.reviewed)
        assertFalse(back.flipped)
        assertFalse(back.canUndo)
    }

    @Test
    fun `nothing due finishes at once and says when the next card comes`() = runTest {
        val dao = db.flashcardDao()
        val empty = dao.insertDeck(DeckEntity(name = "ফাঁকা", createdAt = 3))
        val none = viewModel(empty).loaded()
        assertTrue(none.finished)
        assertEquals(0, none.reviewed)
        assertNull(none.nextDueAt)

        clock.advanceDays(-1) // before anything is due
        val early = viewModel(bio).loaded()
        assertTrue(early.finished)
        assertNotNull(early.nextDueAt)
        assertTrue(flashcardSessions().isEmpty())
    }

    @Test
    fun `a double tap on a grade answers one card only`() = runTest {
        // Real dispatching: the first grade is still being saved when the second tap arrives.
        val vm = viewModel(null)
        vm.loaded()
        vm.flip()
        val first = vm.grade(Grade.GOOD)
        val second = vm.grade(Grade.GOOD)
        joinAll(first, second)
        assertEquals(1, vm.state.value.reviewed)
        assertEquals("খ", vm.state.value.card!!.front)

        vm.flip()
        vm.grade(Grade.GOOD).join()
        assertEquals("the next answer works again", 2, vm.state.value.reviewed)
    }
}
