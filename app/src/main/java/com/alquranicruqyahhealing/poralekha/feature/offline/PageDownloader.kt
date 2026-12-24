package com.alquranicruqyahhealing.poralekha.feature.offline

import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttpException
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.nio.charset.Charset
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicLong
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runInterruptible
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import okhttp3.Call
import okhttp3.Callback
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response

/** Limits of the download engine. The defaults are the production values; tests shrink them. */
internal data class OfflineConfig(
    /** Requests in flight at once, over all pages being downloaded. */
    val maxParallel: Int = 4,
    /** Tries per file before the page is given up as "network problem". */
    val maxAttempts: Int = 3,
    /** Wait before the second try; doubled for each further one. */
    val retryDelayMillis: Long = 1_000,
    /** A single file above this is left out (the page itself: the download fails). */
    val maxFileBytes: Long = 64L * 1024 * 1024,
    /** Everything one page may store. */
    val maxPageBytes: Long = 256L * 1024 * 1024,
    /** Stylesheets are read into memory to find their fonts and images; larger ones are left out. */
    val maxStylesheetBytes: Long = 2L * 1024 * 1024,
    val maxFilesPerPage: Int = 3_000,
    /** Free space that must remain on the device. */
    val minFreeBytes: Long = 24L * 1024 * 1024,
    /** How long a saved page counts as fresh before the server is asked again. */
    val revalidateIntervalMillis: Long = 10 * 60_000L,
    /** After a failed check, wait this long before asking again. */
    val revalidateRetryMillis: Long = 2 * 60_000L,
    /** Total time a page open may wait for the server before the saved copy is shown. */
    val revalidateTimeoutMillis: Long = 6_000,
    /** Which page URLs may be saved. */
    val acceptsPage: (String) -> Boolean = com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls::isSiteUrl,
)

internal class PageTooLargeException : IOException("page exceeds the offline size limit")

internal class NoSpaceException : IOException("not enough free space")

/**
 * Streams [source] into [target]. Returns false, keeping nothing, when it is longer than
 * [maxBytes]. With [sniffCode] set, a Vercel checkpoint page arriving in place of the content is
 * reported as [SiteBlockedException] with that status code. A failed copy leaves no file behind.
 */
internal fun copyLimited(source: InputStream, target: File, maxBytes: Long, sniffCode: Int?): Boolean {
    target.parentFile?.mkdirs()
    var complete = false
    try {
        var written = 0L
        val head = StringBuilder()
        val buffer = ByteArray(32 * 1024)
        source.use { input ->
            target.outputStream().use { output ->
                while (true) {
                    val read = input.read(buffer)
                    if (read < 0) {
                        complete = true
                        break
                    }
                    if (sniffCode != null && head.length < SNIFF_BYTES) {
                        head.append(String(buffer, 0, minOf(read, SNIFF_BYTES), Charsets.ISO_8859_1))
                        if (SiteHttp.isCheckpointBody(head.toString())) throw SiteBlockedException(sniffCode)
                    }
                    written += read
                    if (written > maxBytes) break
                    output.write(buffer, 0, read)
                }
            }
        }
    } finally {
        if (!complete) target.delete()
    }
    return complete
}

private const val SNIFF_BYTES = 4096

/** Suspends until the response headers arrive; cancelling the coroutine cancels the call. */
internal suspend fun Call.await(): Response = suspendCancellableCoroutine { continuation ->
    continuation.invokeOnCancellation { cancel() }
    enqueue(object : Callback {
        override fun onFailure(call: Call, e: IOException) {
            continuation.resumeWithException(e)
        }

        override fun onResponse(call: Call, response: Response) {
            continuation.resume(response) { _, _, _ -> response.close() }
        }
    })
}

/**
 * Downloads one page with everything it needs into the [OfflineStore].
 *
 * - The page's HTML is streamed to disk, then scanned ([ResourceExtractor]); stylesheets are
 *   scanned in turn for imports, fonts and images.
 * - Files already in the store are not fetched again, so a failed or interrupted download
 *   resumes where it stopped and pages share common files.
 * - Requests to the page's own origin carry the WebView cookies and user agent ([SiteHttp]);
 *   a Vercel checkpoint answer (403/429 or its HTML) aborts the page and is never stored.
 * - A file that answers 4xx is left out (it is broken on the live page too); connection errors
 *   and 5xx are retried with a growing delay and then fail the page.
 */
