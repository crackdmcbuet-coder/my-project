package com.alquranicruqyahhealing.poralekha.feature.reader

import android.content.Context
import android.os.Looper
import android.webkit.WebSettings
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf

/**
 * The reader's decisions with real collaborators (test-mode container, in-memory database) and
 * Robolectric's WebView, which records what it is asked to load without loading anything.
 */
@RunWith(RobolectricTestRunner::class)
class ReaderViewModelTest {
    private lateinit var container: AppContainer
    private lateinit var vm: ReaderViewModel
    private var uptime = 1_000L
    private var pageWatcher: Job? = null

    private val testPage = SiteUrls.resolve("medical-model-test/full-01.html")
    private val hub = SiteUrls.resolve("class8-admission/index.html")

    private fun fixture(name: String): String =
        checkNotNull(javaClass.getResource("/fixtures/$name")) { name }.readText(Charsets.UTF_8)

    @Before
    fun setUp() {
        container = AppContainer(ApplicationProvider.getApplicationContext<Context>(), testMode = true)
        runBlocking { container.catalogRepository.awaitLoaded() }
        vm = ReaderViewModel(
            container.appContext, container.studyRepository, container.settings, container.offlineManager,
            container.catalogRepository, container.appScope, monotonic = { uptime },
        )
        vm.setTheme(PageTheme.of(ThemeMode.LIGHT, dark = false), 0xFFF7FAF7.toInt())
    }

    @After
    fun tearDown() {
        pageWatcher?.cancel()
        container.database.close()
    }

    private fun idle() = shadowOf(Looper.getMainLooper()).idle()

    private fun site(): ReaderSession = checkNotNull(vm.site.value)
    private fun loaded(session: ReaderSession?): String? = session?.let { shadowOf(it.webView).lastLoadedUrl }

    private fun nextEvent(): ReaderEvent? = runBlocking {
        idle()
        runCatching { withTimeout(200) { vm.events.first() } }.getOrNull()
    }

    /** What the session reports once a page has really been displayed. */
    private fun showPage(url: String) {
        vm.onPageReady(site(), url, httpStatus = 200)
        idle()
    }

    private fun waitFor(what: String, condition: suspend () -> Boolean) = runBlocking {
        repeat(200) {
            idle()
            if (condition()) return@runBlocking
            Thread.sleep(10)
        }
        throw AssertionError("timed out waiting for $what")
    }

    /**
     * Subscribes to the page state (it is only computed while somebody watches) and waits for
     * the test page. The state is produced on the main thread, so it must never be awaited by
     * blocking that thread: [waitFor] keeps the main looper running between polls.
     */
    private fun awaitPage(): PageUi {
        if (pageWatcher == null) pageWatcher = container.appScope.launch { vm.page.collect { } }
        waitFor("the page") { vm.page.value.url == testPage }
        return vm.page.value
    }

    @Test
    fun `the site webview is locked down and identifies the app`() {
        vm.open(hub, "")
        val settings = site().webView.settings
        assertTrue(settings.javaScriptEnabled)
        assertTrue(settings.domStorageEnabled)
        assertFalse(settings.allowFileAccess)
        assertFalse(settings.allowContentAccess)
        assertEquals(WebSettings.MIXED_CONTENT_NEVER_ALLOW, settings.mixedContentMode)
        assertFalse(settings.supportMultipleWindows())
        assertTrue(settings.userAgentString.endsWith(ReaderUserAgent.SUFFIX))
        assertEquals(hub, loaded(site()))
        assertNull(vm.external.value)
    }

    @Test
    fun `cleartext site links are opened over https`() {
        vm.open("http://${SiteUrls.HOST}/class8-admission/index.html", "")
        assertEquals(hub, loaded(site()))
    }

    @Test
    fun `sub-pages of a hub stay in the same webview`() {
        vm.open(hub, "")
        val handled = vm.onNavigate(site(), SiteUrls.resolve("class8-admission/bangla-01.html"), isMainFrame = true, hasGesture = true)
        assertFalse("the WebView itself must load it", handled)
        assertNull(vm.external.value)
    }

