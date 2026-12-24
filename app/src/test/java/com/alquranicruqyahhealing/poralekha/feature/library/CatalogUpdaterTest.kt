package com.alquranicruqyahhealing.poralekha.feature.library

import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogCodec
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogParseException
import com.alquranicruqyahhealing.poralekha.core.catalog.RawPage
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttpException
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.io.IOException
import java.net.UnknownHostException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class CatalogUpdaterTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private var env: LibraryTestEnv? = null

    private fun TestScope.env(): LibraryTestEnv = LibraryTestEnv(this, tmp.root).also { env = it }

    @After
    fun tearDown() {
        env?.close()
    }

    // ---- pure pieces ----

    @Test
    fun `a diff lists pages that are new and counts the ones that left`() {
        val old = TestSupport.small()
        val new = TestSupport.small(extra = listOf(RawPage("gk/gk-model-test-03.html", "ফুল মডেল টেস্ট", "জিকে মডেল টেস্ট ৩")))

        val grown = CatalogDiff.between(old, new)
        assertEquals(listOf("gk/gk-model-test-03.html"), grown.newPages.map { it.href })
        assertEquals(0, grown.removedCount)

        val shrunk = CatalogDiff.between(new, old)
        assertTrue(shrunk.newPages.isEmpty())
        assertEquals(1, shrunk.removedCount)

        assertEquals(CatalogDiff(emptyList(), 0), CatalogDiff.between(old, old))
        // Loading the first catalog is not "560 new pages".
        assertEquals(CatalogDiff(emptyList(), 0), CatalogDiff.between(Catalog.EMPTY, TestSupport.bundled))
    }

    @Test
    fun `the automatic refresh runs at most daily and backs off after a failure`() {
        val hour = 3_600_000L
        val now = 1_800_000_000_000L
        fun due(success: Long, attempt: Long, online: Boolean = true) =
            RefreshPolicy.shouldAutoRefresh(now, lastSuccessAt = success, lastAttemptAt = attempt, online = online)

        assertTrue(due(success = 0, attempt = 0))
        assertFalse(due(success = 0, attempt = 0, online = false))
        assertFalse(due(success = now - 2 * hour, attempt = now - 2 * hour))
        assertFalse(due(success = now - 23 * hour, attempt = 0))
        assertTrue(due(success = now - 24 * hour, attempt = now - 24 * hour))
        // Yesterday's catalog, but an attempt failed an hour ago: wait.
        assertFalse(due(success = now - 30 * hour, attempt = now - hour))
        assertTrue(due(success = now - 30 * hour, attempt = now - 3 * hour))
        // Timestamps from the future (the clock was set back) do not block refreshing for ever.
        assertTrue(due(success = now + 5 * hour, attempt = now + 5 * hour))
    }

    @Test
    fun `failures are explained by cause`() {
        assertEquals(RefreshFailure.BLOCKED, RefreshFailure.of(SiteBlockedException(403)))
        assertEquals(RefreshFailure.OFFLINE, RefreshFailure.of(UnknownHostException("x")))
        assertEquals(RefreshFailure.OFFLINE, RefreshFailure.of(IOException("reset")))
        assertEquals(RefreshFailure.OTHER, RefreshFailure.of(SiteHttpException(500)))
        assertEquals(RefreshFailure.INVALID, RefreshFailure.of(CatalogParseException("no sections")))
        assertEquals(RefreshFailure.INVALID, RefreshFailure.of(CatalogRefreshException(RefreshFailure.INVALID, "too small")))
        assertEquals(RefreshFailure.OTHER, RefreshFailure.of(IllegalStateException("?")))
        assertEquals(RefreshFailure.entries.size, RefreshFailure.entries.map { it.message }.distinct().size)
    }

    @Test
    fun `outcome messages use bengali numbers`() {
        val page = TestSupport.small().pages.first()
        assertEquals("২টি নতুন পেজ পাওয়া গেছে", RefreshOutcome.Updated(listOf(page, page), 0, 562).message)
        assertTrue("৫৬০টি পেজ" in RefreshOutcome.Updated(emptyList(), 0, 560).message)
        assertEquals(RefreshFailure.OFFLINE.message, RefreshOutcome.Failed(RefreshFailure.OFFLINE).message)
    }

    @Test
    fun `href lists survive encoding and bad data reads as empty`() {
        val hrefs = listOf("gk/a.html", "mcq-byakhya/chem2-ex01.html")
        assertEquals(hrefs, CatalogUpdater.decodeHrefs(CatalogUpdater.encodeHrefs(hrefs)))
        assertTrue(CatalogUpdater.decodeHrefs("").isEmpty())
        assertTrue(CatalogUpdater.decodeHrefs("{oops").isEmpty())
    }

    // ---- the updater ----

    @Test
    fun `a refresh with new pages reports them and remembers them for a week`() = runTest {
        val env = env()
        env.refresher.next = Result.success(env.catalogWithExtraPage())
        assertTrue(env.updater.newPages().first().isEmpty())

        val outcome = env.updater.refresh()

        assertTrue(outcome is RefreshOutcome.Updated)
        outcome as RefreshOutcome.Updated
        assertEquals(listOf("class8-admission/new-test-99.html"), outcome.newPages.map { it.href })
        assertEquals(561, outcome.pageCount)
        assertEquals("১টি নতুন পেজ পাওয়া গেছে", outcome.message)
        assertFalse(env.updater.refreshing.value)
        assertEquals(listOf("নতুন মডেল টেস্ট ৯৯"), env.updater.newPages().first().map { it.name })
        assertEquals(env.clock.now(), env.settings.value(CatalogUpdater.LAST_ATTEMPT_AT, 0L).first())

        env.clock.advanceDays(6)
        assertEquals(1, env.updater.newPages().first().size)
        env.clock.advanceDays(2)
        assertTrue(env.updater.newPages().first().isEmpty())
    }

    @Test
    fun `a refresh without changes says so and keeps earlier news`() = runTest {
        val env = env()
        env.refresher.next = Result.success(env.catalogWithExtraPage())
        env.updater.refresh()

        env.clock.advanceDays(1)
        env.refresher.next = Result.success(env.catalogWithExtraPage())
        val second = env.updater.refresh() as RefreshOutcome.Updated

        assertTrue(second.newPages.isEmpty())
        assertEquals(0, second.removedCount)
        assertEquals(1, env.updater.newPages().first().size)
    }

    @Test
    fun `news of two refreshes in one week add up, newest first, and can be dismissed`() = runTest {
        val env = env()
        env.refresher.next = Result.success(env.catalogWithExtraPage("class8-admission/new-a.html", "নতুন ক"))
        env.updater.refresh()
        env.clock.advanceDays(2)

        val both = CatalogCodec.toRaw(
            env.catalogWithExtraPage("class8-admission/new-a.html", "নতুন ক"),
        ).let { raw ->
            val first = raw.sections.first()
            CatalogCodec.build(
                raw.copy(
                    sections = listOf(first.copy(pages = first.pages + RawPage("class8-admission/new-b.html", "রেফারেন্স", "নতুন খ"))) +
                        raw.sections.drop(1),
                ),
            )
        }
        env.refresher.next = Result.success(both)
        val outcome = env.updater.refresh() as RefreshOutcome.Updated

        assertEquals(listOf("নতুন খ"), outcome.newPages.map { it.name })
        assertEquals(listOf("নতুন খ", "নতুন ক"), env.updater.newPages().first().map { it.name })

        env.updater.dismissNewPages()
        assertTrue(env.updater.newPages().first().isEmpty())
    }

    @Test
    fun `a failed refresh is reported with its reason and changes nothing`() = runTest {
        val env = env()
        env.refresher.next = Result.failure(SiteBlockedException(403))

        val outcome = env.updater.refresh()

        assertEquals(RefreshOutcome.Failed(RefreshFailure.BLOCKED), outcome)
        assertFalse(env.updater.refreshing.value)
        assertEquals(560, env.catalogRepository.catalog.value.pageCount)
        assertTrue(env.updater.newPages().first().isEmpty())
    }

    @Test
    fun `the automatic refresh respects connectivity, the daily limit and the back-off`() = runTest {
        val env = env()
        env.refresher.next = Result.failure(UnknownHostException("x"))

        env.online = false
        assertNull(env.updater.autoRefreshIfDue())
        assertEquals(0, env.refresher.calls)

        env.online = true
        assertEquals(RefreshOutcome.Failed(RefreshFailure.OFFLINE), env.updater.autoRefreshIfDue())
        assertEquals(1, env.refresher.calls)

        // Just failed: no hammering.
        env.clock.advanceSeconds(600)
        assertNull(env.updater.autoRefreshIfDue())
        assertEquals(1, env.refresher.calls)

        env.clock.millis += RefreshPolicy.RETRY_INTERVAL_MS
        env.refresher.next = Result.success(TestSupport.bundled)
        assertTrue(env.updater.autoRefreshIfDue() is RefreshOutcome.Updated)
        assertEquals(2, env.refresher.calls)
        env.settings.setLastCatalogRefreshAt(env.clock.now()) // what the real refresher does on success

        env.clock.millis += 5 * 3_600_000L
        assertNull(env.updater.autoRefreshIfDue())
        env.clock.millis += Days.MILLIS_PER_DAY
        assertTrue(env.updater.autoRefreshIfDue() is RefreshOutcome.Updated)
        assertEquals(3, env.refresher.calls)
    }
}
