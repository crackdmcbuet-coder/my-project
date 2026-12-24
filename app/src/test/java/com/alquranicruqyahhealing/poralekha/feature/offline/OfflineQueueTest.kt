package com.alquranicruqyahhealing.poralekha.feature.offline

import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import java.io.File
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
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

/** Queueing, observing, deleting (with shared files) and what happens across restarts. */
@RunWith(RobolectricTestRunner::class)
class OfflineQueueTest {
    private var rigOrNull: OfflineRig? = null
    private val rig: OfflineRig get() = rigOrNull ?: OfflineRig().also { rigOrNull = it }

    @After
    fun tearDown() {
        rigOrNull?.close()
    }

    private suspend fun eventually(what: String, condition: suspend () -> Boolean) {
        withTimeout(10_000) { while (!condition()) delay(20) }
        assertTrue(what, condition())
    }

    private suspend fun OfflineManagerImpl.save(path: String, images: List<String>): String {
        val page = rig.servePage(path, images)
        enqueue(page, "পেজ $path")
        assertEquals(RunOutcome.DONE, runDownload(page))
        return page
    }

    @Test
    fun `enqueue records the page as queued and schedules it under the wifi-only rule`() = runBlocking {
        val manager = rig.manager()
        val page = rig.url("/bio/ch1.html")
        assertNull(manager.observe(page).first())

        manager.enqueue("$page#section-2", "কোষ ও এর গঠন")

        val info = manager.observe(page).first()!!
        assertEquals(page, info.url)
        assertEquals("কোষ ও এর গঠন", info.title)
        assertEquals(DownloadStatus.QUEUED, info.status)
        assertFalse(info.isDone)
        assertEquals(listOf(FakeScheduler.Scheduled(page, wifiOnly = true, replace = false)), rig.scheduler.scheduled.toList())
        assertEquals(info, manager.observe("$page#other").first())

        rig.settings.setWifiOnlyDownloads(false)
        rig.clock.advanceSeconds(1)
        manager.enqueue(rig.url("/bio/ch2.html"), "কোষ বিভাজন")
        // Not necessarily the last call: the changed rule re-arms the first page in the background.
        assertTrue(FakeScheduler.Scheduled(rig.url("/bio/ch2.html"), wifiOnly = false, replace = false) in rig.scheduler.scheduled)
        // Newest first.
        assertEquals(listOf("কোষ বিভাজন", "কোষ ও এর গঠন"), manager.observeAll().first().map { it.title })
    }

    @Test
    fun `changing the wifi-only rule re-arms waiting downloads`() = runBlocking {
        val manager = rig.manager()
        val page = rig.url("/bio/ch1.html")
        manager.enqueue(page, "কোষ")
        rig.scheduler.scheduled.clear()

        rig.settings.setWifiOnlyDownloads(false)

        eventually("rescheduled") { rig.scheduler.scheduled.isNotEmpty() }
        assertEquals(listOf(FakeScheduler.Scheduled(page, wifiOnly = false, replace = true)), rig.scheduler.scheduled.toList())
    }

    @Test
    fun `enqueue is a no-op for saved pages and a retry for failed ones`() = runBlocking {
        val manager = rig.manager()
        val page = manager.save("/bio/ch1.html", listOf("img/a.jpg"))
        val saved = rig.dao.get(page)!!
        rig.scheduler.scheduled.clear()

        manager.enqueue(page, "অন্য নাম")
        assertEquals(saved, rig.dao.get(page))
        assertTrue(rig.scheduler.scheduled.isEmpty())

        val failing = rig.url("/gk/x.html")
        manager.enqueue(failing, "জিকে")
        assertEquals(RunOutcome.FAILED, manager.runDownload(failing))
        val failed = rig.dao.get(failing)!!
        rig.clock.advanceSeconds(60)
        rig.scheduler.scheduled.clear()

        manager.enqueue(failing, "")
        val retried = rig.dao.get(failing)!!
        assertEquals(DownloadStatus.QUEUED, retried.status)
        assertNull(retried.error)
        assertEquals("জিকে", retried.title)
        assertEquals(failed.createdAt, retried.createdAt)
        assertEquals(1, rig.scheduler.scheduled.size)
    }

