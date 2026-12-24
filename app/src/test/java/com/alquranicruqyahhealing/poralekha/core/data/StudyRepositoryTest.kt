package com.alquranicruqyahhealing.poralekha.core.data

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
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

@RunWith(RobolectricTestRunner::class)
class StudyRepositoryTest {
    private lateinit var db: AppDatabase
    private lateinit var clock: TestClock
    private lateinit var repo: StudyRepository

    private val url = SiteUrls.resolve("medical-model-test/full-01.html")
    private val other = SiteUrls.resolve("biology/Biology-OneLine.html")
    private val known = CatalogPage(
        href = "medical-model-test/full-01.html",
        url = url,
        name = "ফুল মডেল টেস্ট ১",
        kind = "ফুল মডেল টেস্ট",
        desc = "১০০ প্রশ্ন, ৬০ মিনিট",
        sizeLabel = "৫৮৫ KB",
        sectionId = "medical-model-test",
        sectionTitle = "মেডিকেল মডেল টেস্ট",
        type = ContentType.TEST,
    )

    @Before
    fun setUp() {
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
        clock = TestClock()
        repo = StudyRepositoryImpl(db, clock, pageInfo = { if (it == url) known else null })
    }

    @After
    fun tearDown() = db.close()

    @Test
    fun `opening a page creates history and counts opens`() = runTest {
        repo.recordPageOpened("$url#q3", title = "")
        clock.advanceSeconds(60)
        repo.recordPageOpened(url, title = "ফুল মডেল টেস্ট ১ (নতুন)")

        val state = repo.pageState(url).first()
        assertNotNull(state)
        assertEquals(url, state!!.url)
        assertEquals("ফুল মডেল টেস্ট ১ (নতুন)", state.title)
        assertEquals("মেডিকেল মডেল টেস্ট", state.sectionTitle)
        assertEquals("ফুল মডেল টেস্ট", state.kind)
        assertEquals(2, state.openCount)
        assertEquals(clock.now(), state.lastOpenedAt)
        assertEquals(1, repo.allPageStates().first().size)
    }

    @Test
    fun `title falls back to the catalog and then to the url`() = runTest {
        repo.recordPageOpened(url)
        repo.recordPageOpened(other)
        assertEquals("ফুল মডেল টেস্ট ১", repo.pageState(url).first()!!.title)
        assertEquals(other, repo.pageState(other).first()!!.title)
    }

    @Test
    fun `recent pages are newest first and limited`() = runTest {
        repo.recordPageOpened(url, "এক")
        clock.advanceSeconds(10)
        repo.recordPageOpened(other, "দুই")
        assertEquals(listOf(other, url), repo.recentPages(10).first().map { it.url })
        assertEquals(listOf(other), repo.recentPages(1).first().map { it.url })

        clock.advanceSeconds(10)
        repo.recordPageOpened(url, "এক")
        assertEquals(listOf(url, other), repo.recentPages(10).first().map { it.url })
    }

    @Test
    fun `progress keeps the scroll position when null and accumulates seconds`() = runTest {
        repo.recordPageOpened(url, "এক")
        repo.updatePageProgress(url, scrollPercent = 40, addSeconds = 30)
        repo.updatePageProgress(url, scrollPercent = null, addSeconds = 45)
        repo.updatePageProgress(url, scrollPercent = 250, addSeconds = -5)

        val state = repo.pageState(url).first()!!
        assertEquals(100, state.scrollPercent)
        assertEquals(75L, state.totalSeconds)
        assertEquals(1, state.openCount)
    }

    @Test
    fun `progress for a page never opened creates its state without history`() = runTest {
        repo.updatePageProgress(other, scrollPercent = 10, addSeconds = 5)
        val state = repo.pageState(other).first()!!
        assertEquals(10, state.scrollPercent)
        assertEquals(5L, state.totalSeconds)
        assertTrue(repo.recentPages(10).first().isEmpty())
    }

    @Test
    fun `done can be set and cleared, also for unopened pages`() = runTest {
        repo.setDone(url, true)
        var state = repo.pageState(url).first()!!
        assertTrue(state.done)
        assertEquals(clock.now(), state.doneAt)
        assertEquals("ফুল মডেল টেস্ট ১", state.title)
        assertEquals(0, state.openCount)

        repo.setDone(url, false)
        state = repo.pageState(url).first()!!
        assertFalse(state.done)
        assertNull(state.doneAt)
    }

    @Test
    fun `clearing history keeps done marks`() = runTest {
        repo.recordPageOpened(url, "এক")
        repo.setDone(url, true)
        repo.clearHistory()
        assertTrue(repo.recentPages(10).first().isEmpty())
        assertTrue(repo.pageState(url).first()!!.done)
    }

    @Test
    fun `bookmarks toggle and ignore fragments`() = runTest {
        assertFalse(repo.isBookmarked(url).first())
        assertTrue(repo.toggleBookmark("$url#top"))
        assertTrue(repo.isBookmarked(url).first())

        val bookmark = repo.bookmarks().first().single()
        assertEquals(url, bookmark.url)
        assertEquals("ফুল মডেল টেস্ট ১", bookmark.title)
        assertEquals("মেডিকেল মডেল টেস্ট", bookmark.sectionTitle)

        assertFalse(repo.toggleBookmark(url))
        assertTrue(repo.bookmarks().first().isEmpty())

        repo.toggleBookmark(other, title = "জীববিজ্ঞান ওয়ান-লাইন")
        repo.removeBookmark(other)
        assertFalse(repo.isBookmarked(other).first())
    }

