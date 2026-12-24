package com.alquranicruqyahhealing.poralekha.core.net

import android.content.Context
import android.webkit.CookieManager
import android.webkit.WebSettings
import com.alquranicruqyahhealing.poralekha.BuildConfig
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response

/**
 * The site answered with Vercel's bot-protection interstitial instead of content. Not a real
 * error: opening any page in the reader lets the WebView pass the challenge, after which native
 * requests (which reuse the WebView cookies) work again.
 */
class SiteBlockedException(val code: Int) : IOException("Vercel security checkpoint (HTTP $code)")

class SiteHttpException(val code: Int) : IOException("HTTP $code")

/** Where native requests get the WebView's identity from. */
interface SiteIdentity {
    fun userAgent(): String?
    fun cookies(url: String): String?
}

/**
 * The one user agent of the app: the WebView's own plus a product token. Vercel ties a clearance
 * cookie to the agent that earned it, so the reader's WebView and every native request must send
 * exactly the same string.
 */
object AppUserAgent {
    const val SUFFIX = "PoralekhaApp/" + BuildConfig.VERSION_NAME

    fun of(defaultAgent: String?): String {
        val base = defaultAgent.orEmpty().trim()
        return if (SUFFIX in base) base else "$base $SUFFIX".trim()
    }
}

/** The real identity: the user agent the reader's WebView sends, and its cookie jar. */
class WebViewIdentity(context: Context) : SiteIdentity {
    private val appContext = context.applicationContext
    private val agent: String? by lazy { runCatching { AppUserAgent.of(WebSettings.getDefaultUserAgent(appContext)) }.getOrNull() }

    override fun userAgent(): String? = agent

    override fun cookies(url: String): String? =
        runCatching { CookieManager.getInstance().getCookie(url) }.getOrNull()?.takeIf { it.isNotBlank() }
}

/**
 * Native HTTP access to the study site. Every request carries the WebView's cookies and user
 * agent, and Vercel checkpoint answers are turned into [SiteBlockedException] so they can never
 * be stored as page content. Use this for all OkHttp fetches of site URLs.
 */
class SiteHttp(private val client: OkHttpClient, private val identity: SiteIdentity) {

    fun request(url: String): Request {
        val builder = Request.Builder().url(url)
        identity.userAgent()?.let { builder.header("User-Agent", it) }
        identity.cookies(url)?.let { builder.header("Cookie", it) }
        return builder.build()
    }

    /**
     * Blocking GET for streaming large or binary resources; call it off the main thread and close
     * the response. Returns only successful responses.
     * @throws SiteBlockedException for a 403/429 checkpoint answer
     * @throws SiteHttpException for any other non-2xx status
     */
    @Throws(IOException::class)
    fun open(url: String): Response {
        val response = client.newCall(request(url)).execute()
        if (response.isSuccessful) return response
        val code = response.code
        response.close()
        throw if (isBlockedStatus(code)) SiteBlockedException(code) else SiteHttpException(code)
    }

    /**
     * GET a text resource (HTML, JS, CSS).
     * @throws SiteBlockedException when the status or the body is the Vercel checkpoint
     */
    suspend fun getText(url: String): String = withContext(Dispatchers.IO) {
        open(url).use { response ->
            val text = response.body?.string().orEmpty()
            if (isCheckpointBody(text)) throw SiteBlockedException(response.code)
            text
        }
    }

    companion object {
        const val CHECKPOINT_MARKER = "Vercel Security Checkpoint"

        fun isBlockedStatus(code: Int): Boolean = code == 403 || code == 429

        /** True when [body] is the checkpoint interstitial (its title sits in the first few KB). */
        fun isCheckpointBody(body: String): Boolean = body.take(4096).contains(CHECKPOINT_MARKER, ignoreCase = true)

        fun isCheckpoint(code: Int, body: String?): Boolean =
            isBlockedStatus(code) || (body != null && isCheckpointBody(body))
    }
}
