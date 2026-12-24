package com.alquranicruqyahhealing.poralekha.feature.offline

import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.SocketPolicy
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** intercept(): lookups, and the "saved copy versus network" policy for a page's HTML. */
@RunWith(RobolectricTestRunner::class)
class OfflineServingTest {
    private val rig = OfflineRig(OfflineRig.TEST_CONFIG.copy(revalidateTimeoutMillis = 1_500))
    private val path = "/bio/ch1.html"
    private val oldHtml get() = rig.pageHtml(listOf("img/a.jpg", "img/b.jpg"))

    @After
    fun tearDown() = rig.close()

    private fun saved(etag: String? = "\"v1\""): Pair<OfflineManagerImpl, String> = runBlocking {
        val page = rig.servePage(path, etag = etag)
        val manager = rig.manager()
        rig.queued(path)
        assertEquals(RunOutcome.DONE, manager.runDownload(page))
        rig.hits.clear()
        manager to page
    }

    /** What the reader does, on a background thread like the WebView's (tests run on the main thread). */
    private fun OfflineManagerImpl.text(url: String): String? = runBlocking(Dispatchers.IO) {
        intercept(url)?.open?.invoke()?.use { it.readBytes().toString(Charsets.UTF_8) }
    }

    private suspend fun eventually(what: String, condition: suspend () -> Boolean) {
        withTimeout(10_000) { while (!condition()) delay(20) }
        assertTrue(what, condition())
    }

    @Test
    fun `hits come with the right type and charset, misses are null`() {
        val (manager, page) = saved()

        val html = manager.intercept(page)!!
        assertEquals("text/html", html.mimeType)
        assertEquals("utf-8", html.encoding)
        assertEquals(oldHtml, html.open().use { it.readBytes().toString(Charsets.UTF_8) })
        assertEquals("a second stream starts from the beginning", oldHtml, html.open().use { it.readBytes().toString(Charsets.UTF_8) })

        val image = manager.intercept(rig.url("/bio/img/a.jpg"))!!
        assertEquals("image/jpeg", image.mimeType)
        assertNull(image.encoding)
        val script = manager.intercept(rig.url(OfflineRig.SCRIPT))!!
        assertEquals("application/javascript", script.mimeType)
        assertEquals("utf-8", script.encoding)

        assertNull(manager.intercept(rig.url("/bio/img/never-saved.jpg")))
        assertNull(manager.intercept(rig.url("/bio/ch2.html")))
        assertNull(manager.intercept(rig.url("/assets/study-sync.js?v=another")))
        assertNull(manager.intercept("https://www.gstatic.com/firebasejs/10.12.2/firebase-app.js"))
        for (junk in listOf("", "about:blank", "data:text/html,hi", "blob:x", "not a url", "file:///etc/hosts")) {
            assertNull(junk, manager.intercept(junk))
        }
        assertEquals("lookups never touch the network", 0, rig.totalHits())
    }

    @Test
    fun `lookups ignore the fragment and the spelling of the host`() {
        val (manager, page) = saved()
        assertEquals(oldHtml, manager.text("$page#q-17"))
        assertEquals(oldHtml, manager.text(page.replace("http://", "HTTP://").replace(rig.server.hostName, rig.server.hostName.uppercase())))
        assertNotNull(manager.intercept(rig.url("/bio/x/../img/a.jpg#zoom")))
    }

    @Test
    fun `offline, the saved page is served without any request`() {
        val (manager, page) = saved()
        rig.network.online = false

        assertEquals(oldHtml, manager.text(page))
        assertNotNull(manager.intercept(rig.url("/bio/img/b.jpg")))
        assertEquals(0, rig.totalHits())
    }

    @Test
    fun `on the main thread the saved copy is served without waiting for the network`() {
        val (manager, page) = saved()
        rig.network.online = true
        val html = manager.intercept(page)!!.open().use { it.readBytes().toString(Charsets.UTF_8) }
        assertEquals(oldHtml, html)
        assertEquals(0, rig.totalHits())
    }