    @Test
    fun `an outside link opens the in-app browser on top and back returns to the untouched page`() {
        vm.open(hub, "")
        val siteSession = site()
        assertTrue(vm.onNavigate(siteSession, "https://claude.ai/artifact/abc", isMainFrame = true, hasGesture = true))
        val browser = checkNotNull(vm.external.value)
        assertFalse(browser.isSite)
        assertEquals("https://claude.ai/artifact/abc", loaded(browser))
        assertEquals("the site page was not navigated away", hub, loaded(siteSession))

        assertTrue(vm.goBack())
        assertNull(vm.external.value)
        assertSame(siteSession, vm.site.value)
        assertFalse("nothing left to go back to inside the reader", vm.goBack())
    }

    @Test
    fun `a site link inside the in-app browser comes back to the site webview`() {
        vm.open(hub, "")
        vm.onNavigate(site(), "https://example.org/", isMainFrame = true, hasGesture = true)
        val browser = checkNotNull(vm.external.value)
        assertTrue(vm.onNavigate(browser, testPage, isMainFrame = true, hasGesture = true))
        assertNull(vm.external.value)
        assertEquals(testPage, loaded(site()))
    }

    @Test
    fun `pdf links go to the pdf viewer, the site home to the library`() {
        vm.open(hub, "")
        assertTrue(vm.onNavigate(site(), SiteUrls.resolve("gk/Medical-GK-Master.pdf"), isMainFrame = true, hasGesture = true))
        assertEquals(ReaderEvent.OpenPdf(SiteUrls.resolve("gk/Medical-GK-Master.pdf"), ""), nextEvent())
        assertTrue(vm.onNavigate(site(), SiteUrls.SITE_URL, isMainFrame = true, hasGesture = true))
        assertEquals(ReaderEvent.ExitToLibrary, nextEvent())
        assertEquals("the page on screen stays", hub, loaded(site()))
    }

    @Test
    fun `app links leave through the system, but never from a sub-frame or without a tap on a foreign page`() {
        vm.open(hub, "")
        assertTrue(vm.onNavigate(site(), "mailto:a@example.com", isMainFrame = true, hasGesture = false))
        assertEquals(ReaderEvent.OpenSystem("mailto:a@example.com"), nextEvent())

        assertTrue(vm.onNavigate(site(), "intent://x#Intent;scheme=whatsapp;end", isMainFrame = false, hasGesture = true))
        assertNull(nextEvent())

        vm.onNavigate(site(), "https://example.org/", isMainFrame = true, hasGesture = true)
        val browser = checkNotNull(vm.external.value)
        assertTrue(vm.onNavigate(browser, "market://details?id=x", isMainFrame = true, hasGesture = false))
        assertNull(nextEvent())
        assertTrue(vm.onNavigate(browser, "market://details?id=x", isMainFrame = true, hasGesture = true))
        assertEquals(ReaderEvent.OpenSystem("market://details?id=x"), nextEvent())
    }

    @Test
    fun `dangerous urls are swallowed and unsupported start urls show a problem`() {
        vm.open(hub, "")
        assertTrue(vm.onNavigate(site(), "file:///data/data/x/shared_prefs/a.xml", isMainFrame = true, hasGesture = true))
        assertTrue(vm.onNavigate(site(), "javascript:alert(1)", isMainFrame = true, hasGesture = true))
        assertNull(nextEvent())
        assertEquals(hub, loaded(site()))

        val other = ReaderViewModel(
            container.appContext, container.studyRepository, container.settings, container.offlineManager,
            container.catalogRepository, container.appScope,
        )
        other.open("content://com.example/x", "")
        assertEquals(ReaderProblem.Unsupported("content://com.example/x"), other.problem.value)
        assertNull(other.site.value)
    }

    @Test
    fun `each displayed page is recorded on its own, with catalog details`() {
        vm.open(hub, "")
        showPage(hub)
        showPage(testPage)
        waitFor("history") { container.studyRepository.pageState(testPage).first() != null }
        val state = runBlocking { checkNotNull(container.studyRepository.pageState(testPage).first()) }
        assertEquals(container.catalogRepository.pageByUrl(testPage)?.name, state.title)
        assertEquals(1, state.openCount)
        assertEquals(testPage, awaitPage().url)
        assertNotNull(runBlocking { container.studyRepository.pageState(hub).first() })
    }

    @Test
    fun `slide images and error pages are not study pages`() {
        vm.open(hub, "")
        showPage(SiteUrls.resolve("allinone/bio1-ch01/s/L1-5.jpg"))
        vm.onPageReady(site(), SiteUrls.resolve("mcq-byakhya/index.html"), httpStatus = 404)
        idle()
        Thread.sleep(50)
        idle()
        assertTrue(runBlocking { container.database.pageStateDao().getAll() }.isEmpty())
    }

