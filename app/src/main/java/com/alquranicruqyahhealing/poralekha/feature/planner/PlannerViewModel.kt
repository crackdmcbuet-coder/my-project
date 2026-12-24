package com.alquranicruqyahhealing.poralekha.feature.planner

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import com.alquranicruqyahhealing.poralekha.feature.planner.data.PlannerDao
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** One cell of the week strip. */
data class PlannerDayCell(val day: Long, val total: Int, val pending: Int)

/** A task with the catalog page it points to, when it has one that the catalog knows. */
data class PlannerTaskItem(val task: PlannerTaskEntity, val page: CatalogPage?)

data class PlannerUiState(
    val loading: Boolean = true,
    val today: Long = 0L,
    val selectedDay: Long = 0L,
    val week: List<PlannerDayCell> = emptyList(),
    val tasks: List<PlannerTaskItem> = emptyList(),
    /** Unfinished tasks left on earlier days. */
    val overdueCount: Int = 0,
    val goalMinutes: Int = 60,
    val todaySeconds: Long = 0L,
    val examName: String = "",
    val examDate: Long? = null,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 20,
    val reminderMinute: Int = 0,
) {
    val isToday: Boolean get() = selectedDay == today
    val pendingCount: Int get() = tasks.count { !it.task.done }
    val goalFraction: Float
        get() = if (goalMinutes <= 0) 0f else (todaySeconds / (goalMinutes * 60f)).coerceIn(0f, 1f)
}

/** What the automatic plan would add, shown before anything is saved. */
data class AutoPlanPreview(
    val sectionTitle: String,
    val startDay: Long,
    val endDay: Long,
    val days: List<PlanDay<CatalogPage>>,
    /** Pages of the section already marked as finished. */
    val skippedDone: Int,
    /** Pages of the section already waiting in the plan. */
    val skippedPlanned: Int,
) {
    val pageCount: Int get() = days.sumOf { it.items.size }
    val dayCount: Int get() = days.size
    val maxPerDay: Int get() = days.maxOfOrNull { it.items.size } ?: 0
}

data class AutoPlanUiState(
    val catalogLoaded: Boolean = false,
    val sections: List<CatalogSection> = emptyList(),
    val sectionId: String? = null,
    val endDay: Long = 0L,
    val today: Long = 0L,
    val preview: AutoPlanPreview? = null,
    val saving: Boolean = false,
)

/** A one-off message for the snackbar; [undo] restores a deleted task. */
data class PlannerMessage(val text: String, val undo: PlannerTaskEntity? = null)