    @Test
    fun `online, an unchanged page costs one conditional request and images none`() {
        val (manager, page) = saved()
        rig.network.online = true

        assertEquals(oldHtml, manager.text(page))
        assertEquals(1, rig.hits(path))
        assertEquals(1, rig.totalHits())
        // Fresh for a while: opening it again asks nobody.
        assertEquals(oldHtml, manager.text(page))
        manager.intercept(rig.url("/bio/img/a.jpg"))!!.open().close()
        manager.intercept(rig.url(OfflineRig.SCRIPT))!!.open().close()
        assertEquals(1, rig.totalHits())
        // Later the server is asked again.
        rig.clock.advanceSeconds(rig.config.revalidateIntervalMillis / 1000 + 1)
        assertEquals(oldHtml, manager.text(page))
        assertEquals(2, rig.hits(path))
    }

    @Test
    fun `the conditional request carries the etag and the webview identity`() {
        val (manager, page) = saved()
        rig.network.online = true
        while (rig.server.takeRequest(50, TimeUnit.MILLISECONDS) != null) Unit

        manager.text(page)
        val request = checkNotNull(rig.server.takeRequest(5, TimeUnit.SECONDS)) { "no request was made" }
        assertEquals("\"v1\"", request.getHeader("If-None-Match"))
        assertEquals(OfflineRig.COOKIE, request.getHeader("Cookie"))
        assertEquals(OfflineRig.USER_AGENT, request.getHeader("User-Agent"))
    }

    @Test
    fun `online, a changed page is served fresh, replaces the saved copy and gets its new image`() = runBlocking {
        val (manager, page) = saved()
        val newHtml = rig.pageHtml(listOf("img/a.jpg", "img/c.jpg"), title = "কোষ — নতুন সংস্করণ")
        rig.serveHtml(path, newHtml, etag = "\"v2\"")
        rig.serveBytes("/bio/img/c.jpg", rig.image(3), "image/jpeg")
        rig.network.online = true

        assertEquals(newHtml, manager.text(page))

        eventually("the new image is fetched in the background") { manager.intercept(rig.url("/bio/img/c.jpg")) != null }
        eventually("the row reflects the new files") { rig.dao.get(page)!!.fileCount == 7 }
        assertEquals(DownloadStatus.DONE, rig.dao.get(page)!!.status)
        assertEquals(1, rig.hits(path))
        // Offline again: the new version is what was kept.
        rig.network.online = false
        assertEquals(newHtml, manager.text(page))
        assertTrue(rig.image(3).contentEquals(manager.intercept(rig.url("/bio/img/c.jpg"))!!.open().use { it.readBytes() }))
        // And after a restart the new validator is used.
        val restarted = rig.manager()
        restarted.awaitLoaded()
        rig.network.online = true
        rig.hits.clear()
        assertEquals(newHtml, restarted.text(page))
        assertEquals(1, rig.hits(path))
    }

    @Test
    fun `online but the server answers with the checkpoint, an error or nothing, the saved copy is served`() {
        val (manager, page) = saved()
        rig.network.online = true

        rig.serveStatus(path, 403, OfflineRig.fixture("vercel-checkpoint.html"))
        assertEquals(oldHtml, manager.text(page))

        rig.clock.advanceSeconds(rig.config.revalidateRetryMillis / 1000 + 1)
        rig.serveHtml(path, OfflineRig.fixture("vercel-checkpoint.html"))
        assertEquals(oldHtml, manager.text(page))

        rig.clock.advanceSeconds(rig.config.revalidateRetryMillis / 1000 + 1)
        rig.serveStatus(path, 500)
        assertEquals(oldHtml, manager.text(page))

        rig.clock.advanceSeconds(rig.config.revalidateRetryMillis / 1000 + 1)
        rig.routes[path] = { MockResponse().setSocketPolicy(SocketPolicy.NO_RESPONSE) }
        val started = System.nanoTime()
        assertEquals(oldHtml, manager.text(page))
        assertTrue("gave up quickly", (System.nanoTime() - started) / 1_000_000 < 8_000)

        assertEquals(4, rig.hits(path))
        // A failed check is not repeated on every open.
        assertEquals(oldHtml, manager.text(page))
        assertEquals(4, rig.hits(path))
        // The saved copy was never overwritten.
        rig.network.online = false
        assertEquals(oldHtml, manager.text(page))
    }

