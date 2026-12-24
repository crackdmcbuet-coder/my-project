package com.alquranicruqyahhealing.poralekha.feature.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRefresher
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepositoryImpl
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineResource
import com.alquranicruqyahhealing.poralekha.core.util.today
import java.io.IOException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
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
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class SettingsViewModelTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private val dispatcher = UnconfinedTestDispatcher()
    private val scope = TestScope(dispatcher)
    private val clock = TestClock()

    private lateinit var db: AppDatabase
    private lateinit var settings: SettingsRepository
    private lateinit var study: StudyRepository
    private val offline = FakeOfflineManager()
    private val refresher = FakeRefresher()
    private val catalogPages = MutableStateFlow(560)
    private val reminderReschedules = MutableStateFlow(0)
    private val wipes = MutableStateFlow(0)
    private var wipeError: Exception? = null
    private val messages = MutableStateFlow(emptyList<String>())

    private class FakeOfflineManager : OfflineManager {
        val downloads = MutableStateFlow(emptyList<DownloadInfo>())
        var bytesOnDisk: Long? = null

        override fun intercept(url: String): OfflineResource? = null
        override fun observe(url: String): Flow<DownloadInfo?> = downloads.map { list -> list.firstOrNull { it.url == url } }
        override fun observeAll(): Flow<List<DownloadInfo>> = downloads
        override suspend fun enqueue(url: String, title: String) = Unit
        override suspend fun remove(url: String) = Unit
        override suspend fun removeAll() {
            downloads.value = emptyList()
        }

        override suspend fun totalBytes(): Long = bytesOnDisk ?: throw IllegalStateException("disk not readable")
    }

    private class FakeRefresher : CatalogRefresher {
        var next = CompletableDeferred<Result<Catalog>>()
        var calls = 0

        override suspend fun refresh(): Result<Catalog> {
            calls++
            return next.await()
        }
    }

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
        settings = SettingsRepository(
            PreferenceDataStoreFactory.create(scope = scope.backgroundScope) { tmp.root.resolve("settings.preferences_pb") },
        )
        study = StudyRepositoryImpl(db, clock)
    }

    @After
    fun tearDown() {
        db.close()
        Dispatchers.resetMain()
    }

    private fun TestScope.viewModel(): SettingsViewModel {
        val vm = SettingsViewModel(
            settings = settings,
            studyRepository = study,
            offlineManager = offline,
            catalogRefresher = refresher,
            catalogPages = catalogPages,
            clock = clock,
            rescheduleReminder = { reminderReschedules.value++ },
            wipeEverything = {
                wipes.value++
                wipeError?.let { throw it }
            },
        )
        backgroundScope.launch { vm.uiState.collect {} }
        backgroundScope.launch { vm.messages.collect { messages.value += it } }
        return vm
    }

    private fun download(url: String, bytes: Long) =
        DownloadInfo(url = url, title = url, status = DownloadStatus.DONE, bytes = bytes, fileCount = 1, updatedAt = 0)

    @Test
    fun `the state starts unloaded and then mirrors the stored settings`() = scope.runTest {
        settings.setUserName("সাবিত")
        settings.setLastCatalogRefreshAt(42L)
        val vm = viewModel()
        assertFalse(SettingsUiState().loaded)

        val state = vm.uiState.first { it.loaded }
        assertEquals("সাবিত", state.settings.userName)
        assertEquals(42L, state.settings.lastCatalogRefreshAt)
        assertEquals(clock.today(), state.today)
        assertEquals(clock.now(), state.now)
        assertEquals(560, state.catalogPages)
        assertEquals(RefreshState.Idle, state.refresh)

        catalogPages.value = 571
        assertEquals(571, vm.uiState.first { it.catalogPages != 560 }.catalogPages)
    }

    @Test
    fun `profile and appearance changes are stored`() = scope.runTest {
        val vm = viewModel()
        vm.setUserName("  ${"ক".repeat(80)}")
        vm.setExamName("মেডিকেল ভর্তি পরীক্ষা")
        vm.setExamDate(clock.today() + 30)
        vm.setThemeMode(ThemeMode.DARK)
        vm.setReaderTextZoom(130)
        vm.setKeepScreenOn(true)
        vm.setWifiOnlyDownloads(false)
        vm.setDailyGoal(120)

        val state = vm.uiState.first { it.settings.dailyGoalMinutes == 120 }.settings
        assertEquals(SettingsOptions.MAX_NAME_LENGTH - 2, state.userName.length) // cut to the limit, then trimmed
        assertEquals("মেডিকেল ভর্তি পরীক্ষা", state.examName)
        assertEquals(clock.today() + 30, state.examDate)
        assertEquals(ThemeMode.DARK, state.themeMode)
        assertEquals(130, state.readerTextZoom)
        assertTrue(state.keepScreenOn)
        assertFalse(state.wifiOnlyDownloads)

        vm.setExamDate(null)
        vm.setExamName("")
        val cleared = vm.uiState.first { it.settings.examName.isEmpty() }.settings
        assertEquals(null, cleared.examDate)
        assertEquals(0, reminderReschedules.value)
    }

    @Test
    fun `steppers walk the daily goal and the timer lengths`() = scope.runTest {
        val vm = viewModel()
        vm.stepDailyGoal(up = true)
        vm.stepDailyGoal(up = true)
        vm.stepTimerFocus(up = false)
        vm.stepTimerBreak(up = true)
        vm.stepTimerLongBreak(up = true)
        vm.stepTimerLongBreak(up = true)

        val stored = vm.uiState.first { it.settings.timerLongBreakMinutes == 25 }.settings
        assertEquals(90, stored.dailyGoalMinutes)
        assertEquals(20, stored.timerFocusMinutes)
        assertEquals(6, stored.timerBreakMinutes)

        // At the end of a list a further tap changes nothing.
        settings.setTimerFocusMinutes(180)
        settings.setDailyGoalMinutes(10)
        vm.stepTimerFocus(up = true)
        vm.stepDailyGoal(up = false)
        assertEquals(180, settings.current().timerFocusMinutes)
        assertEquals(10, settings.current().dailyGoalMinutes)
    }

    @Test
    fun `every reminder change re-arms the alarm after the setting is stored`() = scope.runTest {
        val vm = viewModel()
        vm.setReminderEnabled(true)
        reminderReschedules.first { it == 1 }
        assertTrue(settings.current().reminderEnabled)

        vm.setReminderTime(6, 30)
        reminderReschedules.first { it == 2 }
        assertEquals(6 to 30, settings.current().let { it.reminderHour to it.reminderMinute })
        assertEquals(listOf("রিমাইন্ডার সকাল ৬:৩০-এ বাজবে"), messages.first { it.isNotEmpty() })

        vm.setReminderEnabled(false)
        reminderReschedules.first { it == 3 }
        assertFalse(settings.current().reminderEnabled)
    }

    @Test
    fun `downloads are summed up and can be cleared`() = scope.runTest {
        val vm = viewModel()
        assertEquals(0, vm.uiState.first { it.loaded }.downloadCount)

        offline.bytesOnDisk = 5_000_000
        offline.downloads.value = listOf(download("a", 1_000), download("b", 2_000))
        val state = vm.uiState.first { it.downloadCount == 2 }
        assertEquals("the manager's own figure wins: it counts shared files once", 5_000_000L, state.downloadBytes)

        // When the disk cannot be measured the per-page sizes are added up instead.
        offline.bytesOnDisk = null
        offline.downloads.value = listOf(download("a", 1_000), download("b", 2_000), download("c", 500))
        assertEquals(3_500L, vm.uiState.first { it.downloadCount == 3 }.downloadBytes)

        offline.bytesOnDisk = 0
        vm.clearDownloads()
        val cleared = vm.uiState.first { it.downloadCount == 0 }
        assertEquals(0L, cleared.downloadBytes)
        assertFalse(vm.uiState.first { !it.working }.working)
        assertEquals(listOf("অফলাইনে সেভ করা সব পেজ মুছে ফেলা হয়েছে"), messages.first { it.isNotEmpty() })
    }

    @Test
    fun `refreshing the catalog reports what happened and ignores double taps`() = scope.runTest {
        val vm = viewModel()
        vm.uiState.first { it.loaded }

        vm.refreshCatalog()
        vm.refreshCatalog()
        vm.uiState.first { it.refresh == RefreshState.Running }
        assertEquals(1, refresher.calls)

        refresher.next.complete(Result.failure(SiteBlockedException(403)))
        assertEquals(RefreshState.Failed(RefreshFailure.BLOCKED), vm.uiState.first { it.refresh != RefreshState.Running }.refresh)

        refresher.next = CompletableDeferred(Result.success(Catalog(source = "test", sections = emptyList())))
        vm.refreshCatalog()
        assertEquals(RefreshState.Done(pageCount = 0), vm.uiState.first { it.refresh is RefreshState.Done }.refresh)
        assertEquals(2, refresher.calls)
    }

    @Test
    fun `clearing the history empties the recent list but keeps finished pages`() = scope.runTest {
        val url = "https://poralekha.alquranicruqyahhealing.com/gk/GK-OneLine.html"
        study.recordPageOpened(url, title = "সাধারণ জ্ঞান")
        study.setDone(url, true)
        val vm = viewModel()

        vm.clearHistory()
        vm.uiState.first { it.loaded && !it.working }
        assertTrue(study.recentPages().first { it.isEmpty() }.isEmpty())
        assertTrue(study.pageState(url).first()!!.done)
    }

    @Test
    fun `reset runs the wipe once and survives a failure`() = scope.runTest {
        val vm = viewModel()

        vm.resetEverything()
        wipes.first { it == 1 }
        assertFalse(vm.uiState.first { it.loaded && !it.working }.working)
        assertTrue("a successful reset says nothing: the app restarts into the welcome screens", messages.value.isEmpty())

        wipeError = IllegalStateException("disk full")
        vm.resetEverything()
        wipes.first { it == 2 }
        assertEquals(listOf("কাজটা করা যায়নি। আবার চেষ্টা করো।"), messages.first { it.isNotEmpty() })
        assertFalse(vm.uiState.first { !it.working }.working)
    }

    @Test
    fun `a setting that cannot be written is reported instead of crashing`() = scope.runTest {
        val real = settings.store
        settings = SettingsRepository(
            object : DataStore<Preferences> by real {
                override suspend fun updateData(transform: suspend (Preferences) -> Preferences): Preferences =
                    throw IOException("disk full")
            },
        )
        val vm = viewModel()
        vm.setReminderEnabled(true)
        vm.setReminderTime(7, 0)
        val shown = messages.first { it.size >= 2 }
        assertEquals(setOf("সেভ করা গেল না। আবার চেষ্টা করো।"), shown.toSet())
        assertEquals(0, reminderReschedules.value)
    }
}
