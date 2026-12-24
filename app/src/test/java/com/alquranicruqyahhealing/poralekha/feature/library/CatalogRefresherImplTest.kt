package com.alquranicruqyahhealing.poralekha.feature.library

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogCodec
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogParser
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.catalog.RawCatalog
import com.alquranicruqyahhealing.poralekha.core.catalog.RawPage
import com.alquranicruqyahhealing.poralekha.core.catalog.RawSection
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.net.SiteIdentity
import java.io.File
import java.net.UnknownHostException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** Refresh result handling with the real home page and the real Vercel interstitial. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class CatalogRefresherImplTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private val clock = TestClock()
    private val homePage = TestSupport.fixture("site-index.html")
    private val checkpoint = TestSupport.fixture("vercel-checkpoint.html")
    private val tinyPage = """
        <html><head><title>পড়ালেখা</title></head><body>
        <section class="subject"><h2><span class="emoji">📘</span>ছোট তালিকা<span class="note">১টি পেজ</span></h2>
        <ul><li><a class="page" href="tiny/a.html" data-kind="রেফারেন্স"><span class="name">একটাই পেজ</span></a></li></ul>
        </section></body></html>
    """.trimIndent()

    /** What the site answers to a native request: status and body, or an exception. */
    private var native: () -> Pair<Int, String> = { 200 to homePage }
    private val nativeRequests = ArrayList<String>()

    /** What the WebView would end up showing. */
    private var browser: suspend () -> String = { error("the WebView must not be used") }
    private var browserLoads = 0

    private val client = OkHttpClient.Builder().addInterceptor { chain ->
        nativeRequests += chain.request().url.toString()
        val (code, body) = native()
        Response.Builder()
            .request(chain.request())
            .protocol(Protocol.HTTP_1_1)
            .code(code)
            .message("test")
            .body(body.toResponseBody("text/html; charset=utf-8".toMediaType()))
            .build()
    }.build()

    private val identity = object : SiteIdentity {
        override fun userAgent(): String = "Mozilla/5.0 TestWebView"
        override fun cookies(url: String): String? = null
    }

    private class Env(val refresher: CatalogRefresherImpl, val repository: CatalogRepository, val settings: SettingsRepository, val file: File)

    private suspend fun TestScope.env(): Env {
        val repository = TestSupport.repository(backgroundScope, tmp.root, clock, StandardTestDispatcher(testScheduler))
        repository.awaitLoaded()
        val settings = SettingsRepository(
            PreferenceDataStoreFactory.create(scope = backgroundScope) { tmp.root.resolve("settings.preferences_pb") },
        )
        val refresher = CatalogRefresherImpl(
            context = ApplicationProvider.getApplicationContext<Context>(),
            parser = CatalogParser(),
            repository = repository,
            siteHttp = SiteHttp(client, identity),
            settings = settings,
            clock = clock,
        )
        refresher.pageLoader = HomePageLoader { url ->
            assertEquals(SiteUrls.SITE_URL, url)
            browserLoads++
            browser()
        }
        return Env(refresher, repository, settings, File(tmp.root, "catalog-refreshed.json"))
    }

    private suspend fun Env.assertNothingSaved() {
        assertEquals(0L, repository.catalog.value.savedAt)
        assertEquals(560, repository.catalog.value.pageCount)
        assertEquals(0L, settings.lastCatalogRefreshAt.first())
        assertFalse(file.exists())
    }

    @Test
    fun `a plain request that works is parsed, saved and stamped`() = runTest {
        val env = env()
        clock.advanceSeconds(90)

        val catalog = env.refresher.refresh().getOrThrow()

        assertEquals(32, catalog.sections.size)
        assertEquals(560, catalog.pageCount)
        assertEquals(clock.now(), catalog.savedAt)
        assertEquals(catalog, env.repository.catalog.value)
        assertEquals(clock.now(), env.settings.lastCatalogRefreshAt.first())
        assertTrue(env.file.isFile)
        assertEquals(listOf(SiteUrls.SITE_URL), nativeRequests)
        assertEquals(0, browserLoads)
    }

    @Test
    fun `a 403 checkpoint falls back to the WebView`() = runTest {
        val env = env()
        native = { 403 to checkpoint }
        browser = { homePage }

        val catalog = env.refresher.refresh().getOrThrow()

        assertEquals(560, catalog.pageCount)
        assertEquals(1, browserLoads)
        assertEquals(clock.now(), env.settings.lastCatalogRefreshAt.first())
    }

    @Test
    fun `a checkpoint served with status 200 also falls back to the WebView`() = runTest {
        val env = env()
        native = { 200 to checkpoint }
        browser = { homePage }

        assertTrue(env.refresher.refresh().isSuccess)
        assertEquals(1, browserLoads)
    }

    @Test
    fun `a checkpoint in the WebView too is a blocked failure and nothing is stored`() = runTest {
        val env = env()
        native = { 429 to checkpoint }
        browser = { checkpoint }

        val error = env.refresher.refresh().exceptionOrNull()

        assertEquals(RefreshFailure.BLOCKED, RefreshFailure.of(checkNotNull(error)))
        env.assertNothingSaved()
    }

    @Test
    fun `the WebView giving up is reported, not thrown`() = runTest {
        val env = env()
        native = { 403 to checkpoint }
        browser = { throw CatalogRefreshException(RefreshFailure.BLOCKED, "The page did not load in time") }

        val result = env.refresher.refresh()

        assertEquals(RefreshFailure.BLOCKED, RefreshFailure.of(checkNotNull(result.exceptionOrNull())))
        env.assertNothingSaved()
    }

    @Test
    fun `a page with too few sections never replaces the catalog`() = runTest {
        val env = env()
        native = { 200 to tinyPage }
        browser = { tinyPage }

        val error = env.refresher.refresh().exceptionOrNull()

        assertEquals(RefreshFailure.INVALID, RefreshFailure.of(checkNotNull(error)))
        assertEquals(1, browserLoads) // the WebView got its chance and saw the same thing
        env.assertNothingSaved()
    }

    @Test
    fun `html that is not the catalog at all is invalid`() = runTest {
        val env = env()
        native = { 200 to "<html><body><h1>Sign in to the hotel Wi-Fi</h1></body></html>" }
        browser = { "<html><body>still the Wi-Fi portal</body></html>" }

        assertEquals(RefreshFailure.INVALID, RefreshFailure.of(checkNotNull(env.refresher.refresh().exceptionOrNull())))
        env.assertNothingSaved()
    }

    @Test
    fun `being offline fails fast without starting a WebView`() = runTest {
        val env = env()
        native = { throw UnknownHostException("poralekha.alquranicruqyahhealing.com") }

        val error = env.refresher.refresh().exceptionOrNull()

        assertEquals(RefreshFailure.OFFLINE, RefreshFailure.of(checkNotNull(error)))
        assertEquals(0, browserLoads)
        env.assertNothingSaved()
    }

    @Test
    fun `a server error fails without a WebView`() = runTest {
        val env = env()
        native = { 500 to "oops" }

        assertEquals(RefreshFailure.OTHER, RefreshFailure.of(checkNotNull(env.refresher.refresh().exceptionOrNull())))
        assertEquals(0, browserLoads)
        env.assertNothingSaved()
    }

    @Test
    fun `a second caller right after a success reuses it, later ones download again`() = runTest {
        val env = env()
        assertTrue(env.refresher.refresh().isSuccess)
        assertEquals(1, nativeRequests.size)

        clock.advanceSeconds(5)
        native = { throw UnknownHostException("offline now") }
        assertEquals(560, env.refresher.refresh().getOrThrow().pageCount)
        assertEquals(1, nativeRequests.size)

        clock.advanceSeconds(60)
        assertTrue(env.refresher.refresh().isFailure)
        assertEquals(2, nativeRequests.size)
        // The earlier good catalog is still the current one.
        assertEquals(560, env.repository.catalog.value.pageCount)
    }

    @Test
    fun `the plausibility check needs 20 sections and 300 pages`() {
        fun catalog(sections: Int, pagesEach: Int): Catalog = CatalogCodec.build(
            RawCatalog(
                sections = (1..sections).map { s ->
                    RawSection("📘", "বিষয় $s", "", (1..pagesEach).map { p -> RawPage("s$s/p$p.html", "রেফারেন্স", "পেজ $p") })
                },
            ),
        )
        CatalogRefresherImpl.checkPlausible(catalog(20, 15))
        CatalogRefresherImpl.checkPlausible(TestSupport.bundled)
        for (tooSmall in listOf(catalog(19, 20), catalog(20, 14), catalog(1, 400), catalog(40, 5))) {
            val error = assertThrows(CatalogRefreshException::class.java) { CatalogRefresherImpl.checkPlausible(tooSmall) }
            assertEquals(RefreshFailure.INVALID, error.reason)
        }
    }
}
