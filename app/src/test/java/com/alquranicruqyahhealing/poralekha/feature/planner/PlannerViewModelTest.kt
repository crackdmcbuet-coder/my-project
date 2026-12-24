package com.alquranicruqyahhealing.poralekha.feature.planner

import android.app.AlarmManager
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.PoralekhaApp
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepositoryImpl
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.withTimeout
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
import org.robolectric.Shadows.shadowOf

/** The planner end to end below the UI: real database, settings, catalog and scheduler. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class PlannerViewModelTest {
    private val context: Context = ApplicationProvider.getApplicationContext()
    private val clock = TestClock() // Thursday 2026-12-24 10:00 in Dhaka
    private lateinit var container: AppContainer
    private lateinit var catalog: Catalog
    private lateinit var vm: PlannerViewModel

    @Before
    fun setUp() = runBlocking {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        val app = context.applicationContext as PoralekhaApp
        app.container.appScope.coroutineContext[Job]!!.children.forEach { it.join() }

        container = AppContainer(context, testMode = true)
        catalog = container.catalogRepository.awaitLoaded()
        vm = PlannerViewModel(
            dao = container.database.plannerDao(),
            settings = container.settings,
            study = StudyRepositoryImpl(container.database, clock) { container.catalogRepository.pageByUrl(it) },
            catalog = container.catalogRepository,
            scheduler = ReminderScheduler(context, container.settings, clock),
            clock = clock,
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        container.database.close()
    }

    private val dao get() = container.database.plannerDao()
    private val todayKey get() = clock.todayKey()

    private suspend fun ui(predicate: (PlannerUiState) -> Boolean): PlannerUiState =
        withTimeout(10_000) { vm.ui.first { !it.loading && predicate(it) } }

    @Test
    fun `the screen starts on today with the week that contains it`() = runBlocking {
        val state = ui { true }
        assertEquals(clock.today(), state.today)
        assertTrue(state.isToday)
        // 24 December 2026 is a Thursday; the strip runs Sunday to Saturday.
        assertEquals(Days.of(2026, 12, 20), state.week.first().day)
        assertEquals(Days.of(2026, 12, 26), state.week.last().day)
        assertEquals(7, state.week.size)
        assertEquals(60, state.goalMinutes)
        assertTrue(state.tasks.isEmpty())
        assertEquals(Days.of(2026, 12, 20), PlannerViewModel.weekStart(Days.of(2026, 12, 20)))
        assertEquals(Days.of(2026, 12, 20), PlannerViewModel.weekStart(Days.of(2026, 12, 26)))
    }

    @Test
    fun `free-text tasks are added in order, renamed, ticked and counted in the week strip`() = runBlocking {
        vm.addTask("  পদার্থবিজ্ঞান অধ্যায় ২  ").join()
        vm.addTask("   ").join() // blank: ignored
        vm.addTask("রসায়ন MCQ").join()

        var state = ui { it.tasks.size == 2 }
        assertEquals(listOf("পদার্থবিজ্ঞান অধ্যায় ২", "রসায়ন MCQ"), state.tasks.map { it.task.title })
        assertEquals(todayKey, state.tasks.first().task.date)

        vm.rename(state.tasks[0].task, "পদার্থবিজ্ঞান অধ্যায় ৩").join()
        vm.setDone(state.tasks[0].task, true).join()
        state = ui { s -> s.pendingCount == 1 && s.week.single { it.day == clock.today() }.pending == 1 }
        // Finished tasks sink below the unfinished ones.
        assertEquals(listOf("রসায়ন MCQ", "পদার্থবিজ্ঞান অধ্যায় ৩"), state.tasks.map { it.task.title })
        assertEquals(clock.now(), state.tasks.last().task.doneAt)
        val cell = state.week.single { it.day == clock.today() }
        assertEquals(2, cell.total)
        assertEquals(1, cell.pending)
    }

    @Test
    fun `a page task opens its page and ticking it marks the page as finished`() = runBlocking {
        val page = catalog.pages.first { it.href.endsWith(".html") }
        vm.addPages(listOf(page)).join()

        val item = ui { it.tasks.size == 1 }.tasks.single()
        assertEquals(page.name, item.task.title)
        assertEquals(SiteUrls.normalise(page.url), item.task.pageUrl)
        assertEquals(page, item.page)

        vm.setDone(item.task, true).join()
        val states = container.database.pageStateDao().getAll()
        assertTrue(states.single { it.url == SiteUrls.normalise(page.url) }.done)

        // Un-ticking the task does not take the page's own "done" mark away.
        vm.setDone(item.task, false).join()
        assertTrue(container.database.pageStateDao().getAll().single().done)
        assertFalse(dao.get(item.task.id)!!.done)
    }

    @Test
    fun `tasks can be reordered, moved to another day, deleted and restored`() = runBlocking {
        vm.addTask("এক").join()
        vm.addTask("দুই").join()
        vm.addTask("তিন").join()
        var tasks = ui { it.tasks.size == 3 }.tasks.map { it.task }

        vm.reorder(tasks[2], -1).join()
        vm.reorder(tasks[0], 1).join()
        assertEquals(listOf("তিন", "এক", "দুই"), dao.forDate(todayKey).map { it.title })

        tasks = dao.forDate(todayKey)
        vm.moveTo(tasks[0], clock.today() + 1).join()
        assertEquals(listOf("এক", "দুই"), dao.forDate(todayKey).map { it.title })
        assertEquals(listOf("তিন"), dao.forDate(Days.toKey(clock.today() + 1)).map { it.title })

        vm.selectDay(clock.today() + 1)
        val tomorrow = ui { it.selectedDay == clock.today() + 1 && it.tasks.size == 1 }
        assertFalse(tomorrow.isToday)

        val victim = tomorrow.tasks.single().task
        vm.delete(victim).join()
        assertNull(dao.get(victim.id))
        val message = withTimeout(5_000) { vm.messages.first() }
        assertEquals(victim, message.undo)
        vm.restore(victim).join()
        assertEquals(victim, dao.get(victim.id))
    }

    @Test
    fun `overdue tasks are counted and carried to today`() = runBlocking {
        dao.insertAll(
            listOf(
                PlannerTaskEntity(title = "পরশুর কাজ", date = Days.toKey(clock.today() - 2), createdAt = 5),
                PlannerTaskEntity(title = "গতকালের কাজ", date = Days.toKey(clock.today() - 1), createdAt = 1),
                PlannerTaskEntity(title = "গতকাল শেষ করা", date = Days.toKey(clock.today() - 1), createdAt = 2, done = true),
            ),
        )
        vm.addTask("আজকের কাজ").join()
        assertEquals(2, ui { it.overdueCount == 2 }.overdueCount)

        vm.carryOverdue().join()
        val state = ui { it.overdueCount == 0 && it.tasks.size == 3 }
        assertEquals(listOf("আজকের কাজ", "পরশুর কাজ", "গতকালের কাজ"), state.tasks.map { it.task.title })
        assertEquals(listOf("গতকাল শেষ করা"), dao.forDate(Days.toKey(clock.today() - 1)).map { it.title })
    }

    @Test
    fun `when midnight passes the planner follows to the new day`() = runBlocking {
        ui { it.isToday }
        clock.advanceDays(1)
        vm.refreshToday()
        val state = ui { it.today == clock.today() }
        assertEquals(clock.today(), state.selectedDay)

        // A day the student chose on purpose is kept.
        vm.selectDay(clock.today() + 3)
        clock.advanceDays(1)
        vm.refreshToday()
        assertEquals(clock.today() + 2, ui { it.today == clock.today() }.selectedDay)
    }

    @Test
    fun `goal and exam countdown are stored in the settings`() = runBlocking {
        vm.setGoalMinutes(90).join()
        vm.setExam("  মেডিকেল ভর্তি পরীক্ষা ", clock.today() + 45).join()
        val state = ui { it.examDate != null && it.goalMinutes == 90 }
        assertEquals("মেডিকেল ভর্তি পরীক্ষা", state.examName)
        assertEquals(clock.today() + 45, state.examDate)
        assertEquals(clock.today() + 45, container.settings.current().examDate)

        vm.setExam("", null).join()
        assertNull(ui { it.examDate == null }.examDate)
        assertEquals("", container.settings.current().examName)
    }

    @Test
    fun `switching the reminder on arms the alarm and a new time re-arms it`() = runBlocking {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        fun alarms() = shadowOf(alarmManager).scheduledAlarms.filter {
            shadowOf(it.operation).savedIntent.component?.className == ReminderReceiver::class.java.name
        }
        val midnight = Days.startMillis(clock.today(), clock.zone())

        vm.setReminderEnabled(true).join()
        assertEquals(midnight + 20 * 3_600_000L, alarms().single().triggerAtMs)

        vm.setReminderTime(6, 45).join()
        assertEquals(midnight + Days.MILLIS_PER_DAY + 6 * 3_600_000L + 45 * 60_000L, alarms().single().triggerAtMs)
        assertTrue(ui { it.reminderEnabled && it.reminderHour == 6 }.reminderMinute == 45)

        vm.setReminderEnabled(false).join()
        assertTrue(alarms().isEmpty())
    }

    @Test
    fun `the auto plan previews the unfinished pages of a section and saves them as page tasks`() = runBlocking {
        val section = catalog.sections.first { it.pages.size >= 6 }
        val done = section.pages[0]
        val planned = section.pages[1]
        StudyRepositoryImpl(container.database, clock).setDone(done.url, true)
        vm.addPages(listOf(planned), day = clock.today() + 20).join()
        val expectedPages = section.pages.drop(2)

        val preview = vm.buildPreview(section.id, clock.today(), clock.today() + 2)!!
        assertEquals(section.title, preview.sectionTitle)
        assertEquals(1, preview.skippedDone)
        assertEquals(1, preview.skippedPlanned)
        assertEquals(expectedPages, preview.days.flatMap { it.items })
        assertEquals(3, preview.dayCount)
        assertEquals((expectedPages.size + 2) / 3, preview.maxPerDay)
        assertNull(vm.buildPreview("no-such-section", clock.today(), clock.today()))

        // The same through the form the screen uses.
        vm.openAutoPlan()
        var form = withTimeout(10_000) { vm.autoPlan.first { it.catalogLoaded && it.today == clock.today() } }
        assertEquals(clock.today() + 6, form.endDay) // a week by default
        assertNull(form.preview)
        assertNull(vm.saveAutoPlan { }) // nothing to save yet

        vm.setAutoPlanSection(section.id)
        vm.setAutoPlanEnd(clock.today() + 2)
        form = withTimeout(10_000) { vm.autoPlan.first { it.preview != null && it.endDay == clock.today() + 2 } }
        assertEquals(preview, form.preview)

        var saved = false
        vm.saveAutoPlan { saved = true }!!.join()
        assertTrue(saved)
        val stored = (0L..2L).flatMap { dao.forDate(Days.toKey(clock.today() + it)) }
        assertEquals(expectedPages.map { it.name }, stored.map { it.title })
        assertEquals(expectedPages.map { SiteUrls.normalise(it.url) }, stored.map { it.pageUrl })
        assertEquals(preview.days.map { it.items.size }, (0L..2L).map { dao.countForDate(Days.toKey(clock.today() + it)) })

        // Planning the same section again finds nothing left to add.
        val again = vm.buildPreview(section.id, clock.today(), clock.today() + 2)!!
        assertEquals(0, again.pageCount)
        assertEquals(section.pages.size - 1, again.skippedPlanned)
    }

    @Test
    fun `with an exam ahead the auto plan ends the day before it and never before today`() = runBlocking {
        vm.setExam("পরীক্ষা", clock.today() + 30).join()
        ui { it.examDate == clock.today() + 30 }
        vm.openAutoPlan()
        assertEquals(clock.today() + 29, withTimeout(10_000) { vm.autoPlan.first { it.today == clock.today() } }.endDay)

        vm.setAutoPlanEnd(clock.today() - 10)
        assertEquals(clock.today(), withTimeout(10_000) { vm.autoPlan.first { it.endDay <= clock.today() } }.endDay)
    }

    @Test
    fun `the page picker searches the catalog`() = runBlocking {
        val all = vm.searchPages("")
        assertEquals(PlannerViewModel.PICKER_LIMIT, all.size)
        val page = catalog.pages.maxBy { it.name.length }
        assertNotNull(vm.searchPages(page.name).firstOrNull { it.href == page.href })
        assertTrue(vm.searchPages("zzzzqqqq-নেই").isEmpty())
    }

    @Test
    fun `the auto plan is usable without being opened first`() {
        val form = runBlocking { vm.autoPlan.first() }
        assertEquals(clock.today(), form.today)
        assertEquals(clock.today() + 6, form.endDay)
    }

    @Test
    fun `a task added just after midnight goes to the new day`() = runBlocking {
        ui { true }
        clock.advanceSeconds(14 * 3600L + 60)
        vm.addTask("নতুন দিনের কাজ").join()
        assertEquals(listOf("নতুন দিনের কাজ"), dao.getAll().filter { it.date == todayKey }.map { it.title })
    }
}
