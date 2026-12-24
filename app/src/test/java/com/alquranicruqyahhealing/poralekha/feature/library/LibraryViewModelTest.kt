package com.alquranicruqyahhealing.poralekha.feature.library

import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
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
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class LibraryViewModelTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private var env: LibraryTestEnv? = null

    private fun TestScope.viewModel(): Pair<LibraryViewModel, LibraryTestEnv> {
        Dispatchers.setMain(UnconfinedTestDispatcher(testScheduler))
        val e = LibraryTestEnv(this, tmp.root).also { env = it }
        return LibraryViewModel(e.catalogRepository, e.study, e.settings, e.updater, computation = e.dispatcher) to e
    }

    @After
    fun tearDown() {
        env?.close()
        Dispatchers.resetMain()
    }

    @Test
    fun `lists every section of the catalog with nothing done`() = runTest {
        val (vm, _) = viewModel()
        assertTrue(vm.state.value.loading)

        val state = vm.state.first { !it.loading }

        assertEquals(32, state.sections.size)
        assertEquals(32, state.sectionCount)
        assertEquals(560, state.pageCount)
        assertEquals(0, state.doneCount)
        assertNull(state.typeFilter)
        assertFalse(state.grid)
        assertFalse(state.refreshing)
        assertFalse(state.isEmpty)
        assertEquals(listOf(347, 167, 2, 4, 29, 10, 1), state.typeCounts.map { it.count })
    }

    @Test
    fun `a content type filter narrows the sections and tapping it again clears it`() = runTest {
        val (vm, _) = viewModel()
        vm.state.first { !it.loading }

        vm.selectType(ContentType.FLASHCARD)
        val cards = vm.state.first { it.typeFilter == ContentType.FLASHCARD }
        assertEquals(2, cards.sections.sumOf { it.total })
        assertTrue(cards.sections.size in 1..2)
        assertTrue(cards.sections.all { s -> s.display.pages.all { it.type == ContentType.FLASHCARD } })
        assertEquals(560, cards.pageCount)

        vm.selectType(ContentType.TEST)
        assertEquals(167, vm.state.first { it.typeFilter == ContentType.TEST }.sections.sumOf { it.total })

        vm.selectType(ContentType.TEST)
        assertEquals(32, vm.state.first { it.typeFilter == null }.sections.size)

        vm.selectType(ContentType.PDF)
        vm.selectType(null)
        assertEquals(32, vm.state.first { it.typeFilter == null }.sections.size)
    }

    @Test
    fun `section progress follows the done marks`() = runTest {
        val (vm, e) = viewModel()
        vm.state.first { !it.loading }
        val test = e.page("medical-model-test/full-01.html")
        val reading = e.page("gk/GK-OneLine.html")

        e.study.setDone(test.url, true)
        e.study.setDone(reading.url + "#top", true)
        e.study.recordPageOpened(e.page("gk/GK-Bangladesh.html").url) // opened, not finished
        val state = vm.state.first { it.doneCount == 2 }

        assertEquals(1, state.sections.first { it.id == "medical-model-test" }.done)
        assertEquals(1, state.sections.first { it.id == "gk" }.done)
        assertEquals(2, state.sections.sumOf { it.done })

        vm.selectType(ContentType.TEST)
        val tests = vm.state.first { it.typeFilter == ContentType.TEST }
        assertEquals(1, tests.sections.sumOf { it.done })
        assertEquals(2, tests.doneCount)

        e.study.setDone(test.url, false)
        assertEquals(0, vm.state.first { it.doneCount == 1 }.sections.sumOf { it.done })
    }

    @Test
    fun `the grid choice is remembered`() = runTest {
        val (vm, e) = viewModel()
        vm.state.first { !it.loading }

        vm.setGrid(true)
        assertTrue(vm.state.first { it.grid }.grid)
        assertTrue(e.settings.value(LibraryViewModel.GRID, false).first())

        val again = LibraryViewModel(e.catalogRepository, e.study, e.settings, e.updater, computation = e.dispatcher)
        assertTrue(again.state.first { !it.loading }.grid)
    }

    @Test
    fun `refresh reports what it found and updates the list`() = runTest {
        val (vm, e) = viewModel()
        vm.state.first { !it.loading }

        e.refresher.next = Result.success(e.catalogWithExtraPage())
        vm.refresh()
        val found = vm.refreshResults.first()
        assertEquals(listOf("নতুন মডেল টেস্ট ৯৯"), (found as RefreshOutcome.Updated).newPages.map { it.name })
        val state = vm.state.first { it.pageCount == 561 }
        assertFalse(state.refreshing)
        assertEquals(20, state.sections.first { it.id == "class8-admission" }.total)

        e.refresher.next = Result.failure(SiteBlockedException(403))
        vm.refresh()
        assertEquals(RefreshOutcome.Failed(RefreshFailure.BLOCKED), vm.refreshResults.first())
        assertEquals(561, vm.state.first { !it.refreshing }.pageCount)
    }
}
