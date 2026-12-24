package com.alquranicruqyahhealing.poralekha.feature.library

import android.annotation.SuppressLint
import android.content.Context
import android.webkit.CookieManager
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import java.io.ByteArrayInputStream
import kotlin.coroutines.resume
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

/** Gets the HTML of a site page the way a browser sees it. */
internal fun interface HomePageLoader {
    /** @throws CatalogRefreshException when the page could not be loaded */
    suspend fun load(url: String): String
}

/** What the probe script reports about the document currently in the WebView. */
@Serializable
internal data class PageProbe(
    val title: String = "",
    val pages: Int = 0,
    val sections: Int = 0,
    val ready: String = "",
) {
    val isCheckpoint: Boolean get() = title.contains(SiteHttp.CHECKPOINT_MARKER, ignoreCase = true)

    /** True once the real catalog page has finished loading. */
    val isCatalog: Boolean get() = !isCheckpoint && ready == "complete" && pages > 0 && sections > 0

    companion object {
        private val json = Json { ignoreUnknownKeys = true; isLenient = true }

        /** Script whose value `evaluateJavascript` hands back as a JSON object. */
        const val SCRIPT = "(function(){return {title:document.title||''," +
            "pages:document.querySelectorAll('a.page').length," +
            "sections:document.querySelectorAll('section.subject').length," +
            "ready:document.readyState||''};})()"

        const val HTML_SCRIPT = "document.documentElement.outerHTML"

        /** Parses the value of [SCRIPT]; null for "null", an empty answer or anything unexpected. */
        fun parse(raw: String?): PageProbe? {
            if (raw.isNullOrBlank() || raw == "null") return null
            return runCatching { json.decodeFromString(serializer(), raw) }.getOrNull()
        }

        /** `evaluateJavascript` returns strings as JSON string literals; this unwraps one. */
        fun decodeJsString(raw: String?): String? {
            if (raw.isNullOrBlank() || raw == "null") return null
            return runCatching { json.decodeFromString(String.serializer(), raw) }.getOrNull()
        }
    }
}

/**
 * Loads a page in a WebView that is never attached to a window. The WebView runs the Vercel
 * challenge (when there is one) and ends up on the real page, whose HTML is then read back. The
 * cookies it earns are shared with the reader and with native requests.
 */
internal class WebViewHomePageLoader(
    private val appContext: Context,
    private val timeoutMs: Long = 45_000L,
    private val pollMs: Long = 600L,
) : HomePageLoader {

    @SuppressLint("SetJavaScriptEnabled")
    override suspend fun load(url: String): String = withContext(Dispatchers.Main.immediate) {
        require(SiteUrls.isSiteUrl(url)) { "Only site pages are loaded" }
        val webView = try {
            WebView(appContext)
        } catch (e: Exception) {
            // No WebView provider on the device, or it is being updated right now.
            throw CatalogRefreshException(RefreshFailure.OTHER, "WebView is not available", e)
        }
        var fatal: String? = null
        try {
            webView.settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                blockNetworkImage = true
                setSupportMultipleWindows(false)
                javaScriptCanOpenWindowsAutomatically = false
                allowFileAccess = false
                allowContentAccess = false
            }
            webView.webViewClient = object : WebViewClient() {
                // The catalog and the challenge need the site only; keep everything else out.
                override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean =
                    !SiteUrls.isSiteUrl(request.url.toString())

                override fun shouldInterceptRequest(view: WebView, request: WebResourceRequest): WebResourceResponse? =
                    if (SiteUrls.isSiteUrl(request.url.toString())) null
                    else WebResourceResponse("text/plain", "utf-8", ByteArrayInputStream(ByteArray(0)))

                override fun onReceivedError(view: WebView, request: WebResourceRequest, error: WebResourceError) {
                    if (request.isForMainFrame && error.errorCode in NETWORK_ERRORS) {
                        fatal = "Network error ${error.errorCode}"
                    }
                }

                override fun onRenderProcessGone(view: WebView, detail: RenderProcessGoneDetail): Boolean {
                    fatal = "WebView renderer stopped"
                    return true // handled: do not take the app down with it
                }
            }
            webView.loadUrl(url)

            val html = withTimeoutOrNull(timeoutMs) {
                var result: String? = null
                while (result == null) {
                    delay(pollMs)
                    fatal?.let { throw CatalogRefreshException(RefreshFailure.OFFLINE, it) }
                    val probe = PageProbe.parse(webView.evaluate(PageProbe.SCRIPT))
                    if (probe?.isCatalog == true) {
                        result = PageProbe.decodeJsString(webView.evaluate(PageProbe.HTML_SCRIPT))
                    }
                }
                result
            }
            runCatching { CookieManager.getInstance().flush() }
            html ?: throw CatalogRefreshException(RefreshFailure.BLOCKED, "The page did not load in time")
        } finally {
            webView.stopLoading()
            webView.webViewClient = WebViewClient()
            webView.destroy()
        }
    }

    private suspend fun WebView.evaluate(script: String): String? = suspendCancellableCoroutine { cont ->
        evaluateJavascript(script) { value -> if (cont.isActive) cont.resume(value) }
    }

    private companion object {
        val NETWORK_ERRORS = setOf(
            WebViewClient.ERROR_HOST_LOOKUP,
            WebViewClient.ERROR_CONNECT,
            WebViewClient.ERROR_TIMEOUT,
            WebViewClient.ERROR_IO,
            WebViewClient.ERROR_PROXY_AUTHENTICATION,
            WebViewClient.ERROR_FAILED_SSL_HANDSHAKE,
        )
    }
}
