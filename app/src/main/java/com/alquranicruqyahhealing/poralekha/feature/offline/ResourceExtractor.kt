package com.alquranicruqyahhealing.poralekha.feature.offline

import java.io.Reader
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import org.jsoup.nodes.Element
import org.jsoup.parser.Parser
import org.jsoup.parser.StreamParser

/** Something a page needs besides its own HTML. */
internal data class ResourceRef(
    /** Absolute URL as the browser would request it (fragment removed). */
    val url: String,
    /** Stylesheets are parsed for further references; everything else is stored as it is. */
    val stylesheet: Boolean = false,
    /** Requested by the browser in CORS mode (fonts, `crossorigin` elements, module scripts). */
    val cors: Boolean = false,
)

internal class PageScan(val title: String, val refs: List<ResourceRef>)

/**
 * Finds the sub-resources of a page: images (`src`, `srcset`, lazy `data-src`), media and their
 * posters, stylesheets, icons, preloads, scripts, and `url(…)` / `@import` inside inline CSS.
 * Links to other pages (`a`, `iframe`) are not followed.
 */
internal object ResourceExtractor {
    private const val QUERY =
        "title, link[href], script[src], style, [style], img, source, video, audio, track, " +
            "input[type=image], embed[src], image, use"

    /** Inline CSS longer than this is not scanned (a page-sized data blob, not a stylesheet). */
    private const val MAX_INLINE_CSS = 4 * 1024 * 1024

    /**
     * Streams through the HTML and drops every element once it is looked at, so a page of many
     * megabytes (inline base64 images) never has to sit in memory as a whole DOM.
     * A `<base href>` in the page is honoured.
     */
    fun scanHtml(html: Reader, baseUrl: String): PageScan {
        val refs = LinkedHashMap<String, ResourceRef>()
        var title = ""
        StreamParser(Parser.htmlParser()).parse(html, baseUrl).use { parser ->
            while (true) {
                val el = parser.selectNext(QUERY) ?: break
                when (el.normalName()) {
                    "title" -> if (title.isEmpty() && el.parents().none { it.normalName() == "svg" }) title = el.text().trim()
                    "link" -> link(el, refs)
                    "script" -> attr(refs, el, "src", cors = el.hasAttr("crossorigin") || el.attr("type").equals("module", true))
                    "style" -> css(el.data(), el.baseUri(), refs)
                    "img", "source", "video", "audio", "track", "input", "embed" -> media(el, refs)
                    "image", "use" -> for (name in listOf("href", "xlink:href")) attr(refs, el, name)
                }
                if (el.hasAttr("style")) css(el.attr("style"), el.baseUri(), refs)
                el.remove()
            }
        }
        return PageScan(title, refs.values.toList())
    }

    fun scanHtml(html: String, baseUrl: String): PageScan = scanHtml(html.reader(), baseUrl)

    private fun link(el: Element, refs: MutableMap<String, ResourceRef>) {
        val rel = el.attr("rel").lowercase().split(Regex("\\s+")).toSet()
        val cors = el.hasAttr("crossorigin")
        when {
            "stylesheet" in rel -> attr(refs, el, "href", stylesheet = true, cors = cors)
            "icon" in rel || "apple-touch-icon" in rel || "manifest" in rel -> attr(refs, el, "href", cors = cors)
            "modulepreload" in rel -> attr(refs, el, "href", cors = true)
            "preload" in rel -> when (el.attr("as").lowercase()) {
                "style" -> attr(refs, el, "href", stylesheet = true, cors = cors)
                "font" -> attr(refs, el, "href", cors = true)
                "script", "image" -> attr(refs, el, "href", cors = cors)
            }
        }
    }

    private fun media(el: Element, refs: MutableMap<String, ResourceRef>) {
        val cors = el.hasAttr("crossorigin")
        for (name in listOf("src", "data-src", "poster")) attr(refs, el, name, cors = cors)
        for (name in listOf("srcset", "data-srcset")) {
            val value = el.attr(name)
            if (value.isBlank() || "data:" in value) continue
            val base = el.baseUri().toHttpUrlOrNull()
            for (candidate in value.split(',')) {
                val url = candidate.trim().substringBefore(' ')
                if (url.isNotEmpty()) add(refs, resolve(base, url).orEmpty(), cors = cors)
            }
        }
    }

