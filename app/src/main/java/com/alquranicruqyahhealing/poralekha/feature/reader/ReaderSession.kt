package com.alquranicruqyahhealing.poralekha.feature.reader

import android.annotation.SuppressLint
import android.content.Context
import android.content.MutableContextWrapper
import android.graphics.Bitmap
import android.net.Uri
import android.net.http.SslError
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.View
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.GeolocationPermissions
import android.webkit.JavascriptInterface
import android.webkit.JsPromptResult
import android.webkit.JsResult
import android.webkit.PermissionRequest
import android.webkit.RenderProcessGoneDetail
import android.webkit.SslErrorHandler
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.webkit.ScriptHandler
import androidx.webkit.WebSettingsCompat
import androidx.webkit.WebViewCompat
import androidx.webkit.WebViewFeature
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

/** Why a page could not be shown. */
data class PageError(val kind: Kind, val url: String, val detail: String = "") {
    enum class Kind { NETWORK, SSL, CRASHED }
}

data class FindResult(val active: Int, val total: Int, val done: Boolean)

/** What one WebView of the reader is showing right now. */
data class SessionState(
    /** URL of the main frame. */
    val url: String = "",
    /** The document's own title; blank until known (never the checkpoint's title). */
    val title: String = "",
    val loading: Boolean = false,
    /** 0..100 while [loading]. */
    val progress: Int = 0,
    val canGoBack: Boolean = false,
    val error: PageError? = null,
    /** The Vercel security checkpoint is on screen and solving itself. */
    val checkpoint: Boolean = false,
    /** Something has been painted in this WebView (false while the very first page is on its way). */
    val painted: Boolean = false,
    val find: FindResult? = null,
)

/** A JavaScript alert / confirm / prompt waiting for the student's answer. */
class JsDialogRequest(
    val kind: Kind,
    val message: String,
    val defaultValue: String,
    private val result: JsResult,
) {
    enum class Kind { ALERT, CONFIRM, PROMPT }

    private var answered = false

    fun confirm(value: String = "") {
        if (answered) return
        answered = true
        if (result is JsPromptResult) result.confirm(value) else result.confirm()
    }

    fun cancel() {
        if (answered) return
        answered = true
        result.cancel()
    }
}

/**
 * One WebView of the reader plus everything wired to it. There are two kinds:
 *
 * - the **site** session shows pages of the study site. Its main frame never leaves the site
 *   (every other navigation is handed to [Host.onNavigate]); it serves saved pages through
 *   [OfflineManager.intercept], gets the injected script and is the only place the JavaScript
 *   bridge exists;
 * - the **external** session is a plain sandboxed browser for other web pages: no bridge, no
 *   injected script, no offline interception.
 *
 * The WebView is created with a [MutableContextWrapper] around the application context and
 * borrows the activity only while it is attached to the screen, so a session can outlive the
 * composition (it lives in the screen's ViewModel) without leaking the activity.
 * Main thread only, except where noted.
 */
