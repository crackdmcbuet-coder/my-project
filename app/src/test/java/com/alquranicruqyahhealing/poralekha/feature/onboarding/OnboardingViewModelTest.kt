package com.alquranicruqyahhealing.poralekha.feature.onboarding

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.util.today
import com.alquranicruqyahhealing.poralekha.feature.settings.SettingsOptions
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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class OnboardingViewModelTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private val dispatcher = UnconfinedTestDispatcher()
    private val scope = TestScope(dispatcher)
    private val clock = TestClock()
    private lateinit var settings: SettingsRepository
    private var reschedules = 0
    private var enabledWhenRescheduled: Boolean? = null

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        settings = SettingsRepository(
            PreferenceDataStoreFactory.create(scope = scope.backgroundScope) { tmp.root.resolve("settings.preferences_pb") },
        )
    }

    @After
    fun tearDown() = Dispatchers.resetMain()

    private fun viewModel() = OnboardingViewModel(settings, clock) {
        reschedules++
        enabledWhenRescheduled = settings.current().reminderEnabled
    }

    private val medical = SettingsOptions.EXAM_PRESETS[0]
    private val university = SettingsOptions.EXAM_PRESETS[1]

    @Test
    fun `a fresh install starts with the default form`() = scope.runTest {
        val vm = viewModel()
        vm.begin()
        assertEquals(SetupForm(), vm.form.first())
        assertEquals(SetupForm(goalMinutes = 60, reminderHour = 20, reminderMinute = 0), SetupForm.from(AppSettings()))
        assertEquals(clock.today(), vm.today)
    }

    @Test
    fun `saving stores every answer and then arms the reminder`() = scope.runTest {
        val vm = viewModel()
        vm.begin()
        vm.update { it.copy(name = "  সাবিত ", examDate = clock.today() + 45, goalMinutes = 120, reminderEnabled = true, reminderHour = 6, reminderMinute = 30) }
        vm.toggleExamPreset(medical)

        vm.save()

        val stored = settings.current()
        assertEquals("সাবিত", stored.userName)
        assertEquals(medical, stored.examName)
        assertEquals(clock.today() + 45, stored.examDate)
        assertEquals(120, stored.dailyGoalMinutes)
        assertTrue(stored.reminderEnabled)
        assertEquals(6 to 30, stored.reminderHour to stored.reminderMinute)
        assertEquals(1, reschedules)
        assertEquals("the alarm is armed from the stored settings, so they must be written first", true, enabledWhenRescheduled)
        assertFalse("finishing is the activity's job", stored.onboardingDone)
    }

    @Test
    fun `saving an untouched form keeps the defaults and leaves the reminder off`() = scope.runTest {
        val vm = viewModel()
        vm.begin()
        vm.save()
        assertEquals(AppSettings(), settings.current())
        assertEquals(1, reschedules)
        assertEquals(false, enabledWhenRescheduled)
    }

    @Test
    fun `exam presets toggle and the custom exam has its own text`() = scope.runTest {
        val vm = viewModel()
        vm.begin()

        vm.toggleExamPreset(medical)
        assertEquals(medical, vm.form.value.examName)
        vm.toggleExamPreset(university)
        assertEquals(university, vm.form.value.examName)
        vm.toggleExamPreset(university)
        assertEquals("tapping the chosen exam again clears it", "", vm.form.value.examName)

        vm.toggleExamPreset(medical)
        vm.toggleCustomExam()
        assertEquals(SetupForm(customExam = true), vm.form.value)
        vm.update { it.copy(examName = "নার্সিং ভর্তি পরীক্ষা") }
        // Picking a preset closes the custom field and replaces its text.
        vm.toggleExamPreset(medical)
        assertEquals(SetupForm(examName = medical), vm.form.value)
        vm.toggleCustomExam()
        vm.toggleCustomExam()
        assertEquals(SetupForm(), vm.form.value)
    }

    @Test
    fun `over-long text is cut to what the settings screen allows`() = scope.runTest {
        val vm = viewModel()
        vm.begin()
        vm.toggleCustomExam()
        vm.update { it.copy(name = "ক".repeat(500), examName = "খ".repeat(500)) }
        vm.save()
        assertEquals(SettingsOptions.MAX_NAME_LENGTH, settings.current().userName.length)
        assertEquals(SettingsOptions.MAX_EXAM_NAME_LENGTH, settings.current().examName.length)
    }

    @Test
    fun `a run after reset starts clean, a repeated begin keeps what was typed`() = scope.runTest {
        val vm = viewModel()
        vm.begin()
        vm.update { it.copy(name = "সাবিত") }
        vm.begin() // the screen was recomposed from scratch (rotation is handled, but process state is not ours)
        assertEquals("সাবিত", vm.form.value.name)

        vm.end()
        vm.begin()
        assertEquals(SetupForm(), vm.form.value)
    }

    @Test
    fun `a run shows what is already stored`() = scope.runTest {
        settings.setUserName("রাফি")
        settings.setExamName("নার্সিং ভর্তি পরীক্ষা")
        settings.setDailyGoalMinutes(90)
        settings.setReminderEnabled(true)
        settings.setReminderTime(7, 15)

        val vm = viewModel()
        vm.begin()

        assertEquals(
            SetupForm(name = "রাফি", examName = "নার্সিং ভর্তি পরীক্ষা", customExam = true, goalMinutes = 90, reminderEnabled = true, reminderHour = 7, reminderMinute = 15),
            vm.form.first { it != SetupForm() },
        )
    }
}