    @Test
    fun `a page saved without validators is served from disk even when online`() {
        val (manager, page) = saved(etag = null)
        rig.network.online = true
        assertEquals(oldHtml, manager.text(page))
        assertEquals(0, rig.totalHits())
    }

    @Test
    fun `the index is rebuilt from the database after a restart`() = runBlocking {
        val (first, page) = saved()
        val total = first.totalBytes()

        val restarted = rig.manager()
        // No awaitLoaded(): the first lookup on a background thread waits for the index itself.
        assertEquals(oldHtml, restarted.text(page))
        assertNotNull(restarted.intercept(rig.url("/bio/img/a.jpg")))
        assertEquals(total, restarted.totalBytes())
        assertEquals(0, rig.totalHits())
    }

    @Test
    fun `a file that vanished from disk is a miss, not a crash`() = runBlocking {
        val (manager, page) = saved()
        val image = rig.dao.resourcesForPage(page).first { it.resourceUrl.endsWith("a.jpg") }
        assertTrue(File(rig.root, image.localPath).delete())

        assertNull(manager.intercept(image.resourceUrl))
        assertNotNull(manager.intercept(page))

        // After a restart the stale row is gone as well.
        val restarted = rig.manager()
        restarted.awaitLoaded()
        assertNull(rig.dao.findResource(image.resourceUrl))
        assertNotNull(restarted.intercept(page))
    }

    @Test
    fun `an unfinished page stopped by the checkpoint loads live while online`() = runBlocking {
        val page = rig.servePage(path)
        rig.routes["/bio/img/b.jpg"] = {
            Thread.sleep(500) // the other files are stored by then; a 403 stops what is still loading
            MockResponse().setResponseCode(403)
        }
        val manager = rig.manager()
        rig.queued(path)
        assertEquals(RunOutcome.FAILED, manager.runDownload(page))

        rig.network.online = true
        assertNull("only a real page load can pass the checkpoint", manager.intercept(page))
        assertNotNull("its files are still used", manager.intercept(rig.url("/bio/img/a.jpg")))
        rig.network.online = false
        assertNotNull(manager.intercept(page))

        rig.serveBytes("/bio/img/b.jpg", rig.image(1), "image/jpeg")
        rig.queued(path)
        assertEquals(RunOutcome.DONE, manager.runDownload(page))
        rig.network.online = true
        assertNotNull("saved completely", manager.intercept(page))
    }

    @Test
    fun `the new files of a changed page wait for wifi and are fetched by a later check`() = runBlocking {
        val (manager, page) = saved()
        rig.network.state.value = NetworkState(online = true, unmetered = false) // Wi-Fi only is the default
        rig.servePage(path, images = listOf("img/a.jpg", "img/new.jpg"), etag = "\"v2\"")
        assertTrue(manager.text(page)!!.contains("img/new.jpg"))
        delay(300)
        assertEquals(0, rig.hits("/bio/img/new.jpg"))

        rig.network.online = true // now unmetered; the page itself answers 304
        rig.clock.advanceSeconds(rig.config.revalidateIntervalMillis / 1000 + 1)
        assertTrue(manager.text(page)!!.contains("img/new.jpg"))
        eventually("the new image is saved") { manager.intercept(rig.url("/bio/img/new.jpg")) != null }
    }
}
