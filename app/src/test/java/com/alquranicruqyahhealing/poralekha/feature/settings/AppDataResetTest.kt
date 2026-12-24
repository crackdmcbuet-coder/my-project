package com.alquranicruqyahhealing.poralekha.feature.settings

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineResource
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupManager
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupSamples
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.RestoreMode
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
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
class AppDataResetTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private val dispatcher = UnconfinedTestDispatcher()
    private val scope = TestScope(dispatcher)
    private lateinit var db: AppDatabase
    private val events = ArrayList<String>()

    private inner class RecordingOfflineManager(private val fail: Boolean) : OfflineManager {
        override fun intercept(url: String): OfflineResource? = null
        override fun observe(url: String): Flow<DownloadInfo?> = flowOf(null)
        override fun observeAll(): Flow<List<DownloadInfo>> = flowOf(emptyList())
        override suspend fun enqueue(url: String, title: String) = Unit
        override suspend fun remove(url: String) = Unit
        override suspend fun removeAll() {
            events += "downloads"
            if (fail) throw IOException("files are busy")
        }

        override suspend fun totalBytes(): Long = 0L
    }

    @Before
    fun setUp() {
        // The page storage is cleared on the main thread, which is the (blocked) test thread here.
        Dispatchers.setMain(dispatcher)
        db = AppDatabase.inMemory(ApplicationProvider.getApplicationContext<Context>())
    }

    @After
    fun tearDown() {
        db.close()
        Dispatchers.resetMain()
    }

    private fun reset(failingDownloads: Boolean) = scope.runTest {
        val store = PreferenceDataStoreFactory.create(scope = backgroundScope) { tmp.root.resolve("settings.preferences_pb") }
        val settings = SettingsRepository(store)
        val manager = BackupManager(db, store, TestClock(), "1.0.0")
        manager.restore(BackupSamples.full, RestoreMode.REPLACE)
        settings.setOnboardingDone(true)
        settings.setLastCatalogRefreshAt(5L)
        assertEquals(17, manager.localCounts().rows)

        AppDataReset(db, store, RecordingOfflineManager(failingDownloads), clearWebStorage = { events += "web storage" }).wipe()

        assertTrue(manager.localCounts().isEmpty)
        assertTrue("cards go with their decks", db.flashcardDao().getAllCards().isEmpty())
        assertEquals("back to a fresh install, welcome screens included", AppSettings(), settings.current())
        assertNull(settings.valueOrNull(intPreferencesKey("flashcards.new_per_day")).first())
        assertEquals(listOf("downloads", "web storage"), events)
    }

    @Test
    fun `reset wipes downloads, tables, page storage and settings`() = reset(failingDownloads = false)

    @Test
    fun `a download that cannot be deleted does not stop the rest`() = reset(failingDownloads = true)
}
