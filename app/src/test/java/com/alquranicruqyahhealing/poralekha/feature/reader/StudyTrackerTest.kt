package com.alquranicruqyahhealing.poralekha.feature.reader

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepositoryImpl
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import kotlinx.coroutines.flow.first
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

/** The reader's bookkeeping against the real repository and an in-memory database. */
@RunWith(RobolectricTestRunner::class)
class StudyTrackerTest {
    private lateinit var db: AppDatabase
    private lateinit var study: StudyRepository
    private lateinit var tracker: StudyTracker
    private var uptime = 50_000L

    private val reading = SiteUrls.resolve("biology/Biology-OneLine.html")
    private val test = SiteUrls.resolve("medical-model-test/full-01.html")
    private val subPage = SiteUrls.resolve("class8-admission/bangla-01.html")
    private val catalog = mapOf(
        reading to page("biology/Biology-OneLine.html", "জীববিজ্ঞান এক লাইনে", ContentType.READING),
        test to page("medical-model-test/full-01.html", "ফুল মডেল টেস্ট ১", ContentType.TEST),
    )

    private fun page(href: String, name: String, type: ContentType) = CatalogPage(
        href = href,
        url = SiteUrls.resolve(href),
        name = name,
        kind = "",
        desc = "",
        sizeLabel = "",
        sectionId = href.substringBefore('/'),
        sectionTitle = "বিভাগ",
        type = type,
    )

    @Before
    fun setUp() {
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
        study = StudyRepositoryImpl(db, TestClock(), pageInfo = { catalog[it] })
        tracker = StudyTracker(study, { catalog[it] }, { uptime })
    }

    @After
    fun tearDown() = db.close()

    private fun read(seconds: Int) {
        // Touches along the way, as a reading student produces them.
        repeat(seconds / 30) {
            uptime += 30_000
            tracker.userActivity()
        }
        uptime += (seconds % 30) * 1000L
    }

    private suspend fun sessions() = db.studySessionDao().getAll()

    @Test
    fun `reading time and scroll position are saved for the page`() = runTest {
        tracker.setActive(true)
        assertTrue(tracker.pageOpened("$reading#ch3", "ignored browser title"))
        read(95)
        tracker.scrolled(42)
        tracker.flush()

        val state = checkNotNull(study.pageState(reading).first())
        assertEquals("জীববিজ্ঞান এক লাইনে", state.title)
        assertEquals(42, state.scrollPercent)
        assertEquals(95L, state.totalSeconds)
        assertEquals(1, state.openCount)
        val session = sessions().single()
        assertEquals(StudySource.READING, session.source)
        assertEquals(95, session.seconds)
        assertEquals(reading, session.url)
        assertEquals(95L, study.todaySeconds().first())
    }

    @Test
    fun `a test page counts as practice`() = runTest {
        tracker.setActive(true)
        tracker.pageOpened(test, "")
        read(120)
        tracker.flush()
        assertEquals(StudySource.PRACTICE, sessions().single().source)
    }

    @Test
    fun `a page outside the catalog is classified by its address and keeps its own title`() = runTest {
        tracker.setActive(true)
        tracker.pageOpened(subPage, "বাংলা · মডেল টেস্ট ১")
        read(30)
        tracker.flush()
        assertEquals("বাংলা · মডেল টেস্ট ১", checkNotNull(study.pageState(subPage).first()).title)
        // "class8-admission/bangla-01.html · মডেল টেস্ট" is a test by the catalog's own classifier.
        assertEquals(StudySource.PRACTICE, sessions().single().source)
    }

    @Test
    fun `a detected submission turns the remaining time into practice`() = runTest {
        val plain = SiteUrls.resolve("misc/unknown-page.html")
        tracker.setActive(true)
        tracker.pageOpened(plain, "কিছু একটা")
        assertFalse(checkNotNull(tracker.page).practice)
        read(60)
        tracker.markPractice()
        tracker.flush()
        assertEquals(StudySource.PRACTICE, sessions().single().source)
    }

    @Test
    fun `moving to another page first saves the one being left`() = runTest {
        tracker.setActive(true)
        tracker.pageOpened(reading, "")
        read(40)
        tracker.scrolled(70)
        assertTrue(tracker.pageOpened(test, ""))
        read(20)
        tracker.pageClosed()

        assertEquals(40L, checkNotNull(study.pageState(reading).first()).totalSeconds)
        assertEquals(70, checkNotNull(study.pageState(reading).first()).scrollPercent)
        assertEquals(20L, checkNotNull(study.pageState(test).first()).totalSeconds)
        assertEquals(listOf(StudySource.READING to 40, StudySource.PRACTICE to 20), sessions().sortedBy { it.id }.map { it.source to it.seconds })
        assertNull(tracker.page)
    }

    @Test
    fun `a reload or an in-page jump is not a new visit`() = runTest {
        tracker.setActive(true)
        assertTrue(tracker.pageOpened(reading, ""))
        assertFalse(tracker.pageOpened("$reading#ch7", ""))
        assertFalse(tracker.pageOpened(reading.replace("https://", "http://"), ""))
        assertEquals(1, checkNotNull(study.pageState(reading).first()).openCount)
    }

    @Test
    fun `no time is counted while the page is not in front of the student`() = runTest {
        tracker.pageOpened(reading, "")
        read(300) // screen off / app in background: never activated
        tracker.flush()
        assertTrue(sessions().isEmpty())

        tracker.setActive(true)
        read(10)
        tracker.setActive(false)
        read(500)
        tracker.setActive(true)
        read(5)
        tracker.flush()
        assertEquals(15, sessions().single().seconds)
    }

    @Test
    fun `a page that does not scroll keeps the stored position`() = runTest {
        tracker.setActive(true)
        tracker.pageOpened(reading, "")
        tracker.scrolled(55)
        tracker.flush()
        tracker.scrolled(null)
        read(10)
        tracker.flush()
        assertEquals(55, checkNotNull(study.pageState(reading).first()).scrollPercent)
    }

    @Test
    fun `nothing is written when nothing changed`() = runTest {
        tracker.setActive(true)
        tracker.pageOpened(reading, "")
        assertNull(tracker.drain())
        tracker.scrolled(10)
        assertEquals(StudyTracker.Pending(checkNotNull(tracker.page), 0, 10), tracker.drain())
        assertNull(tracker.drain())
        tracker.flush()
        assertTrue(sessions().isEmpty())
    }
}
