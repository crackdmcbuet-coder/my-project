package com.alquranicruqyahhealing.poralekha.feature.notes

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.feature.notes.data.NoteDao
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

/** The queries the notes feature added to its DAO, and the store the autosaver writes through. */
@RunWith(RobolectricTestRunner::class)
class NoteDaoTest {
    private lateinit var db: AppDatabase
    private lateinit var dao: NoteDao

    @Before
    fun setUp() {
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
        dao = db.noteDao()
    }

    @After
    fun tearDown() = db.close()

    private fun note(title: String, pageUrl: String? = null, pinned: Boolean = false, updatedAt: Long = 1) =
        NoteEntity(title = title, body = "লেখা", pageUrl = pageUrl, pinned = pinned, createdAt = 1, updatedAt = updatedAt)

    @Test
    fun `counts the notes attached to a page`() = runTest {
        dao.insert(note("ক", pageUrl = "https://x/a.html"))
        dao.insert(note("খ", pageUrl = "https://x/a.html"))
        dao.insert(note("গ", pageUrl = "https://x/b.html"))
        dao.insert(note("ঘ"))

        assertEquals(2, dao.observeCountForPage("https://x/a.html").first())
        assertEquals(1, dao.observeCountForPage("https://x/b.html").first())
        assertEquals(0, dao.observeCountForPage("https://x/none.html").first())
    }

    @Test
    fun `several notes are deleted in one call and unknown ids are ignored`() = runTest {
        val a = dao.insert(note("ক"))
        val b = dao.insert(note("খ"))
        val c = dao.insert(note("গ"))

        assertEquals(2, dao.deleteMany(listOf(a, c, 9999L)))
        assertEquals(listOf(b), dao.getAll().map { it.id })
        assertEquals(0, dao.deleteMany(emptyList()))
    }

    @Test
    fun `pinning in bulk reorders the list without changing edit times`() = runTest {
        val old = dao.insert(note("পুরোনো", updatedAt = 10))
        val recent = dao.insert(note("নতুন", updatedAt = 50))
        assertEquals(listOf(recent, old), dao.observeAll().first().map { it.id })

        assertEquals(1, dao.setPinned(listOf(old), true))
        assertEquals(listOf(old, recent), dao.observeAll().first().map { it.id })
        assertEquals(10L, dao.get(old)!!.updatedAt)

        assertEquals(2, dao.setPinned(listOf(old, recent), false))
        assertFalse(dao.get(old)!!.pinned)
    }

    @Test
    fun `the autosaver's store inserts, updates, deletes and restores real rows`() = runTest {
        val store = dao.asStore()
        val id = store.insert(note("ক"))
        val row = dao.get(id)!!

        assertEquals(1, store.update(row.copy(body = "বদলানো")))
        assertEquals("বদলানো", dao.get(id)!!.body)
        assertEquals(0, store.update(row.copy(id = 777)))

        assertEquals(1, store.delete(id))
        assertNull(dao.get(id))
        store.restore(row)
        assertEquals(row, dao.get(id))
        assertTrue(dao.getAll().size == 1)
    }
}
