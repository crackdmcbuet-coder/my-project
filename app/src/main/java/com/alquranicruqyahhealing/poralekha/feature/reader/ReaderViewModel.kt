package com.alquranicruqyahhealing.poralekha.feature.reader

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.SystemClock
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import java.io.IOException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/** The study page on screen and what the app knows about it. [url] is blank when there is none. */
data class PageUi(
    val url: String = "",
    val title: String = "",
    val sectionTitle: String = "",
    val bookmarked: Boolean = false,
    val done: Boolean = false,
    val download: DownloadInfo? = null,
) {
    val isPage: Boolean get() = url.isNotEmpty()
}

/** One-off things the screen has to do. */
sealed interface ReaderEvent {
    data class OpenPdf(val url: String, val title: String) : ReaderEvent
    data class OpenSystem(val url: String) : ReaderEvent
    data class OpenInBrowser(val url: String) : ReaderEvent
    data object ExitToLibrary : ReaderEvent
    data class Message(val text: String, val action: Action? = null) : ReaderEvent

    enum class Action(val label: String) { DOWNLOADS("ডাউনলোড"), EXAM_HISTORY("দেখো") }
}

/** Reasons the reader has nothing to show at all. */
sealed interface ReaderProblem {
    data class Unsupported(val url: String) : ReaderProblem
    data class Crashed(val url: String) : ReaderProblem
    data object NoWebView : ReaderProblem
}

class FileChooserRequest(val intent: Intent, internal val callback: ValueCallback<Array<Uri>>)

/** True while the device has a network that claims internet access. */
fun connectivityFlow(context: Context): Flow<Boolean> = callbackFlow {
    val manager = context.applicationContext.getSystemService(ConnectivityManager::class.java)
    fun online(): Boolean = runCatching {
        manager?.activeNetwork?.let(manager::getNetworkCapabilities)
            ?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true
    }.getOrDefault(true)
    trySend(online())
    val callback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) {
            trySend(true)
        }

        override fun onLost(network: Network) {
            trySend(false)
        }
    }
    val registered = manager != null && runCatching { manager.registerDefaultNetworkCallback(callback) }.isSuccess
    awaitClose { if (registered) runCatching { manager?.unregisterNetworkCallback(callback) } }
}.distinctUntilChanged()

