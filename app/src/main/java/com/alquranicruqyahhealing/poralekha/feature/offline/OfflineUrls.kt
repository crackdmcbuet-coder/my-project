package com.alquranicruqyahhealing.poralekha.feature.offline

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import java.security.MessageDigest
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull

/**
 * URL rules of the offline store. Pure (no Android), so it runs on the WebView thread and in
 * plain JVM tests.
 *
 * - **Page key** ([pageKey]): `SiteUrls.normalise`, the key of a row in `downloads`.
 * - **Resource key** ([key]): the canonical form under which a file is stored and looked up.
 *   Storing and serving go through the same function, so they can never disagree: fragment
 *   dropped, scheme and host lower-cased, default port dropped, dot segments resolved, the query
 *   kept (it is the cache-busting version of `/assets/study-sync.js?v=…`), and the study site
 *   forced to https.
 * - **Mirror URL** ([mirror]): a same-origin stand-in for a file of another host, see there.
 */
internal object OfflineUrls {
    /** Top-level path under which files of other hosts are mirrored on the page's own origin. */
    const val MIRROR_DIR = ".poralekha-offline"

    fun pageKey(url: String): String = SiteUrls.normalise(url.trim())

    fun parse(url: String): HttpUrl? {
        val parsed = url.trim().substringBefore('#').toHttpUrlOrNull() ?: return null
        val forceHttps = !parsed.isHttps && parsed.host == SiteUrls.HOST
        return if (forceHttps) parsed.newBuilder().scheme("https").build() else parsed
    }

    /** Canonical resource key of [url]; null when it is not an http(s) URL. */
    fun key(url: String): String? = parse(url)?.toString()

    fun sameOrigin(a: HttpUrl, b: HttpUrl): Boolean = a.host == b.host && a.port == b.port && a.scheme == b.scheme

    /**
     * The stand-in for [real] on the origin of [page]:
     * `https://site/.poralekha-offline/https/fonts.gstatic.com/443/s/font.woff2`.
     *
     * Why: a WebView applies CORS to what `shouldInterceptRequest` returns, and an offline copy has
     * no `Access-Control-Allow-Origin` header to offer. Fonts are always fetched in CORS mode, so a
     * saved Google font served under its real URL would be rejected. Stylesheets of other hosts
     * are therefore stored with their `url(…)` references rewritten to mirror URLs, which are
     * same-origin for the page and need no CORS at all. The mapping keeps the path, so it can be
     * reversed ([mirrorSource]) and relative references inside mirrored stylesheets still work.
     */
    fun mirror(page: HttpUrl, real: HttpUrl): String =
        page.newBuilder()
            .encodedPath("/$MIRROR_DIR/${real.scheme}/${real.host}/${real.port}${real.encodedPath}")
            .encodedQuery(real.encodedQuery)
            .fragment(null)
            .build()
            .toString()

    /** The real URL behind a mirror URL; null when [url] is not one. */
    fun mirrorSource(url: HttpUrl): String? {
        val segments = url.encodedPathSegments
        if (segments.size < 5 || segments[0] != MIRROR_DIR) return null
        val scheme = segments[1].takeIf { it == "http" || it == "https" } ?: return null
        val port = segments[3].toIntOrNull() ?: return null
        val path = segments.subList(4, segments.size).joinToString("/")
        val query = url.encodedQuery?.let { "?$it" }.orEmpty()
        return "$scheme://${segments[2]}:$port/$path$query".toHttpUrlOrNull()?.toString()
    }

    /** Where to download the file stored under [key] from. */
    fun sourceOf(key: HttpUrl): String = mirrorSource(key) ?: key.toString()

    /** Lower-case hex SHA-256 of [text]. */
    fun hash(text: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(text.toByteArray(Charsets.UTF_8))
        val out = StringBuilder(digest.size * 2)
        for (b in digest) {
            out.append(HEX[(b.toInt() shr 4) and 0xF]).append(HEX[b.toInt() and 0xF])
        }
        return out.toString()
    }

    /** Directory of a page under `filesDir/offline/`. */
    fun dirName(pageKey: String): String = hash(pageKey).take(20)

    /** File name of a resource inside a page directory. */
    fun fileName(resourceKey: String, mimeType: String): String =
        hash(resourceKey).take(32) + "." + extension(resourceKey, mimeType)

    private fun extension(resourceKey: String, mimeType: String): String {
        MimeTypes.extensionOf(mimeType)?.let { return it }
        val name = resourceKey.substringBefore('?').substringAfterLast('/')
        val ext = name.substringAfterLast('.', "").lowercase()
        return if (ext.length in 1..5 && ext.all { it in 'a'..'z' || it in '0'..'9' }) ext else "bin"
    }

    private const val HEX = "0123456789abcdef"
}

/** The content types the site (and the few hosts it borrows from) serves. */
internal object MimeTypes {
    const val HTML = "text/html"
    const val CSS = "text/css"
    const val BINARY = "application/octet-stream"

    private val BY_EXTENSION = mapOf(
        "html" to HTML, "htm" to HTML, "css" to CSS,
        "js" to "text/javascript", "mjs" to "text/javascript", "json" to "application/json",
        "xml" to "application/xml", "txt" to "text/plain", "svg" to "image/svg+xml",
        "png" to "image/png", "jpg" to "image/jpeg", "jpeg" to "image/jpeg", "gif" to "image/gif",
        "webp" to "image/webp", "avif" to "image/avif", "ico" to "image/x-icon", "bmp" to "image/bmp",
        "woff2" to "font/woff2", "woff" to "font/woff", "ttf" to "font/ttf", "otf" to "font/otf",
        "pdf" to "application/pdf", "mp3" to "audio/mpeg", "ogg" to "audio/ogg", "wav" to "audio/wav",
        "mp4" to "video/mp4", "webm" to "video/webm", "wasm" to "application/wasm",
    )
    private val EXTENSION_BY_TYPE: Map<String, String> =
        BY_EXTENSION.entries.groupBy({ it.value }, { it.key }).mapValues { it.value.first() } +
            mapOf("application/javascript" to "js", "application/x-javascript" to "js", "text/xml" to "xml")

    fun extensionOf(mimeType: String): String? = EXTENSION_BY_TYPE[mimeType]

    /** Bare lower-case type of a Content-Type header value ("text/html; charset=utf-8" → "text/html"). */
    fun bare(contentType: String?): String? =
        contentType?.substringBefore(';')?.trim()?.lowercase()?.takeIf { '/' in it }

    fun charsetOf(contentType: String?): String? =
        contentType?.substringAfter("charset=", "")?.substringBefore(';')?.trim()?.trim('"', '\'')?.lowercase()
            ?.takeIf { it.isNotEmpty() }

    /** Type from the Content-Type header, else from the URL's extension. */
    fun resolve(contentType: String?, url: String): String {
        val fromHeader = bare(contentType)
        if (fromHeader != null && fromHeader != BINARY && fromHeader != "binary/octet-stream") return fromHeader
        val ext = url.substringBefore('?').substringAfterLast('/').substringAfterLast('.', "").lowercase()
        return BY_EXTENSION[ext] ?: fromHeader ?: BINARY
    }

    fun isText(mimeType: String): Boolean =
        mimeType.startsWith("text/") || mimeType.endsWith("+xml") || mimeType.endsWith("+json") ||
            mimeType == "application/json" || mimeType == "application/xml" ||
            mimeType == "application/javascript" || mimeType == "application/x-javascript"

    fun isHtml(mimeType: String): Boolean = mimeType == HTML || mimeType == "application/xhtml+xml"
}