@SuppressLint("SetJavaScriptEnabled")
class ReaderSession(
    appContext: Context,
    val isSite: Boolean,
    private val host: Host,
    private val offline: OfflineManager?,
) {
    interface Host {
        /** A navigation is about to happen. Return true when it was handled (WebView must not load it). */
        fun onNavigate(session: ReaderSession, url: String, isMainFrame: Boolean, hasGesture: Boolean): Boolean

        /** A real page (not the checkpoint, not an error page) is on screen. */
        fun onPageReady(session: ReaderSession, url: String, httpStatus: Int?)

        fun onPageFinished(session: ReaderSession, url: String)
        fun onPageFailed(session: ReaderSession)
        fun onDownload(session: ReaderSession, url: String, mimeType: String?)
        fun onFileChooser(callback: ValueCallback<Array<Uri>>, params: WebChromeClient.FileChooserParams): Boolean
        fun onJsDialog(request: JsDialogRequest)
        fun onBridgeMessage(session: ReaderSession, message: String)
        fun onScroll(session: ReaderSession, scrollY: Int, dy: Int)
        fun onUserTouch(session: ReaderSession)
        fun onPullReleased(session: ReaderSession, distancePx: Float)
        fun onRenderProcessGone(session: ReaderSession)
    }

    private val appContext = appContext.applicationContext
    private val contextWrapper = MutableContextWrapper(this.appContext)
    private val mainHandler = Handler(Looper.getMainLooper())

    val webView = ReaderWebView(contextWrapper)
    val state = MutableStateFlow(SessionState())

    /** Pull-to-refresh distance in px while the finger is down. */
    val pull = MutableStateFlow(0f)

    /**
     * True between the start of a main-frame load and its first paint: the WebView resets its
     * scroll position there, which must not be mistaken for the student scrolling the old page.
     * Expires by itself, because a load can also end as a download or be dropped silently.
     */
    val awaitingCommit: Boolean
        get() = awaitingSince != 0L && SystemClock.uptimeMillis() - awaitingSince < AWAIT_COMMIT_LIMIT_MS

    private var awaitingSince = 0L

    /** False until this WebView has painted a first page (a load can also end as a download). */
    var hasContent = false
        private set

    private var destroyed = false
    private var theme: PageTheme? = null
    private var scriptHandler: ScriptHandler? = null
    private var mainHttpStatus: Int? = null
    private var checkpointTitle = false
    private var committed = false
    private var reported = false
    private var failed = false
    private var lastMainUrl = ""

    init {
        configure()
    }

    // region set-up

    private fun configure() {
        with(webView.settings) {
            javaScriptEnabled = true
            domStorageEnabled = true
            allowFileAccess = false
            allowContentAccess = false
            @Suppress("DEPRECATION")
            allowFileAccessFromFileURLs = false
            @Suppress("DEPRECATION")
            allowUniversalAccessFromFileURLs = false
            mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
            setSupportMultipleWindows(false)
            javaScriptCanOpenWindowsAutomatically = false
            mediaPlaybackRequiresUserGesture = true
            setGeolocationEnabled(false)
            useWideViewPort = true
            loadWithOverviewMode = true
            setSupportZoom(true)
            builtInZoomControls = true
            displayZoomControls = false
            userAgentString = ReaderUserAgent.of(userAgentString)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) safeBrowsingEnabled = true
        }
        if (WebViewFeature.isFeatureSupported(WebViewFeature.SAFE_BROWSING_ENABLE)) {
            WebSettingsCompat.setSafeBrowsingEnabled(webView.settings, true)
        }
        runCatching {
            CookieManager.getInstance().setAcceptCookie(true)
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, false)
        }
        webView.layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
        webView.webViewClient = Client()
        webView.webChromeClient = Chrome()
        webView.setDownloadListener { url, _, _, mimeType, _ ->
            awaitingSince = 0L
            if (!destroyed && url != null) host.onDownload(this, url, mimeType)
        }
        webView.setFindListener { active, total, done ->
            state.update { it.copy(find = FindResult(if (total == 0) 0 else active + 1, total, done)) }
        }
        webView.setOnScrollChangeListener { _, _, scrollY, _, oldScrollY ->
            if (!destroyed) host.onScroll(this, scrollY, scrollY - oldScrollY)
        }
        webView.onUserTouch = { if (!destroyed) host.onUserTouch(this) }
        webView.onPull = { pull.value = it }
        webView.onPullEnd = { distance ->
            pull.value = 0f
            if (!destroyed) host.onPullReleased(this, distance)
        }
        if (isSite) exposeBridge()
    }

    /**
     * The bridge pages post test results to. With a current WebView it is a WebMessageListener,
     * which the WebView itself injects only into frames of the site's origin. Old WebViews fall
     * back to addJavascriptInterface; this session's main frame is kept on the site, and the
     * receiving side checks that again for every message. Either way the bridge is one method
     * that takes a string, returns nothing and is validated in ExamResultParser.
     */
    private fun exposeBridge() {
        val viaListener = WebViewFeature.isFeatureSupported(WebViewFeature.WEB_MESSAGE_LISTENER) && runCatching {
            WebViewCompat.addWebMessageListener(webView, ReaderScripts.BRIDGE_NAME, setOf(SITE_ORIGIN)) { _, message, sourceOrigin, isMainFrame, _ ->
                val data = message.data
                if (data != null && isMainFrame && SiteUrls.isSiteUrl(sourceOrigin.toString())) deliver(data)
            }
        }.isSuccess
        if (!viaListener) webView.addJavascriptInterface(LegacyBridge(), ReaderScripts.BRIDGE_NAME)
    }

    private inner class LegacyBridge {
        /** Called on the WebView's JavaBridge thread. */
        @JavascriptInterface
        fun postMessage(message: String?) {
            if (message == null || message.length > ExamResultParser.MAX_PAYLOAD_CHARS) return
            mainHandler.post { deliver(message) }
        }
    }

    private fun deliver(message: String) {
        if (destroyed || message.length > ExamResultParser.MAX_PAYLOAD_CHARS) return
        if (!SiteUrls.isSiteUrl(webView.url.orEmpty())) return
        host.onBridgeMessage(this, message)
    }

    // endregion
    // region commands

    /** Lends the activity to the WebView (dialogs, dropdowns and text selection need one). */
    fun attach(activityContext: Context) {
        (webView.parent as? ViewGroup)?.removeView(webView)
        contextWrapper.baseContext = activityContext
    }

    fun detach() {
        runCatching { (webView.parent as? ViewGroup)?.removeView(webView) }
        contextWrapper.baseContext = appContext
        pull.value = 0f
    }

    fun load(url: String) {
        if (destroyed) return
        failed = false
        state.update { it.copy(url = url, loading = true, progress = 5, error = null) }
        webView.loadUrl(url)
    }

    fun reload() {
        if (destroyed) return
        val error = state.value.error
        if (error != null) load(error.url) else webView.reload()
    }

    fun goBack(): Boolean {
        if (destroyed || !webView.canGoBack()) return false
        failed = false
        state.update { it.copy(error = null) }
        webView.goBack()
        return true
    }

    fun setOnline(online: Boolean) {
        if (destroyed) return
        webView.settings.cacheMode = if (online) WebSettings.LOAD_DEFAULT else WebSettings.LOAD_CACHE_ELSE_NETWORK
    }

    fun setTextZoom(percent: Int) {
        if (!destroyed) webView.settings.textZoom = percent
    }

    fun setBackgroundColor(argb: Int) {
        if (!destroyed) webView.setBackgroundColor(argb)
    }

    /**
     * Applies the app theme: site pages get the injected script (at document start from now on,
     * and right away for the page on screen); pages without a dark style of their own may be
     * darkened by the WebView where it supports that.
     */
    fun setTheme(theme: PageTheme) {
        if (destroyed) return
        if (WebViewFeature.isFeatureSupported(WebViewFeature.ALGORITHMIC_DARKENING)) {
            runCatching { WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.settings, theme.dark) }
        }
        if (!isSite || theme == this.theme) return
        this.theme = theme
        removeScriptHandler()
        if (WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT)) {
            scriptHandler = runCatching {
                WebViewCompat.addDocumentStartJavaScript(webView, ReaderScripts.siteScript(theme), setOf(SITE_ORIGIN))
            }.getOrNull()
        }
        inject()
    }

    /** Runs the site script in the page on screen (idempotent). */
    private fun inject() {
        val theme = theme ?: return
        if (destroyed || !isSite || !SiteUrls.isSiteUrl(webView.url.orEmpty())) return
        webView.evaluateJavascript(ReaderScripts.siteScript(theme), null)
    }

    fun evaluate(script: String) {
        if (!destroyed) webView.evaluateJavascript(script, null)
    }

    fun find(query: String) {
        if (destroyed) return
        if (query.isEmpty()) clearFind() else webView.findAllAsync(query)
    }

    fun findNext(forward: Boolean) {
        if (!destroyed) webView.findNext(forward)
    }

    fun clearFind() {
        if (destroyed) return
        webView.clearMatches()
        state.update { it.copy(find = null) }
    }

    fun resume() {
        if (!destroyed) webView.onResume()
    }

    fun pause() {
        if (!destroyed) webView.onPause()
    }

    /** A handler exists only where DOCUMENT_START_SCRIPT is supported; removing it needs the same check. */
    private fun removeScriptHandler() {
        val handler = scriptHandler ?: return
        scriptHandler = null
        if (WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT)) runCatching { handler.remove() }
    }

    fun destroy() {
        if (destroyed) return
        destroyed = true
        mainHandler.removeCallbacksAndMessages(null)
        removeScriptHandler()
        runCatching {
            webView.stopLoading()
            (webView.parent as? ViewGroup)?.removeView(webView)
            webView.onUserTouch = null
            webView.onPull = null
            webView.onPullEnd = null
            webView.setDownloadListener(null)
            webView.setFindListener(null)
            webView.setOnScrollChangeListener(null)
            webView.webChromeClient = null
            webView.removeAllViews()
            webView.destroy()
        }
        contextWrapper.baseContext = appContext
    }

    // endregion
    // region page state

    private fun isCheckpoint(): Boolean =
        checkpointTitle || (isSite && mainHttpStatus?.let(SiteHttp::isBlockedStatus) == true)

    /** [title], or "" for the URL that WebView reports as a stand-in while a page is loading. */
    private fun realTitle(title: String?, address: String?): String {
        val text = title.orEmpty().trim()
        val standIn = text.startsWith("http", ignoreCase = true) || text == address.orEmpty().substringAfter("://") || text == BLANK
        return if (standIn) "" else text
    }

    /** A new main-frame request went out: forget the status of the previous one. */
    private fun onMainRequest(url: String) {
        if (destroyed) return
        lastMainUrl = url
        mainHttpStatus = null
        awaitingSince = SystemClock.uptimeMillis()
        failed = false
        state.update { if (it.error?.kind == PageError.Kind.CRASHED) it else it.copy(error = null) }
    }

    /**
     * Tells the host once per load that a real page is showing: after the first paint, as soon
     * as the title is known (or the load finished), and never for the checkpoint or an error.
     */
    private fun maybeReport(finished: Boolean) {
        if (destroyed || reported || !committed || failed || isCheckpoint()) return
        if (!finished && state.value.title.isBlank()) return
        reported = true
        awaitingSince = 0L
        host.onPageReady(this, webView.url ?: state.value.url, mainHttpStatus)
    }

    private fun fail(kind: PageError.Kind, url: String, detail: String) {
        failed = true
        awaitingSince = 0L
        state.update { it.copy(loading = false, checkpoint = false, error = PageError(kind, url, detail)) }
        host.onPageFailed(this)
    }

    private inner class Client : WebViewClient() {
        /** IO thread. Saved copies first, for every GET, so offline pages keep the site's origin. */
        override fun shouldInterceptRequest(view: WebView, request: WebResourceRequest): WebResourceResponse? {
            val url = request.url?.toString() ?: return null
            if (!url.startsWith("http", ignoreCase = true)) return null
            if (request.isForMainFrame) mainHandler.post { onMainRequest(url) }
            if (offline == null || !request.method.equals("GET", ignoreCase = true)) return null
            return try {
                val saved = offline.intercept(url) ?: return null
                WebResourceResponse(saved.mimeType, saved.encoding, 200, "OK", OFFLINE_HEADERS, saved.open())
            } catch (_: Exception) {
                null
            }
        }

        override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
            if (destroyed) return true
            return host.onNavigate(this@ReaderSession, request.url.toString(), request.isForMainFrame, request.hasGesture())
        }

        override fun onPageStarted(view: WebView, url: String, favicon: Bitmap?) {
            if (destroyed) return
            // Safety net: nothing but the site may ever be the main frame of the site session.
            if (isSite && LinkPolicy.classify(url).let { it !is LinkTarget.Site && it !is LinkTarget.SiteHome && it !is LinkTarget.Internal }) {
                view.stopLoading()
                if (view.canGoBack()) view.goBack() else view.loadUrl(BLANK)
                host.onNavigate(this@ReaderSession, url, isMainFrame = true, hasGesture = false)
                return
            }
            committed = false
            reported = false
            checkpointTitle = false
            awaitingSince = SystemClock.uptimeMillis()
            state.update { it.copy(url = url, title = "", loading = true, progress = maxOf(5, view.progress), find = null) }
        }

        override fun onPageCommitVisible(view: WebView, url: String) {
            if (destroyed) return
            committed = true
            hasContent = true
            awaitingSince = 0L
            inject()
            state.update { it.copy(painted = true, checkpoint = !failed && isCheckpoint(), canGoBack = view.canGoBack()) }
            maybeReport(finished = false)
        }

        override fun onPageFinished(view: WebView, url: String) {
            if (destroyed) return
            committed = true
            awaitingSince = 0L
            inject()
            state.update {
                it.copy(
                    // The title callback is not repeated for a page whose title is known (reload, back).
                    title = it.title.ifBlank { if (failed || isCheckpoint()) "" else realTitle(view.title, view.url) },
                    loading = false,
                    progress = 100,
                    painted = true,
                    checkpoint = !failed && isCheckpoint(),
                    canGoBack = view.canGoBack(),
                )
            }
            maybeReport(finished = true)
            if (!failed && !isCheckpoint()) host.onPageFinished(this@ReaderSession, url)
        }

        override fun doUpdateVisitedHistory(view: WebView, url: String, isReload: Boolean) {
            if (destroyed) return
            state.update { it.copy(url = url, canGoBack = view.canGoBack()) }
        }

        override fun onReceivedHttpError(view: WebView, request: WebResourceRequest, errorResponse: WebResourceResponse) {
            if (destroyed || !request.isForMainFrame) return
            // A 403/429 here is Vercel's checkpoint: it solves itself and reloads. Not an error page.
            mainHttpStatus = errorResponse.statusCode
            if (isCheckpoint()) state.update { it.copy(checkpoint = true) }
        }

        override fun onReceivedError(view: WebView, request: WebResourceRequest, error: WebResourceError) {
            if (destroyed || !request.isForMainFrame) return
            val detail = error.description?.toString().orEmpty()
            // A cancelled load (we diverted the link, or it became a download) is not a failure.
            if ("ERR_ABORTED" in detail) return
            fail(PageError.Kind.NETWORK, request.url.toString(), detail)
        }

        override fun onReceivedSslError(view: WebView, handler: SslErrorHandler, error: SslError) {
            handler.cancel()
            if (destroyed) return
            val url = error.url.orEmpty()
            if (url == lastMainUrl || url == state.value.url) fail(PageError.Kind.SSL, url, "")
        }

        override fun onRenderProcessGone(view: WebView, detail: RenderProcessGoneDetail): Boolean {
            if (!destroyed) {
                val url = state.value.url
                state.update { it.copy(loading = false, checkpoint = false, error = PageError(PageError.Kind.CRASHED, url)) }
                host.onRenderProcessGone(this@ReaderSession)
            }
            return true
        }
    }

    private inner class Chrome : WebChromeClient() {
        override fun onProgressChanged(view: WebView, newProgress: Int) {
            if (destroyed) return
            state.update { if (it.loading) it.copy(progress = newProgress) else it }
        }

        override fun onReceivedTitle(view: WebView, title: String?) {
            if (destroyed) return
            val text = title.orEmpty().trim()
            if (text.contains(SiteHttp.CHECKPOINT_MARKER, ignoreCase = true)) {
                checkpointTitle = true
                state.update { it.copy(checkpoint = true) }
                return
            }
            state.update { it.copy(title = realTitle(text, view.url)) }
            maybeReport(finished = false)
        }

        override fun onShowFileChooser(
            webView: WebView,
            filePathCallback: ValueCallback<Array<Uri>>,
            fileChooserParams: FileChooserParams,
        ): Boolean {
            if (destroyed) return false
            return host.onFileChooser(filePathCallback, fileChooserParams)
        }

        override fun onJsAlert(view: WebView, url: String?, message: String?, result: JsResult): Boolean =
            dialog(JsDialogRequest.Kind.ALERT, message, "", result)

        override fun onJsConfirm(view: WebView, url: String?, message: String?, result: JsResult): Boolean =
            dialog(JsDialogRequest.Kind.CONFIRM, message, "", result)

        override fun onJsPrompt(view: WebView, url: String?, message: String?, defaultValue: String?, result: JsPromptResult): Boolean =
            dialog(JsDialogRequest.Kind.PROMPT, message, defaultValue.orEmpty(), result)

        /** Leaving a page never asks: the student's answers are saved by the pages themselves. */
        override fun onJsBeforeUnload(view: WebView, url: String?, message: String?, result: JsResult): Boolean {
            result.confirm()
            return true
        }

        private fun dialog(kind: JsDialogRequest.Kind, message: String?, defaultValue: String, result: JsResult): Boolean {
            if (destroyed) {
                result.cancel()
                return true
            }
            host.onJsDialog(JsDialogRequest(kind, message.orEmpty().take(MAX_DIALOG_CHARS), defaultValue, result))
            return true
        }

        override fun onPermissionRequest(request: PermissionRequest) = request.deny()

        override fun onGeolocationPermissionsShowPrompt(origin: String?, callback: GeolocationPermissions.Callback?) {
            callback?.invoke(origin, false, false)
        }

        /** No fullscreen video surface in the reader: leave the video inline. */
        override fun onShowCustomView(view: View?, callback: CustomViewCallback?) {
            callback?.onCustomViewHidden()
        }
    }

    // endregion

    companion object {
        /** The only origin the bridge and the injected script exist for. */
        val SITE_ORIGIN: String = "https://" + SiteUrls.HOST
        const val BLANK = "about:blank"
        private const val AWAIT_COMMIT_LIMIT_MS = 15_000L
        private const val MAX_DIALOG_CHARS = 2_000

        /** Saved copies are static public files; fonts fetched cross-origin need the CORS header. */
        private val OFFLINE_HEADERS = mapOf("Access-Control-Allow-Origin" to "*")

    }
}
