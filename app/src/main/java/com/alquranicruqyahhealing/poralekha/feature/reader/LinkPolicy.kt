package com.alquranicruqyahhealing.poralekha.feature.reader

import com.alquranicruqyahhealing.poralekha.BuildConfig
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls

/** Where a URL the reader was asked to open (or a link tapped inside a page) has to go. */
sealed interface LinkTarget {
    /** Something on the study site: stays in the reader. [url] is https and keeps its fragment. */
    data class Site(val url: String) : LinkTarget

    /** The site's own catalog page, which the app replaces with its library. */
    data class SiteHome(val url: String) : LinkTarget

    /** A PDF (on the site or not): the in-app PDF viewer. */
    data class Pdf(val url: String) : LinkTarget

    /** Any other web page: shown in the reader's sandboxed in-app browser with its host visible. */
    data class External(val url: String) : LinkTarget

    /** mailto:, tel:, intent: and other app links: handed to the system through a chooser. */
    data class System(val url: String) : LinkTarget

    /** about:blank, blob: and data: documents that only the WebView itself can resolve. */
    data object Internal : LinkTarget

    /** Never opened: file:, content:, javascript:, malformed URLs… */
    data object Blocked : LinkTarget
}

/** Pure URL classification for the reader. No android.net.Uri, so it runs in plain JVM tests. */
object LinkPolicy {
    private val SCHEME = Regex("^[a-zA-Z][a-zA-Z0-9+.-]*$")
    private val INTERNAL_SCHEMES = setOf("about", "blob", "data")
    private val BLOCKED_SCHEMES = setOf(
        "file", "content", "javascript", "vbscript", "chrome", "chrome-extension", "view-source",
        "android.resource", "android-app", "ws", "wss", "ftp", "filesystem",
    )
    private val PAGE_EXTENSIONS = setOf("html", "htm", "xhtml", "php", "")

    fun classify(rawUrl: String): LinkTarget {
        val url = rawUrl.trim()
        val scheme = schemeOf(url) ?: return LinkTarget.Blocked
        return when (scheme) {
            "http", "https" -> classifyWeb(url)
            in INTERNAL_SCHEMES -> LinkTarget.Internal
            in BLOCKED_SCHEMES -> LinkTarget.Blocked
            else -> LinkTarget.System(url)
        }
    }

    private fun classifyWeb(url: String): LinkTarget {
        val authority = authorityOf(url)
        // No host, or credentials in the URL ("https://site@evil.example/"): never opened.
        if (authority.isEmpty() || '@' in authority || hostOf(url).isEmpty()) return LinkTarget.Blocked
        if (url.any { it.isWhitespace() || it.isISOControl() }) return LinkTarget.Blocked
        val https = toHttps(url)
        return when {
            SiteUrls.isPdf(https) -> LinkTarget.Pdf(https)
            SiteUrls.isSiteUrl(https) -> if (SiteUrls.isHome(https)) LinkTarget.SiteHome(https) else LinkTarget.Site(https)
            else -> LinkTarget.External(https)
        }
    }

    /** Lower-case scheme of an absolute URL; null when there is none. */
    fun schemeOf(url: String): String? {
        val index = url.indexOf(':')
        if (index <= 0) return null
        val scheme = url.substring(0, index)
        return if (SCHEME.matches(scheme)) scheme.lowercase() else null
    }

    /** Cleartext is disabled for the whole app, so every web URL is loaded over https. */
    fun toHttps(url: String): String =
        if (url.startsWith("http://", ignoreCase = true)) "https://" + url.substring(7) else url

    private fun authorityOf(url: String): String =
        url.substringAfter("://", "").substringBefore('/').substringBefore('?').substringBefore('#')

    /** Lower-case host of a web URL without port; "" when there is none. */
    fun hostOf(url: String): String =
        authorityOf(url).substringAfterLast('@').substringBefore(':').lowercase()

    /** "https://host[:port]" of a web URL; null for anything else. */
    fun originOf(url: String): String? {
        val scheme = schemeOf(url)?.takeIf { it == "http" || it == "https" } ?: return null
        val authority = authorityOf(url).substringAfterLast('@').lowercase()
        return if (authority.isEmpty()) null else "$scheme://$authority"
    }

    /**
     * True for site URLs that are study pages (HTML documents). Slide images and other files a
     * page links to open in the reader too, but are not recorded as pages of their own.
     */
    fun isStudyPage(url: String): Boolean {
        val href = SiteUrls.toHref(url) ?: return false
        val file = href.substringAfterLast('/')
        val extension = if ('.' in file) file.substringAfterLast('.').lowercase() else ""
        return extension in PAGE_EXTENSIONS
    }

    /** True when both URLs are the same document (only the fragment may differ). */
    fun sameDocument(a: String, b: String): Boolean = SiteUrls.normalise(a) == SiteUrls.normalise(b)

    fun hasFragment(url: String): Boolean = url.substringAfter('#', "").isNotEmpty()
}

/**
 * The reader's user agent: the WebView's own plus the app marker ("… PoralekhaApp/1.0.0").
 * Native downloads of the reader send exactly the same string as its WebViews.
 */
object ReaderUserAgent {
    const val SUFFIX = "PoralekhaApp/" + BuildConfig.VERSION_NAME

    fun of(defaultAgent: String?): String {
        val base = defaultAgent.orEmpty().trim()
        return if (SUFFIX in base) base else "$base $SUFFIX".trim()
    }
}
