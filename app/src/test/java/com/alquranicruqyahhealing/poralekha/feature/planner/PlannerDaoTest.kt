package com.alquranicruqyahhealing.poralekha.feature.planner

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.feature.planner.data.PlannerDao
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

@RunWith(RobolectricTestRunner::class)
class PlannerDaoTest {
    private lateinit var db: AppDatabase
    private lateinit var dao: PlannerDao

    @Before
    fun setUp() {
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
        dao = db.plannerDao()
    }

    @After
    fun tearDown() = db.close()

    private suspend fun add(title: String, date: String, createdAt: Long, done: Boolean = false, pageUrl: String? = null): Long =
        dao.insert(PlannerTaskEntity(title = title, date = date, done = done, pageUrl = pageUrl, pageTitle = pageUrl?.let { title }, createdAt = createdAt))

    @Test
    fun `a day lists its unfinished tasks first, each group in position order`() = runTest {
        val a = add("ক", "2026-12-24", 30)
        val b = add("খ", "2026-12-24", 10)
        val c = add("গ", "2026-12-24", 20, done = true)
        add("অন্য দিন", "2026-12-25", 1)

        assertEquals(listOf(b, a, c), dao.forDate("2026-12-24").map { it.id })
        assertEquals(listOf(b, a, c), dao.observeForDate("2026-12-24").first().map { it.id })
        assertEquals(3, dao.countForDate("2026-12-24"))
        assertEquals(2, dao.pendingCount("2026-12-24"))
        assertEquals(0, dao.countForDate("2026-12-01"))
    }

    @Test
    fun `ticking a task records when and un-ticking clears it`() = runTest {
        val id = add("ক", "2026-12-24", 1)
        assertEquals(1, dao.setDone(id, true, 555L))
        assertEquals(555L, dao.get(id)!!.doneAt)
        assertTrue(dao.get(id)!!.done)
        assertEquals(0, dao.observePendingCount("2026-12-24").first())

        dao.setDone(id, false, null)
        assertNull(dao.get(id)!!.doneAt)
        assertEquals(1, dao.observePendingCount("2026-12-24").first())
    }

    @Test
    fun `overdue is every unfinished task before today, oldest day first`() = runTest {
        val old = add("পুরোনো", "2026-12-20", 9)
        val yesterdayLate = add("গতকাল ২", "2026-12-23", 8)
        val yesterdayEarly = add("গতকাল ১", "2026-12-23", 2)
        add("গতকাল শেষ", "2026-12-23", 1, done = true)
        add("আজ", "2026-12-24", 1)
        add("আগামীকাল", "2026-12-25", 1)

        val expected = listOf(old, yesterdayEarly, yesterdayLate)
        assertEquals(expected, dao.overdue("2026-12-24").map { it.id })
        assertEquals(expected, dao.observeOverdue("2026-12-24").first().map { it.id })
        assertTrue(dao.overdue("2026-12-20").isEmpty())
    }

    @Test
    fun `carried tasks are written back in one update and leave nothing overdue`() = runTest {
        add("পুরোনো", "2026-12-20", 9)
        add("গতকাল", "2026-12-23", 8)
        val today = add("আজ", "2026-12-24", 100)
        add("গতকাল শেষ", "2026-12-23", 1, done = true)

        val all = dao.overdue("2026-12-24") + dao.forDate("2026-12-24")
        val changed = PlannerLogic.carryOver(all, "2026-12-24", now = 50)
        assertEquals(2, dao.updateAll(changed))

        assertTrue(dao.overdue("2026-12-24").isEmpty())
        assertEquals(listOf("আজ", "পুরোনো", "গতকাল"), dao.forDate("2026-12-24").map { it.title })
        assertEquals(today, dao.forDate("2026-12-24").first().id)
        // The finished task stays on its own day.
        assertEquals(listOf("গতকাল শেষ"), dao.forDate("2026-12-23").map { it.title })
    }

    @Test
    fun `moving a task changes its day and position only`() = runTest {
        val id = add("ক", "2026-12-24", 1, pageUrl = "https://poralekha.alquranicruqyahhealing.com/gk/GK-OneLine.html")
        assertEquals(1, dao.move(id, "2026-12-26", 77))
        val moved = dao.get(id)!!
        assertEquals("2026-12-26", moved.date)
        assertEquals(77L, moved.createdAt)
        assertEquals("ক", moved.title)
        assertEquals("https://poralekha.alquranicruqyahhealing.com/gk/GK-OneLine.html", moved.pageUrl)
        assertEquals(0, dao.move(999, "2026-12-26", 1))
    }

    @Test
    fun `pending page urls are distinct and ignore finished and free-text tasks`() = runTest {
        add("পেজ ১", "2026-12-24", 1, pageUrl = "u1")
        add("পেজ ১ আবার", "2026-12-25", 1, pageUrl = "u1")
        add("পেজ ২", "2026-12-24", 2, pageUrl = "u2", done = true)
        add("নিজের কাজ", "2026-12-24", 3)
        assertEquals(listOf("u1"), dao.pendingPageUrls())
    }

    @Test
    fun `tasks can be inserted in bulk and a deleted one restored under its old id`() = runTest {
        val ids = dao.insertAll(
            listOf(
                PlannerTaskEntity(title = "এক", date = "2026-12-24", createdAt = 1),
                PlannerTaskEntity(title = "দুই", date = "2026-12-25", createdAt = 2),
            ),
        )
        assertEquals(2, ids.size)
        val first = dao.get(ids[0])!!
        assertEquals(1, dao.delete(first.id))
        assertNull(dao.get(first.id))
        dao.upsertAll(listOf(first))
        assertEquals(first, dao.get(first.id))

        val week = dao.observeRange("2026-12-21", "2026-12-27").first()
        assertEquals(listOf("এক", "দুই"), week.map { it.title })
    }
}
