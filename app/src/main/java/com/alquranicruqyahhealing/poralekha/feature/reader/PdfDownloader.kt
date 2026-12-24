package com.alquranicruqyahhealing.poralekha.feature.reader

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttpException
import java.io.File
import java.io.IOException
import java.security.MessageDigest
import kotlin.coroutines.coroutineContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient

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
            val target = fileFor(url)
            val partial = File(directory, target.name + ".part")
            directory.mkdirs()
            val base = siteHttp.request(url)
            val request = base.newBuilder()
                .header("User-Agent", ReaderUserAgent.of(base.header("User-Agent")))
                .header("Accept", "application/pdf,*/*;q=0.8")
                .build()
            try {
                client.newCall(request).execute().use { response ->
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
                target.delete()
                if (!partial.renameTo(target)) throw IOException("could not store the PDF")
                prune(keep = target)
                target
            } finally {
                partial.delete()
            }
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