    @Test
    fun `sessions add up per day and per source`() = runTest {
        repo.logSession(StudySource.READING, 600, url, "এক")
        repo.logSession(StudySource.PRACTICE, 300)
        repo.logSession(StudySource.TIMER, 0)
        repo.logSession(StudySource.TIMER, -10)
        assertEquals(900L, repo.todaySeconds().first())

        clock.advanceDays(1)
        repo.logSession(StudySource.READING, 120)
        assertEquals(120L, repo.todaySeconds().first())
        assertEquals(1020L, repo.totalSeconds().first())

        val today = clock.today()
        assertEquals(mapOf(today - 1 to 900L, today to 120L), repo.secondsByDate(today - 6, today).first())
        assertEquals(mapOf(today to 120L), repo.secondsByDate(today, today).first())
        assertEquals(
            mapOf(StudySource.READING to 720L, StudySource.PRACTICE to 300L),
            repo.totalsBySource().first(),
        )
    }

    @Test
    fun `a session is stored under the local date`() = runTest {
        // 23:30 in Dhaka is still the 24th there although it is 17:30 UTC.
        clock.millis = Days.startMillis(Days.of(2026, 12, 24), TestClock.DHAKA) + 23 * TestClock.HOUR + 30 * 60_000L
        repo.logSession(StudySource.FLASHCARD, 60)
        val session = db.studySessionDao().getAll().single()
        assertEquals("2026-12-24", session.date)
        assertEquals(clock.now() - 60_000L, session.startedAt)
        assertEquals(StudySource.FLASHCARD, session.source)
    }

    @Test
    fun `streak follows the days with study time`() = runTest {
        assertEquals(Streak(0, 0), repo.streak().first())
        repo.logSession(StudySource.READING, 60)
        clock.advanceDays(1)
        repo.logSession(StudySource.READING, 60)
        clock.advanceDays(1)
        repo.logSession(StudySource.TIMER, 60)
        assertEquals(Streak(3, 3), repo.streak().first())

        clock.advanceDays(1)
        assertEquals("still alive the next day", Streak(3, 3), repo.streak().first())
        clock.advanceDays(1)
        assertEquals("broken after a full day off", Streak(0, 3), repo.streak().first())
    }

    @Test
    fun `exam attempts are stored with the catalog title`() = runTest {
        val id = repo.recordExamAttempt("$url#result", title = "", score = 72.25, total = 100.0, correct = 78, wrong = 23, skipped = 0, durationSeconds = 3300)
        clock.advanceSeconds(5)
        repo.recordExamAttempt(other, title = "স্নাইপার পরীক্ষা", score = 10.0, total = 20.0)

        val dao = db.examAttemptDao()
        val first = dao.get(id)!!
        assertEquals(url, first.url)
        assertEquals("ফুল মডেল টেস্ট ১", first.title)
        assertEquals(72.25, first.score, 0.0)
        assertEquals(78, first.correct)
        assertEquals(3300, first.durationSeconds)
        assertEquals(listOf(other, url), dao.observeAll().first().map { it.url })
        assertEquals(1, dao.observeForUrl(url).first().size)
        assertEquals(0L, repo.totalSeconds().first())
    }

    private suspend fun rows(source: StudySource) =
        db.studySessionDao().getAll().filter { it.source == source }.sortedBy { it.startedAt }

    @Test
    fun `focus time keeps only what no page or card has counted`() = runTest {
        val t0 = clock.now()
        repo.logSession(StudySource.READING, 300, url, startedAt = t0 + 60_000)
        repo.logSession(StudySource.PRACTICE, 120, url, startedAt = t0 + 300_000) // overlaps the reading by a minute
        repo.logSession(StudySource.TIMER, 1500, title = "ফোকাস", startedAt = t0)

        assertEquals(listOf(t0 to 60, t0 + 420_000 to 1080), rows(StudySource.TIMER).map { it.startedAt to it.seconds })
        assertEquals(listOf(300), rows(StudySource.READING).map { it.seconds })
    }

    @Test
    fun `a page session logged after the focus takes its time out of it`() = runTest {
        val t0 = clock.now()
        repo.logSession(StudySource.TIMER, 1500, title = "ফোকাস", startedAt = t0)
        repo.logSession(StudySource.READING, 600, url, startedAt = t0 + 300_000)
        assertEquals(listOf(t0 to 300, t0 + 900_000 to 600), rows(StudySource.TIMER).map { it.startedAt to it.seconds })
        assertEquals(1500L, db.studySessionDao().getAll().sumOf { it.seconds.toLong() })

        repo.logSession(StudySource.FLASHCARD, 1500, startedAt = t0)
        assertTrue(rows(StudySource.TIMER).isEmpty())
    }

    @Test
    fun `study time belongs to the day it ended on, whenever it is written`() = runTest {
        repo.logSession(StudySource.TIMER, 1500, startedAt = clock.now() - 24 * 3_600_000L)
        repo.logSession(StudySource.READING, 60, url)
        assertEquals(listOf("2026-12-23"), rows(StudySource.TIMER).map { it.date })
        assertEquals(listOf("2026-12-24"), rows(StudySource.READING).map { it.date })
        assertEquals(60L, repo.todaySeconds().first())
    }
}
