package com.alquranicruqyahhealing.poralekha.feature.reader

import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttpException
import com.alquranicruqyahhealing.poralekha.core.net.SiteIdentity
import java.io.File
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.SocketPolicy
import okio.Buffer
import org.junit.After
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class PdfDownloaderTest {
    @get:Rule
    val temp = TemporaryFolder()

    private val server = MockWebServer()
    private val identity = object : SiteIdentity {
        override fun userAgent(): String = "Mozilla/5.0 (Linux; Android 14) TestWebView"
        override fun cookies(url: String): String = "_vcrcs=cleared"
    }
    private val client = OkHttpClient()
    private lateinit var directory: File
    private lateinit var downloader: PdfDownloader

    private val checkpoint: String =
        checkNotNull(javaClass.getResource("/fixtures/vercel-checkpoint.html")).readText(Charsets.UTF_8)
    private val pdf: ByteArray = ("%PDF-1.7\n%âãÏÓ\n" + "1 0 obj << /Type /Catalog >> endobj\n".repeat(6000) + "%%EOF\n")
        .toByteArray(Charsets.ISO_8859_1)

    @Before
    fun setUp() {
        server.start()
        directory = File(temp.root, "shared/reader-pdf")
        downloader = PdfDownloader(client, SiteHttp(client, identity), directory)
    }

    @After
    fun tearDown() = server.shutdown()

    private fun url(path: String = "/gk/Medical-GK-Master.pdf") = server.url(path).toString()
    private fun pdfResponse() = MockResponse().setHeader("Content-Type", "application/pdf").setBody(Buffer().write(pdf))
    private fun leftovers() = directory.listFiles().orEmpty().map { it.name }

    @Test
    fun `stores the pdf and reports progress up to the full size`() = runBlocking {
        server.enqueue(pdfResponse())
        val progress = mutableListOf<Pair<Long, Long?>>()
        val file = downloader.download(url()) { bytes, total -> progress += bytes to total }

        assertArrayEquals(pdf, file.readBytes())
        assertEquals(downloader.fileFor(url()), file)
        assertEquals(file, downloader.cached(url()))
        assertEquals(pdf.size.toLong() to pdf.size.toLong(), progress.last())
        assertTrue(progress.zipWithNext().all { (a, b) -> a.first <= b.first })
        assertEquals(listOf(file.name), leftovers())
    }

    @Test
    fun `sends the webview cookies and exactly the reader's user agent`() = runBlocking {
        server.enqueue(pdfResponse())
        downloader.download(url())
        val request = server.takeRequest()
        assertEquals("_vcrcs=cleared", request.getHeader("Cookie"))
        assertEquals("Mozilla/5.0 (Linux; Android 14) TestWebView ${ReaderUserAgent.SUFFIX}", request.getHeader("User-Agent"))
    }

    @Test
    fun `a checkpoint status is reported as blocked and nothing is kept`() {
        for (code in listOf(403, 429)) {
            server.enqueue(MockResponse().setResponseCode(code).setBody(checkpoint))
            val error = assertThrows(SiteBlockedException::class.java) { runBlocking { downloader.download(url()) } }
            assertEquals(code, error.code)
        }
        assertNull(downloader.cached(url()))
        assertTrue(leftovers().isEmpty())
    }

    @Test
    fun `the checkpoint page served with status 200 is never stored as a pdf`() {
        server.enqueue(MockResponse().setHeader("Content-Type", "application/pdf").setBody(checkpoint))
        assertThrows(SiteBlockedException::class.java) { runBlocking { downloader.download(url()) } }
        assertNull(downloader.cached(url()))
        assertTrue(leftovers().isEmpty())
    }

    @Test
    fun `other html or an empty body is not a pdf`() {
        server.enqueue(MockResponse().setBody("<!doctype html><title>404: NOT_FOUND</title>"))
        assertThrows(NotPdfException::class.java) { runBlocking { downloader.download(url()) } }
        server.enqueue(MockResponse().setBody(""))
        assertThrows(NotPdfException::class.java) { runBlocking { downloader.download(url()) } }
        assertTrue(leftovers().isEmpty())
    }

    @Test
    fun `http errors keep their status`() {
        server.enqueue(MockResponse().setResponseCode(404).setBody("not found"))
        val error = assertThrows(SiteHttpException::class.java) { runBlocking { downloader.download(url()) } }
        assertEquals(404, error.code)
    }

    @Test
    fun `a download cut off half way leaves no file and keeps the previous copy`() {
        server.enqueue(pdfResponse())
        val good = runBlocking { downloader.download(url()) }

        server.enqueue(pdfResponse().setSocketPolicy(SocketPolicy.DISCONNECT_DURING_RESPONSE_BODY))
        assertThrows(IOException::class.java) { runBlocking { downloader.download(url()) } }
        assertArrayEquals(pdf, good.readBytes())
        assertEquals(listOf(good.name), leftovers())
    }

    @Test
    fun `a cached file that is not a pdf is not offered`() {
        directory.mkdirs()
        downloader.fileFor(url()).writeText(checkpoint)
        assertNull(downloader.cached(url()))
        downloader.delete(url())
        assertFalse(downloader.fileFor(url()).exists())
    }

    @Test
    fun `each document has its own file and the fragment does not matter`() {
        assertEquals(downloader.fileFor(url("/a.pdf")), downloader.fileFor(url("/a.pdf") + "#page=4"))
        assertNotEquals(downloader.fileFor(url("/a.pdf")), downloader.fileFor(url("/b.pdf")))
        assertNotEquals(downloader.fileFor(url("/a.pdf")), downloader.fileFor(url("/a.pdf?v=2")))
        assertTrue(downloader.fileFor(url("/a.pdf")).name.matches(Regex("[0-9a-f]{40}\\.pdf")))
    }

    @Test
    fun `old downloads are pruned, the newest stay`() = runBlocking {
        val files = (1..8).map { index ->
            server.enqueue(pdfResponse())
            downloader.download(url("/doc-$index.pdf")).also { it.setLastModified(1_700_000_000_000 + index * 60_000L) }
        }
        val kept = leftovers().toSet()
        assertTrue(files.last().name in kept)
        assertFalse(files.first().name in kept)
        assertTrue(kept.size <= 6)
    }

    @Test
    fun `pdf header detection`() {
        assertTrue(PdfDownloader.isPdfHeader("%PDF-1.4\n".toByteArray()))
        assertTrue(PdfDownloader.isPdfHeader("\uFEFF\n\n%PDF-1.7".toByteArray()))
        assertFalse(PdfDownloader.isPdfHeader("<html>%PD".toByteArray()))
        assertFalse(PdfDownloader.isPdfHeader(ByteArray(0)))
        assertFalse(PdfDownloader.isPdfHeader("%PDF".toByteArray()))
        assertFalse(PdfDownloader.isPdfHeader((" ".repeat(2000) + "%PDF-1.7").toByteArray()))
    }

    @Test
    fun `a saved copy is taken over only when it is a pdf`() {
        assertNull(downloader.store(url(), "<html>".byteInputStream()))
        assertNull(downloader.cached(url()))
        val file = downloader.store(url(), pdf.inputStream())
        assertArrayEquals(pdf, file!!.readBytes())
        assertEquals(file, downloader.cached(url()))
        assertEquals(listOf(file.name), leftovers())
    }

    @Test
    fun `cancelling ends a stalled download at once`() = runBlocking {
        server.enqueue(MockResponse().setSocketPolicy(SocketPolicy.NO_RESPONSE))
        val job = launch(Dispatchers.Default) { downloader.download(url()) }
        server.takeRequest()
        val started = System.nanoTime()
        job.cancelAndJoin()
        assertTrue("took ${(System.nanoTime() - started) / 1_000_000} ms", System.nanoTime() - started < 4_000_000_000L)
        assertTrue(leftovers().isEmpty())
    }

    @Test
    fun `two downloads of one pdf do not write into each other`() = runBlocking {
        repeat(2) { server.enqueue(pdfResponse().throttleBody(64 * 1024L, 20, java.util.concurrent.TimeUnit.MILLISECONDS)) }
        List(2) { async(Dispatchers.IO) { downloader.download(url()) } }.awaitAll()
        assertArrayEquals(pdf, downloader.cached(url())!!.readBytes())
    }

    @Test
    fun `a very long page is rendered narrower than the bitmap limit`() {
        assertEquals(2160, PdfDocument.cappedWidth(2160, 1.41f))
        val width = PdfDocument.cappedWidth(2160, 20f)
        assertTrue(width in 1 until 2160)
        assertTrue(width.toLong() * (width * 20L) * 4 <= PdfDocument.MAX_BITMAP_BYTES)
    }
}
