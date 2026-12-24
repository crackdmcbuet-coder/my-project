package com.alquranicruqyahhealing.poralekha.feature.settings

import android.content.Context
import android.net.Uri
import android.provider.DocumentsContract
import android.provider.OpenableColumns
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.todayKey
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.Backup
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupCounts
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupError
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupManager
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupReadResult
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupSettings
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.RestoreMode
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.RestoreReport
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.io.OutputStream
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class BackupBusy { EXPORTING, SHARING, READING, RESTORING }

/** A picked and validated backup, waiting for the student to choose how to restore it. */
data class PendingRestore(
    val fileName: String,
    val backup: Backup,
    val skippedRows: Int,
    /** Replace on an empty device (new phone), merge when there is data to protect. */
    val suggestedMode: RestoreMode,
)

data class BackupUiState(
    /** What the device holds now; null until counted. */
    val local: BackupCounts? = null,
    /** Epoch millis of the last backup made here; null = never. */
    val lastBackupAt: Long? = null,
    val now: Long = 0L,
    val busy: BackupBusy? = null,
    val pending: PendingRestore? = null,
    /** Outcome of the restore that just finished. */
    val report: RestoreReport? = null,
)

sealed interface BackupEvent {
    data class Message(val text: String) : BackupEvent

    /** A backup file is ready in the FileProvider: open the share sheet for it. */
    data class Share(val uri: Uri, val fileName: String) : BackupEvent
}

