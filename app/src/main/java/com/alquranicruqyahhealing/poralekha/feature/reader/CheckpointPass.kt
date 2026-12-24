package com.alquranicruqyahhealing.poralekha.feature.reader

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.webkit.CookieManager
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import kotlin.coroutines.resume
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

/**
 * Gets a native download past Vercel's security checkpoint. The checkpoint is a JavaScript
 * challenge only a real browser passes; once passed, the clearance cookie sits in the WebView's
 * cookie jar, which native requests share. So when a file download is answered with the
 * checkpoint, the same URL is loaded once in a WebView that is never shown: the interstitial
 * solves itself and reloads, and the moment the real file arrives (as a "download" the WebView
 * cannot display) or a normal page finishes, the native request can be repeated.
 */
class CheckpointPass(context: Context) {
    private val appContext = context.applicationContext

    /** @return true when the site answered the WebView with real content within [timeoutMs]. */
    @SuppressLint("SetJavaScriptEnabled")
    suspend fun solve(url: String, timeoutMs: Long = 35_000L): Boolean {
        if (!SiteUrls.isSiteUrl(url)) return false
        return withContext(Dispatchers.Main.immediate) {
            // No WebView implementation on the device: nothing can pass the checkpoint.
            val view = try {
                WebView(appContext)
            } catch (_: Exception) {
                return@withContext false
            }
            try {
                withTimeoutOrNull(timeoutMs) {
                    suspendCancellableCoroutine { continuation ->
                        var blocked = false
                        var checkpointTitle = false
                        fun finish(passed: Boolean) {
                            if (continuation.isActive) continuation.resume(passed)
                        }
                        with(view.settings) {
                            javaScriptEnabled = true
                            domStorageEnabled = true
                            allowFileAccess = false
                            allowContentAccess = false
                            userAgentString = ReaderUserAgent.of(userAgentString)
                        }
                        view.setDownloadListener { _, _, _, _, _ -> finish(true) }
                        view.webChromeClient = object : WebChromeClient() {
                            override fun onReceivedTitle(view: WebView, title: String?) {
                                if (title.orEmpty().contains(SiteHttp.CHECKPOINT_MARKER, ignoreCase = true)) checkpointTitle = true
                            }
                        }
                        view.webViewClient = object : WebViewClient() {
                            /** Unhandled, the death of the renderer would take the whole app down. */
                            override fun onRenderProcessGone(view: WebView, detail: RenderProcessGoneDetail): Boolean {
                                finish(false)
                                return true
                            }

                            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean =
                                request.isForMainFrame && !SiteUrls.isSiteUrl(request.url.toString())

                            override fun onPageStarted(view: WebView, url: String, favicon: Bitmap?) {
                                checkpointTitle = false
                            }

                            override fun onReceivedHttpError(view: WebView, request: WebResourceRequest, errorResponse: WebResourceResponse) {
                                if (request.isForMainFrame) blocked = SiteHttp.isBlockedStatus(errorResponse.statusCode)
                            }

                            override fun onReceivedError(view: WebView, request: WebResourceRequest, error: WebResourceError) {
                                val aborted = "ERR_ABORTED" in error.description?.toString().orEmpty()
                                if (request.isForMainFrame && !aborted) finish(false)
                            }

                            override fun onPageFinished(view: WebView, url: String) {
                                // The interstitial finishing is not the end: it reloads by itself.
                                if (blocked || checkpointTitle) blocked = false else finish(true)
                            }
                        }
                        view.loadUrl(url)
                    }
                } ?: false
            } finally {
                runCatching {
                    view.stopLoading()
                    view.destroy()
                }
                runCatching { CookieManager.getInstance().flush() }
            }
        }
    }
}
