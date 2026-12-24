package com.alquranicruqyahhealing.poralekha.feature.practice

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepositoryImpl
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.util.today
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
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

/** The practice hub and the results screen against a real database and the bundled catalog. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class PracticeViewModelsTest {
    private lateinit var container: AppContainer
    private lateinit var clock: TestClock
    private lateinit var study: StudyRepositoryImpl

    private val full01 = SiteUrls.resolve("medical-model-test/full-01.html")
    private val full02 = SiteUrls.resolve("medical-model-test/full-02.html")
    private val chem = SiteUrls.resolve("medical-model-test/chem-p1-set01.html")
    private val hubTest = SiteUrls.resolve("retinaqb/bio-ch01-test.html")

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
        clock = TestClock()
        study = StudyRepositoryImpl(container.database, clock, pageInfo = { container.catalogRepository.pageByUrl(it) })
    }

    @After
    fun tearDown() {
        viewModels.forEach { it.viewModelScope.cancel() }
        container.database.close()
        Dispatchers.resetMain()
    }

    private val dao get() = container.database.examAttemptDao()

    private val viewModels = ArrayList<ViewModel>()

    private fun practiceVm() =
        PracticeViewModel(container.catalogRepository, study, dao, container.settings).also(viewModels::add)

    private fun historyVm() = ExamHistoryViewModel(dao, container.catalogRepository, study, clock).also(viewModels::add)

    private suspend fun PracticeViewModel.await(ready: (PracticeUiState) -> Boolean) = state.first { !it.loading && ready(it) }

    private suspend fun ExamHistoryViewModel.await(ready: (ExamHistoryUiState) -> Boolean) = state.first { !it.loading && ready(it) }

    @Test
    fun `the hub lists every practice page of the bundled catalog on its shelves`() = runTest {
        val state = practiceVm().await { it.groups.isNotEmpty() }

        assertEquals(198, state.totalCount)
        assertEquals(0, state.doneCount)
        assertEquals(PracticeGroup.entries, state.groups.map { it.group })
        assertEquals(198, state.groups.sumOf { it.items.size })
        assertTrue(PracticeSubject.MIXED in state.subjects)
        assertTrue(PracticeSubject.BIOLOGY in state.subjects)
        assertNull(state.averagePercent)
        assertTrue(state.weakSpots.isEmpty())
        // A brand-new student starts with the first test of the catalog.
        assertEquals(SuggestionReason.START_HERE, state.suggestion!!.reason)
        assertEquals("class8-admission/bangla-01.html", state.suggestion!!.item.page.href)
    }

    @Test
    fun `the subject and pending filters narrow the shelves but keep the done counts`() = runTest {
        study.recordExamAttempt(chem, "", score = 80.0, total = 100.0)
        val vm = practiceVm()
        vm.selectSubject(PracticeSubject.CHEMISTRY)
        val chemistry = vm.await { it.filter.subject == PracticeSubject.CHEMISTRY }

        assertTrue(chemistry.groups.flatMap { it.items }.all { it.subject == PracticeSubject.CHEMISTRY })
        assertFalse(chemistry.groups.any { it.group == PracticeGroup.FULL_MODEL }) // full tests mix every subject
        val finals = chemistry.groups.first { it.group == PracticeGroup.FINALS }
        assertEquals(1, finals.doneCount)
        val all = finals.items.size

        vm.setPendingOnly(true)
        val pending = vm.await { it.filter.pendingOnly }
        val pendingFinals = pending.groups.first { it.group == PracticeGroup.FINALS }
        assertEquals(all - 1, pendingFinals.items.size)
        assertEquals(1, pendingFinals.doneCount)
        assertTrue(pendingFinals.items.none { it.url == SiteUrls.normalise(chem) })

        vm.selectSubject(null)
        vm.setPendingOnly(false)
        assertEquals(198, vm.await { it.filter == PracticeFilter() }.groups.sumOf { it.items.size })
    }

    @Test
    fun `a result written by hand is stored and shows up as status, average and weak spot`() = runTest {
        val vm = practiceVm()
        vm.await { it.groups.isNotEmpty() }

        vm.saveScore(SiteUrls.normalise(full01), "ফুল মডেল টেস্ট ১", ScoreEntry(42.5, 100.0, 50, 30, 20, 55 * 60, "রসায়নে ভুল"))
        val state = vm.await { it.attemptCount == 1 }

        val stored = dao.getAll().single()
        assertEquals(SiteUrls.normalise(full01), stored.url)
        assertEquals(42.5, stored.score, 1e-9)
        assertEquals(clock.now(), stored.takenAt)
        assertEquals(listOf(50, 30, 20), listOf(stored.correct, stored.wrong, stored.skipped))
        assertEquals(55 * 60, stored.durationSeconds)
        assertEquals("রসায়নে ভুল", stored.note)

        val item = state.groups.flatMap { it.items }.first { it.url == SiteUrls.normalise(full01) }
        assertEquals(TestStatus.DONE, item.status)
        assertEquals(42.5, item.lastPercent!!, 1e-9)
        assertEquals(1, state.doneCount)
        assertEquals(42.5, state.averagePercent!!, 1e-9)
        vm.message.first { it == "ফলাফল লিখে রাখা হয়েছে" }
        assertEquals("ফলাফল লিখে রাখা হয়েছে", vm.message.value)
        vm.messageShown()
        assertNull(vm.message.value)
    }

    @Test
    fun `study time moves the suggestion to the most studied section`() = runTest {
        study.updatePageProgress(SiteUrls.resolve("biology/Biology-OneLine.html"), scrollPercent = 40, addSeconds = 1_800)
        study.updatePageProgress(full01, scrollPercent = null, addSeconds = 600)
        val suggestion = practiceVm().await { it.suggestion?.reason == SuggestionReason.MOST_STUDIED }.suggestion!!
        // Biology has the most time; its first practice page in catalog order is suggested.
        assertEquals("biology", suggestion.item.page.sectionId)
        assertEquals(container.catalogRepository.section("biology")!!.pages.first { it.isPractice }.href, suggestion.item.page.href)
    }

    @Test
    fun `expanding a shelf is remembered`() = runTest {
        val vm = practiceVm()
        vm.toggleExpanded(PracticeGroup.DRILL)
        assertEquals(setOf(PracticeGroup.DRILL), vm.await { it.filter.expanded.isNotEmpty() }.filter.expanded)
        vm.toggleExpanded(PracticeGroup.DRILL)
        assertTrue(vm.await { it.filter.expanded.isEmpty() }.filter.expanded.isEmpty())
    }

    @Test
    fun `the results screen is empty until a result exists`() = runTest {
        val state = historyVm().await { true }
        assertTrue(state.empty)
        assertEquals(clock.today(), state.today)
    }

    @Test
    fun `results are grouped by day and filtered by subject and test`() = runTest {
        study.recordExamAttempt(full01, "", score = 50.0, total = 100.0)
        clock.advanceDays(1)
        study.recordExamAttempt(chem, "", score = 90.0, total = 100.0)
        study.recordExamAttempt(hubTest, "জীববিজ্ঞান অধ্যায় ১ টেস্ট", score = 30.0, total = 50.0)
        clock.advanceDays(1)
        study.recordExamAttempt(full01, "", score = 70.0, total = 100.0)

        val vm = historyVm()
        val all = vm.await { it.days.isNotEmpty() }
        assertFalse(all.empty)
        assertEquals(4, all.stats!!.count)
        assertEquals((50.0 + 90.0 + 60.0 + 70.0) / 4, all.stats!!.average, 1e-9)
        assertEquals(90.0, all.stats!!.best, 1e-9)
        assertEquals(70.0, all.stats!!.last, 1e-9)
        assertEquals(listOf(50.0, 90.0, 60.0, 70.0), all.series)
        assertEquals(listOf(clock.today(), clock.today() - 1, clock.today() - 2), all.days.map { it.day })
        assertEquals(listOf(1, 2, 1), all.days.map { it.attempts.size })
        assertEquals(listOf(PracticeSubject.BIOLOGY, PracticeSubject.CHEMISTRY, PracticeSubject.MIXED), all.subjects)
        // Most recently taken test first; the catalog name is used when the page is known.
        assertEquals(listOf(SiteUrls.normalise(full01), SiteUrls.normalise(hubTest), SiteUrls.normalise(chem)).toSet(), all.tests.map { it.url }.toSet())
        assertEquals(SiteUrls.normalise(full01), all.tests.first().url)
        assertEquals("ফুল মডেল টেস্ট ১", all.tests.first().title)
        assertEquals(2, all.tests.first().count)

        vm.selectSubject(PracticeSubject.BIOLOGY)
        val biology = vm.await { it.filter.subject == PracticeSubject.BIOLOGY }
        assertEquals(1, biology.stats!!.count)
        assertEquals("জীববিজ্ঞান অধ্যায় ১ টেস্ট", biology.tests.single().title)
        assertNull(biology.trend)

        vm.selectSubject(null)
        vm.selectTest(SiteUrls.normalise(full01))
        val oneTest = vm.await { it.selectedTest != null }
        assertEquals(listOf(50.0, 70.0), oneTest.series)
        assertEquals(Trend.UP, oneTest.trend)
        assertEquals(20.0, oneTest.trendDelta!!, 1e-9)
        assertEquals(60.0, oneTest.stats!!.average, 1e-9)

        // Picking a subject drops a test filter that may not belong to it.
        vm.selectSubject(PracticeSubject.CHEMISTRY)
        val chemistry = vm.await { it.filter.subject == PracticeSubject.CHEMISTRY }
        assertNull(chemistry.selectedTest)
        assertEquals(listOf(90.0), chemistry.series)
    }

    @Test
    fun `editing keeps the date, deleting removes the result and both are reflected`() = runTest {
        study.recordExamAttempt(full01, "", score = 50.0, total = 100.0)
        clock.advanceDays(2)
        study.recordExamAttempt(full02, "", score = 80.0, total = 100.0)
        val vm = historyVm()
        val before = vm.await { it.stats?.count == 2 }
        val old: ExamAttemptEntity = before.days.last().attempts.single()

        vm.save(old.url, old.title, ScoreEntry(65.0, 100.0, 70, 20, 10, 3_000, "ঠিক করা"), editing = old)
        val edited = vm.await { it.stats?.average == 72.5 }
        val row = dao.get(old.id)!!
        assertEquals(65.0, row.score, 1e-9)
        assertEquals(old.takenAt, row.takenAt)
        assertEquals(old.title, row.title)
        assertEquals("ঠিক করা", row.note)
        assertEquals(2, edited.days.size)
        // The message is set after the database write returns, so the list can update first: wait for it.
        vm.message.first { it == "ফলাফল ঠিক করা হয়েছে" }

        vm.delete(row)
        val afterDelete = vm.await { it.stats?.count == 1 }
        assertNull(dao.get(old.id))
        assertEquals(80.0, afterDelete.stats!!.average, 1e-9)
        vm.message.first { it == "ফলাফল মুছে ফেলা হয়েছে" }

        // Editing something that was deleted meanwhile must not resurrect it.
        vm.save(row.url, row.title, ScoreEntry(10.0, 100.0, null, null, null, 0, ""), editing = row)
        vm.message.first { it == "ফলাফলটা আর নেই" }
        assertEquals(1, dao.getAll().size)

        vm.save(SiteUrls.normalise(chem), "নতুন", ScoreEntry(55.0, 100.0, null, null, null, 0, ""), editing = null)
        assertEquals(2, vm.await { it.stats?.count == 2 }.stats!!.count)
    }

    @Test
    fun `the test picker finds practice pages only`() = runTest {
        val vm = historyVm()
        val results = vm.searchTests("ফুল মডেল টেস্ট")
        assertTrue(results.isNotEmpty())
        assertTrue(results.size <= 6)
        assertTrue(results.all { it.isPractice })
        assertTrue(vm.searchTests("ওয়ান-লাইন").all { it.isPractice })
        assertNotNull(vm.searchTests("").firstOrNull())
    }
}
