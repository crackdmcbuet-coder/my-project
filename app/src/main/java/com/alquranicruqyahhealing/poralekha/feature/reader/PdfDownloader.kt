package com.alquranicruqyahhealing.poralekha.feature.reader

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttpException
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.security.MessageDigest
import kotlin.coroutines.coroutineContext
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Call
import okhttp3.OkHttpClient
import okhttp3.Response

/** The server answered with something that is not a PDF (an HTML page, an empty body…). */
class NotPdfException : IOException("not a PDF")

class PdfTooLargeException(val bytes: Long) : IOException("PDF too large: $bytes")

/**
 * Downloads PDFs into the app's cache for the in-app viewer. Requests carry the WebView's
 * cookies and exactly the reader's user agent, so a Vercel clearance earned in the reader holds
 * here too. A checkpoint answer (403/429, or the interstitial's HTML) is reported as
 * [SiteBlockedException]; only a body that starts like a PDF is ever kept, and it is moved into
 * place in one step, so a broken download cannot be mistaken for a file.
 */
class PdfDownloader(
    private val client: OkHttpClient,
    private val siteHttp: SiteHttp,
    private val directory: File,
) {
    /** Where the PDF of [url] lives once downloaded. */
    fun fileFor(url: String): File = File(directory, sha256(SiteUrls.normalise(url)).take(40) + ".pdf")

    /** The downloaded copy, or null when there is none (or it is not a PDF after all). */
    fun cached(url: String): File? = fileFor(url).takeIf { it.isFile && looksLikePdf(it) }

    fun delete(url: String) {
        fileFor(url).delete()
    }

    /**
     * @param onProgress bytes so far and the total when the server told it (else null); called
     * on the IO dispatcher, a few times per second at most
     * @throws SiteBlockedException the Vercel checkpoint answered instead of the file
     * @throws SiteHttpException any other HTTP error
     * @throws NotPdfException the body is not a PDF
     */
    suspend fun download(url: String, onProgress: (bytes: Long, total: Long?) -> Unit = { _, _ -> }): File =
        withContext(Dispatchers.IO) {
            val base = siteHttp.request(url)
            val request = base.newBuilder()
                .header("User-Agent", ReaderUserAgent.of(base.header("User-Agent")))
                .header("Accept", "application/pdf,*/*;q=0.8")
                .build()
            val partial = newPartial(url)
            try {
                cancellable(client.newCall(request)) { response -> receive(response, partial, onProgress) }
                keep(url, partial)
            } finally {
                partial.delete()
            }
        }

    /**
     * Keeps a copy of [input] (closed afterwards) as the PDF of [url], as if it had been
     * downloaded. Null, keeping nothing, when it is not a PDF.
     */
    @Throws(IOException::class)
    fun store(url: String, input: InputStream): File? = input.use {
        val partial = newPartial(url)
        try {
            partial.outputStream().use { out -> input.copyTo(out) }
            if (looksLikePdf(partial)) keep(url, partial) else null
        } finally {
            partial.delete()
        }
    }

    /**
     * Runs [call] and [block] on its response, blocking this thread. Cancelling the coroutine
     * cancels the call, so a stalled read ends at once instead of after its timeout.
     */
    private suspend fun cancellable(call: Call, block: suspend (Response) -> Unit) = coroutineScope {
        val watcher = launch(start = CoroutineStart.UNDISPATCHED) {
            try {
                awaitCancellation()
            } finally {
                call.cancel() // does nothing once the call has ended normally
            }
        }
        try {
            call.execute().use { block(it) }
        } catch (e: IOException) {
            coroutineContext.ensureActive() // cancelled: not a network problem
            throw e
        } finally {
            watcher.cancel()
        }
    }

    private suspend fun receive(response: Response, partial: File, onProgress: (Long, Long?) -> Unit) {
        val code = response.code
        if (SiteHttp.isBlockedStatus(code)) throw SiteBlockedException(code)
        if (!response.isSuccessful) throw SiteHttpException(code)
        val body = response.body ?: throw NotPdfException()
        val total = body.contentLength().takeIf { it > 0 }
        if (total != null && total > MAX_BYTES) throw PdfTooLargeException(total)
        val source = body.source()
        // Look before writing: the checkpoint can also arrive with status 200.
        source.request(HEAD_BYTES)
        val head = source.buffer.snapshot(minOf(source.buffer.size, HEAD_BYTES).toInt()).toByteArray()
        if (!isPdfHeader(head)) {
            val text = String(head, Charsets.ISO_8859_1)
            throw if (SiteHttp.isCheckpointBody(text)) SiteBlockedException(code) else NotPdfException()
        }
        var written = 0L
        var lastReport = 0L
        partial.outputStream().use { out ->
            val buffer = ByteArray(64 * 1024)
            while (true) {
                coroutineContext.ensureActive()
                val read = source.read(buffer)
                if (read < 0) break
                out.write(buffer, 0, read)
                written += read
                if (written > MAX_BYTES) throw PdfTooLargeException(written)
                val now = System.nanoTime()
                if (now - lastReport > REPORT_EVERY_NANOS) {
                    lastReport = now
                    onProgress(written, total)
                }
            }
        }
        if (total != null && written < total) throw IOException("PDF cut short: $written of $total bytes")
        onProgress(written, total)
    }

    /**
     * A temporary file of its own for every attempt: a cancelled download may still be winding
     * down while the next one for the same PDF is already writing. Files a killed process left
     * behind are cleared on the way.
     */
    private fun newPartial(url: String): File {
        directory.mkdirs()
        val partial = File.createTempFile(fileFor(url).nameWithoutExtension, PART_SUFFIX, directory)
        val staleBefore = partial.lastModified() - STALE_PART_MS
        directory.listFiles { file -> file.name.endsWith(PART_SUFFIX) && file.lastModified() < staleBefore }
            ?.forEach { it.delete() }
        return partial
    }

    private fun keep(url: String, partial: File): File {
        val target = fileFor(url)
        target.delete()
        if (!partial.renameTo(target)) throw IOException("could not store the PDF")
        prune(keep = target)
        return target
    }

    /** The cache keeps the most recently used few PDFs; the system may clear it at any time anyway. */
    private fun prune(keep: File) {
        val files = directory.listFiles { file -> file.isFile && file.name.endsWith(".pdf") } ?: return
        files.filter { it != keep }
            .sortedByDescending { it.lastModified() }
            .drop(MAX_FILES - 1)
            .forEach { it.delete() }
    }

    companion object {
        const val MAX_BYTES = 200L * 1024 * 1024
        private const val MAX_FILES = 6
        private const val HEAD_BYTES = 4096L
        private const val PART_SUFFIX = ".part"
        private const val STALE_PART_MS = 60 * 60_000L
        private const val REPORT_EVERY_NANOS = 150_000_000L
        private val MAGIC = "%PDF-".toByteArray(Charsets.US_ASCII)

        /** A PDF starts with "%PDF-", possibly after a little junk (the spec allows 1 KB of it). */
        fun isPdfHeader(head: ByteArray): Boolean {
            val limit = minOf(head.size - MAGIC.size, 1024)
            for (start in 0..limit) {
                if (MAGIC.indices.all { head[start + it] == MAGIC[it] }) return true
            }
            return false
        }

        fun looksLikePdf(file: File): Boolean = runCatching {
            file.inputStream().use { input ->
                val head = ByteArray(1024 + MAGIC.size)
                val read = input.read(head)
                read > 0 && isPdfHeader(head.copyOf(read))
            }
        }.getOrDefault(false)

        private fun sha256(text: String): String =
            MessageDigest.getInstance("SHA-256").digest(text.toByteArray(Charsets.UTF_8))
                .joinToString("") { ((it.toInt() and 0xff) + 0x100).toString(16).substring(1) }
    }
}
