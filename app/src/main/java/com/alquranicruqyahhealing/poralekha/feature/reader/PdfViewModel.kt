package com.alquranicruqyahhealing.poralekha.feature.reader

import android.content.Context
import android.graphics.Bitmap
import android.os.SystemClock
import android.util.LruCache
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttpException
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import java.io.File
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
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
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.OkHttpClient

sealed interface PdfState {
    /** Downloading ([bytes] of [total], total unknown = null) or opening the file. */
    data class Loading(val bytes: Long = 0, val total: Long? = null, val checkpoint: Boolean = false) : PdfState

    class Ready(val document: PdfDocument, val file: File, val startPage: Int) : PdfState {
        val pageCount: Int get() = document.pageCount
    }

    data class Failed(val reason: Reason, val httpCode: Int = 0) : PdfState

    enum class Reason { NETWORK, BLOCKED, HTTP, NOT_PDF, DAMAGED, TOO_LARGE, UNSUPPORTED }
}

/**
 * Downloads a PDF into the cache (once), opens it and renders its pages on demand. Reading a
 * PDF counts as reading: history, time and the page the student stopped at are tracked like for
 * any other page of the site.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class PdfViewModel(
    context: Context,
    val url: String,
    private val title: String,
    client: OkHttpClient,
    siteHttp: SiteHttp,
    private val offline: OfflineManager,
    private val study: StudyRepository,
    catalog: CatalogRepository,
    settings: SettingsRepository,
    private val appScope: CoroutineScope,
) : ViewModel() {
    private val appContext = context.applicationContext
    private val downloader = PdfDownloader(client, siteHttp, File(appContext.cacheDir, CACHE_DIR))
    private val checkpointPass = CheckpointPass(appContext)

    /** PdfRenderer work never runs in parallel. */
    private val renderDispatcher = Dispatchers.IO.limitedParallelism(1)
    private val bitmaps = object : LruCache<Long, Bitmap>(cacheKilobytes()) {
        override fun sizeOf(key: Long, value: Bitmap): Int = value.byteCount / 1024
    }

    private val _state = MutableStateFlow<PdfState>(PdfState.Loading())
    val state: StateFlow<PdfState> = _state.asStateFlow()

    val keepScreenOn: StateFlow<Boolean> = settings.keepScreenOn.stateIn(viewModelScope, SharingStarted.Eagerly, false)

    /** Name of the document for the top bar: the catalog's, else what the caller passed. */
    val displayTitle: String =
        catalog.pageByUrl(url)?.name ?: title.ifBlank { SiteUrls.toHref(url)?.substringAfterLast('/') ?: LinkPolicy.hostOf(url) }

    /** Sharp bitmaps for zoomed pages need room; small heaps keep the normal resolution. */
    val sharpZoomAllowed: Boolean = Runtime.getRuntime().maxMemory() >= 192L * 1024 * 1024

    private val tracker = StudyTracker(study, catalog::pageByUrl, SystemClock::elapsedRealtime)
    private var document: PdfDocument? = null
    private var loadJob: Job? = null
    private var flushJob: Job? = null
    private var resumed = false

    init {
        load(forceDownload = false)
    }

    private val _messages = Channel<String>(Channel.BUFFERED)

    /** One-off notes for the snackbar. */
    val messages: Flow<String> = _messages.receiveAsFlow()

    /**
     * (Re)loads the document. A copy on the phone (this viewer's cache, else one saved with an
     * offline page) is used without asking the network; [forceDownload] fetches the file again
     * first and only falls back to that copy when the download fails.
     */
    fun load(forceDownload: Boolean) {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _state.value = PdfState.Loading()
            closeDocument()
            val scheme = LinkPolicy.schemeOf(url)
            val source = LinkPolicy.toHttps(url)
            // Links come from other apps too: OkHttp throws on an address it cannot parse.
            if ((scheme != "http" && scheme != "https") || source.toHttpUrlOrNull() == null) {
                _state.value = PdfState.Failed(PdfState.Reason.UNSUPPORTED)
                return@launch
            }
            try {
                val file = if (forceDownload) downloadAgain(source) else localCopy(source) ?: fetch(source)
                val opened = try {
                    withContext(renderDispatcher) { PdfDocument.open(file) }
                } catch (e: IOException) {
                    // A file that cannot be opened must not be served from the cache next time.
                    withContext(Dispatchers.IO) { downloader.delete(source) }
                    _state.value = PdfState.Failed(PdfState.Reason.DAMAGED)
                    return@launch
                }
                if (!isActive) {
                    opened.close()
                    return@launch
                }
                document = opened
                val percent = study.pageState(url).first()?.scrollPercent ?: 0
                tracker.pageOpened(url, title)
                tracker.setActive(resumed)
                _state.value = PdfState.Ready(opened, file, ScrollMath.pageFor(percent, opened.pageCount))
            } catch (e: CancellationException) {
                throw e
            } catch (e: SiteBlockedException) {
                _state.value = PdfState.Failed(PdfState.Reason.BLOCKED)
            } catch (e: SiteHttpException) {
                _state.value = PdfState.Failed(PdfState.Reason.HTTP, e.code)
            } catch (e: NotPdfException) {
                _state.value = PdfState.Failed(PdfState.Reason.NOT_PDF)
            } catch (e: PdfTooLargeException) {
                _state.value = PdfState.Failed(PdfState.Reason.TOO_LARGE)
            } catch (e: IOException) {
                _state.value = PdfState.Failed(PdfState.Reason.NETWORK)
            }
        }
    }

    private suspend fun localCopy(source: String): File? =
        withContext(Dispatchers.IO) { downloader.cached(source) } ?: savedOffline(source)

    /** The copy the offline feature saved with a page, brought into this viewer's cache; else null. */
    private suspend fun savedOffline(source: String): File? = withContext(Dispatchers.IO) {
        val saved = offline.intercept(source) ?: return@withContext null
        try {
            downloader.store(source, saved.open())
        } catch (_: IOException) {
            null
        }
    }

    private suspend fun downloadAgain(source: String): File = try {
        fetch(source)
    } catch (e: IOException) {
        val old = localCopy(source) ?: throw e
        _messages.trySend("নতুন করে নামানো গেল না, আগের কপিটাই দেখানো হচ্ছে")
        old
    }

    /** Downloads; when Vercel's checkpoint answers, lets a WebView pass it and tries once more. */
    private suspend fun fetch(source: String): File {
        val progress: (Long, Long?) -> Unit = { bytes, total -> _state.value = PdfState.Loading(bytes, total) }
        return try {
            downloader.download(source, progress)
        } catch (blocked: SiteBlockedException) {
            _state.value = PdfState.Loading(checkpoint = true)
            if (!checkpointPass.solve(source)) throw blocked
            _state.value = PdfState.Loading()
            downloader.download(source, progress)
        }
    }

    /** Page [index] as a bitmap [width] px wide; cached. Null when it cannot be rendered. */
    suspend fun bitmap(index: Int, width: Int): Bitmap? {
        val key = index.toLong() shl 32 or width.toLong()
        bitmaps.get(key)?.let { return it }
        val doc = document ?: return null
        return withContext(renderDispatcher) {
            bitmaps.get(key) ?: doc.render(index, width)?.also { bitmaps.put(key, it) }
        }
    }

    /** The page at the top of the screen changed (also a sign that the student is reading). */
    fun onPageVisible(index: Int) {
        val count = document?.pageCount ?: return
        tracker.scrolled(ScrollMath.percentForPage(index, count))
        tracker.userActivity()
    }

    fun onUserActivity() = tracker.userActivity()

    fun onResumed() {
        resumed = true
        tracker.setActive(true)
        flushJob?.cancel()
        flushJob = viewModelScope.launch {
            while (isActive) {
                delay(FLUSH_INTERVAL_MS)
                tracker.flush()
            }
        }
    }

    fun onPaused() {
        resumed = false
        flushJob?.cancel()
        flushJob = null
        tracker.setActive(false)
        saveProgressNow()
    }

    private fun saveProgressNow() {
        val pending = tracker.drain() ?: return
        appScope.launch { tracker.write(pending) }
    }

    private suspend fun closeDocument() {
        val doc = document ?: return
        document = null
        bitmaps.evictAll()
        withContext(renderDispatcher) { doc.close() }
    }

    override fun onCleared() {
        tracker.setActive(false)
        saveProgressNow()
        val doc = document
        document = null
        bitmaps.evictAll()
        // Closing waits for a render in progress, so it must not happen on the main thread.
        if (doc != null) appScope.launch(renderDispatcher) { doc.close() }
    }

    companion object {
        /** Inside cacheDir/shared/, which the app's FileProvider may hand to other apps. */
        const val CACHE_DIR = "shared/reader-pdf"
        private const val FLUSH_INTERVAL_MS = 60_000L

        private fun cacheKilobytes(): Int {
            val sixth = Runtime.getRuntime().maxMemory() / 6 / 1024
            return sixth.coerceIn(24L * 1024, 96L * 1024).toInt()
        }
    }
}