class BackupViewModel(
    context: Context,
    private val manager: BackupManager,
    settings: SettingsRepository,
    private val clock: Clock,
    private val rescheduleReminder: suspend () -> Unit,
) : ViewModel() {
    private val appContext = context.applicationContext
    private val resolver get() = appContext.contentResolver

    private val state = MutableStateFlow(BackupUiState(now = clock.now()))
    val uiState: StateFlow<BackupUiState> = state.asStateFlow()

    private val eventChannel = Channel<BackupEvent>(Channel.BUFFERED)
    val events: Flow<BackupEvent> = eventChannel.receiveAsFlow()

    init {
        viewModelScope.launch {
            settings.valueOrNull(BackupSettings.LAST_BACKUP_AT).collect { at ->
                state.update { it.copy(lastBackupAt = at, now = clock.now()) }
            }
        }
        viewModelScope.launch { refreshLocal() }
    }

    /** ASCII on purpose: the name travels through file pickers, mail and chat apps. */
    fun suggestedFileName(): String = "$FILE_PREFIX${clock.todayKey()}.json"

    /** Writes a backup into the document the student created with the system file picker. */
    fun exportTo(uri: Uri) = work(BackupBusy.EXPORTING, failure = "ব্যাকআপ সেভ করা যায়নি। আবার চেষ্টা করো।") {
        // Complete before the document is touched: opening it empties a file the student may have
        // chosen to overwrite, possibly the only earlier backup.
        val bytes = ByteArrayOutputStream()
        val backup = manager.write(bytes)
        val isNew = withContext(Dispatchers.IO) { sizeOf(uri) == 0L }
        try {
            withContext(Dispatchers.IO) {
                (openForWriting(uri) ?: throw IOException("no output stream")).use { bytes.writeTo(it) }
            }
            manager.remember(backup)
            eventChannel.send(BackupEvent.Message("ব্যাকআপ সেভ হয়েছে (${Bn.count(backup.counts.rows, "তথ্য")})"))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            // Do not leave an empty or half-written file behind, but never delete one that was
            // there before.
            if (isNew) withContext(Dispatchers.IO) { runCatching { DocumentsContract.deleteDocument(resolver, uri) } }
            throw e
        }
    }

    /** Writes a backup into the shareable cache folder and asks the screen to open the share sheet. */
    fun share() = work(BackupBusy.SHARING, failure = "ব্যাকআপ ফাইল বানানো যায়নি। আবার চেষ্টা করো।") {
        val name = suggestedFileName()
        val uri = withContext(Dispatchers.IO) {
            val dir = File(appContext.cacheDir, SHARE_DIR).apply { mkdirs() }
            dir.listFiles { file -> file.name.startsWith(FILE_PREFIX) }?.forEach { it.delete() }
            val file = File(dir, name)
            file.outputStream().use { manager.export(it) }
            FileProvider.getUriForFile(appContext, "${appContext.packageName}$AUTHORITY_SUFFIX", file)
        }
        eventChannel.send(BackupEvent.Share(uri, name))
    }

    /** Reads and checks the picked file; a good one becomes [BackupUiState.pending]. */
    fun open(uri: Uri) = work(BackupBusy.READING, failure = errorText(BackupError.UNREADABLE)) {
        val result = withContext(Dispatchers.IO) {
            try {
                resolver.openInputStream(uri)?.use { manager.read(it) } ?: BackupReadResult.Invalid(BackupError.UNREADABLE)
            } catch (e: IOException) {
                BackupReadResult.Invalid(BackupError.UNREADABLE)
            } catch (e: SecurityException) {
                BackupReadResult.Invalid(BackupError.UNREADABLE)
            }
        }
        when (result) {
            is BackupReadResult.Invalid -> eventChannel.send(BackupEvent.Message(errorText(result.error)))
            is BackupReadResult.Ok -> {
                val counts = result.backup.counts
                if (counts.isEmpty && counts.settings == 0) {
                    eventChannel.send(BackupEvent.Message("এই ব্যাকআপ ফাইলে রিস্টোর করার মতো কিছু নেই।"))
                } else {
                    val local = manager.localCounts()
                    val pending = PendingRestore(
                        fileName = withContext(Dispatchers.IO) { displayName(uri) },
                        backup = result.backup,
                        skippedRows = result.skippedRows,
                        suggestedMode = if (local.isEmpty) RestoreMode.REPLACE else RestoreMode.MERGE,
                    )
                    state.update { it.copy(pending = pending, local = local, report = null) }
                }
            }
        }
    }

    fun cancelRestore() {
        if (state.value.busy == null) state.update { it.copy(pending = null) }
    }

    fun restore(mode: RestoreMode) {
        val pending = state.value.pending ?: return
        work(BackupBusy.RESTORING, failure = "রিস্টোর করা যায়নি। তোমার আগের ডেটা যেমন ছিল তেমনই আছে।") {
            val report = manager.restore(pending.backup, mode)
            state.update { it.copy(pending = null, report = report) }
            rescheduleReminder()
        }
    }

    fun dismissReport() = state.update { it.copy(report = null) }

    private suspend fun refreshLocal() {
        val counts = try {
            manager.localCounts()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            BackupCounts()
        }
        state.update { it.copy(local = counts, now = clock.now()) }
    }

    /** One job at a time; whatever happens, the busy flag is cleared and the counts are fresh. */
    private fun work(kind: BackupBusy, failure: String, block: suspend () -> Unit) {
        if (state.value.busy != null) return
        state.update { it.copy(busy = kind) }
        viewModelScope.launch {
            try {
                block()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                eventChannel.send(BackupEvent.Message(failure))
            } finally {
                state.update { it.copy(busy = null) }
            }
            refreshLocal()
        }
    }

    /** "wt" truncates an existing document; providers that do not know it get plain "w". */
    private fun openForWriting(uri: Uri): OutputStream? =
        try {
            resolver.openOutputStream(uri, "wt")
        } catch (e: Exception) {
            resolver.openOutputStream(uri, "w")
        }

    /** Bytes in the document now; null when its provider does not say. */
    private fun sizeOf(uri: Uri): Long? =
        runCatching {
            resolver.query(uri, arrayOf(OpenableColumns.SIZE), null, null, null)?.use { cursor ->
                if (cursor.moveToFirst() && !cursor.isNull(0)) cursor.getLong(0) else null
            }
        }.getOrNull()

    private fun displayName(uri: Uri): String =
        runCatching {
            resolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
                if (cursor.moveToFirst()) cursor.getString(0) else null
            }
        }.getOrNull().orEmpty().ifBlank { uri.lastPathSegment.orEmpty() }

    companion object {
        const val FILE_PREFIX = "poralekha-backup-"
        const val MIME_TYPE = "application/json"

        /** The folder and authority the manifest's FileProvider shares (res/xml/file_paths.xml). */
        const val SHARE_DIR = "shared"
        const val AUTHORITY_SUFFIX = ".files"

        fun errorText(error: BackupError): String = when (error) {
            BackupError.CORRUPT -> "ফাইলটা পড়া যাচ্ছে না: এটা পড়ালেখার ব্যাকআপ নয়, অথবা নষ্ট বা অসম্পূর্ণ।"
            BackupError.NOT_A_BACKUP -> "এটা পড়ালেখা অ্যাপের ব্যাকআপ ফাইল নয়।"
            BackupError.UNSUPPORTED_VERSION -> "এই ব্যাকআপের ধরন অ্যাপ চেনে না, তাই রিস্টোর করা যাবে না।"
            BackupError.TOO_NEW -> "এই ব্যাকআপ অ্যাপের নতুন ভার্সনে বানানো। আগে অ্যাপ আপডেট করে নাও।"
            BackupError.TOO_LARGE -> "ফাইলটা অনেক বড়, এটা পড়ালেখার ব্যাকআপ বলে মনে হচ্ছে না।"
            BackupError.UNREADABLE -> "ফাইলটা খোলা যায়নি। আবার বেছে দেখো।"
        }
    }
}