class PlannerViewModel(
    private val dao: PlannerDao,
    private val settings: SettingsRepository,
    private val study: StudyRepository,
    private val catalog: CatalogRepository,
    private val scheduler: ReminderScheduler,
    private val clock: Clock,
) : ViewModel() {

    private val today = MutableStateFlow(clock.today())
    private val selectedDay = MutableStateFlow(clock.today())

    @OptIn(ExperimentalCoroutinesApi::class)
    private val dayFlow: Flow<DayData> = combine(today, selectedDay, ::Pair).flatMapLatest { (todayDay, selected) ->
        val weekStart = weekStart(selected)
        combine(
            dao.observeForDate(Days.toKey(selected)),
            dao.observeRange(Days.toKey(weekStart), Days.toKey(weekStart + 6)),
            dao.observeOverdue(Days.toKey(todayDay)),
            study.todaySeconds(),
        ) { tasks, weekTasks, overdue, seconds ->
            val byDate = weekTasks.groupBy { it.date }
            DayData(
                today = todayDay,
                selected = selected,
                tasks = PlannerLogic.sorted(tasks),
                week = (0L..6L).map { offset ->
                    val day = weekStart + offset
                    val list = byDate[Days.toKey(day)].orEmpty()
                    PlannerDayCell(day, total = list.size, pending = list.count { !it.done })
                },
                overdueCount = overdue.size,
                todaySeconds = seconds,
            )
        }
    }

    private val content: Flow<PlannerUiState> = combine(dayFlow, settings.settings, catalog.catalog) { day, s, cat ->
        PlannerUiState(
            loading = false,
            today = day.today,
            selectedDay = day.selected,
            week = day.week,
            tasks = day.tasks.map { task -> PlannerTaskItem(task, task.pageUrl?.let(cat::pageByUrl)) },
            overdueCount = day.overdueCount,
            goalMinutes = s.dailyGoalMinutes,
            todaySeconds = day.todaySeconds,
            examName = s.examName,
            examDate = s.examDate,
            reminderEnabled = s.reminderEnabled,
            reminderHour = s.reminderHour,
            reminderMinute = s.reminderMinute,
        )
    }

    /** While somebody looks at the planner it also follows the date past midnight. */
    val ui: StateFlow<PlannerUiState> = channelFlow {
        launch {
            while (true) {
                refreshToday()
                delay(DATE_CHECK_MILLIS)
            }
        }
        content.collect { send(it) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PlannerUiState(today = clock.today(), selectedDay = clock.today()))

    private val _messages = Channel<PlannerMessage>(Channel.BUFFERED)
    val messages: Flow<PlannerMessage> = _messages.receiveAsFlow()

    // ---- days -------------------------------------------------------------------------------

    fun selectDay(day: Long) {
        selectedDay.value = day
    }

    fun shiftWeek(weeks: Int) = selectedDay.update { it + 7L * weeks }

    fun goToday() {
        selectedDay.value = today.value
    }

    /** The date may have changed while the screen was in the background (midnight). */
    fun refreshToday() {
        val now = clock.today()
        val old = today.value
        if (now == old) return
        today.value = now
        if (selectedDay.value == old) selectedDay.value = now
    }

    // ---- tasks ------------------------------------------------------------------------------

    /** The key of [day], or of the day on screen, which first moves on if midnight has passed. */
    private fun targetDay(day: Long?): String {
        refreshToday()
        return Days.toKey(day ?: selectedDay.value)
    }

    /** [day] null means the selected day. */
    fun addTask(title: String, day: Long? = null): Job {
        val key = targetDay(day)
        return edit {
            val text = title.trim()
            if (text.isEmpty()) return@edit
            dao.insert(PlannerTaskEntity(title = text, date = key, createdAt = PlannerLogic.appendPosition(dao.forDate(key), clock.now())))
        }
    }

    /** Adds one task per page; a task that has a page opens it in the reader. */
    fun addPages(pages: List<CatalogPage>, day: Long? = null): Job {
        val key = targetDay(day)
        return edit {
            if (pages.isEmpty()) return@edit
            val base = PlannerLogic.appendPosition(dao.forDate(key), clock.now())
            dao.insertAll(pages.mapIndexed { index, page -> pageTask(page, key, base + index) })
            _messages.trySend(PlannerMessage("${Bn.count(pages.size, "পেজ")} প্ল্যানে যোগ হয়েছে"))
        }
    }

    /**
     * Ticks a task off or on. Finishing a task that points to a page also marks that page as
     * finished in the study progress; un-ticking leaves the page as it is.
     */
    fun setDone(task: PlannerTaskEntity, done: Boolean) = edit {
        dao.setDone(task.id, done, if (done) clock.now() else null)
        val url = task.pageUrl
        if (done && url != null && SiteUrls.isSiteUrl(url)) study.setDone(url, true, title = task.pageTitle.orEmpty())
    }

    fun rename(task: PlannerTaskEntity, title: String) = edit {
        val text = title.trim()
        if (text.isNotEmpty() && text != task.title) dao.get(task.id)?.let { dao.update(it.copy(title = text)) }
    }

    fun delete(task: PlannerTaskEntity) = edit {
        if (dao.delete(task.id) > 0) _messages.trySend(PlannerMessage("কাজটি মুছে ফেলা হয়েছে", undo = task))
    }

    fun restore(task: PlannerTaskEntity) = edit { dao.upsertAll(listOf(task)) }

    fun moveTo(task: PlannerTaskEntity, day: Long) = edit {
        val key = Days.toKey(day)
        if (key != task.date) dao.move(task.id, key, PlannerLogic.appendPosition(dao.forDate(key), clock.now()))
    }

    /** Moves a task one place up (-1) or down (+1) within its day. */
    fun reorder(task: PlannerTaskEntity, delta: Int) = edit {
        val changed = PlannerLogic.reorder(dao.forDate(task.date), task.id, delta)
        if (changed.isNotEmpty()) dao.updateAll(changed)
    }

    /** Brings every unfinished task of earlier days to today. */
    fun carryOverdue() = edit {
        val todayKey = Days.toKey(clock.today())
        val changed = PlannerLogic.carryOver(dao.overdue(todayKey) + dao.forDate(todayKey), todayKey, clock.now())
        if (changed.isNotEmpty()) {
            dao.updateAll(changed)
            _messages.trySend(PlannerMessage("${Bn.count(changed.size, "কাজ")} আজকের তালিকায় আনা হয়েছে"))
        }
    }

    // ---- goal, exam, reminder ---------------------------------------------------------------

    fun setGoalMinutes(minutes: Int) = edit { settings.setDailyGoalMinutes(minutes) }

    /** A blank [name] with a null [day] clears the countdown. */
    fun setExam(name: String, day: Long?) = edit {
        settings.setExamName(name)
        settings.setExamDate(day)
    }

    fun setReminderEnabled(enabled: Boolean) = edit {
        settings.setReminderEnabled(enabled)
        scheduler.schedule()
    }

    fun setReminderTime(hour: Int, minute: Int) = edit {
        settings.setReminderTime(hour, minute)
        scheduler.schedule()
    }

    // ---- page picker ------------------------------------------------------------------------

    /** Catalog search for the page picker; empty until the catalog is loaded. */
    suspend fun searchPages(query: String): List<CatalogPage> = withContext(Dispatchers.Default) {
        catalog.awaitLoaded()
        catalog.search(query, limit = PICKER_LIMIT)
    }

    // ---- auto plan --------------------------------------------------------------------------

    // A usable form from the start: after process death the pane is restored without openAutoPlan().
    private val autoPlanChoice = MutableStateFlow(freshAutoPlan(exam = null))
    private var previewJob: Job? = null

    val autoPlan: StateFlow<AutoPlanUiState> = combine(autoPlanChoice, catalog.loaded, catalog.catalog) { choice, loaded, cat ->
        choice.copy(catalogLoaded = loaded, sections = cat.sections)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AutoPlanUiState())

    /** Resets the auto-plan form: nothing chosen, ending on the exam day when there is one ahead. */
    fun openAutoPlan() {
        autoPlanChoice.value = freshAutoPlan(ui.value.examDate)
    }

    private fun freshAutoPlan(exam: Long?): AutoPlanUiState {
        val todayDay = clock.today()
        return AutoPlanUiState(
            today = todayDay,
            endDay = if (exam != null && exam > todayDay) exam - 1 else todayDay + DEFAULT_PLAN_DAYS - 1,
        )
    }

    /** A plan never starts in the past, however long the form has been open. */
    private fun startAutoPlanToday() {
        val now = clock.today()
        autoPlanChoice.update { if (it.today == now) it else it.copy(today = now, endDay = maxOf(it.endDay, now), preview = null) }
    }

    fun setAutoPlanSection(sectionId: String) {
        autoPlanChoice.update { it.copy(sectionId = sectionId, preview = null) }
        rebuildPreview()
    }

    fun setAutoPlanEnd(day: Long) {
        startAutoPlanToday()
        autoPlanChoice.update { it.copy(endDay = maxOf(day, it.today), preview = null) }
        rebuildPreview()
    }

    private fun rebuildPreview() {
        startAutoPlanToday()
        previewJob?.cancel()
        previewJob = viewModelScope.launch {
            val choice = autoPlanChoice.value
            val sectionId = choice.sectionId ?: return@launch
            val preview = try {
                buildPreview(sectionId, choice.today, choice.endDay)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _messages.trySend(PlannerMessage("প্ল্যান বানানো গেল না। আবার চেষ্টা করো।"))
                null
            }
            autoPlanChoice.update { if (it.sectionId == sectionId && it.endDay == choice.endDay) it.copy(preview = preview) else it }
        }
    }

    internal suspend fun buildPreview(sectionId: String, startDay: Long, endDay: Long): AutoPlanPreview? {
        val section = catalog.awaitLoaded().section(sectionId) ?: return null
        val done = study.allPageStates().first().filter { it.done }.mapTo(HashSet()) { it.url }
        val planned = dao.pendingPageUrls().toHashSet()
        val key: (CatalogPage) -> String = { SiteUrls.normalise(it.url) }
        val remaining = AutoPlan.remaining(section.pages, key, done, planned)
        return AutoPlanPreview(
            sectionTitle = section.title,
            startDay = startDay,
            endDay = endDay,
            days = AutoPlan.distribute(remaining, startDay, endDay),
            skippedDone = section.pages.count { key(it) in done },
            skippedPlanned = section.pages.count { key(it) !in done && key(it) in planned },
        )
    }

    /** Writes the previewed plan as tasks; [onSaved] runs on success. */
    fun saveAutoPlan(onSaved: () -> Unit): Job? {
        val preview = autoPlanChoice.value.preview ?: return null
        if (preview.startDay != clock.today()) {
            rebuildPreview()
            _messages.trySend(PlannerMessage("নতুন দিন শুরু হয়েছে, তাই প্ল্যানটা আজ থেকে সাজানো হলো। দেখে নিয়ে সেভ করো।"))
            return null
        }
        if (preview.pageCount == 0 || autoPlanChoice.value.saving) return null
        autoPlanChoice.update { it.copy(saving = true) }
        return viewModelScope.launch {
            try {
                val now = clock.now()
                var position = 0L
                val tasks = preview.days.flatMap { planDay ->
                    val key = Days.toKey(planDay.day)
                    val base = PlannerLogic.appendPosition(dao.forDate(key), now)
                    planDay.items.map { page -> pageTask(page, key, base + position++) }
                }
                dao.insertAll(tasks)
                _messages.trySend(
                    PlannerMessage(
                        "${Bn.count(tasks.size, "পেজ")} " +
                            "${Bn.num(preview.dayCount)} দিনে ভাগ করে প্ল্যানে যোগ হয়েছে",
                    ),
                )
                onSaved()
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _messages.trySend(PlannerMessage("প্ল্যান সেভ করা গেল না। আবার চেষ্টা করো।"))
            } finally {
                autoPlanChoice.update { it.copy(saving = false) }
            }
        }
    }

    // ---- helpers ----------------------------------------------------------------------------

    private fun pageTask(page: CatalogPage, dateKey: String, position: Long) = PlannerTaskEntity(
        title = page.name,
        date = dateKey,
        pageUrl = SiteUrls.normalise(page.url),
        pageTitle = page.name,
        createdAt = position,
    )

    private fun edit(block: suspend () -> Unit): Job = viewModelScope.launch {
        try {
            block()
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            _messages.trySend(PlannerMessage("সেভ করা গেল না। আবার চেষ্টা করো।"))
        }
    }

    private data class DayData(
        val today: Long,
        val selected: Long,
        val tasks: List<PlannerTaskEntity>,
        val week: List<PlannerDayCell>,
        val overdueCount: Int,
        val todaySeconds: Long,
    )

    companion object {
        const val PICKER_LIMIT = 80
        const val DEFAULT_PLAN_DAYS = 7L
        private const val DATE_CHECK_MILLIS = 60_000L

        /** The Sunday on or before [day]. */
        fun weekStart(day: Long): Long = day - Days.dayOfWeek(day)
    }
}
