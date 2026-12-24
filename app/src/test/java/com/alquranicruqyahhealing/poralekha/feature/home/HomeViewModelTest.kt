package com.alquranicruqyahhealing.poralekha.feature.home

import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.feature.library.CatalogUpdater
import com.alquranicruqyahhealing.poralekha.feature.library.LibraryTestEnv
import com.alquranicruqyahhealing.poralekha.feature.library.RefreshFailure
import com.alquranicruqyahhealing.poralekha.feature.library.TestSupport
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** The home screen's state against the real database, settings and catalog. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class HomeViewModelTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private var env: LibraryTestEnv? = null

    private fun TestScope.env(): LibraryTestEnv {
        Dispatchers.setMain(UnconfinedTestDispatcher(testScheduler))
        return LibraryTestEnv(this, tmp.root).also { env = it }
    }

    private fun LibraryTestEnv.viewModel(autoRefreshDelayMs: Long = 1_500L) = HomeViewModel(
        settings = settings,
        catalogRepository = catalogRepository,
        study = study,
        offline = offline,
        flashcardDao = db.flashcardDao(),
        plannerDao = db.plannerDao(),
        updater = updater,
        clock = clock,
        computation = dispatcher,
        autoRefreshDelayMs = autoRefreshDelayMs,
    )

    @After
    fun tearDown() {
        env?.close()
        Dispatchers.resetMain()
    }

    @Test
    fun `a new student sees the whole catalog and empty study data`() = runTest {
        val e = env()
        e.online = false
        val vm = e.viewModel()

        val state = vm.state.first { !it.loading }

        assertEquals(32, state.sections.size)
        assertEquals(560, state.pageCount)
        assertEquals("", state.userName)
        assertEquals(10, state.hour)
        assertEquals(Days.of(2026, 12, 24), state.today)
        assertEquals(0L, state.todaySeconds)
        assertEquals(0, state.streak.current)
        assertTrue(state.recent.isEmpty())
        assertTrue(state.bookmarks.isEmpty())
        assertTrue(state.tasks.isEmpty())
        assertEquals(0, state.dueCards)
        assertTrue(state.newPages.isEmpty())
        assertFalse(state.refreshing)
    }

    @Test
    fun `everything the student did shows up`() = runTest {
        val e = env()
        e.online = false
        e.settings.setUserName("সাবিত")
        e.settings.setExamName("মেডিকেল ভর্তি পরীক্ষা")
        e.settings.setExamDate(Days.of(2027, 1, 15))
        e.settings.setDailyGoalMinutes(120)

        val reading = e.page("gk/GK-OneLine.html")
        val test = e.page("medical-model-test/full-01.html")
        e.study.recordPageOpened(reading.url)
        e.study.updatePageProgress(reading.url, scrollPercent = 55, addSeconds = 1200)
        e.study.logSession(StudySource.READING, 1200, reading.url, reading.name)
        e.clock.advanceSeconds(1300)
        e.study.recordPageOpened(test.url)
        e.study.setDone(test.url, true)
        e.study.toggleBookmark(test.url)

        e.db.flashcardDao().upsertAllDecks(listOf(DeckEntity(id = 1, name = "জীববিজ্ঞান", createdAt = e.clock.now())))
        e.db.flashcardDao().upsertAllCards(
            listOf(
                CardEntity(id = 1, deckId = 1, front = "ক", back = "খ", createdAt = e.clock.now(), dueAt = e.clock.now() - 1),
                CardEntity(id = 2, deckId = 1, front = "গ", back = "ঘ", createdAt = e.clock.now(), dueAt = e.clock.now()),
                CardEntity(id = 3, deckId = 1, front = "ঙ", back = "চ", createdAt = e.clock.now(), dueAt = e.clock.now() + Days.MILLIS_PER_DAY),
            ),
        )
        e.db.plannerDao().upsertAll(
            listOf(
                PlannerTaskEntity(id = 1, title = "আজকের কাজ", date = "2026-12-24", createdAt = e.clock.now()),
                PlannerTaskEntity(id = 2, title = "শেষ করা কাজ", date = "2026-12-24", done = true, createdAt = e.clock.now()),
                PlannerTaskEntity(id = 3, title = "কালকের কাজ", date = "2026-12-25", createdAt = e.clock.now()),
            ),
        )

        val state = e.viewModel().state.first { !it.loading && it.recent.size == 2 && it.tasks.size == 2 && it.dueCards == 2 }

        assertEquals("সাবিত", state.userName)
        assertEquals("মেডিকেল ভর্তি পরীক্ষা · আর ২২ দিন", HomeLogic.examLine(state.examName, state.examDate, state.today))
        assertEquals(120, state.goalMinutes)
        assertEquals(1200L, state.todaySeconds)
        assertEquals(1, state.streak.current)
        assertEquals(listOf(test.url, reading.url), state.recent.map { it.url })
        assertTrue(state.recent[0].badges.done)
        assertTrue(state.recent[0].badges.bookmarked)
        assertEquals(55, state.recent[1].badges.scrollPercent)
        assertEquals(listOf(test.name), state.bookmarks.map { it.title })
        assertEquals(1, state.bookmarkCount)
        assertEquals(setOf("আজকের কাজ", "শেষ করা কাজ"), state.tasks.map { it.title }.toSet())
        assertEquals(1, state.pendingTasks)
        assertEquals(mapOf("medical-model-test" to 1), state.doneBySection)
    }

    @Test
    fun `the daily check announces new pages and shows them until dismissed`() = runTest {
        val e = env()
        e.refresher.next = Result.success(e.catalogWithExtraPage())
        val vm = e.viewModel(autoRefreshDelayMs = 1_500L)
        vm.state.first { !it.loading }

        assertEquals("১টি নতুন পেজ পাওয়া গেছে", vm.messages.first())
        assertEquals(1, e.refresher.calls)
        val state = vm.state.first { it.newPages.isNotEmpty() }
        assertEquals(listOf("নতুন মডেল টেস্ট ৯৯"), state.newPages.map { it.name })
        assertEquals(561, state.pageCount)

        vm.dismissNewPages()
        assertTrue(vm.state.first { it.newPages.isEmpty() }.newPages.isEmpty())
    }

    @Test
    fun `a quiet or failed daily check says nothing`() = runTest {
        val e = env()
        e.refresher.next = Result.failure(SiteBlockedException(403))
        val vm = e.viewModel(autoRefreshDelayMs = 100L)
        vm.state.first { !it.loading }
        // The attempt is stamped before the download starts; then wait for it to end.
        e.settings.value(CatalogUpdater.LAST_ATTEMPT_AT, 0L).first { it != 0L }
        e.updater.refreshing.first { !it }
        advanceUntilIdle()
        assertEquals(1, e.refresher.calls)

        // A manual refresh afterwards does report, and its message is the first one in the queue.
        vm.refresh()
        assertEquals(RefreshFailure.BLOCKED.message, vm.messages.first())
        assertEquals(2, e.refresher.calls)
        assertFalse(vm.state.first { !it.refreshing }.refreshing)
    }

    @Test
    fun `offline or recently refreshed, the daily check does not run`() = runTest {
        val e = env()
        e.settings.setLastCatalogRefreshAt(e.clock.now() - 3_600_000L)
        e.settings.set(CatalogUpdater.LAST_ATTEMPT_AT, e.clock.now() - 3_600_000L)
        e.refresher.next = Result.success(TestSupport.bundled)
        val vm = e.viewModel(autoRefreshDelayMs = 100L)
        vm.state.first { !it.loading }
        advanceUntilIdle()

        assertEquals(0, e.refresher.calls)
        assertEquals(e.clock.now() - 3_600_000L, vm.state.first { it.lastRefreshAt != 0L }.lastRefreshAt)
    }

    @Test
    fun `an open home screen follows the clock past midnight`() = runTest {
        val e = env()
        e.online = false
        e.db.plannerDao().upsertAll(
            listOf(
                PlannerTaskEntity(id = 1, title = "আজ", date = "2026-12-24", createdAt = 1),
                PlannerTaskEntity(id = 2, title = "কাল", date = "2026-12-25", createdAt = 2),
            ),
        )
        val vm = e.viewModel()
        val watcher = backgroundScope.launch { vm.state.collect { } }
        vm.state.first { !it.loading && it.tasks.singleOrNull()?.title == "আজ" }

        e.clock.advanceSeconds(15 * 3600L)
        testScheduler.advanceTimeBy(61_000)
        val state = vm.state.first { it.tasks.singleOrNull()?.title == "কাল" && it.hour == 1 }
        assertEquals(Days.of(2026, 12, 25), state.today)
        watcher.cancel()
    }
}
