package com.alquranicruqyahhealing.poralekha.feature.library

import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** The long-press actions of a catalog page, against the real database. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class PageActionsTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private var env: LibraryTestEnv? = null

    @After
    fun tearDown() {
        env?.close()
    }

    @Test
    fun `bookmark and done toggles store the page with its catalog details`() = runTest {
        val e = LibraryTestEnv(this, tmp.root).also { env = it }
        val page = e.page("medical-model-test/full-03.html")

        assertEquals("বুকমার্কে রাখা হয়েছে", e.actions.toggleBookmark(page))
        val bookmark = e.study.bookmarks().first().single()
        assertEquals(page.url, bookmark.url)
        assertEquals(page.name, bookmark.title)
        assertEquals("মেডিকেল মডেল টেস্ট", bookmark.sectionTitle)
        assertEquals("ফুল মডেল টেস্ট", bookmark.kind)
        assertEquals("বুকমার্ক থেকে সরানো হয়েছে", e.actions.toggleBookmark(page))
        assertTrue(e.study.bookmarks().first().isEmpty())

        assertTrue("চিহ্ন দেওয়া" in e.actions.setDone(page, true))
        assertTrue(e.study.pageState(page.url).first()!!.done)
        assertTrue("তুলে নেওয়া" in e.actions.setDone(page, false))
        assertFalse(e.study.pageState(page.url).first()!!.done)
        // Marking done is not "opening": it must not appear in the history.
        assertTrue(e.study.recentPages().first().isEmpty())
    }

    @Test
    fun `adding to today's plan creates one task per page per day`() = runTest {
        val e = LibraryTestEnv(this, tmp.root).also { env = it }
        val page = e.page("gk/GK-OneLine.html")
        val dao = e.db.plannerDao()

        assertEquals("আজকের প্ল্যানে যোগ হয়েছে", e.actions.addToTodayPlan(page))
        assertEquals("এটা আগে থেকেই আজকের প্ল্যানে আছে", e.actions.addToTodayPlan(page))
        assertEquals("আজকের প্ল্যানে যোগ হয়েছে", e.actions.addToTodayPlan(e.page("gk/GK-Bangladesh.html")))

        val today = dao.observeForDate(e.clock.todayKey()).first()
        assertEquals(2, today.size)
        val task = today.first { it.pageUrl == page.url }
        assertEquals(page.name, task.title)
        assertEquals(page.name, task.pageTitle)
        assertEquals("2026-12-24", task.date)
        assertEquals(e.clock.now(), task.createdAt)
        assertFalse(task.done)

        e.clock.advanceDays(1)
        assertEquals("আজকের প্ল্যানে যোগ হয়েছে", e.actions.addToTodayPlan(page))
        assertEquals(1, dao.observeForDate("2026-12-25").first().size)
        assertEquals(3, dao.getAll().size)
    }

    @Test
    fun `saving offline queues the page and removing deletes it`() = runTest {
        val e = LibraryTestEnv(this, tmp.root).also { env = it }
        val page = e.page("physics/Physics-OneLine.html")

        e.actions.saveOffline(page)
        assertEquals(DownloadStatus.QUEUED, e.offline.downloads.value.single().status)
        assertEquals(page.url, e.offline.downloads.value.single().url)
        assertTrue(observePageMarks(e.study, e.offline).first().isDownloading(page))

        e.offline.put(page.url, DownloadStatus.DONE)
        assertTrue(observePageMarks(e.study, e.offline).first().isDownloaded(page))

        e.actions.removeOffline(page)
        assertTrue(e.offline.downloads.value.isEmpty())
    }
}