    /** Adds the URL in attribute [name]; empty values, `#fragment` and `data:` references are not files. */
    private fun attr(
        refs: MutableMap<String, ResourceRef>,
        el: Element,
        name: String,
        stylesheet: Boolean = false,
        cors: Boolean = false,
    ) {
        val raw = el.attr(name).trim()
        if (raw.isEmpty() || raw.startsWith("#") || raw.startsWith("data:", ignoreCase = true)) return
        add(refs, el.absUrl(name), stylesheet, cors)
    }

    private fun css(text: String, baseUrl: String, refs: MutableMap<String, ResourceRef>) {
        if (text.length > MAX_INLINE_CSS || ("url(" !in text && "@import" !in text)) return
        for (ref in scanCss(text, baseUrl)) refs.putIfAbsent(ref.url, ref)
    }

    private fun add(refs: MutableMap<String, ResourceRef>, url: String, stylesheet: Boolean = false, cors: Boolean = false) {
        val key = OfflineUrls.key(url) ?: return
        refs.putIfAbsent(key, ResourceRef(key, stylesheet, cors))
    }

    // --- CSS -------------------------------------------------------------------------------

    private val COMMENT = Regex("""/\*.*?\*/""", RegexOption.DOT_MATCHES_ALL)
    private val FONT_FACE = Regex("""@font-face\s*\{[^}]*\}""", RegexOption.IGNORE_CASE)

    /** `@import "x"` / `@import url(x)` (group 1-3) or a plain `url(x)` (group 4-6). */
    private val REFERENCE = Regex(
        """@import\s+(?:url\(\s*)?(?:"([^"]*)"|'([^']*)'|([^\s"');]+))|url\(\s*(?:"([^"]*)"|'([^']*)'|([^\s"')]+))\s*\)""",
        RegexOption.IGNORE_CASE,
    )

    private class CssReference(val range: IntRange, val raw: String, val import: Boolean, val font: Boolean)

    private fun references(css: String): List<CssReference> {
        val hidden = COMMENT.findAll(css).map { it.range }.toList()
        val fontFaces = FONT_FACE.findAll(css).map { it.range }.toList()
        return REFERENCE.findAll(css).mapNotNull { match ->
            val start = match.range.first
            if (hidden.any { start in it }) return@mapNotNull null
            val group = (1..6).firstOrNull { match.groups[it] != null } ?: return@mapNotNull null
            val raw = match.groups[group]!!
            val value = raw.value.trim()
            if (value.isEmpty() || value.startsWith("#") || !isFetchable(value)) return@mapNotNull null
            CssReference(raw.range, value, import = group <= 3, font = fontFaces.any { start in it })
        }.toList()
    }

    private fun isFetchable(reference: String): Boolean {
        val scheme = reference.substringBefore(':', "").lowercase()
        return scheme.isEmpty() || scheme == "http" || scheme == "https" || !scheme.all { it.isLetterOrDigit() || it in "+.-" }
    }

    private fun resolve(base: HttpUrl?, reference: String): String? =
        (base?.resolve(reference) ?: reference.toHttpUrlOrNull())?.let { OfflineUrls.key(it.toString()) }

    /** The files a stylesheet at [baseUrl] pulls in: imported stylesheets, fonts, images. */
    fun scanCss(css: String, baseUrl: String): List<ResourceRef> {
        val base = baseUrl.toHttpUrlOrNull()
        val refs = LinkedHashMap<String, ResourceRef>()
        for (reference in references(css)) {
            val url = resolve(base, unescape(reference.raw)) ?: continue
            refs.putIfAbsent(url, ResourceRef(url, stylesheet = reference.import, cors = reference.font))
        }
        return refs.values.toList()
    }

    /**
     * Returns [css] with every reference replaced by `map(absoluteUrl)`; a null result keeps the
     * reference as written. Used to point the files of a foreign stylesheet at their mirror URLs.
     */
    fun rewriteCss(css: String, baseUrl: String, map: (String) -> String?): String {
        val base = baseUrl.toHttpUrlOrNull()
        val out = StringBuilder(css.length + 256)
        var position = 0
        for (reference in references(css)) {
            val absolute = resolve(base, unescape(reference.raw)) ?: continue
            val replacement = map(absolute) ?: continue
            out.append(css, position, reference.range.first).append(replacement)
            position = reference.range.last + 1
        }
        return out.append(css, position, css.length).toString()
    }

    private fun unescape(value: String): String = if ('\\' in value) value.replace(Regex("""\\(.)"""), "$1") else value
}
