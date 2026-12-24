package com.alquranicruqyahhealing.poralekha.feature.notes

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class NotesViewModelTest {
    private lateinit var container: AppContainer
    private val clock = TestClock()
    private val dao get() = container.database.noteDao()

    private var cell = 0L
    private var newton = 0L
    private var linked = 0L

    @Before
    fun setUp() = runTest {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
        cell = dao.insert(NoteEntity(title = "কোষ বিভাজন", body = "মাইটোসিস", tag = "জীববিজ্ঞান", createdAt = 1, updatedAt = 10))
        newton = dao.insert(NoteEntity(title = "নিউটনের সূত্র", body = "F = ma", tag = "পদার্থ", pinned = true, createdAt = 2, updatedAt = 5))
        linked = dao.insert(
            NoteEntity(title = "", body = "পেজ থেকে নেওয়া", tag = "জীববিজ্ঞান", pageUrl = "https://x/bio.html", pageTitle = "বায়ো", createdAt = 3, updatedAt = 20),
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        container.database.close()
    }

    /** A ViewModel whose state is being collected, as it is while the screen is shown. */
    private fun TestScope.viewModel(): NotesViewModel =
        NotesViewModel(dao, container.settings, clock).also { vm -> backgroundScope.launch { vm.state.collect {} } }

    private suspend fun NotesViewModel.await(predicate: (NotesUiState) -> Boolean) = state.first { !it.loading && predicate(it) }

    @Test
    fun `lists every note, pinned first then newest, with its tags`() = runTest {
        val state = viewModel().await { true }
        assertEquals(listOf(newton, linked, cell), state.notes.map { it.id })
        assertEquals(3, state.total)
        assertEquals(listOf("জীববিজ্ঞান", "পদার্থ"), state.tags)
        assertTrue(state.hasLinkedNotes)
        assertFalse(state.grid)
        assertFalse(state.selecting)
        assertEquals(clock.now(), state.now)
    }

    @Test
    fun `search, tag and linked filters narrow the list and can be cleared`() = runTest {
        val vm = viewModel()
        vm.setSearch("মাইটোসিস")
        assertEquals(listOf(cell), vm.await { it.query.text == "মাইটোসিস" }.notes.map { it.id })

        vm.setSearch("")
        vm.setTag("জীববিজ্ঞান")
        assertEquals(listOf(linked, cell), vm.await { it.query.tag == "জীববিজ্ঞান" }.notes.map { it.id })

        vm.setLinkedOnly(true)
        val both = vm.await { it.query.linkedOnly }
        assertEquals(listOf(linked), both.notes.map { it.id })
        assertEquals(3, both.total)

        vm.clearFilters()
        assertEquals(3, vm.await { !it.query.isActive }.notes.size)
    }

    @Test
    fun `a tag filter falls away when its last note is gone`() = runTest {
        val vm = viewModel()
        vm.setTag("পদার্থ")
        assertEquals(listOf(newton), vm.await { it.query.tag == "পদার্থ" }.notes.map { it.id })

        dao.delete(newton)
        val after = vm.await { it.total == 2 }
        assertNull(after.query.tag)
        assertEquals(listOf(linked, cell), after.notes.map { it.id })
        assertEquals(listOf("জীববিজ্ঞান"), after.tags)
    }

    @Test
    fun `selected notes are deleted together and can be restored with their ids`() = runTest {
        val vm = viewModel()
        vm.await { true }
        vm.toggleSelected(cell)
        vm.toggleSelected(linked)
        vm.toggleSelected(newton)
        vm.toggleSelected(newton) // tapped again: unselected
        assertEquals(setOf(cell, linked), vm.await { it.selected.size == 2 }.selected)

        var deleted = emptyList<NoteEntity>()
        vm.deleteSelected { deleted = it }.join()
        assertEquals(setOf(cell, linked), deleted.map { it.id }.toSet())
        val after = vm.await { it.total == 1 }
        assertEquals(listOf(newton), after.notes.map { it.id })
        assertFalse(after.selecting)

        vm.restore(deleted).join()
        val restored = vm.await { it.total == 3 }
        assertEquals(listOf(newton, linked, cell), restored.notes.map { it.id })
        assertEquals("পেজ থেকে নেওয়া", dao.get(linked)!!.body)
    }

    @Test
    fun `select all covers only what the filters show`() = runTest {
        val vm = viewModel()
        vm.setTag("জীববিজ্ঞান")
        vm.await { it.query.tag != null }
        vm.selectAllVisible()
        assertEquals(setOf(cell, linked), vm.await { it.selecting }.selected)

        vm.clearSelection()
        assertFalse(vm.await { !it.selecting }.selecting)
    }

    @Test
    fun `pinning from the selection pins, or unpins when all are pinned, without touching edit times`() = runTest {
        val vm = viewModel()
        vm.await { true }
        vm.toggleSelected(cell)
        vm.toggleSelected(newton)
        assertFalse(vm.await { it.selected.size == 2 }.selectionPinned)

        vm.togglePinSelected().join()
        assertTrue(dao.get(cell)!!.pinned)
        assertTrue(dao.get(newton)!!.pinned)
        assertEquals(10L, dao.get(cell)!!.updatedAt)
        // Pinned notes come first, newest edit first among them.
        assertEquals(listOf(cell, newton, linked), vm.await { s -> s.notes.count { it.pinned } == 2 }.notes.map { it.id })

        vm.toggleSelected(newton)
        assertTrue(vm.await { it.selected == setOf(newton) }.selectionPinned)
        vm.togglePinSelected().join()
        assertFalse(dao.get(newton)!!.pinned)
    }

    @Test
    fun `the grid or list choice is remembered`() = runTest {
        val vm = viewModel()
        vm.await { true }
        vm.toggleGrid().join()
        assertTrue(vm.await { it.grid }.grid)
        assertEquals(true, container.settings.value(NotesViewModel.GRID, false).first())

        val another = viewModel()
        assertTrue(another.await { it.grid }.grid)
        another.toggleGrid().join()
        assertFalse(another.await { !it.grid }.grid)
    }

    @Test
    fun `with no notes the state is loaded and empty`() = runTest {
        dao.deleteAll()
        val state = viewModel().await { true }
        assertEquals(0, state.total)
        assertTrue(state.notes.isEmpty())
        assertTrue(state.tags.isEmpty())
        assertFalse(state.hasLinkedNotes)
    }
}