    @Test
    fun `only site pages are accepted by default and a refused job is reported`() = runBlocking {
        val strict = OfflineRig(OfflineConfig()).also { rigOrNull = it }
        val manager = strict.manager()
        manager.enqueue("https://example.com/page.html", "অন্য সাইট")
        manager.enqueue("javascript:alert(1)", "")
        assertTrue(strict.dao.getAll().isEmpty())

        manager.enqueue("gk/GK-OneLine.html", "জিকে ওয়ান-লাইন")
        val key = "https://poralekha.alquranicruqyahhealing.com/gk/GK-OneLine.html"
        assertEquals(DownloadStatus.QUEUED, strict.dao.get(key)!!.status)

        strict.scheduler.accept = false
        manager.enqueue("gk/Medical-GK-Master.html", "জিকে বই")
        val refused = strict.dao.get("https://poralekha.alquranicruqyahhealing.com/gk/Medical-GK-Master.html")!!
        assertEquals(DownloadStatus.FAILED, refused.status)
        assertEquals(OfflineManagerImpl.MESSAGE_FAILED, refused.error)
    }

    @Test
    fun `removing a page deletes its rows and files`() = runBlocking {
        val manager = rig.manager()
        val page = manager.save("/bio/ch1.html", listOf("img/a.jpg", "img/b.jpg"))
        assertTrue(rig.storedFiles().isNotEmpty())

        manager.remove("$page#anywhere")

        assertNull(rig.dao.get(page))
        assertNull(manager.observe(page).first())
        assertTrue(rig.dao.getAllResources().isEmpty())
        assertTrue("files left: ${rig.root.walkTopDown().toList()}", rig.root.walkTopDown().none { it.isFile })
        assertNull(manager.intercept(page))
        assertNull(manager.intercept(rig.url("/bio/img/a.jpg")))
        assertEquals(0L, manager.totalBytes())
        assertEquals(listOf(page), rig.scheduler.cancelled.toList())
    }

    @Test
    fun `files shared by two pages are stored once and survive until the last page goes`() = runBlocking {
        val manager = rig.manager()
        val first = manager.save("/bio/ch1.html", listOf("img/a.jpg"))
        rig.hits.clear()
        val second = manager.save("/bio/ch2.html", listOf("img/z.jpg"))

        val script = rig.url(OfflineRig.SCRIPT)
        val fontMirror = rig.dao.getAllResources().single { it.resourceUrl.endsWith(".woff2") }.resourceUrl
        assertEquals("the shared script is not fetched twice", 0, rig.hits(OfflineRig.SCRIPT))
        assertEquals(0, rig.hits(rig.foreignPath(OfflineRig.FONT_FILE)))
        assertEquals(1, rig.dao.getAllResources().count { it.resourceUrl == script })
        // Each page reports everything it needs; the disk total counts shared files once.
        val rows = rig.dao.getAll().associateBy { it.url }
        assertEquals(5, rows[first]!!.fileCount)
        assertEquals(5, rows[second]!!.fileCount)
        val onDisk = rig.storedFiles().sumOf { it.length() }
        assertEquals(onDisk, manager.totalBytes())
        assertEquals(onDisk, rig.dao.totalResourceBytes())
        assertTrue(rows[first]!!.bytes + rows[second]!!.bytes > onDisk)

        // The first page owns the shared files. Deleting it must not take them from the second.
        manager.remove(first)
        assertNull(manager.intercept(first))
        assertNull(manager.intercept(rig.url("/bio/img/a.jpg")))
        for (shared in listOf(script, OfflineRig.FONT_CSS, fontMirror, second, rig.url("/bio/img/z.jpg"))) {
            val resource = manager.intercept(shared)
            assertNotNull(shared, resource)
            assertTrue(shared, resource!!.open().use { it.readBytes() }.isNotEmpty())
        }
        assertEquals(setOf(second), rig.dao.getAllResources().map { it.pageUrl }.toSet())
        assertEquals(5, rig.dao.getAllResources().size)
        assertTrue(rig.dao.getAllResources().all { File(rig.root, it.localPath).isFile })
        assertEquals(1, rig.root.listFiles()!!.size)

        // The hand-over survives a restart, and the last delete removes everything.
        val restarted = rig.manager()
        restarted.awaitLoaded()
        assertNotNull(restarted.intercept(script))
        restarted.remove(second)
        assertNull(restarted.intercept(script))
        assertTrue(rig.dao.getAllResources().isEmpty())
        assertTrue(rig.root.walkTopDown().none { it.isFile })
    }

