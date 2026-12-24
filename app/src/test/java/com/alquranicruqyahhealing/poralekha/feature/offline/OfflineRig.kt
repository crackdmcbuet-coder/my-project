package com.alquranicruqyahhealing.poralekha.feature.offline

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.net.SiteIdentity
import java.io.File
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.Dispatcher
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.RecordedRequest
import okio.Buffer

/** Records what the manager asks the system to schedule; tests run the downloads themselves. */
internal class FakeScheduler : DownloadScheduler {
    data class Scheduled(val pageKey: String, val wifiOnly: Boolean, val replace: Boolean)

    val scheduled = CopyOnWriteArrayList<Scheduled>()
    val cancelled = CopyOnWriteArrayList<String>()
    var cancelAllCount = 0
    var accept = true

    override fun schedule(pageKey: String, wifiOnly: Boolean, replace: Boolean): Boolean {
        scheduled += Scheduled(pageKey, wifiOnly, replace)
        return accept
    }

    override fun cancel(pageKey: String) {
        cancelled += pageKey
    }

    override fun cancelAll() {
        cancelAllCount++
    }
}

internal class FakeNetwork(online: Boolean = false) : NetworkMonitor {
    override val state = MutableStateFlow(NetworkState(online = online, unmetered = online))

    var online: Boolean
        get() = state.value.online
        set(value) {
            state.value = NetworkState(online = value, unmetered = value)
        }
}

/**
 * A fake site (MockWebServer) plus everything an [OfflineManagerImpl] needs. Requests to Google
 * Fonts are answered by the same server under `/__host/<host>/…`, so no test touches the internet.
 */
