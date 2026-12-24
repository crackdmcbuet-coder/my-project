package com.alquranicruqyahhealing.poralekha.feature.offline

import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.mockwebserver.MockResponse
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** Downloading a page into the store: what is fetched, what is refused, and resuming. */
@RunWith(RobolectricTestRunner::class)
class OfflineDownloadTest {
    private var rigOrNull: OfflineRig? = null
    private val rig: OfflineRig get() = rigOrNull ?: OfflineRig().also { rigOrNull = it }
    private val checkpoint = OfflineRig.fixture("vercel-checkpoint.html")

    private fun rig(config: OfflineConfig): OfflineRig = OfflineRig(config).also { rigOrNull = it }

    @After
    fun tearDown() {
        rigOrNull?.close()
    }

    private fun OfflineManagerImpl.bytesOf(url: String): ByteArray? = intercept(url)?.open?.invoke()?.use { it.readBytes() }

    @Test
    fun `a page is saved with its images, script, font stylesheet and font`() = runBlocking {
        val page = rig.servePage("/bio/ch1.html")
        val manager = rig.manager()
        rig.queued("/bio/ch1.html", title = "")

        assertEquals(RunOutcome.DONE, manager.runDownload(page))

        val row = rig.dao.get(page)!!
        assertEquals(DownloadStatus.DONE, row.status)
        assertEquals("কোষ ও এর গঠন", row.title) // a blank title is taken from the page
        assertEquals(6, row.fileCount) // page, script, 2 images, font stylesheet, font
        assertNull(row.error)
        assertEquals(6, rig.dao.resourcesForPage(page).size)
        assertEquals(rig.storedFiles().sumOf { it.length() }, row.bytes)
        assertEquals(row.bytes, manager.totalBytes())

        assertEquals(rig.pageHtml(listOf("img/a.jpg", "img/b.jpg")), manager.bytesOf(page)!!.toString(Charsets.UTF_8))
        assertTrue(rig.image(0).contentEquals(manager.bytesOf(rig.url("/bio/img/a.jpg"))))
        assertTrue(rig.image(1).contentEquals(manager.bytesOf(rig.url("/bio/img/b.jpg"))))
        assertEquals("window.studySync = 1;", manager.bytesOf(rig.url(OfflineRig.SCRIPT))!!.toString(Charsets.UTF_8))
    }

    @Test
    fun `site requests carry the webview identity, requests to other hosts carry no cookie`() = runBlocking {
        val page = rig.servePage("/bio/ch1.html")
        rig.queued("/bio/ch1.html")
        rig.manager().runDownload(page)

        val requests = (1..rig.server.requestCount).map { rig.server.takeRequest() }.associateBy { it.path }
        assertEquals(OfflineRig.COOKIE, requests["/bio/ch1.html"]!!.getHeader("Cookie"))
        assertEquals(OfflineRig.USER_AGENT, requests["/bio/ch1.html"]!!.getHeader("User-Agent"))
        assertEquals(OfflineRig.COOKIE, requests["/bio/img/a.jpg"]!!.getHeader("Cookie"))
        val fontCss = requests[rig.foreignPath(OfflineRig.FONT_CSS)]!!
        assertNull(fontCss.getHeader("Cookie"))
        assertEquals(OfflineRig.USER_AGENT, fontCss.getHeader("User-Agent")) // Google picks woff2 by user agent
        assertNull(requests[rig.foreignPath(OfflineRig.FONT_FILE)]!!.getHeader("Cookie"))
    }

    @Test
    fun `google fonts are stored under same-origin mirror URLs so the webview needs no CORS`() = runBlocking {
        val page = rig.servePage("/bio/ch1.html")
        val manager = rig.manager()
        rig.queued("/bio/ch1.html")
        manager.runDownload(page)

        val mirror = OfflineUrls.mirror(page.toHttpUrl(), OfflineRig.FONT_FILE.toHttpUrl())
        val css = manager.intercept(OfflineRig.FONT_CSS)!!
        assertEquals("text/css", css.mimeType)
        assertEquals("utf-8", css.encoding)
        val text = css.open().use { it.readBytes().toString(Charsets.UTF_8) }
        assertTrue(text, "src: url($mirror) format('woff2')" in text)
        assertFalse("fonts.gstatic.com/s/" in text.replace(mirror, ""))

        val font = manager.intercept(mirror)!!
        assertEquals("font/woff2", font.mimeType)
        assertNull(font.encoding)
        assertTrue(rig.image(99, 900).contentEquals(font.open().use { it.readBytes() }))
        // The real font URL would be a cross-origin CORS request: it is left to the network.
        assertNull(manager.intercept(OfflineRig.FONT_FILE))
    }