    @Test
    fun `a submitted test is recorded once, with the page's own numbers, and its time is practice`() {
        vm.open(testPage, "")
        showPage(testPage)
        vm.onResumed()
        val message = fixture("reader-exam-mts-negative.json")

        vm.onBridgeMessage(site(), message)
        vm.onBridgeMessage(site(), message) // e.g. the observer firing again after a reload
        vm.onBridgeMessage(site(), "{\"type\":\"exam\",\"key\":\"mts.full-01\"}") // junk
        waitFor("the attempt") { container.database.examAttemptDao().getAll().isNotEmpty() }
        Thread.sleep(100)
        idle()

        val attempt = runBlocking { container.database.examAttemptDao().getAll() }.single()
        assertEquals(testPage, attempt.url)
        assertEquals(46.25, attempt.score, 0.0)
        assertEquals(100.0, attempt.total, 0.0)
        assertEquals(53, attempt.correct)
        assertEquals(27, attempt.wrong)
        assertEquals(20, attempt.skipped)
        assertEquals(900, attempt.durationSeconds)

        val event = nextEvent() as ReaderEvent.Message
        assertEquals("ফলাফল সেভ হয়েছে: ৪৬.২৫/১০০", event.text)
        assertEquals(ReaderEvent.Action.EXAM_HISTORY, event.action)
        assertNull("only one snackbar for one submission", nextEvent())

        uptime += 30_000
        vm.onPaused()
        waitFor("the study time") { container.database.studySessionDao().getAll().isNotEmpty() }
        val session = runBlocking { container.database.studySessionDao().getAll() }.single()
        assertEquals(StudySource.PRACTICE, session.source)
        assertEquals(30, session.seconds)
    }

    @Test
    fun `results are only accepted from a study page of the site`() {
        vm.open(hub, "")
        vm.onNavigate(site(), "https://example.org/", isMainFrame = true, hasGesture = true)
        val browser = checkNotNull(vm.external.value)
        vm.onBridgeMessage(browser, fixture("reader-exam-c8.json"))
        idle()
        Thread.sleep(100)
        assertTrue(runBlocking { container.database.examAttemptDao().getAll() }.isEmpty())
    }

    @Test
    fun `time is not counted while the in-app browser covers the page`() {
        vm.open(hub, "")
        showPage(hub)
        vm.onResumed()
        uptime += 20_000
        vm.onNavigate(site(), "https://example.org/", isMainFrame = true, hasGesture = true)
        uptime += 500_000
        vm.goBack()
        uptime += 5_000
        vm.onPaused()
        waitFor("the study time") { container.database.studySessionDao().getAll().isNotEmpty() }
        Thread.sleep(50)
        assertEquals(25, runBlocking { container.database.studySessionDao().getAll() }.sumOf { it.seconds })
    }

    @Test
    fun `bookmark and done toggles act on the page on screen`() {
        vm.open(hub, "")
        showPage(testPage)
        awaitPage()
        vm.toggleBookmark()
        waitFor("bookmark") { container.studyRepository.isBookmarked(testPage).first() }
        vm.toggleDone()
        waitFor("done") { container.studyRepository.pageState(testPage).first()?.done == true }
        vm.toggleBookmark()
        waitFor("bookmark removed") { !container.studyRepository.isBookmarked(testPage).first() }
    }

    @Test
    fun `only a new request loads the page again, and not when it is on screen already`() {
        vm.open(hub, "", request = 1)
        val sub = SiteUrls.resolve("class8-admission/bangla-01.html")
        showPage(sub)
        site().webView.loadUrl(sub)
        vm.open(hub, "", request = 1) // rotation, or coming back to the screen
        assertEquals(sub, loaded(site()))
        vm.open(sub, "", request = 2)
        assertEquals(sub, loaded(site()))
        vm.open(hub, "", request = 3) // the same link tapped again elsewhere
        assertEquals(hub, loaded(site()))
    }

    @Test
    fun `the screen stays on until the last one that asked is gone`() {
        val view = android.view.View(container.appContext)
        ScreenOnRequests.acquire(view)
        ScreenOnRequests.acquire(view) // the next page, before the previous one is disposed
        ScreenOnRequests.release(view)
        assertTrue(view.keepScreenOn)
        ScreenOnRequests.release(view)
        assertFalse(view.keepScreenOn)
    }
}
