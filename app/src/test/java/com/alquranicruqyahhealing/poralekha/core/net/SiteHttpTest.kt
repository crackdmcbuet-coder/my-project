package com.alquranicruqyahhealing.poralekha.core.net

import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class SiteHttpTest {
    private val server = MockWebServer()
    private var cookie: String? = "_vcrcs=abc123"
    private val identity = object : SiteIdentity {
        override fun userAgent(): String = "Mozilla/5.0 (Linux; Android 14) TestWebView"
        override fun cookies(url: String): String? = cookie
    }
    private val http = SiteHttp(OkHttpClient(), identity)
    private val checkpoint: String =
        checkNotNull(javaClass.getResource("/fixtures/vercel-checkpoint.html")).readText(Charsets.UTF_8)

    @Before
    fun setUp() = server.start()

    @After
    fun tearDown() = server.shutdown()

    private fun url(path: String = "/page.html") = server.url(path).toString()

    @Test
    fun `returns the body and sends the webview identity`() = runBlocking {
        server.enqueue(MockResponse().setBody("<html><title>জীববিজ্ঞান</title></html>"))
        assertEquals("<html><title>জীববিজ্ঞান</title></html>", http.getText(url()))

        val request = server.takeRequest()
        assertEquals("Mozilla/5.0 (Linux; Android 14) TestWebView", request.getHeader("User-Agent"))
        assertEquals("_vcrcs=abc123", request.getHeader("Cookie"))
    }

    @Test
    fun `no cookie header when the webview has none`() = runBlocking {
        cookie = null
        server.enqueue(MockResponse().setBody("ok"))
        http.getText(url())
        assertNull(server.takeRequest().getHeader("Cookie"))
    }

    @Test
    fun `a 403 checkpoint is reported as blocked, never returned as content`() {
        server.enqueue(MockResponse().setResponseCode(403).setBody(checkpoint))
        val error = assertThrows(SiteBlockedException::class.java) { runBlocking { http.getText(url()) } }
        assertEquals(403, error.code)

        server.enqueue(MockResponse().setResponseCode(429).setBody("slow down"))
        assertThrows(SiteBlockedException::class.java) { http.open(url()) }
    }

    @Test
    fun `a checkpoint body with status 200 is also blocked`() {
        server.enqueue(MockResponse().setBody(checkpoint))
        assertThrows(SiteBlockedException::class.java) { runBlocking { http.getText(url()) } }
    }

    @Test
    fun `other failures are http errors`() {
        server.enqueue(MockResponse().setResponseCode(404).setBody("not found"))
        val error = assertThrows(SiteHttpException::class.java) { http.open(url("/missing.html")) }
        assertEquals(404, error.code)
    }

    @Test
    fun `open streams binary content`() {
        val bytes = ByteArray(2048) { (it % 251).toByte() }
        server.enqueue(MockResponse().setBody(okio.Buffer().write(bytes)).setHeader("Content-Type", "image/png"))
        http.open(url("/img.png")).use { response ->
            assertEquals("image/png", response.header("Content-Type"))
            assertTrue(bytes.contentEquals(response.body!!.bytes()))
        }
    }

    @Test
    fun `checkpoint detection`() {
        assertTrue(SiteHttp.isCheckpoint(403, null))
        assertTrue(SiteHttp.isCheckpoint(429, "anything"))
        assertTrue(SiteHttp.isCheckpoint(200, checkpoint))
        assertTrue(SiteHttp.isCheckpointBody("<title>Vercel Security Checkpoint</title>"))
        assertFalse(SiteHttp.isCheckpoint(200, "<html><title>ফুল মডেল টেস্ট ১</title></html>"))
        assertFalse(SiteHttp.isCheckpoint(500, null))
    }
}
