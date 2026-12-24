package com.alquranicruqyahhealing.poralekha.feature.offline

import android.content.Context
import android.os.Looper
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttpException
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineResource
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import java.io.ByteArrayInputStream
import java.io.File
import java.io.FileInputStream
import java.io.IOException
import java.io.InputStream
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.async
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient

/** How far a running download is: files finished of the files found so far. */
internal data class DownloadProgress(val done: Int, val total: Int)

/** What became of one run of a page download. */
internal enum class RunOutcome {
    /** Saved completely. */
    DONE,

    /** A connection problem; worth another run later. */
    RETRY,

    /** Marked failed with a message for the student. */
    FAILED,

    /** The download was deleted (or is being handled elsewhere); nothing to do. */
    GONE,
}

/**
 * Offline copies of site pages.
 *
 * **Saving.** [enqueue] records the page as queued and hands it to WorkManager
 * ([WorkManagerScheduler]: one unique job per page, waiting for Wi-Fi when the student chose
 * so). The job calls [runDownload], which runs [PageDownloader] and keeps the `downloads` row up
 * to date. Files land in `filesDir/offline/<page hash>/` ([OfflineStore]).
 *
 * **Serving — the policy of [intercept].**
 * - Everything that is not a page's own HTML (images, fonts, stylesheets, scripts, PDFs) is
 *   treated as immutable: when a copy is stored it is always served, online or offline. This is
 *   what makes saved pages fast and free of data cost.
 * - A saved page's HTML is served from disk when the device is offline. When it is online the
 *   server is asked first with a conditional request (`If-None-Match`), which normally costs one
 *   tiny round trip and answers "not modified": the saved copy is served. If the page did change,
 *   the new HTML is served, replaces the saved copy, and whatever new files it needs are fetched
 *   in the background. If the server does not answer within a few seconds (patchy data, the
 *   Vercel checkpoint, any error) the saved copy is served, so a saved page always opens.
 *   The check is repeated at most every ten minutes per page.
 * - A page whose download was stopped by the Vercel checkpoint is the exception: while online its
 *   HTML is not served from disk but loaded live, because only a real page load in the WebView can
 *   pass the checkpoint. Offline, whatever was saved of it still opens.
 * - The files of a changed page are fetched in the background only when the Wi-Fi-only rule allows
 *   it; until they are all there the page is marked incomplete and every later check tries again.
 * - URLs are compared in the canonical form of [OfflineUrls.key], so `#fragments`, host case and
 *   `http://` versus `https://` make no difference.
 *
 * The lookup itself is one hash-map read plus one file-exists check; the database is never
 * touched on the WebView thread. The network round trip described above happens only when the
 * reader opens the returned stream, which it does on the WebView's background thread.
 */
