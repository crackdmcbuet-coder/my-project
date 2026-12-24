package com.alquranicruqyahhealing.poralekha.feature.tools

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepositoryImpl
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.nav.NoOpAppNavigator
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineResource
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.coroutines.withContext
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class ToolsViewModelTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private val dispatcher = UnconfinedTestDispatcher()
    private val scope = TestScope(dispatcher)
    private val clock = TestClock()
    private lateinit var db: AppDatabase
    private lateinit var settings: SettingsRepository
    private val downloads = MutableStateFlow(emptyList<DownloadInfo>())

    private val offline = object : OfflineManager {
        override fun intercept(url: String): OfflineResource? = null
        override fun observe(url: String): Flow<DownloadInfo?> = flowOf(null)
        override fun observeAll(): Flow<List<DownloadInfo>> = downloads
        override suspend fun enqueue(url: String, title: String) = Unit
        override suspend fun remove(url: String) = Unit
        override suspend fun removeAll() = Unit
        override suspend fun totalBytes(): Long = downloads.value.sumOf { it.bytes } + 100
    }

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
        settings = SettingsRepository(
            PreferenceDataStoreFactory.create(scope = scope.backgroundScope) { tmp.root.resolve("settings.preferences_pb") },
        )
    }

    @After
    fun tearDown() {
        db.close()
        Dispatchers.resetMain()
    }

    private fun TestScope.viewModel(): ToolsViewModel {
        val vm = ToolsViewModel(db, StudyRepositoryImpl(db, clock), offline, settings, clock)
        backgroundScope.launch { vm.uiState.collect {} }
        return vm
    }

    @Test
    fun `an empty app shows zeroes and the default timer`() = scope.runTest {
        val state = viewModel().uiState.first { it.loaded }
        assertEquals(ToolsUiState(loaded = true, downloadBytes = 100), state)
        assertNull(state.lastPageTitle)
    }

    @Test
    fun `the cards follow what is in the database`() = scope.runTest {
        val vm = viewModel()
        vm.uiState.first { it.loaded }
        val study = StudyRepositoryImpl(db, clock)
        val now = clock.now()

        db.noteDao().insert(NoteEntity(title = "নোট", body = "", createdAt = now, updatedAt = now))
        val deck = db.flashcardDao().insertDeck(DeckEntity(name = "জীব", createdAt = now))
        db.flashcardDao().insertCards(
            listOf(
                CardEntity(deckId = deck, front = "১", back = "ক", createdAt = now, dueAt = now - 1),
                CardEntity(deckId = deck, front = "২", back = "খ", createdAt = now, dueAt = now),
                CardEntity(deckId = deck, front = "৩", back = "গ", createdAt = now, dueAt = now + 3_600_000),
            ),
        )
        db.plannerDao().insert(PlannerTaskEntity(title = "আজকের কাজ", date = clock.todayKey(), createdAt = now))
        db.plannerDao().insert(PlannerTaskEntity(title = "হয়ে গেছে", date = clock.todayKey(), done = true, createdAt = now, doneAt = now))
        db.plannerDao().insert(PlannerTaskEntity(title = "কালকের কাজ", date = "2026-12-25", createdAt = now))
        study.toggleBookmark("https://poralekha.alquranicruqyahhealing.com/gk/GK-OneLine.html", title = "সাধারণ জ্ঞান")
        study.recordPageOpened("https://poralekha.alquranicruqyahhealing.com/biology/Biology-OneLine.html", title = "জীববিজ্ঞান এক লাইনে")
        study.recordExamAttempt("https://poralekha.alquranicruqyahhealing.com/medical-model-test/full-01.html", "মডেল টেস্ট ১", score = 70.0, total = 100.0)
        settings.setTimerFocusMinutes(45)
        downloads.value = listOf(DownloadInfo("a", "ক", DownloadStatus.DONE, bytes = 900, fileCount = 3, updatedAt = now))

        val expected = ToolsUiState(
            loaded = true,
            noteCount = 1,
            deckCount = 1,
            dueCards = 2,
            timerFocusMinutes = 45,
            tasksLeftToday = 1,
            downloadCount = 1,
            downloadBytes = 1_000,
            bookmarkCount = 1,
            lastPageTitle = "জীববিজ্ঞান এক লাইনে",
            examCount = 1,
        )
        // Room reports each table's change on its own thread, so the numbers arrive one by one:
        // wait (in real time) for the state to settle on the whole picture.
        val state = withContext(Dispatchers.Default) {
            withTimeoutOrNull(20_000) { vm.uiState.first { it == expected } } ?: vm.uiState.value
        }
        assertEquals(expected, state)
    }

    @Test
    fun `each card says what is inside and opens its own tool`() {
        val opened = ArrayList<String>()
        val navigator = object : NoOpAppNavigator() {
            override fun openNotes() { opened += "notes" }
            override fun openDecks() { opened += "decks" }
            override fun openTimer() { opened += "timer" }
            override fun openPlanner() { opened += "planner" }
            override fun openDownloads() { opened += "downloads" }
            override fun openBookmarks() { opened += "bookmarks" }
            override fun openHistory() { opened += "history" }
            override fun openExamHistory() { opened += "exams" }
        }

        val empty = toolsFor(ToolsUiState(loaded = true))
        assertEquals(listOf("নোট", "ফ্ল্যাশকার্ড", "টাইমার", "পরিকল্পনা", "অফলাইন সেভ", "বুকমার্ক", "ইতিহাস", "পরীক্ষার ফলাফল"), empty.map { it.title })
        empty.forEach { it.open(navigator) }
        assertEquals(listOf("notes", "decks", "timer", "planner", "downloads", "bookmarks", "history", "exams"), opened)
        assertTrue(empty.all { it.badge == 0 && it.subtitle.isNotBlank() })
        assertEquals("২৫ মিনিট মন দিয়ে পড়া, তারপর বিরতি", empty[2].subtitle)

        val busy = toolsFor(
            ToolsUiState(
                loaded = true, noteCount = 4, deckCount = 2, dueCards = 12, timerFocusMinutes = 50, tasksLeftToday = 3,
                downloadCount = 7, downloadBytes = 5L * 1024 * 1024, bookmarkCount = 9, lastPageTitle = "জীববিজ্ঞান এক লাইনে", examCount = 6,
            ),
        ).associateBy { it.title }
        assertEquals("১২টি কার্ড রিভিউ বাকি", busy.getValue("ফ্ল্যাশকার্ড").subtitle)
        assertEquals(12, busy.getValue("ফ্ল্যাশকার্ড").badge)
        assertEquals("আজ ৩টি কাজ বাকি", busy.getValue("পরিকল্পনা").subtitle)
        assertEquals(3, busy.getValue("পরিকল্পনা").badge)
        assertEquals("শেষ পড়েছ: জীববিজ্ঞান এক লাইনে", busy.getValue("ইতিহাস").subtitle)
        assertTrue(busy.getValue("অফলাইন সেভ").subtitle.contains("৫"))
        assertTrue(busy.getValue("নোট").subtitle.contains("৪"))
        assertTrue(busy.getValue("বুকমার্ক").subtitle.contains("৯"))
        assertTrue(busy.getValue("পরীক্ষার ফলাফল").subtitle.contains("৬"))
        assertTrue(busy.getValue("টাইমার").subtitle.startsWith("৫০ মিনিট"))

        // Decks without anything due say so instead of showing a badge.
        val rested = toolsFor(ToolsUiState(loaded = true, deckCount = 2)).first { it.title == "ফ্ল্যাশকার্ড" }
        assertEquals(0, rested.badge)
        assertTrue(rested.subtitle.contains("রিভিউ বাকি নেই"))
    }
}