/**
 * State and behaviour of the reader. It owns the WebViews (see [ReaderSession]) so a page — and
 * a test in progress — survives recomposition, rotation and a detour to the note editor; they
 * are destroyed when the screen is popped ([onCleared]).
 *
 * Two sessions at most: the site page, and on top of it an in-app browser for links that leave
 * the site. Closing the browser shows the untouched site page again.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class ReaderViewModel(
    context: Context,
    private val study: StudyRepository,
    private val settings: SettingsRepository,
    private val offline: OfflineManager,
    private val catalog: CatalogRepository,
    private val appScope: CoroutineScope,
    private val monotonic: () -> Long = SystemClock::elapsedRealtime,
) : ViewModel(), ReaderSession.Host {
    private val appContext = context.applicationContext
    private val density = appContext.resources.displayMetrics.density

    private val _site = MutableStateFlow<ReaderSession?>(null)
    val site: StateFlow<ReaderSession?> = _site.asStateFlow()

    private val _external = MutableStateFlow<ReaderSession?>(null)
    val external: StateFlow<ReaderSession?> = _external.asStateFlow()

    private val _problem = MutableStateFlow<ReaderProblem?>(null)
    val problem: StateFlow<ReaderProblem?> = _problem.asStateFlow()

    private val _chromeVisible = MutableStateFlow(true)
    val chromeVisible: StateFlow<Boolean> = _chromeVisible.asStateFlow()

    private val _jsDialog = MutableStateFlow<JsDialogRequest?>(null)
    val jsDialog: StateFlow<JsDialogRequest?> = _jsDialog.asStateFlow()

    private val _fileChooser = MutableStateFlow<FileChooserRequest?>(null)
    val fileChooser: StateFlow<FileChooserRequest?> = _fileChooser.asStateFlow()

    private val _events = Channel<ReaderEvent>(Channel.BUFFERED)
    val events: Flow<ReaderEvent> = _events.receiveAsFlow()

    val online: StateFlow<Boolean> =
        connectivityFlow(appContext).stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val textZoom: StateFlow<Int> =
        settings.readerTextZoom.stateIn(viewModelScope, SharingStarted.Eagerly, SettingsRepository.DEFAULTS.readerTextZoom)

    val keepScreenOn: StateFlow<Boolean> =
        settings.keepScreenOn.stateIn(viewModelScope, SharingStarted.Eagerly, false)

    private val tracker = StudyTracker(study, catalog::pageByUrl, monotonic)
    private val trackerLock = Mutex()
    private val currentPage = MutableStateFlow<StudyTracker.Page?>(null)

    val page: StateFlow<PageUi> = currentPage.flatMapLatest { current ->
        if (current == null) {
            flowOf(PageUi())
        } else {
            combine(study.isBookmarked(current.url), study.pageState(current.url), offline.observe(current.url)) { marked, state, download ->
                PageUi(
                    url = current.url,
                    title = current.title,
                    sectionTitle = state?.sectionTitle.orEmpty(),
                    bookmarked = marked,
                    done = state?.done == true,
                    download = download,
                )
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PageUi())

    /** Title the caller gave for the first page; shown until the page reports its own. */
    var initialTitle: String = ""
        private set

    private val chrome = ChromeCollapse(thresholdPx = (24 * density).toInt().coerceAtLeast(1))
    private val pullThresholdPx = PULL_THRESHOLD_DP * density
    private val recordedSubmissions = HashSet<String>()
    private var openedUrl: String? = null
    private var openedRequest = 0L
    private var theme: PageTheme? = null
    private var backgroundArgb: Int? = null
    private var resumed = false
    private var uiAttached = false
    private var flushJob: Job? = null
    private var pendingRestore: Pair<String, Int>? = null

    init {
        viewModelScope.launch { online.collect { value -> sessions().forEach { it.setOnline(value) } } }
        viewModelScope.launch { textZoom.collect { value -> sessions().forEach { it.setTextZoom(value) } } }
    }

    private fun sessions(): List<ReaderSession> = listOfNotNull(_site.value, _external.value)

    /** The session the student is looking at. */
    private fun top(): ReaderSession? = _external.value ?: _site.value

    // region opening pages

    /**
     * Shows [url]. A no-op when it is what this reader was already asked for (recomposition);
     * a new [request] number is a new wish for it, made after the student may have moved on to
     * other pages. [resumeUrl] is the site page on screen before the process was killed.
     */
    fun open(url: String, title: String, resumeUrl: String? = null, request: Long = 0L) {
        if (url == openedUrl && request == openedRequest) return
        openedUrl = url
        openedRequest = request
        initialTitle = title
        _problem.value = null
        when (val target = LinkPolicy.classify(url)) {
            is LinkTarget.Site -> {
                closeExternal()
                val resume = resumeUrl?.let(LinkPolicy::classify) as? LinkTarget.Site
                // Loading the page on screen again would throw away a test in progress.
                if (resume != null || !isShowing(target.url)) loadSite(resume?.url ?: target.url) else showChrome()
            }
            is LinkTarget.SiteHome -> {
                closeExternal()
                loadSite(target.url)
            }
            is LinkTarget.External -> openExternal(target.url)
            else -> _problem.value = ReaderProblem.Unsupported(url)
        }
    }

    /** True when [url] is the healthy site page on screen, at no other place than asked for. */
    private fun isShowing(url: String): Boolean {
        val shown = _site.value?.state?.value ?: return false
        return shown.error == null && !LinkPolicy.hasFragment(url) && LinkPolicy.sameDocument(shown.url, url)
    }

    private fun newSession(isSite: Boolean): ReaderSession? {
        val session = try {
            ReaderSession(appContext, isSite, this, if (isSite) offline else null)
        } catch (_: Throwable) {
            // No WebView implementation on the device (disabled or being updated).
            _problem.value = ReaderProblem.NoWebView
            return null
        }
        session.setOnline(online.value)
        session.setTextZoom(textZoom.value)
        theme?.let(session::setTheme)
        backgroundArgb?.let(session::setBackgroundColor)
        if (resumed) session.resume()
        return session
    }

    private fun loadSite(url: String) {
        val session = _site.value ?: newSession(isSite = true)?.also { _site.value = it } ?: return
        _problem.value = null
        showChrome()
        session.load(url)
    }

    private fun openExternal(url: String) {
        val session = _external.value ?: newSession(isSite = false)?.also { _external.value = it } ?: return
        showChrome()
        session.load(url)
        updateActive()
    }

    /** Closes the in-app browser; the site page underneath is exactly as it was left. */
    fun closeExternal() {
        val session = _external.value ?: return
        _external.value = null
        session.destroy()
        showChrome()
        updateActive()
    }

    /** After a crash of the page's renderer: start again with a fresh WebView. */
    fun reopenAfterCrash() {
        val crashed = _problem.value as? ReaderProblem.Crashed ?: return
        _problem.value = null
        when (val target = LinkPolicy.classify(crashed.url)) {
            is LinkTarget.Site -> loadSite(target.url)
            is LinkTarget.SiteHome -> loadSite(target.url)
            else -> openedUrl?.let { url -> openedUrl = null; open(url, initialTitle, request = openedRequest) }
        }
    }

    // endregion
    // region commands from the screen

    fun setTheme(theme: PageTheme, backgroundArgb: Int) {
        this.theme = theme
        this.backgroundArgb = backgroundArgb
        sessions().forEach {
            it.setTheme(theme)
            it.setBackgroundColor(backgroundArgb)
        }
    }

    /** Back inside the reader: browser history first, then the in-app browser itself. False = leave. */
    fun goBack(): Boolean {
        val browser = _external.value
        if (browser != null) {
            if (browser.goBack()) return true
            if (_site.value == null) return false
            closeExternal()
            return true
        }
        return _site.value?.goBack() == true
    }

    fun reload() {
        showChrome()
        top()?.reload()
    }

    fun find(query: String) = top()?.find(query)
    fun findNext(forward: Boolean) = top()?.findNext(forward)
    fun closeFind() = sessions().forEach { it.clearFind() }

    /** Live preview while the slider moves; [saveTextZoom] stores it. */
    fun previewTextZoom(percent: Int) = sessions().forEach { it.setTextZoom(percent) }

    fun saveTextZoom(percent: Int) {
        saveSetting { settings.setReaderTextZoom(percent) }
    }

    fun setKeepScreenOn(enabled: Boolean) {
        saveSetting { settings.setKeepScreenOn(enabled) }
    }

    /** A full or failing disk must not crash the reader over a preference. */
    private fun saveSetting(write: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                write()
            } catch (_: IOException) {
                message("সেভ করা গেল না। আবার চেষ্টা করো।")
            }
        }
    }

    fun showChrome() {
        _chromeVisible.value = chrome.reset(SystemClock.uptimeMillis())
    }

    fun toggleBookmark() {
        val current = currentPage.value ?: return
        viewModelScope.launch {
            val marked = study.toggleBookmark(current.url, title = titleForStorage(current))
            message(if (marked) "বুকমার্কে রাখা হয়েছে" else "বুকমার্ক থেকে সরানো হয়েছে")
        }
    }

    fun toggleDone() {
        val current = currentPage.value ?: return
        val done = !page.value.done
        viewModelScope.launch {
            study.setDone(current.url, done, title = titleForStorage(current))
            message(if (done) "সম্পন্ন হিসেবে চিহ্নিত হয়েছে" else "সম্পন্ন চিহ্ন তুলে নেওয়া হয়েছে")
        }
    }

    /** Saves the page for offline reading, or removes / cancels the saved copy. */
    fun toggleOffline() {
        val current = currentPage.value ?: return
        val download = page.value.download
        viewModelScope.launch {
            when (download?.status) {
                null, DownloadStatus.FAILED -> {
                    offline.enqueue(current.url, current.title.ifBlank { current.url })
                    message("অফলাইনে সেভ করার তালিকায় যোগ হয়েছে", ReaderEvent.Action.DOWNLOADS)
                }
                DownloadStatus.QUEUED, DownloadStatus.RUNNING -> {
                    offline.remove(current.url)
                    message("সেভ করা বাতিল হয়েছে")
                }
                DownloadStatus.DONE -> {
                    offline.remove(current.url)
                    message("অফলাইন কপি মুছে ফেলা হয়েছে")
                }
            }
        }
    }

    /** Catalog pages keep their catalog name in the database; other pages use their own title. */
    private fun titleForStorage(current: StudyTracker.Page): String =
        if (catalog.pageByUrl(current.url) != null) "" else current.title

    private fun message(text: String, action: ReaderEvent.Action? = null) {
        _events.trySend(ReaderEvent.Message(text, action))
    }

    // endregion
    // region lifecycle

    /** The screen is composed: dialogs and file pickers can be shown. */
    fun onUiAttached() {
        uiAttached = true
    }

    fun onUiDetached() {
        uiAttached = false
        _jsDialog.value?.cancel()
        _jsDialog.value = null
        answerFileChooser(null)
    }

    fun onResumed() {
        resumed = true
        sessions().forEach { it.resume() }
        updateActive()
        flushJob?.cancel()
        flushJob = viewModelScope.launch {
            while (isActive) {
                delay(FLUSH_INTERVAL_MS)
                trackerLock.withLock { tracker.flush() }
            }
        }
    }

    fun onPaused() {
        resumed = false
        flushJob?.cancel()
        flushJob = null
        updateActive()
        saveProgressNow()
        sessions().forEach { it.pause() }
    }

    /** Time only counts while the site page is really in front of the student. */
    private fun updateActive() {
        tracker.setActive(resumed && _external.value == null && _site.value != null)
    }

    /** Writes pending time and scroll position in the app scope, so leaving cannot cancel it. */
    private fun saveProgressNow() {
        val pending = tracker.drain() ?: return
        appScope.launch { tracker.write(pending) }
    }

    override fun onCleared() {
        tracker.setActive(false)
        saveProgressNow()
        _jsDialog.value?.cancel()
        answerFileChooser(null)
        sessions().forEach { it.destroy() }
        _site.value = null
        _external.value = null
    }

    // endregion
    // region ReaderSession.Host

    override fun onNavigate(session: ReaderSession, url: String, isMainFrame: Boolean, hasGesture: Boolean): Boolean {
        val target = LinkPolicy.classify(url)
        // Frames inside a page only get here with non-web schemes: never launch apps for them.
        if (!isMainFrame) return target !is LinkTarget.Internal
        return when (target) {
            is LinkTarget.Site -> when {
                session.isSite -> if (target.url != url) { session.load(target.url); true } else false
                else -> { closeExternal(); loadSite(target.url); true }
            }
            is LinkTarget.SiteHome -> { _events.trySend(ReaderEvent.ExitToLibrary); true }
            is LinkTarget.Pdf -> { _events.trySend(ReaderEvent.OpenPdf(target.url, "")); true }
            is LinkTarget.External -> when {
                session.isSite -> { openExternal(target.url); true }
                target.url != url -> { session.load(target.url); true }
                else -> false
            }
            is LinkTarget.System -> {
                // Pages of the site are trusted; anything else needs a real tap to leave the app.
                if (session.isSite || hasGesture) _events.trySend(ReaderEvent.OpenSystem(target.url))
                true
            }
            LinkTarget.Internal -> false
            LinkTarget.Blocked -> true
        }
    }

    override fun onPageReady(session: ReaderSession, url: String, httpStatus: Int?) {
        if (session !== _site.value) return
        val isPage = LinkPolicy.isStudyPage(url) && (httpStatus == null || httpStatus < 400)
        val title = session.state.value.title
        viewModelScope.launch {
            trackerLock.withLock {
                if (!isPage) {
                    tracker.pageClosed()
                } else if (tracker.pageOpened(url, title)) {
                    val opened = tracker.page
                    val saved = study.pageState(url).first()?.scrollPercent ?: 0
                    pendingRestore = if (opened != null && !opened.practice && !LinkPolicy.hasFragment(url) && ScrollMath.shouldRestore(saved)) {
                        opened.url to saved
                    } else {
                        null
                    }
                }
                currentPage.value = tracker.page
            }
            updateActive()
            if (!session.state.value.loading) restoreScroll(session)
        }
    }

    override fun onPageFinished(session: ReaderSession, url: String) {
        if (session === _site.value) restoreScroll(session)
    }

    /** Jumps back to where the student stopped reading this page, once per visit. */
    private fun restoreScroll(session: ReaderSession) {
        val (url, percent) = pendingRestore ?: return
        if (currentPage.value?.url != url) return
        pendingRestore = null
        if (session.webView.scrollY <= 0) session.evaluate(ReaderScripts.restoreScrollScript(percent))
    }

    override fun onPageFailed(session: ReaderSession) {
        showChrome()
        if (session !== _site.value) return
        viewModelScope.launch {
            trackerLock.withLock {
                tracker.pageClosed()
                currentPage.value = null
            }
        }
    }

    override fun onDownload(session: ReaderSession, url: String, mimeType: String?) {
        val scheme = LinkPolicy.schemeOf(url)
        when {
            scheme != "http" && scheme != "https" -> message("এই ফাইলটা অ্যাপের ভেতরে নামানো যায় না")
            mimeType.equals("application/pdf", ignoreCase = true) || SiteUrls.isPdf(url) ->
                _events.trySend(ReaderEvent.OpenPdf(LinkPolicy.toHttps(url), ""))
            else -> _events.trySend(ReaderEvent.OpenInBrowser(LinkPolicy.toHttps(url)))
        }
        // An in-app browser opened only for this download has nothing to show.
        if (session === _external.value && !session.hasContent && _site.value != null) closeExternal()
    }

    override fun onFileChooser(callback: ValueCallback<Array<Uri>>, params: WebChromeClient.FileChooserParams): Boolean {
        answerFileChooser(null)
        val intent = runCatching { params.createIntent() }.getOrNull()
        if (!uiAttached || intent == null) {
            callback.onReceiveValue(null)
            return true
        }
        _fileChooser.value = FileChooserRequest(intent, callback)
        return true
    }

    /** Hands the picked files (or null for "nothing") to the page; every request gets an answer. */
    fun answerFileChooser(uris: Array<Uri>?) {
        val request = _fileChooser.value ?: return
        _fileChooser.value = null
        request.callback.onReceiveValue(uris)
    }

    override fun onJsDialog(request: JsDialogRequest) {
        if (!uiAttached) {
            request.cancel()
            return
        }
        _jsDialog.value?.cancel()
        _jsDialog.value = request
    }

    fun answerJsDialog(request: JsDialogRequest, confirmed: Boolean, value: String = "") {
        if (confirmed) request.confirm(value) else request.cancel()
        if (_jsDialog.value === request) _jsDialog.value = null
    }

    override fun onBridgeMessage(session: ReaderSession, message: String) {
        if (session !== _site.value) return
        val url = session.webView.url ?: return
        if (!LinkPolicy.isStudyPage(url)) return
        val result = ExamResultParser.parse(message) ?: return
        if (!recordedSubmissions.add(result.submissionId)) return
        tracker.markPractice()
        currentPage.value = tracker.page
        val title = result.title.ifBlank { session.state.value.title }
        appScope.launch {
            study.recordExamAttempt(
                url = url,
                title = title,
                score = result.score,
                total = result.total,
                correct = result.correct,
                wrong = result.wrong,
                skipped = result.skipped,
                durationSeconds = result.durationSeconds,
                note = result.note,
            )
        }
        message(
            "ফলাফল সেভ হয়েছে: ${Bn.num(result.score, 2)}/${Bn.num(result.total, 0)}",
            ReaderEvent.Action.EXAM_HISTORY,
        )
    }

    override fun onScroll(session: ReaderSession, scrollY: Int, dy: Int) {
        if (session === top()) _chromeVisible.value = chrome.onScroll(scrollY, dy, SystemClock.uptimeMillis())
        if (session === _site.value && _external.value == null && !session.awaitingCommit) {
            tracker.scrolled(ScrollMath.percent(scrollY, session.webView.contentHeightPx, session.webView.height))
        }
    }

    override fun onUserTouch(session: ReaderSession) {
        if (session === _site.value) tracker.userActivity()
    }

    override fun onPullReleased(session: ReaderSession, distancePx: Float) {
        if (distancePx >= pullThresholdPx && session === top()) session.reload()
    }

    override fun onRenderProcessGone(session: ReaderSession) {
        val url = session.state.value.url
        if (session === _external.value) {
            closeExternal()
            if (_site.value == null) _problem.value = ReaderProblem.Crashed(url)
            return
        }
        _site.value = null
        session.destroy()
        _problem.value = ReaderProblem.Crashed(url)
        viewModelScope.launch {
            trackerLock.withLock {
                tracker.pageClosed()
                currentPage.value = null
            }
        }
    }

    // endregion

    companion object {
        const val PULL_THRESHOLD_DP = 72f
        private const val FLUSH_INTERVAL_MS = 60_000L
    }
}