internal class PageDownloader(
    private val store: OfflineStore,
    private val client: OkHttpClient,
    private val siteHttp: SiteHttp,
    private val config: OfflineConfig,
    private val gate: Semaphore,
) {
    class Summary(val title: String, val bytes: Long, val files: Int, val skipped: Int)

    /**
     * @param refreshDocument fetch the HTML again even when it is stored (the page changed)
     * @param onProgress called with (files finished, files known so far) from several threads
     */
    suspend fun download(
        pageKey: String,
        refreshDocument: Boolean = false,
        onProgress: (done: Int, total: Int) -> Unit = { _, _ -> },
    ): Summary = withContext(Dispatchers.IO) {
        val page = OfflineUrls.parse(pageKey) ?: throw SiteHttpException(400)
        val dir = store.pageDir(pageKey).apply { mkdirs() }
        if (dir.usableSpace < config.minFreeBytes) throw NoSpaceException()
        val run = Run(pageKey, page, dir, onProgress)
        try {
            run.execute(refreshDocument).also { store.markComplete(pageKey) }
        } finally {
            withContext(NonCancellable) { runCatching { store.saveManifest(pageKey) } }
        }
    }

    private inner class Run(
        val pageKey: String,
        val page: HttpUrl,
        val dir: File,
        val onProgress: (Int, Int) -> Unit,
    ) {
        val documentKey = page.toString()
        val seen: MutableSet<String> = ConcurrentHashMap.newKeySet()
        val done = AtomicInteger()
        val total = AtomicInteger(1)
        val skipped = AtomicInteger()
        val bytes = AtomicLong()

        suspend fun execute(refreshDocument: Boolean): Summary {
            seen += documentKey
            val stored = if (refreshDocument) null else store.reference(pageKey, documentKey)
            val document = stored ?: retrying(optional = false) { gate.withPermit { fetchDocument(refreshDocument) } }!!
            finished(document)

            var title = ""
            if (MimeTypes.isHtml(document.mimeType)) {
                val scan = runInterruptible {
                    document.file.bufferedReader(charset(document.charset)).use { ResourceExtractor.scanHtml(it, documentKey) }
                }
                title = scan.title
                val refs = scan.refs.take(config.maxFilesPerPage)
                total.addAndGet(refs.size)
                onProgress(done.get(), total.get())
                coroutineScope { refs.forEach { launch { process(it, depth = 0) } } }
            }
            return Summary(title, bytes.get(), done.get(), skipped.get())
        }

        private suspend fun process(ref: ResourceRef, depth: Int) {
            val keyUrl = OfflineUrls.parse(ref.url)
            val source = keyUrl?.let { OfflineUrls.sourceOf(it).toHttpUrlOrNull() }
            if (keyUrl == null || source == null || !seen.add(keyUrl.toString())) return skip(counted = false)
            val key = keyUrl.toString()
            val mirrored = source != keyUrl
            val foreign = !OfflineUrls.sameOrigin(source, page)
            // Leave out what the WebView could not use from disk anyway: mixed content, and files
            // of other hosts requested in CORS mode under their real URL (see OfflineUrls.mirror).
            if ((page.isHttps && !source.isHttps) || (foreign && ref.cors && !mirrored)) return skip()

            val existing = store.reference(pageKey, key)
            val nested = if (existing != null) {
                finished(existing)
                if (existing.mimeType == MimeTypes.CSS) storedStylesheetRefs(existing) else emptyList()
            } else {
                retrying(optional = true) { gate.withPermit { fetch(key, source, foreign) } } ?: return skip()
            }
            if (nested.isEmpty() || depth >= MAX_STYLESHEET_DEPTH) return
            val fresh = nested.take(config.maxFilesPerPage)
            total.addAndGet(fresh.size)
            coroutineScope { fresh.forEach { launch { process(it, depth + 1) } } }
        }

        /**
         * Runs [block] up to `maxAttempts` times. For an [optional] file a 4xx answer gives null
         * ("leave it out": it is missing on the live page too).
         */
        private suspend fun <T : Any> retrying(optional: Boolean, block: suspend () -> T?): T? {
            var wait = config.retryDelayMillis
            var attempt = 1
            while (true) {
                try {
                    return block()
                } catch (e: SiteBlockedException) {
                    throw e
                } catch (e: PageTooLargeException) {
                    throw e
                } catch (e: SiteHttpException) {
                    if (e.code < 500) if (optional) return null else throw e
                    if (attempt >= config.maxAttempts) throw e
                } catch (e: IOException) {
                    currentCoroutineContext().ensureActive()
                    if (attempt >= config.maxAttempts) throw e
                }
                attempt++
                delay(wait)
                wait *= 2
            }
        }

        private fun request(url: HttpUrl, withCookies: Boolean): Request {
            val request = siteHttp.request(url.toString())
            return if (withCookies) request else request.newBuilder().removeHeader("Cookie").build()
        }

        private suspend fun open(url: HttpUrl, foreign: Boolean): Response {
            val response = client.newCall(request(url, withCookies = !foreign)).await()
            if (response.isSuccessful) return response
            val code = response.code
            response.close()
            throw if (!foreign && SiteHttp.isBlockedStatus(code)) SiteBlockedException(code) else SiteHttpException(code)
        }

        private suspend fun fetchDocument(replace: Boolean): StoredEntry {
            val response = open(page, foreign = false)
            return response.use {
                val contentType = response.header("Content-Type")
                val mime = MimeTypes.resolve(contentType, documentKey)
                val temp = tempFile(documentKey)
                if (!copy(response, temp, sniffCheckpoint = true)) throw PageTooLargeException()
                val found = Validators(response.header("ETag"), response.header("Last-Modified"))
                val replaced = if (replace) store.replace(documentKey, temp, found) else null
                replaced?.also { store.reference(pageKey, documentKey) }
                    ?: store.commit(pageKey, documentKey, temp, mime, textCharset(mime, contentType))
                        .also { store.setValidators(documentKey, found) }
            }
        }

        /** Fetches and stores one sub-resource. @return what it references in turn (stylesheets only) */
        private suspend fun fetch(key: String, source: HttpUrl, foreign: Boolean): List<ResourceRef>? {
            val response = open(source, foreign)
            return response.use {
                val contentType = response.header("Content-Type")
                val mime = MimeTypes.resolve(contentType, source.toString())
                val temp = tempFile(key)
                if (mime != MimeTypes.CSS) {
                    if (!copy(response, temp, sniffCheckpoint = !foreign)) return@use null
                    finished(store.commit(pageKey, key, temp, mime, textCharset(mime, contentType)))
                    return@use emptyList()
                }
                val raw = runInterruptible { response.body?.byteStream()?.use { readLimited(it, config.maxStylesheetBytes) } } ?: return@use null
                var css = String(raw, charset(MimeTypes.charsetOf(contentType)))
                if (!foreign && SiteHttp.isCheckpointBody(css)) throw SiteBlockedException(response.code)
                // A stylesheet of another host is stored with absolute references: files of other
                // hosts as same-origin mirror URLs (no CORS needed), the page's own as they are.
                if (foreign) css = ResourceExtractor.rewriteCss(css, source.toString(), ::mirrorIfForeign)
                runInterruptible { temp.writeText(css, Charsets.UTF_8) }
                val entry = store.commit(pageKey, key, temp, MimeTypes.CSS, "utf-8")
                finished(entry)
                // Whichever copy won the commit is the one that will be served: scan that one.
                storedStylesheetRefs(entry)
            }
        }

        private fun mirrorIfForeign(absolute: String): String? {
            val url = absolute.toHttpUrlOrNull() ?: return null
            return if (OfflineUrls.sameOrigin(url, page)) absolute else OfflineUrls.mirror(page, url)
        }

        private suspend fun storedStylesheetRefs(entry: StoredEntry): List<ResourceRef> {
            if (entry.bytes > config.maxStylesheetBytes) return emptyList()
            val css = runInterruptible { runCatching { entry.file.readText(charset(entry.charset)) }.getOrNull() } ?: return emptyList()
            return ResourceExtractor.scanCss(css, entry.key)
        }

        /**
         * Streams the body into [target]. False when it is larger than the per-file limit (nothing
         * is kept). A checkpoint page arriving in place of the file aborts the download.
         */
        private suspend fun copy(response: Response, target: File, sniffCheckpoint: Boolean): Boolean {
            val body = response.body ?: throw IOException("empty response")
            if (body.contentLength() > config.maxFileBytes) return false
            return runInterruptible {
                copyLimited(body.byteStream(), target, config.maxFileBytes, if (sniffCheckpoint) response.code else null)
            }
        }

        private fun readLimited(input: InputStream, limit: Long): ByteArray? {
            val out = java.io.ByteArrayOutputStream()
            val buffer = ByteArray(16 * 1024)
            while (true) {
                val read = input.read(buffer)
                if (read < 0) return out.toByteArray()
                if (out.size() + read > limit) return null
                out.write(buffer, 0, read)
            }
        }

        private fun tempFile(key: String): File = File(dir, OfflineUrls.hash(key).take(32) + OfflineStore.PART_SUFFIX)

        private fun finished(entry: StoredEntry) {
            if (bytes.addAndGet(entry.bytes) > config.maxPageBytes) throw PageTooLargeException()
            onProgress(done.incrementAndGet(), total.get())
        }

        private fun skip(counted: Boolean = true) {
            if (counted) skipped.incrementAndGet()
            onProgress(done.get(), total.decrementAndGet())
        }
    }

    private fun textCharset(mime: String, contentType: String?): String? =
        if (MimeTypes.isText(mime)) MimeTypes.charsetOf(contentType) ?: "utf-8" else null

    private fun charset(name: String?): Charset =
        name?.let { runCatching { Charset.forName(it) }.getOrNull() } ?: Charsets.UTF_8

    private companion object {
        const val MAX_STYLESHEET_DEPTH = 3
    }
}