class OfflineManagerImpl internal constructor(
    context: Context,
    database: AppDatabase,
    httpClient: OkHttpClient,
    private val siteHttp: SiteHttp,
    private val settings: SettingsRepository,
    private val appScope: CoroutineScope,
    private val clock: Clock,
    private val scheduler: DownloadScheduler,
    internal val network: NetworkMonitor,
    private val config: OfflineConfig,
    private val notifier: DownloadNotifier?,
) : OfflineManager {

    /** The constructor AppContainer calls. */
    constructor(
        context: Context,
        database: AppDatabase,
        httpClient: OkHttpClient,
        siteHttp: SiteHttp,
        settings: SettingsRepository,
        appScope: CoroutineScope,
        clock: Clock,
    ) : this(
        context, database, httpClient, siteHttp, settings, appScope, clock,
        WorkManagerScheduler(context), AndroidNetworkMonitor(context.applicationContext), OfflineConfig(),
        DownloadNotifier(context),
    )

    private val dao = database.downloadDao()
    private val store = OfflineStore(File(context.applicationContext.filesDir, ROOT_DIR), dao)

    /** Downloads may take long on a slow connection; only a stalled read (45 s) ends them early. */
    private val downloadClient = httpClient.newBuilder().callTimeout(20, TimeUnit.MINUTES).build()

    /** For the "has this page changed?" check while a page is being opened: give up quickly. */
    private val quickClient = httpClient.newBuilder()
        .connectTimeout(config.revalidateTimeoutMillis / 2, TimeUnit.MILLISECONDS)
        .readTimeout(config.revalidateTimeoutMillis, TimeUnit.MILLISECONDS)
        .callTimeout(config.revalidateTimeoutMillis, TimeUnit.MILLISECONDS)
        .build()

    private val downloader = PageDownloader(store, downloadClient, siteHttp, config, Semaphore(config.maxParallel))

    /** Pages downloading at the same time; the requests of all of them share `maxParallel`. */
    private val pageSlots = Semaphore(PAGES_AT_ONCE)

    /** Guards the `downloads` rows together with [active] and [removing]. */
    private val stateMutex = Mutex()
    private val active = HashMap<String, Job>()
    private val removing = HashSet<String>()
    private var removingAll = false

    private val _progress = MutableStateFlow<Map<String, DownloadProgress>>(emptyMap())

    /** Live progress of running downloads by page key (finer than the database rows). */
    internal val progress: StateFlow<Map<String, DownloadProgress>> = _progress.asStateFlow()

    /** Document key → time before which the server is not asked again. */
    private val nextCheckAt = ConcurrentHashMap<String, Long>()

    /** Document keys of unfinished downloads the checkpoint stopped: open these live when online. */
    private val needsLiveVisit: MutableSet<String> = ConcurrentHashMap.newKeySet()

    /** Connection failures per page key since it was queued. In memory: a new process starts afresh. */
    private val connectionFailures = ConcurrentHashMap<String, Int>()
    private val batchDone = AtomicInteger()
    private val batchFailed = AtomicInteger()

    private val loaded = CountDownLatch(1)
    private val loadJob: Job = appScope.launch(Dispatchers.IO) {
        try {
            runCatching { load() }
        } finally {
            loaded.countDown()
        }
    }

    init {
        // A changed Wi-Fi-only rule must reach the jobs that are already waiting.
        appScope.launch {
            settings.wifiOnlyDownloads.distinctUntilChanged().drop(1).collect { runCatching { rearm() } }
        }
    }

    /** Suspends until the index has been built from the database (a moment after app start). */
    internal suspend fun awaitLoaded() = loadJob.join()

    private suspend fun load() {
        val rows = dao.getAll()
        val pages = rows.map { it.url }
        store.load(pages).forEach { store.release(it) }
        store.sweep(pages)
        for (row in rows) {
            when (row.status) {
                // A "saved" row without its page (restored backup, cleared files) is not saved.
                DownloadStatus.DONE ->
                    if (documentOf(row.url) == null) dao.updateStatus(row.url, DownloadStatus.FAILED, clock.now(), MESSAGE_FILES_MISSING)
                DownloadStatus.RUNNING, DownloadStatus.QUEUED -> {
                    // RUNNING here means the process died mid-download; the job will run again.
                    if (row.status == DownloadStatus.RUNNING) dao.updateStatus(row.url, DownloadStatus.QUEUED, row.updatedAt, null)
                    schedule(row.url, replace = false)
                }
                DownloadStatus.FAILED -> if (row.error == MESSAGE_CHECKPOINT) requireLiveVisit(row.url)
            }
        }
    }

    private fun requireLiveVisit(pageKey: String) {
        OfflineUrls.key(pageKey)?.let { needsLiveVisit += it }
    }

    private fun documentOf(pageKey: String): StoredEntry? = OfflineUrls.key(pageKey)?.let(store::lookup)

    // --- Serving -----------------------------------------------------------------------------

    override fun intercept(url: String): OfflineResource? = try {
        // Right after a cold start the index may still be loading. Wait for it briefly (never on
        // the main thread) so that a saved page opened first thing is served.
        if (loaded.count > 0L && Looper.myLooper() != Looper.getMainLooper()) {
            loaded.await(LOAD_WAIT_MILLIS, TimeUnit.MILLISECONDS)
        }
        val entry = if (store.isEmpty) null else OfflineUrls.key(url)?.let(store::lookup)
        entry?.takeUnless(::mustLoadLive)?.let { OfflineResource(it.mimeType, it.charset) { open(it) } }
    } catch (_: Throwable) {
        null
    }

    private fun mustLoadLive(entry: StoredEntry): Boolean =
        entry.key in needsLiveVisit && isPageDocument(entry) && network.state.value.online

    /** Never throws: the caller is the WebView's request thread. */
    private fun open(entry: StoredEntry): InputStream {
        if (isPageDocument(entry)) {
            runCatching { revalidated(entry) }.getOrNull()?.let { return it }
        }
        return runCatching { FileInputStream(entry.file) }
            .recoverCatching { FileInputStream(checkNotNull(store.lookup(entry.key)).file) } // moved to another page meanwhile
            .getOrElse { ByteArrayInputStream(ByteArray(0)) }
    }

    private fun isPageDocument(entry: StoredEntry): Boolean =
        MimeTypes.isHtml(entry.mimeType) && OfflineUrls.key(entry.owner) == entry.key

    /**
     * Online check of a saved page (see the class comment). Blocking; returns the new HTML when
     * the page changed and could be fetched in time, else null ("serve the saved copy").
     */
    private fun revalidated(entry: StoredEntry): InputStream? {
        if (!network.state.value.online || Looper.myLooper() == Looper.getMainLooper()) return null
        val known = store.validators(entry.key) ?: return null
        val now = clock.now()
        if (now < (nextCheckAt[entry.key] ?: 0L)) return null
        nextCheckAt[entry.key] = now + config.revalidateRetryMillis

        val request = siteHttp.request(entry.key).newBuilder().apply {
            known.etag?.takeIf { it.isNotBlank() }?.let { header("If-None-Match", it) }
            known.lastModified?.takeIf { it.isNotBlank() }?.let { header("If-Modified-Since", it) }
        }.build()
        quickClient.newCall(request).execute().use { response ->
            if (response.code == 304) {
                nextCheckAt[entry.key] = now + config.revalidateIntervalMillis
                if (store.isIncomplete(entry.key)) refreshInBackground(entry.owner, refetchDocument = false)
                return null
            }
            if (SiteHttp.isBlockedStatus(response.code)) {
                noteBlocked(entry.owner)
                return null
            }
            val body = response.body
            if (!response.isSuccessful || body == null || !MimeTypes.isHtml(MimeTypes.resolve(response.header("Content-Type"), entry.key))) {
                return null
            }
            val temp = File(entry.file.parentFile, "${entry.file.name}.${System.nanoTime()}${OfflineStore.PART_SUFFIX}")
            val complete = try {
                copyLimited(body.byteStream(), temp, config.maxFileBytes, sniffCode = response.code)
            } catch (e: SiteBlockedException) {
                noteBlocked(entry.owner)
                return null
            } catch (e: IOException) {
                // The page changed but is too slow to fetch while the student waits.
                refreshInBackground(entry.owner, refetchDocument = true)
                return null
            }
            if (!complete || temp.length() == 0L) {
                temp.delete()
                return null
            }
            val stream = FileInputStream(temp) // stays readable after the file is moved into place
            val found = Validators(response.header("ETag"), response.header("Last-Modified"))
            nextCheckAt[entry.key] = now + config.revalidateIntervalMillis
            appScope.launch(Dispatchers.IO) {
                if (store.replace(entry.key, temp, found) == null) temp.delete()
                refreshInBackground(entry.owner, refetchDocument = false).join()
            }
            return stream
        }
    }

    /** The checkpoint answered for a page being opened. A fully saved page just keeps working. */
    private fun noteBlocked(pageKey: String) {
        appScope.launch {
            val row = runCatching { dao.get(pageKey) }.getOrNull() ?: return@launch
            if (row.status != DownloadStatus.DONE) requireLiveVisit(pageKey)
        }
    }

    /**
     * Brings a saved page up to date outside the download queue: fetches what its (new) HTML
     * needs and is not stored yet. The page stays readable throughout and keeps its status.
     * Does nothing when the student allowed Wi-Fi alone and there is none: the page is then still
     * marked incomplete, or still has its old validators, and a later check comes back here.
     */
    private fun refreshInBackground(pageKey: String, refetchDocument: Boolean): Job = appScope.launch {
        if (!network.state.value.unmetered && settings.current().wifiOnlyDownloads) return@launch
        supervisorScope {
            val task = async(start = CoroutineStart.LAZY) { downloader.download(pageKey, refetchDocument) }
            if (!admit(pageKey, task) { true }) {
                task.cancel()
                return@supervisorScope
            }
            try {
                task.await()
                val (bytes, files) = store.footprint(pageKey)
                dao.updateProgress(pageKey, bytes, files, clock.now())
            } catch (_: Throwable) {
                // Best effort: the saved copy is still there and the next open tries again.
            } finally {
                withContext(NonCancellable) { release(pageKey, task) }
            }
        }
    }

    // --- Observing ---------------------------------------------------------------------------

    override fun observe(url: String): Flow<DownloadInfo?> =
        dao.observe(OfflineUrls.pageKey(url)).map { it?.toInfo() }.distinctUntilChanged()

    override fun observeAll(): Flow<List<DownloadInfo>> = dao.observeAll().map { rows -> rows.map { it.toInfo() } }

    override suspend fun totalBytes(): Long {
        awaitLoaded()
        return store.totalBytes()
    }

    private fun DownloadEntity.toInfo() = DownloadInfo(url, title, status, bytes, fileCount, updatedAt, error)

    // --- Queueing ----------------------------------------------------------------------------

    override suspend fun enqueue(url: String, title: String) {
        val key = OfflineUrls.pageKey(url)
        if (OfflineUrls.parse(key) == null || !config.acceptsPage(key)) return
        // The row and its job belong together: leaving the screen must not drop the job.
        withContext(NonCancellable) { queue(key, title) }
    }

    private suspend fun queue(key: String, title: String) {
        awaitLoaded()
        val wanted = stateMutex.withLock {
            val existing = dao.get(key)
            when (existing?.status) {
                DownloadStatus.DONE -> false
                DownloadStatus.QUEUED, DownloadStatus.RUNNING -> true // only make sure its job still exists
                DownloadStatus.FAILED, null -> {
                    connectionFailures.remove(key)
                    val now = clock.now()
                    dao.upsert(
                        DownloadEntity(
                            url = key,
                            title = title.trim().ifEmpty { existing?.title.orEmpty() },
                            status = DownloadStatus.QUEUED,
                            bytes = existing?.bytes ?: 0L,
                            fileCount = existing?.fileCount ?: 0,
                            createdAt = existing?.createdAt ?: now,
                            updatedAt = now,
                        ),
                    )
                    true
                }
            }
        }
        if (wanted) schedule(key, replace = false)
    }

    private suspend fun schedule(pageKey: String, replace: Boolean) {
        val wifiOnly = settings.current().wifiOnlyDownloads
        if (!scheduler.schedule(pageKey, wifiOnly, replace)) {
            dao.updateStatus(pageKey, DownloadStatus.FAILED, clock.now(), MESSAGE_FAILED)
        }
    }

    /** Restarts every waiting or running job so it picks up the current Wi-Fi-only rule. */
    private suspend fun rearm() {
        awaitLoaded()
        val waiting = dao.byStatus(DownloadStatus.QUEUED) + dao.byStatus(DownloadStatus.RUNNING)
        waiting.forEach { schedule(it.url, replace = true) }
    }

    override suspend fun remove(url: String) {
        val key = OfflineUrls.pageKey(url)
        awaitLoaded()
        scheduler.cancel(key)
        withContext(NonCancellable) {
            val job = stateMutex.withLock {
                dao.delete(key)
                removing += key
                active.remove(key)
            }
            try {
                job?.cancelAndJoin()
                store.release(key)
            } finally {
                stateMutex.withLock { removing -= key }
                forget(key)
            }
        }
    }

    override suspend fun removeAll() {
        awaitLoaded()
        scheduler.cancelAll()
        withContext(NonCancellable) {
            val jobs = stateMutex.withLock {
                dao.deleteAll()
                removingAll = true
                active.values.toList().also { active.clear() }
            }
            try {
                jobs.forEach { it.cancelAndJoin() }
                store.clear()
            } finally {
                stateMutex.withLock { removingAll = false }
                _progress.value = emptyMap()
                nextCheckAt.clear()
                needsLiveVisit.clear()
                connectionFailures.clear()
                batchDone.set(0)
                batchFailed.set(0)
                notifier?.cancel()
            }
        }
    }

    private fun forget(pageKey: String) {
        _progress.update { it - pageKey }
        connectionFailures.remove(pageKey)
        OfflineUrls.key(pageKey)?.let {
            nextCheckAt.remove(it)
            needsLiveVisit.remove(it)
        }
    }

    // --- Downloading -------------------------------------------------------------------------

    /**
     * Registers [task] as the one job working on [pageKey], provided the page still has a row
     * that satisfies [accept] and is neither busy nor being deleted.
     */
    private suspend fun admit(pageKey: String, task: Job, accept: suspend (DownloadEntity) -> Boolean): Boolean =
        stateMutex.withLock {
            val row = dao.get(pageKey)
            val free = row != null && !removingAll && pageKey !in removing && pageKey !in active
            (free && accept(row!!)).also { if (it) active[pageKey] = task }
        }

    private suspend fun release(pageKey: String, task: Job) {
        stateMutex.withLock { if (active[pageKey] === task) active.remove(pageKey) }
    }

    /**
     * One run of the queued page [url] for [DownloadWorker]. The first [MAX_RETRIES] connection
     * failures end as [RunOutcome.RETRY]. They are counted here and not taken from WorkManager's
     * attempt count, which also grows when the system stops a job that lost its Wi-Fi, ran into
     * the time limit or was only waiting for its turn.
     */
    internal suspend fun runQueued(url: String): RunOutcome = run(url) { failures -> failures > MAX_RETRIES }

    /**
     * Downloads the queued page [url] now and records the result.
     * @param finalAttempt false lets a connection failure end as [RunOutcome.RETRY] (the page
     * stays queued) instead of marking the page failed
     */
    internal suspend fun runDownload(url: String, finalAttempt: Boolean = true): RunOutcome = run(url) { finalAttempt }

    /** @param giveUp decides, from the connection failures so far, whether the page is marked failed */
    private suspend fun run(url: String, giveUp: (failures: Int) -> Boolean): RunOutcome {
        val key = OfflineUrls.pageKey(url)
        awaitLoaded()
        return pageSlots.withPermit {
            supervisorScope {
                val task: Deferred<PageDownloader.Summary> = async(start = CoroutineStart.LAZY) {
                    downloader.download(key) { done, total -> _progress.update { it + (key to DownloadProgress(done, total)) } }
                }
                var title = ""
                val admitted = admit(key, task) { row ->
                    title = row.title
                    (row.status != DownloadStatus.DONE).also { if (it) dao.updateStatus(key, DownloadStatus.RUNNING, clock.now(), null) }
                }
                if (!admitted) {
                    task.cancel()
                    val row = dao.get(key)
                    return@supervisorScope when {
                        row == null -> RunOutcome.GONE
                        row.status == DownloadStatus.DONE -> RunOutcome.DONE
                        else -> RunOutcome.RETRY // busy (being refreshed or deleted): come back later
                    }
                }
                announce(title)
                val ticker = launch { saveProgressPeriodically(key) }
                try {
                    val summary = task.await()
                    finish(key, summary)
                } catch (e: CancellationException) {
                    withContext(NonCancellable) {
                        // Stopped by the system (Wi-Fi lost, time limit): wait in the queue again.
                        // After a delete there is no row left and this changes nothing.
                        dao.moveStatus(key, DownloadStatus.RUNNING, DownloadStatus.QUEUED, clock.now())
                        if (stateMutex.withLock { active.size <= 1 }) notifier?.cancel()
                    }
                    if (currentCoroutineContext().isActive) RunOutcome.GONE else throw e
                } catch (e: Throwable) {
                    fail(key, e, giveUp)
                } finally {
                    ticker.cancel()
                    withContext(NonCancellable) {
                        release(key, task)
                        _progress.update { it - key }
                    }
                }
            }.also { outcome -> if (outcome == RunOutcome.DONE || outcome == RunOutcome.FAILED) announce(null) }
        }
    }

    private suspend fun saveProgressPeriodically(pageKey: String) {
        while (currentCoroutineContext().isActive) {
            delay(PROGRESS_SAVE_MILLIS)
            val (bytes, files) = store.footprint(pageKey)
            dao.updateProgress(pageKey, bytes, files, clock.now())
        }
    }

    private suspend fun finish(pageKey: String, summary: PageDownloader.Summary): RunOutcome {
        val (bytes, files) = store.footprint(pageKey)
        val saved = stateMutex.withLock {
            val row = dao.get(pageKey) ?: return@withLock false
            dao.upsert(
                row.copy(
                    title = row.title.ifBlank { summary.title },
                    status = DownloadStatus.DONE,
                    bytes = bytes,
                    fileCount = files,
                    updatedAt = clock.now(),
                    error = null,
                ),
            )
            true
        }
        if (!saved) return RunOutcome.GONE
        connectionFailures.remove(pageKey)
        OfflineUrls.key(pageKey)?.let { needsLiveVisit.remove(it) }
        batchDone.incrementAndGet()
        return RunOutcome.DONE
    }

    private suspend fun fail(pageKey: String, error: Throwable, giveUp: (failures: Int) -> Boolean): RunOutcome {
        val message = when (error) {
            is SiteBlockedException -> MESSAGE_CHECKPOINT
            is PageTooLargeException -> MESSAGE_TOO_LARGE
            is NoSpaceException -> MESSAGE_NO_SPACE
            is SiteHttpException -> if (error.code < 500) MESSAGE_NOT_FOUND else null
            is IOException -> null
            is OutOfMemoryError -> MESSAGE_TOO_LARGE
            else -> MESSAGE_FAILED
        }
        val (bytes, files) = store.footprint(pageKey)
        dao.updateProgress(pageKey, bytes, files, clock.now())
        if (message == null && !giveUp(connectionFailures.merge(pageKey, 1, Int::plus) ?: 1)) {
            dao.updateStatus(pageKey, DownloadStatus.QUEUED, clock.now(), null)
            return RunOutcome.RETRY
        }
        if (dao.updateStatus(pageKey, DownloadStatus.FAILED, clock.now(), message ?: MESSAGE_NETWORK) == 0) return RunOutcome.GONE
        connectionFailures.remove(pageKey)
        if (error is SiteBlockedException) requireLiveVisit(pageKey)
        batchFailed.incrementAndGet()
        return RunOutcome.FAILED
    }

    /** Updates the notification: progress while pages are waiting, a summary once the queue is empty. */
    private suspend fun announce(currentTitle: String?) {
        val notifier = notifier ?: return
        val waiting = dao.countByStatus(listOf(DownloadStatus.QUEUED, DownloadStatus.RUNNING))
        if (waiting > 0) {
            val done = batchDone.get()
            notifier.progress(done, done + batchFailed.get() + waiting, currentTitle)
        } else {
            notifier.finished(batchDone.getAndSet(0), batchFailed.getAndSet(0))
        }
    }

    companion object {
        internal const val ROOT_DIR = "offline"
        private const val PAGES_AT_ONCE = 2

        /** Runs repeated after a connection failure (WorkManager waits 30 s, then 60 s) before giving up. */
        internal const val MAX_RETRIES = 2
        private const val LOAD_WAIT_MILLIS = 1_500L
        private const val PROGRESS_SAVE_MILLIS = 1_000L

        internal const val MESSAGE_CHECKPOINT =
            "সাইটের নিরাপত্তা যাচাই বাকি আছে। পেজটা একবার অ্যাপে খুলে তারপর আবার চেষ্টা করো।"
        internal const val MESSAGE_NETWORK = "নেট সংযোগে সমস্যা হয়েছে। সংযোগ ঠিক হলে আবার চেষ্টা করো।"
        internal const val MESSAGE_NOT_FOUND = "পেজটা সাইটে পাওয়া যায়নি।"
        internal const val MESSAGE_TOO_LARGE = "পেজটা অফলাইনে রাখার জন্য অনেক বড়।"
        internal const val MESSAGE_NO_SPACE = "ফোনে যথেষ্ট জায়গা নেই। কিছু জায়গা খালি করে আবার চেষ্টা করো।"
        internal const val MESSAGE_FILES_MISSING = "সেভ করা ফাইল পাওয়া যাচ্ছে না। আবার নামাও।"
        internal const val MESSAGE_FAILED = "সেভ করা যায়নি। আবার চেষ্টা করো।"
    }
}
