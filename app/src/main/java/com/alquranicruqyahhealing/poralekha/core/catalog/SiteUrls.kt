package com.alquranicruqyahhealing.poralekha.core.catalog

import com.alquranicruqyahhealing.poralekha.BuildConfig

/**
 * URL helpers for the study site. Pure string logic (no android.net.Uri) so it runs anywhere,
 * including the WebView IO thread and plain JVM tests.
 */
object SiteUrls {
    /** Site root, always ending in "/". */
    val SITE_URL: String = BuildConfig.SITE_URL.let { if (it.endsWith("/")) it else "$it/" }

    /** "poralekha.alquranicruqyahhealing.com" */
    val HOST: String = SITE_URL.substringAfter("://").substringBefore('/').lowercase()

    private val SCHEME = Regex("^[a-zA-Z][a-zA-Z0-9+.-]*:")

    /** Absolute URL for a catalog href; absolute URLs pass through unchanged. */
    fun resolve(href: String): String {
        val h = href.trim()
        if (SCHEME.containsMatchIn(h)) return h
        if (h.startsWith("//")) return "https:$h"
        return SITE_URL + h.removePrefix("./").trimStart('/')
    }

    /** True for http(s) URLs on the study site's host. */
    fun isSiteUrl(url: String): Boolean {
        val u = url.trim()
        val rest = when {
            u.startsWith("https://", ignoreCase = true) -> u.substring(8)
            u.startsWith("http://", ignoreCase = true) -> u.substring(7)
            else -> return false
        }
        val authority = rest.substringBefore('/').substringBefore('?').substringBefore('#')
        val host = authority.substringAfterLast('@').substringBefore(':')
        return host.equals(HOST, ignoreCase = true)
    }

    /**
     * Site-root-relative path of a site URL, without query or fragment ("" for the home page).
     * Null when the URL is not on the site.
     */
    fun toHref(url: String): String? {
        if (!isSiteUrl(url)) return null
        val afterScheme = url.trim().substringAfter("://")
        val path = afterScheme.substringBefore('#').substringBefore('?')
        return if ('/' in path) path.substringAfter('/').trimStart('/') else ""
    }

    /** True when the path (ignoring query/fragment) ends in ".pdf". */
    fun isPdf(url: String): Boolean =
        url.substringBefore('#').substringBefore('?').trim().endsWith(".pdf", ignoreCase = true)

    /** True for the site's own home page (its catalog), which the app replaces with the library. */
    fun isHome(url: String): Boolean = toHref(url)?.let { it.isEmpty() || it == "index.html" } ?: false

    /**
     * Canonical form used as the page key in the database: fragment stripped, site URLs forced to
     * https with a lower-case host. Relative hrefs are resolved first.
     */
    fun normalise(url: String): String {
        val absolute = resolve(url).substringBefore('#')
        if (!isSiteUrl(absolute)) return absolute
        val rest = absolute.substringAfter("://")
        val tail = if ('/' in rest) rest.substringAfter('/') else ""
        return SITE_URL + tail.trimStart('/')
    }
}
