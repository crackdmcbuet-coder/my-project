package com.alquranicruqyahhealing.poralekha.feature.library

import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.ui.components.PageBadges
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
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** Bookmarks and history: list building, removal with undo, clearing. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class SavedPagesTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private var env: LibraryTestEnv? = null

    private suspend fun TestScope.env(): LibraryTestEnv {
        Dispatchers.setMain(UnconfinedTestDispatcher(testScheduler))
        return LibraryTestEnv(this, tmp.root).also {
            env = it
            it.catalogRepository.awaitLoaded()
        }
    }

    @After
    fun tearDown() {
        env?.close()
        Dispatchers.resetMain()
    }

    @Test
    fun `bookmarks are listed newest first with catalog details`() = runTest {
        val e = env()
        val vm = BookmarksViewModel(e.study, e.db.bookmarkDao(), e.catalogRepository, e.offline, e.clock)
        assertTrue(vm.state.first { !it.loading }.items.isEmpty())

        val pdf = e.page("gk/Medical-GK-Master.pdf")
        val test = e.page("medical-model-test/full-01.html")
        e.study.toggleBookmark(pdf.url)
        e.clock.advanceSeconds(120)
        e.study.toggleBookmark(test.url)
        e.clock.advanceSeconds(30)
        e.study.toggleBookmark("https://poralekha.alquranicruqyahhealing.com/retinaqb/sub/deep-page.html", title = "হাবের ভেতরের পেজ")
        e.study.setDone(test.url, true)

        val items = vm.state.first { it.items.size == 3 }.items
        assertEquals(listOf("হাবের ভেতরের পেজ", test.name, pdf.name), items.map { it.title })
        assertEquals(listOf(ContentType.READING, ContentType.TEST, ContentType.PDF), items.map { it.type })
        assertEquals("সাধারণ জ্ঞান", items[2].sectionTitle)
        assertEquals("", items[0].sectionTitle)
        // The bookmark mark itself is not repeated on every row; other marks are kept.
        assertTrue(items.none { it.badges.bookmarked })
        assertEquals(PageBadges(done = true), vm.state.first { s -> s.items.any { it.badges.done } }.items[1].badges)
    }

    @Test
    fun `a removed bookmark can be put back in its old place`() = runTest {
        val e = env()
        val vm = BookmarksViewModel(e.study, e.db.bookmarkDao(), e.catalogRepository, e.offline, e.clock)
        val hrefs = listOf("gk/GK-OneLine.html", "gk/GK-Bangladesh.html", "gk/GK-International.html")
        for (href in hrefs) {
            e.study.toggleBookmark(e.page(href).url)
            e.clock.advanceSeconds(60)
        }
        val before = vm.state.first { it.items.size == 3 }.items
        val middle = before[1]

        vm.remove(middle).join()
        assertEquals(middle, vm.removed.first())
        assertEquals(listOf(before[0].url, before[2].url), vm.state.first { it.items.size == 2 }.items.map { it.url })
        assertFalse(e.study.isBookmarked(middle.url).first())

        e.clock.advanceSeconds(600)
        vm.restore(middle).join()
        val after = vm.state.first { it.items.size == 3 }.items
        assertEquals(before.map { it.url to it.time }, after.map { it.url to it.time })
    }

    @Test
    fun `history is grouped by day and keeps progress details`() = runTest {
        val e = env()
        val vm = HistoryViewModel(e.study, e.db.pageStateDao(), e.catalogRepository, e.offline, e.clock)
        assertTrue(vm.state.first { !it.loading }.items.isEmpty())

        val old = e.page("biology/Biology-1st.html")
        val yesterday = e.page("gk/GK-OneLine.html")
        val today = e.page("medical-model-test/full-02.html")
        e.study.recordPageOpened(old.url)
        e.clock.advanceDays(4)
        e.study.recordPageOpened(yesterday.url)
        e.study.updatePageProgress(yesterday.url, scrollPercent = 35, addSeconds = 900)
        e.clock.advanceDays(1)
        e.study.recordPageOpened(today.url)
        e.clock.advanceSeconds(300)
        e.study.recordPageOpened(today.url)
        e.study.setDone(today.url, true)
        e.study.setDone(e.page("gk/GK-Bangladesh.html").url, true) // finished but never opened: not history

        val state = vm.state.first { it.items.size == 3 && it.items.first().badges.done }
        assertEquals(listOf("আজ", "গতকাল", "৫ দিন আগে"), state.groups.map { it.first })
        assertEquals(listOf(today.url, yesterday.url, old.url), state.groups.flatMap { it.second }.map { it.url })
        assertEquals(2, state.items[0].openCount)
        assertEquals(35, state.items[1].badges.scrollPercent)
        assertEquals("মেডিকেল মডেল টেস্ট · ২ বার খোলা", SavedPagesLogic.historyMeta(state.items[0]))
        assertEquals("সাধারণ জ্ঞান · ১৫ মি", SavedPagesLogic.historyMeta(state.items[1]))
        assertEquals(ContentType.TEST, state.items[0].type)
    }

    @Test
    fun `one history entry can be removed and restored without losing its marks`() = runTest {
        val e = env()
        val vm = HistoryViewModel(e.study, e.db.pageStateDao(), e.catalogRepository, e.offline, e.clock)
        val a = e.page("gk/GK-OneLine.html")
        val b = e.page("gk/GK-Bangladesh.html")
        e.study.recordPageOpened(a.url)
        e.study.setDone(a.url, true)
        e.study.updatePageProgress(a.url, scrollPercent = 80, addSeconds = 240)
        e.clock.advanceSeconds(60)
        e.study.recordPageOpened(b.url)
        val item = vm.state.first { it.items.size == 2 }.items.first { it.url == a.url }

        vm.remove(item).join()
        assertEquals(item, vm.removed.first())
        assertEquals(listOf(b.url), vm.state.first { it.items.size == 1 }.items.map { it.url })
        val kept = e.study.pageState(a.url).first()
        assertNotNull(kept)
        assertTrue(kept!!.done)
        assertEquals(80, kept.scrollPercent)
        assertEquals(240L, kept.totalSeconds)

        vm.restore(item).join()
        val back = vm.state.first { it.items.size == 2 }.items.first { it.url == a.url }
        assertEquals(item.time, back.time)
        assertEquals(item.openCount, back.openCount)
    }

    @Test
    fun `restoring does not overwrite a newer visit`() = runTest {
        val e = env()
        val vm = HistoryViewModel(e.study, e.db.pageStateDao(), e.catalogRepository, e.offline, e.clock)
        val a = e.page("gk/GK-OneLine.html")
        e.study.recordPageOpened(a.url)
        val item = vm.state.first { it.items.size == 1 }.items.single()

        vm.remove(item).join()
        e.clock.advanceSeconds(500)
        e.study.recordPageOpened(a.url)
        vm.restore(item).join()

        val stored = e.db.pageStateDao().get(a.url)!!
        assertEquals(e.clock.now(), stored.lastOpenedAt)
        assertEquals(1, stored.openCount)
        assertEquals(e.clock.now(), vm.state.first { s -> s.items.singleOrNull()?.time == e.clock.now() }.items.single().time)
    }

    @Test
    fun `clearing the history empties the list but keeps done marks`() = runTest {
        val e = env()
        val vm = HistoryViewModel(e.study, e.db.pageStateDao(), e.catalogRepository, e.offline, e.clock)
        val a = e.page("gk/GK-OneLine.html")
        e.study.recordPageOpened(a.url)
        e.study.recordPageOpened(e.page("gk/GK-Bangladesh.html").url)
        e.study.setDone(a.url, true)
        vm.state.first { it.items.size == 2 }

        vm.clearAll().join()

        assertTrue(vm.state.first { !it.loading && it.items.isEmpty() }.groups.isEmpty())
        assertTrue(e.study.pageState(a.url).first()!!.done)
    }

    @Test
    fun `history meta leaves out what there is nothing to say about`() {
        val base = SavedPage("u", "t", "", "", ContentType.READING, 0L, PageBadges.None)
        assertEquals("", SavedPagesLogic.historyMeta(base.copy(openCount = 1, seconds = 59)))
        assertEquals("৩ বার খোলা", SavedPagesLogic.historyMeta(base.copy(openCount = 3)))
        assertEquals("রসায়ন · ১ ঘ ৫ মি", SavedPagesLogic.historyMeta(base.copy(sectionTitle = "রসায়ন", openCount = 1, seconds = 3900)))
    }
}