    @Test
    fun `removing a page while it downloads stops the download and leaves nothing behind`() = runBlocking {
        val images = (1..30).map { "img/s$it.jpg" }
        val page = rig.servePage("/bio/ch1.html", images)
        val reached = CompletableDeferred<Unit>()
        rig.routes["/bio/img/s7.jpg"] = {
            reached.complete(Unit)
            MockResponse().setBody("late").setBodyDelay(300, java.util.concurrent.TimeUnit.MILLISECONDS)
        }
        rig.latencyMillis = 20
        val manager = rig.manager()
        manager.enqueue(page, "কোষ")
        val run = async(Dispatchers.Default) { manager.runDownload(page) }
        withTimeout(10_000) { reached.await() }
        assertEquals(DownloadStatus.RUNNING, rig.dao.get(page)!!.status)

        manager.remove(page)

        assertEquals(RunOutcome.GONE, withTimeout(10_000) { run.await() })
        assertNull(rig.dao.get(page))
        assertTrue(rig.dao.getAllResources().isEmpty())
        assertTrue(rig.root.walkTopDown().none { it.isFile })
        assertNull(manager.intercept(page))
        assertTrue(manager.progress.value.isEmpty())
    }

    @Test
    fun `a download stopped by the system goes back to the queue`() = runBlocking {
        val page = rig.servePage("/bio/ch1.html", (1..30).map { "img/s$it.jpg" })
        val reached = CompletableDeferred<Unit>()
        rig.routes["/bio/img/s3.jpg"] = {
            reached.complete(Unit)
            MockResponse().setBody("slow").setBodyDelay(500, java.util.concurrent.TimeUnit.MILLISECONDS)
        }
        rig.latencyMillis = 20
        val manager = rig.manager()
        manager.enqueue(page, "কোষ")
        val worker = launch(Dispatchers.Default) { manager.runDownload(page) }
        withTimeout(10_000) { reached.await() }

        worker.cancel()
        worker.join()

        val row = rig.dao.get(page)!!
        assertEquals(DownloadStatus.QUEUED, row.status)
        assertNotNull("what was saved so far is kept", manager.intercept(page))
        // It can simply be run again.
        rig.routes.remove("/bio/img/s3.jpg")
        rig.serveBytes("/bio/img/s3.jpg", rig.image(3), "image/jpeg")
        rig.latencyMillis = 0
        assertEquals(RunOutcome.DONE, manager.runDownload(page))
        assertEquals(34, rig.dao.get(page)!!.fileCount)
    }

    @Test
    fun `removeAll clears every download`() = runBlocking {
        val manager = rig.manager()
        manager.save("/bio/ch1.html", listOf("img/a.jpg"))
        manager.save("/bio/ch2.html", listOf("img/b.jpg"))
        manager.enqueue(rig.url("/bio/ch3.html"), "অপেক্ষায়")

        manager.removeAll()

        assertTrue(manager.observeAll().first().isEmpty())
        assertTrue(rig.dao.getAllResources().isEmpty())
        assertFalse(rig.root.exists())
        assertEquals(0L, manager.totalBytes())
        assertEquals(1, rig.scheduler.cancelAllCount)
        assertNull(manager.intercept(rig.url("/bio/ch1.html")))
        // And saving works again afterwards.
        val again = manager.save("/bio/ch1.html", listOf("img/a.jpg"))
        assertNotNull(manager.intercept(again))
    }

