package com.alquranicruqyahhealing.poralekha.feature.library

import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogSearch
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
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

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class SearchViewModelTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private var env: LibraryTestEnv? = null

    private fun TestScope.viewModel(initialQuery: String = ""): Pair<SearchViewModel, LibraryTestEnv> {
        Dispatchers.setMain(UnconfinedTestDispatcher(testScheduler))
        val e = LibraryTestEnv(this, tmp.root).also { env = it }
        val vm = SearchViewModel(
            initialQuery = initialQuery,
            catalogRepository = e.catalogRepository,
            study = e.study,
            offline = e.offline,
            recentSearches = RecentSearchStore(e.store),
            actions = e.actions,
            computation = e.dispatcher,
        )
        return vm to e
    }

    @After
    fun tearDown() {
        env?.close()
        Dispatchers.resetMain()
    }

    @Test
    fun `starts idle with filter options and suggestions from the catalog`() = runTest {
        val (vm, _) = viewModel()
        val state = vm.state.first { !it.loading }

        assertTrue(state.isIdle)
        assertTrue(state.results.isEmpty())
        assertEquals(560, state.typeOptions.sumOf { it.count })
        assertEquals(TestSupport.bundled.kinds, state.kindOptions)
        assertTrue(state.suggestions.isNotEmpty())
        val kinds = TestSupport.bundled.kinds.map { it.kind }
        assertTrue(state.suggestions.all { it in kinds })
        assertTrue("ফ্ল্যাশকার্ড" in state.suggestions)
        assertEquals("", vm.query)
    }

    @Test
    fun `typing is debounced so only the settled query is searched`() = runTest {
        val (vm, _) = viewModel()
        vm.state.first { !it.loading }
        val seen = ArrayList<SearchUiState>()
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { vm.state.toList(seen) }
        val startedAt = testScheduler.currentTime

        vm.onQueryChange("জী")
        vm.onQueryChange("জীব")
        vm.onQueryChange("জীববিজ্ঞান")
        assertEquals("জীববিজ্ঞান", vm.query) // the text field follows at once
        val state = vm.state.first { it.query == "জীববিজ্ঞান" }

        assertTrue(testScheduler.currentTime - startedAt >= SearchViewModel.DEBOUNCE_MS)
        assertTrue(seen.none { it.query == "জী" || it.query == "জীব" })
        assertFalse(state.isIdle)
        assertTrue(state.results.isNotEmpty())
        assertEquals(TestSupport.bundled.let { CatalogSearch(it).search("জীববিজ্ঞান") }, state.results)
        assertEquals(listOf("জীববিজ্ঞান"), state.words)
        // Name matches come first.
        assertTrue("জীববিজ্ঞান" in CatalogSearch.normalise(state.results.first().name))
    }

    @Test
    fun `a query from the route is searched immediately`() = runTest {
        val (vm, _) = viewModel(initialQuery = "ফুল মডেল টেস্ট")
        val startedAt = testScheduler.currentTime
        val state = vm.state.first { !it.loading && it.query == "ফুল মডেল টেস্ট" }

        assertEquals("ফুল মডেল টেস্ট", vm.query)
        assertTrue(testScheduler.currentTime - startedAt < SearchViewModel.DEBOUNCE_MS)
        assertTrue(state.results.size >= 22)
        assertEquals(listOf("ফুল", "মডেল", "টেস্ট"), state.words)
    }

    @Test
    fun `type and kind filters work without a query and combine with one`() = runTest {
        val (vm, _) = viewModel()
        vm.state.first { !it.loading }

        vm.toggleType(ContentType.TEST)
        val tests = vm.state.first { it.types == setOf(ContentType.TEST) }
        assertFalse(tests.isIdle)
        assertEquals(167, tests.results.size)
        assertTrue(tests.results.all { it.type == ContentType.TEST })

        vm.toggleKind("ফুল মডেল টেস্ট")
        val full = vm.state.first { it.kinds.isNotEmpty() }
        assertEquals(22, full.results.size)
        assertTrue(full.results.all { it.kind == "ফুল মডেল টেস্ট" })

        vm.toggleType(ContentType.FLASHCARD)
        val either = vm.state.first { it.types.size == 2 }
        assertEquals(22, either.results.size)

        vm.search("২২")
        val narrowed = vm.state.first { it.query == "২২" }
        assertEquals(listOf("medical-model-test/full-22.html"), narrowed.results.map { it.href })
        assertEquals(listOf("22"), narrowed.words)

        vm.clearFilters()
        vm.search("")
        assertTrue(vm.state.first { it.query.isEmpty() && !it.hasFilters }.isIdle)
    }

    @Test
    fun `no match is an empty result, not the idle state`() = runTest {
        val (vm, _) = viewModel()
        vm.state.first { !it.loading }

        vm.search("qqqzzzxxx")
        val state = vm.state.first { it.query == "qqqzzzxxx" }

        assertTrue(state.results.isEmpty())
        assertFalse(state.isIdle)
        assertTrue(state.suggestions.isNotEmpty())
    }

    @Test
    fun `submitted and successful queries become recent searches`() = runTest {
        val (vm, _) = viewModel()
        vm.state.first { !it.loading }

        vm.onQueryChange("রসায়ন")
        vm.submit()
        assertEquals(listOf("রসায়ন"), vm.state.first { it.recent.isNotEmpty() }.recent)

        vm.search("সাধারণ জ্ঞান")
        vm.onResultOpened()
        assertEquals(listOf("সাধারণ জ্ঞান", "রসায়ন"), vm.state.first { it.recent.size == 2 }.recent)

        // Opening a result while only browsing by filter stores nothing.
        vm.search("")
        vm.onResultOpened()
        vm.removeRecent("রসায়ন")
        assertEquals(listOf("সাধারণ জ্ঞান"), vm.state.first { it.recent.size == 1 }.recent)

        vm.clearRecent()
        assertTrue(vm.state.first { it.recent.isEmpty() }.recent.isEmpty())
    }

    @Test
    fun `results carry the page marks and page actions confirm`() = runTest {
        val (vm, e) = viewModel()
        val page = e.page("gk/Medical-GK-Master.pdf")
        vm.search("gk মাস্টার pdf")
        assertEquals(listOf(page), vm.state.first { it.query == "gk মাস্টার pdf" }.results)

        vm.toggleBookmark(page)
        assertEquals("বুকমার্কে রাখা হয়েছে", vm.messages.first())
        vm.setDone(page, true)
        vm.messages.first()
        vm.saveOffline(page)
        vm.messages.first()

        val marks = vm.state.first { it.marks.isBookmarked(page) && it.marks.isDone(page) && it.marks.isDownloading(page) }.marks
        assertTrue(marks.badges(page).bookmarked)
        assertTrue(marks.badges(page).done)
        assertFalse(marks.badges(page).downloaded)
    }

    @Test
    fun `suggestions only offer what the catalog has`() {
        assertTrue(SearchViewModel.suggestionsFor(TestSupport.bundled).size in 6..9)
        val small = SearchViewModel.suggestionsFor(TestSupport.small())
        assertEquals(setOf("ওয়ান-লাইন", "ফুল মডেল টেস্ট", "রেফারেন্স", "ফ্ল্যাশকার্ড"), small.toSet())
        assertEquals(4, small.size)
        assertTrue(SearchViewModel.suggestionsFor(Catalog.EMPTY).isEmpty())
    }
}