internal class OfflineRig(val config: OfflineConfig = TEST_CONFIG) {
    val context: Context = ApplicationProvider.getApplicationContext()
    val server = MockWebServer()
    val database: AppDatabase = AppDatabase.inMemory(context)
    val dao = database.downloadDao()
    val clock = TestClock()
    val scheduler = FakeScheduler()
    val network = FakeNetwork()
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    val settings = SettingsRepository(
        PreferenceDataStoreFactory.create(scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)) {
            File(context.cacheDir, "settings-${UUID.randomUUID()}.preferences_pb")
        },
    )
    val root = File(context.filesDir, OfflineManagerImpl.ROOT_DIR)

    /** Path → answer. Paths without an entry answer 404. */
    val routes = ConcurrentHashMap<String, (RecordedRequest) -> MockResponse>()
    val hits = ConcurrentHashMap<String, AtomicInteger>()
    private val inFlight = AtomicInteger()
    val maxInFlight = AtomicInteger()

    /** Milliseconds every answer is held back, to make requests overlap. */
    @Volatile
    var latencyMillis = 0L

    private val redirectForeignHosts = Interceptor { chain ->
        val request = chain.request()
        val host = request.url.host
        if (host == server.hostName) return@Interceptor chain.proceed(request)
        val local = server.url("/__host/$host${request.url.encodedPath}").newBuilder().encodedQuery(request.url.encodedQuery).build()
        chain.proceed(request.newBuilder().url(local).build())
    }
    val client: OkHttpClient = OkHttpClient.Builder().addInterceptor(redirectForeignHosts).build()
    val siteHttp = SiteHttp(
        client,
        object : SiteIdentity {
            override fun userAgent(): String = USER_AGENT
            override fun cookies(url: String): String = COOKIE
        },
    )

    init {
        root.deleteRecursively()
        server.dispatcher = object : Dispatcher() {
            override fun dispatch(request: RecordedRequest): MockResponse {
                val path = request.path.orEmpty()
                hits.getOrPut(path) { AtomicInteger() }.incrementAndGet()
                val now = inFlight.incrementAndGet()
                maxInFlight.updateAndGet { maxOf(it, now) }
                try {
                    if (latencyMillis > 0) Thread.sleep(latencyMillis)
                    return routes[path]?.invoke(request) ?: MockResponse().setResponseCode(404).setBody("The page could not be found")
                } finally {
                    inFlight.decrementAndGet()
                }
            }
        }
        server.start()
    }

    fun manager(notifier: DownloadNotifier? = null): OfflineManagerImpl =
        OfflineManagerImpl(context, database, client, siteHttp, settings, scope, clock, scheduler, network, config, notifier)

    fun url(path: String): String = server.url(path).toString()

    fun hits(path: String): Int = hits[path]?.get() ?: 0

    fun totalHits(): Int = hits.values.sumOf { it.get() }

    fun serve(path: String, body: String, contentType: String, etag: String? = null) {
        routes[path] = { request ->
            if (etag != null && request.getHeader("If-None-Match") == etag) MockResponse().setResponseCode(304)
            else MockResponse().setBody(body).setHeader("Content-Type", contentType).apply { if (etag != null) setHeader("ETag", etag) }
        }
    }

    fun serveHtml(path: String, html: String, etag: String? = null) = serve(path, html, "text/html; charset=utf-8", etag)

    fun serveBytes(path: String, bytes: ByteArray, contentType: String) {
        routes[path] = { MockResponse().setBody(Buffer().write(bytes)).setHeader("Content-Type", contentType) }
    }

    fun serveStatus(path: String, code: Int, body: String = "") {
        routes[path] = { MockResponse().setResponseCode(code).setBody(body) }
    }

    /** The path under which this server answers for a URL of another host (see the interceptor). */
    fun foreignPath(url: String): String {
        val parsed = url.toHttpUrl()
        return "/__host/${parsed.host}${parsed.encodedPath}" + parsed.encodedQuery?.let { "?$it" }.orEmpty()
    }

    /**
     * A page like the site's: the sync script, the Google font stylesheet with one font file, and
     * [images] next to the page. Returns the page URL.
     */
    fun servePage(path: String, images: List<String> = listOf("img/a.jpg", "img/b.jpg"), title: String = "কোষ ও এর গঠন", etag: String? = null): String {
        serveHtml(path, pageHtml(images, title), etag)
        val dir = path.substringBeforeLast('/')
        images.forEachIndexed { i, name -> serveBytes("$dir/$name", image(i), "image/jpeg") }
        serve(SCRIPT, "window.studySync = 1;", "application/javascript; charset=utf-8")
        serve(foreignPath(FONT_CSS), "/* bengali */\n@font-face { font-family: 'Hind Siliguri'; src: url($FONT_FILE) format('woff2'); }\n", "text/css; charset=utf-8")
        serveBytes(foreignPath(FONT_FILE), image(99, 900), "font/woff2")
        return url(path)
    }

    fun pageHtml(images: List<String>, title: String = "কোষ ও এর গঠন"): String =
        """<!DOCTYPE html><html lang="bn"><head><meta charset="utf-8"><script src="$SCRIPT"></script><title>$title</title>""" +
            """<link rel="stylesheet" href="$FONT_CSS"></head><body><h1>$title</h1>""" +
            images.joinToString("") { """<img loading="lazy" src="$it">""" } + "</body></html>"

    /** Small distinct bytes standing in for an image. */
    fun image(seed: Int, size: Int = 600): ByteArray = ByteArray(size) { ((it * 31 + seed) % 251).toByte() }

    suspend fun queued(path: String, title: String = "পেজ"): String {
        val key = url(path)
        dao.upsert(DownloadEntity(key, title, DownloadStatus.QUEUED, createdAt = clock.now(), updatedAt = clock.now()))
        return key
    }

    fun storedFiles(): List<File> = root.walkTopDown().filter { it.isFile && it.name != OfflineStore.MANIFEST }.toList()

    fun close() {
        scope.cancel()
        server.shutdown()
        database.close()
        root.deleteRecursively()
    }

    companion object {
        const val USER_AGENT = "Mozilla/5.0 (Linux; Android 14) TestWebView"
        const val COOKIE = "_vcrcs=test"
        const val SCRIPT = "/assets/study-sync.js?v=715f4aab"
        const val FONT_CSS = "https://fonts.googleapis.com/css2?family=Hind+Siliguri:wght@400;700&display=swap"
        const val FONT_FILE = "https://fonts.gstatic.com/s/hindsiliguri/v12/ijwTs5juQtsyLLR5jN4cxBEoRDf44uE.woff2"
        val TEST_CONFIG = OfflineConfig(retryDelayMillis = 10, minFreeBytes = 0, acceptsPage = { true })

        fun fixture(name: String): String =
            checkNotNull(OfflineRig::class.java.getResource("/fixtures/$name")) { name }.readText(Charsets.UTF_8)
    }
}