    @Test
    fun `a restart repairs what an interrupted or restored state left behind`() = runBlocking {
        val first = rig.manager()
        val good = first.save("/bio/ch1.html", listOf("img/a.jpg"))
        val now = rig.clock.now()
        // A page that was mid-download when the process died, one still waiting, and a "saved"
        // row that came back from a backup without its files.
        val interrupted = rig.url("/bio/ch2.html")
        val waiting = rig.url("/bio/ch3.html")
        val restored = rig.url("/bio/ch4.html")
        rig.dao.upsert(DownloadEntity(interrupted, "চলছিল", DownloadStatus.RUNNING, createdAt = now, updatedAt = now))
        rig.dao.upsert(DownloadEntity(waiting, "অপেক্ষায়", DownloadStatus.QUEUED, createdAt = now, updatedAt = now))
        rig.dao.upsert(DownloadEntity(restored, "ব্যাকআপ থেকে", DownloadStatus.DONE, bytes = 5_000, fileCount = 9, createdAt = now, updatedAt = now))
        // Leftovers: an unfinished temp file, and the directory of a download that no longer exists.
        val part = File(File(rig.root, OfflineUrls.dirName(good)), "abc${OfflineStore.PART_SUFFIX}").apply { writeText("half") }
        val stray = File(rig.root, "0123456789abcdef0123/x.jpg").apply { parentFile!!.mkdirs(); writeText("stray") }
        rig.scheduler.scheduled.clear()

        val restarted = rig.manager()
        restarted.awaitLoaded()

        assertEquals(DownloadStatus.DONE, rig.dao.get(good)!!.status)
        assertNotNull(restarted.intercept(good))
        assertEquals(DownloadStatus.QUEUED, rig.dao.get(interrupted)!!.status)
        assertEquals(DownloadStatus.QUEUED, rig.dao.get(waiting)!!.status)
        assertEquals(setOf(interrupted, waiting), rig.scheduler.scheduled.map { it.pageKey }.toSet())
        assertTrue(rig.scheduler.scheduled.none { it.replace })
        val broken = rig.dao.get(restored)!!
        assertEquals(DownloadStatus.FAILED, broken.status)
        assertEquals(OfflineManagerImpl.MESSAGE_FILES_MISSING, broken.error)
        assertFalse(part.exists())
        assertFalse(stray.exists())
    }

    @Test
    fun `files of a download deleted behind the manager's back are cleaned up at the next start`() = runBlocking {
        val first = rig.manager()
        val kept = first.save("/bio/ch1.html", listOf("img/a.jpg"))
        val dropped = first.save("/bio/ch2.html", listOf("img/b.jpg"))
        // The backup screen restores the downloads table without this row.
        rig.dao.delete(kept)

        val restarted = rig.manager()
        restarted.awaitLoaded()

        assertNull(restarted.intercept(kept))
        assertNull(restarted.intercept(rig.url("/bio/img/a.jpg")))
        // The shared script belonged to the vanished page and now lives with the other one.
        assertNotNull(restarted.intercept(rig.url(OfflineRig.SCRIPT)))
        assertNotNull(restarted.intercept(dropped))
        assertEquals(setOf(dropped), rig.dao.getAllResources().map { it.pageUrl }.toSet())
        assertEquals(1, rig.root.listFiles()!!.size)
    }

    @Test
    fun `a connection that keeps failing is retried a few times and then reported`() = runBlocking {
        val manager = rig.manager()
        val page = rig.url("/bio/ch1.html")
        rig.serveStatus("/bio/ch1.html", 503)
        manager.enqueue(page, "কোষ")
        assertEquals(
            listOf(RunOutcome.RETRY, RunOutcome.RETRY, RunOutcome.FAILED),
            List(3) { manager.runQueued(page) },
        )
        manager.enqueue(page, "কোষ") // asking again starts counting afresh
        assertEquals(RunOutcome.RETRY, manager.runQueued(page))
    }
}