    @Test
    fun `the all-in-one sample page is saved with all 192 slides, four requests at a time`() = runBlocking {
        val html = OfflineRig.fixture("offline_allinone_bio1-ch01.html")
        val page = rig.servePage("/allinone/bio1-ch01.html", images = emptyList())
        rig.serveHtml("/allinone/bio1-ch01.html", html)
        val slides = Regex("""src="(bio1-ch01/s/[^"]+\.jpg)"""").findAll(html).map { it.groupValues[1] }.toList()
        assertEquals(192, slides.size)
        slides.forEachIndexed { i, name -> rig.serveBytes("/allinone/$name", rig.image(i, 300), "image/jpeg") }
        rig.serve(
            rig.foreignPath("https://fonts.googleapis.com/css2?family=Hind+Siliguri:wght@400;500;600;700&family=Noto+Serif+Bengali:wght@600;700&display=swap"),
            "@font-face { font-family: 'Hind Siliguri'; src: url(${OfflineRig.FONT_FILE}); }",
            "text/css",
        )
        rig.latencyMillis = 3
        val manager = rig.manager()
        rig.queued("/allinone/bio1-ch01.html")
        val progress = ArrayList<DownloadProgress>()
        val watcher = launch(Dispatchers.Default) { manager.progress.collect { it[page]?.let(progress::add) } }

        assertEquals(RunOutcome.DONE, manager.runDownload(page))
        watcher.cancelAndJoin()

        val row = rig.dao.get(page)!!
        assertEquals(196, row.fileCount) // page + 192 slides + script + font stylesheet + font
        assertEquals(196, rig.totalHits())
        assertTrue("at most 4 requests at once, was ${rig.maxInFlight.get()}", rig.maxInFlight.get() in 2..4)
        assertTrue(rig.image(191, 300).contentEquals(manager.bytesOf(rig.url("/allinone/${slides[191]}"))))
        assertEquals(html, manager.bytesOf(page)!!.toString(Charsets.UTF_8))
        assertTrue(progress.isNotEmpty() && progress.all { it.done <= it.total && it.total <= 196 })
        assertTrue(manager.progress.value.isEmpty())
    }

    @Test
    fun `a 403 checkpoint fails with advice and stores nothing`() = runBlocking {
        val page = rig.url("/gk/GK-OneLine.html")
        rig.serveStatus("/gk/GK-OneLine.html", 403, checkpoint)
        val manager = rig.manager()
        rig.queued("/gk/GK-OneLine.html")

        assertEquals(RunOutcome.FAILED, manager.runDownload(page, finalAttempt = false))

        val row = rig.dao.get(page)!!
        assertEquals(DownloadStatus.FAILED, row.status)
        assertEquals(OfflineManagerImpl.MESSAGE_CHECKPOINT, row.error)
        assertNull(manager.intercept(page))
        assertTrue(rig.storedFiles().isEmpty())
        assertTrue(rig.dao.getAllResources().isEmpty())
        assertEquals("a checkpoint is not retried blindly", 1, rig.hits("/gk/GK-OneLine.html"))
    }

    @Test
    fun `a checkpoint page answered with status 200 is not stored either`() = runBlocking {
        val page = rig.url("/gk/GK-OneLine.html")
        rig.serveHtml("/gk/GK-OneLine.html", checkpoint)
        val manager = rig.manager()
        rig.queued("/gk/GK-OneLine.html")

        assertEquals(RunOutcome.FAILED, manager.runDownload(page))
        assertEquals(OfflineManagerImpl.MESSAGE_CHECKPOINT, rig.dao.get(page)!!.error)
        assertNull(manager.intercept(page))
        assertTrue(rig.storedFiles().isEmpty())
    }

    @Test
    fun `a checkpoint in the middle of a page stops it but keeps what was saved`() = runBlocking {
        val page = rig.servePage("/bio/ch1.html")
        rig.serveStatus("/bio/img/b.jpg", 429, "Too Many Requests")
        val manager = rig.manager()
        rig.queued("/bio/ch1.html")

        assertEquals(RunOutcome.FAILED, manager.runDownload(page))
        assertEquals(OfflineManagerImpl.MESSAGE_CHECKPOINT, rig.dao.get(page)!!.error)
        assertNotNull(manager.intercept(page))
        assertNull(manager.intercept(rig.url("/bio/img/b.jpg")))
    }

    @Test
    fun `a missing page fails for good, a missing image is simply left out`() = runBlocking {
        val manager = rig.manager()
        val missing = rig.queued("/nowhere.html")
        assertEquals(RunOutcome.FAILED, manager.runDownload(missing, finalAttempt = false))
        assertEquals(OfflineManagerImpl.MESSAGE_NOT_FOUND, rig.dao.get(missing)!!.error)
        assertEquals(1, rig.hits("/nowhere.html"))

        val page = rig.servePage("/bio/ch1.html", images = listOf("img/a.jpg", "img/gone.jpg"))
        rig.routes.remove("/bio/img/gone.jpg")
        rig.queued("/bio/ch1.html")
        assertEquals(RunOutcome.DONE, manager.runDownload(page))
        assertEquals(5, rig.dao.get(page)!!.fileCount)
        assertNull(manager.intercept(rig.url("/bio/img/gone.jpg")))
        assertEquals(1, rig.hits("/bio/img/gone.jpg"))
    }

    @Test
    fun `a flaky file is retried with a pause`() = runBlocking {
        val page = rig.servePage("/bio/ch1.html")
        var calls = 0
        rig.routes["/bio/img/a.jpg"] = {
            if (++calls < 3) MockResponse().setResponseCode(503)
            else MockResponse().setBody(okio.Buffer().write(rig.image(0))).setHeader("Content-Type", "image/jpeg")
        }
        val manager = rig.manager()
        rig.queued("/bio/ch1.html")

        assertEquals(RunOutcome.DONE, manager.runDownload(page))
        assertEquals(3, rig.hits("/bio/img/a.jpg"))
        assertTrue(rig.image(0).contentEquals(manager.bytesOf(rig.url("/bio/img/a.jpg"))))
    }

    @Test
    fun `a failed download resumes and fetches only what is missing`() = runBlocking {
        val images = (1..8).map { "img/s$it.jpg" }
        val page = rig.servePage("/bio/ch1.html", images = images)
        rig.serveStatus("/bio/img/s5.jpg", 500)
        val manager = rig.manager()
        rig.queued("/bio/ch1.html")

        // Not the last attempt: the page goes back to the queue.
        assertEquals(RunOutcome.RETRY, manager.runDownload(page, finalAttempt = false))
        assertEquals(DownloadStatus.QUEUED, rig.dao.get(page)!!.status)
        assertEquals(rig.config.maxAttempts, rig.hits("/bio/img/s5.jpg"))
        // The last attempt: failed, with a message.
        assertEquals(RunOutcome.FAILED, manager.runDownload(page, finalAttempt = true))
        val failed = rig.dao.get(page)!!
        assertEquals(DownloadStatus.FAILED, failed.status)
        assertEquals(OfflineManagerImpl.MESSAGE_NETWORK, failed.error)
        assertTrue(failed.fileCount in 1..11)
        assertEquals("the page itself is fetched once", 1, rig.hits("/bio/ch1.html"))

        // The connection is back: a new manager (a new app start) finishes the job.
        rig.serveBytes("/bio/img/s5.jpg", rig.image(5), "image/jpeg")
        val storedBefore = rig.dao.getAllResources().map { it.resourceUrl }.toSet()
        rig.hits.clear()
        val restarted = rig.manager()
        restarted.enqueue(page, "কোষ")
        assertEquals(DownloadStatus.QUEUED, rig.dao.get(page)!!.status)
        assertEquals(RunOutcome.DONE, restarted.runDownload(page))

        val fetchedAgain = rig.hits.keys.map { rig.url(it) }.filter { it in storedBefore }
        assertTrue("already stored files were fetched again: $fetchedAgain", fetchedAgain.isEmpty())
        assertEquals(1, rig.hits("/bio/img/s5.jpg"))
        assertEquals(0, rig.hits("/bio/ch1.html"))
        val row = rig.dao.get(page)!!
        assertEquals(DownloadStatus.DONE, row.status)
        assertEquals(12, row.fileCount)
        assertNull(row.error)
        assertTrue(rig.image(5).contentEquals(restarted.bytesOf(rig.url("/bio/img/s5.jpg"))))
    }

    @Test
    fun `an oversized file is left out and an oversized page fails`() = runBlocking {
        val small = rig(OfflineRig.TEST_CONFIG.copy(maxFileBytes = 1_000))
        val page = small.servePage("/bio/ch1.html", images = listOf("img/a.jpg", "img/huge.jpg"))
        small.serveBytes("/bio/img/huge.jpg", small.image(7, 5_000), "image/jpeg")
        val manager = small.manager()
        small.queued("/bio/ch1.html")
        assertEquals(RunOutcome.DONE, manager.runDownload(page))
        assertNull(manager.intercept(small.url("/bio/img/huge.jpg")))
        assertNotNull(manager.intercept(small.url("/bio/img/a.jpg")))
        assertTrue(small.storedFiles().none { it.name.endsWith(OfflineStore.PART_SUFFIX) })
        small.close()

        val tight = rig(OfflineRig.TEST_CONFIG.copy(maxPageBytes = 1_000))
        val big = tight.servePage("/bio/ch2.html")
        tight.queued("/bio/ch2.html")
        assertEquals(RunOutcome.FAILED, tight.manager().runDownload(big, finalAttempt = false))
        assertEquals(OfflineManagerImpl.MESSAGE_TOO_LARGE, tight.dao.get(big)!!.error)
    }

    @Test
    fun `no free space is reported as such`() = runBlocking {
        val full = rig(OfflineRig.TEST_CONFIG.copy(minFreeBytes = Long.MAX_VALUE))
        val page = full.servePage("/bio/ch1.html")
        full.queued("/bio/ch1.html")
        assertEquals(RunOutcome.FAILED, full.manager().runDownload(page, finalAttempt = false))
        assertEquals(OfflineManagerImpl.MESSAGE_NO_SPACE, full.dao.get(page)!!.error)
        assertEquals(0, full.totalHits())
    }

    @Test
    fun `a PDF is saved as one file`() = runBlocking {
        val pdf = "%PDF-1.7 মেডিকেল GK".toByteArray()
        rig.serveBytes("/gk/Medical-GK-Master.pdf", pdf, "application/pdf")
        val manager = rig.manager()
        val page = rig.queued("/gk/Medical-GK-Master.pdf", "GK মাস্টার বুক")

        assertEquals(RunOutcome.DONE, manager.runDownload(page))
        val resource = manager.intercept(page)!!
        assertEquals("application/pdf", resource.mimeType)
        assertNull(resource.encoding)
        assertTrue(pdf.contentEquals(resource.open().use { it.readBytes() }))
        assertEquals(1, rig.dao.get(page)!!.fileCount)
    }

    @Test
    fun `a download without a row does nothing, a finished one is not repeated`() = runBlocking {
        val page = rig.servePage("/bio/ch1.html")
        val manager = rig.manager()
        assertEquals(RunOutcome.GONE, manager.runDownload(page))
        assertEquals(0, rig.totalHits())

        rig.queued("/bio/ch1.html")
        assertEquals(RunOutcome.DONE, manager.runDownload(page))
        val hits = rig.totalHits()
        assertEquals(RunOutcome.DONE, manager.runDownload(page))
        assertEquals(hits, rig.totalHits())
    }
}
