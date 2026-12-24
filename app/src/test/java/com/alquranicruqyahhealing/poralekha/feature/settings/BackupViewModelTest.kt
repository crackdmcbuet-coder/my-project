package com.alquranicruqyahhealing.poralekha.feature.settings

import android.content.ContentProvider
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.provider.OpenableColumns
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupCodec
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupError
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupManager
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupReadResult
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupSamples
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.RestoreMode
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileNotFoundException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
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
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf

/** The backup screen's logic, with the system file picker replaced by registered streams. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class BackupViewModelTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private val dispatcher = UnconfinedTestDispatcher()
    private val scope = TestScope(dispatcher)
    private val context = ApplicationProvider.getApplicationContext<Context>()
    private val clock = TestClock()
    private lateinit var db: AppDatabase
    private lateinit var settings: SettingsRepository
    private lateinit var manager: BackupManager
    private val events = MutableStateFlow(emptyList<BackupEvent>())
    private val reschedules = MutableStateFlow(0)

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        db = AppDatabase.inMemory(context)
        val store = PreferenceDataStoreFactory.create(scope = scope.backgroundScope) { tmp.root.resolve("settings.preferences_pb") }
        settings = SettingsRepository(store)
        manager = BackupManager(db, store, clock, "1.0.0")
    }

    @After
    fun tearDown() {
        db.close()
        Dispatchers.resetMain()
    }

    private fun TestScope.viewModel(): BackupViewModel {
        val vm = BackupViewModel(context, manager, settings, clock) { reschedules.value++ }
        backgroundScope.launch { vm.events.collect { events.value += it } }
        return vm
    }

    private suspend fun BackupViewModel.idle() = uiState.first { it.busy == null && it.local != null }

    private fun fileWith(text: String, name: String = "picked.json"): Uri {
        val uri = Uri.parse("content://test.documents/$name")
        shadowOf(context.contentResolver).registerInputStream(uri, ByteArrayInputStream(text.toByteArray()))
        return uri
    }

    private suspend fun messages(count: Int = 1): List<String> =
        events.first { it.size >= count }.map { (it as BackupEvent.Message).text }

    @Test
    fun `the file name is plain ASCII with today's date`() = scope.runTest {
        assertEquals("poralekha-backup-2026-12-24.json", viewModel().suggestedFileName())
    }

    @Test
    fun `saving writes a readable backup into the chosen document`() = scope.runTest {
        manager.restore(BackupSamples.full, RestoreMode.REPLACE)
        val vm = viewModel()
        assertEquals(17, vm.idle().local!!.rows)
        assertNull(vm.uiState.value.lastBackupAt)

        val uri = Uri.parse("content://test.documents/new.json")
        val out = ByteArrayOutputStream()
        shadowOf(context.contentResolver).registerOutputStream(uri, out)
        vm.exportTo(uri)

        assertEquals(listOf("ব্যাকআপ সেভ হয়েছে (১৭টি তথ্য)"), messages())
        val written = BackupCodec.decode(out.toString("UTF-8")) as BackupReadResult.Ok
        assertEquals(BackupSamples.full.counts.rows, written.backup.counts.rows)
        assertEquals(clock.now(), vm.uiState.first { it.lastBackupAt != null }.lastBackupAt)
        vm.idle()
    }

    /** A document that reports [size] and refuses to be written. */
    class UnwritableDocument : ContentProvider() {
        var size: Long? = null
        override fun onCreate() = true
        override fun query(uri: Uri, projection: Array<out String>?, selection: String?, args: Array<out String>?, order: String?): Cursor =
            MatrixCursor(arrayOf(OpenableColumns.SIZE)).apply { addRow(arrayOf<Any?>(size)) }
        override fun openFile(uri: Uri, mode: String): ParcelFileDescriptor = throw FileNotFoundException("disk full")
        override fun call(method: String, arg: String?, extras: Bundle?): Bundle? {
            calls += method
            return null
        }
        override fun getType(uri: Uri): String? = null
        override fun insert(uri: Uri, values: ContentValues?): Uri? = null
        override fun delete(uri: Uri, selection: String?, args: Array<out String>?) = 0
        override fun update(uri: Uri, values: ContentValues?, selection: String?, args: Array<out String>?) = 0
        val calls = java.util.concurrent.CopyOnWriteArrayList<String>()
    }

    @Test
    fun `a failed save removes only a document that was new`() = scope.runTest {
        val provider = Robolectric.buildContentProvider(UnwritableDocument::class.java).create("failing.documents").get()
        val vm = viewModel()
        vm.idle()
        val uri = Uri.parse("content://failing.documents/document/1")

        for ((index, size) in listOf(5_000L, null).withIndex()) {
            provider.size = size
            vm.exportTo(uri)
            assertEquals("ব্যাকআপ সেভ করা যায়নি। আবার চেষ্টা করো।", messages(index + 1).last())
            vm.idle()
            assertTrue("an earlier backup is never deleted", provider.calls.isEmpty())
        }
        provider.size = 0L
        vm.exportTo(uri)
        messages(3)
        vm.idle()
        assertEquals(1, provider.calls.size)
        assertNull(vm.uiState.value.lastBackupAt)
    }

    @Test
    fun `a picked backup is reviewed first and restored on request`() = scope.runTest {
        val vm = viewModel()
        vm.idle()

        vm.open(fileWith(BackupCodec.encodeToString(BackupSamples.full), name = "old-phone.json"))
        val pending = vm.uiState.first { it.pending != null }.pending!!
        assertEquals("old-phone.json", pending.fileName)
        assertEquals(BackupSamples.full.counts, pending.backup.counts)
        assertEquals(0, pending.skippedRows)
        assertEquals("an empty phone has nothing to merge with", RestoreMode.REPLACE, pending.suggestedMode)
        assertTrue("nothing is written before the student confirms", manager.localCounts().isEmpty)
        vm.idle()

        vm.restore(RestoreMode.MERGE)
        val done = vm.uiState.first { it.report != null }
        assertNull(done.pending)
        assertEquals(17, done.report!!.added.rows)
        assertEquals(17, vm.uiState.first { it.busy == null && it.local?.rows == 17 }.local!!.rows)
        assertEquals("the reminder follows the restored settings", 1, reschedules.first { it > 0 })

        vm.dismissReport()
        assertNull(vm.uiState.value.report)
        assertTrue(events.value.isEmpty())
    }

    @Test
    fun `a phone with data is offered a merge, and cancelling keeps it untouched`() = scope.runTest {
        manager.restore(BackupSamples.full.copy(notes = emptyList(), settings = emptyMap()), RestoreMode.REPLACE)
        val vm = viewModel()
        vm.idle()

        vm.open(fileWith(BackupCodec.encodeToString(BackupSamples.full)))
        assertEquals(RestoreMode.MERGE, vm.uiState.first { it.pending != null }.pending!!.suggestedMode)
        vm.idle()

        vm.cancelRestore()
        assertNull(vm.uiState.value.pending)
        vm.restore(RestoreMode.REPLACE) // nothing pending: ignored
        assertEquals(15, manager.localCounts().rows)
        assertEquals(0, reschedules.value)
    }

    @Test
    fun `bad files are explained and never become a pending restore`() = scope.runTest {
        val vm = viewModel()
        vm.idle()
        val cases = listOf(
            "<html>Vercel Security Checkpoint</html>" to BackupError.CORRUPT,
            """{"sections":[]}""" to BackupError.NOT_A_BACKUP,
            """{"format":"poralekha-backup","schemaVersion":9,"minReaderVersion":9}""" to BackupError.TOO_NEW,
        )
        for ((index, case) in cases.withIndex()) {
            vm.open(fileWith(case.first, name = "bad-$index.json"))
            assertEquals(BackupViewModel.errorText(case.second), messages(index + 1).last())
            assertNull(vm.idle().pending)
        }

        vm.open(fileWith("""{"format":"poralekha-backup","schemaVersion":1}""", name = "empty.json"))
        assertEquals("এই ব্যাকআপ ফাইলে রিস্টোর করার মতো কিছু নেই।", messages(4).last())
        assertNull(vm.idle().pending)
        assertTrue(BackupError.entries.map { BackupViewModel.errorText(it) }.toSet().size == BackupError.entries.size)
    }

    @Test
    fun `sharing writes one fresh file into the shared cache folder`() = scope.runTest {
        manager.restore(BackupSamples.full, RestoreMode.REPLACE)
        val dir = File(context.cacheDir, BackupViewModel.SHARE_DIR).apply { mkdirs() }
        val stale = File(dir, "poralekha-backup-2026-01-01.json").apply { writeText("old") }
        val vm = viewModel()
        vm.idle()

        vm.share()
        val share = events.first { it.isNotEmpty() }.single() as BackupEvent.Share
        assertEquals("poralekha-backup-2026-12-24.json", share.fileName)
        assertEquals("content", share.uri.scheme)
        assertEquals(context.packageName + ".files", share.uri.authority)
        assertTrue(!stale.exists())
        val file = File(dir, share.fileName)
        assertEquals(BackupSamples.full.counts.rows, (BackupCodec.decode(file.readText()) as BackupReadResult.Ok).backup.counts.rows)
        vm.idle()
    }
}
