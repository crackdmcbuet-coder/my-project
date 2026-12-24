package com.alquranicruqyahhealing.poralekha.core.catalog

import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import java.io.File
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class CatalogRepositoryTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private val bundledFile = File("src/main/assets/catalog.json")
    private val clock = TestClock()

    private fun small(name: String) = CatalogCodec.build(
        RawCatalog(
            source = SiteUrls.SITE_URL,
            sections = listOf(
                RawSection("📘", "নতুন সেকশন", "১টি পেজ", listOf(RawPage("new/page.html", "রেফারেন্স", name, "বর্ণনা", "১ KB"))),
            ),
        ),
    )

    private fun TestScope.repository(refreshed: File, bundledTimestamp: Long = 1_000L) = CatalogRepository(
        bundled = { bundledFile.inputStream() },
        refreshedFile = refreshed,
        bundledTimestamp = bundledTimestamp,
        scope = backgroundScope,
        io = StandardTestDispatcher(testScheduler),
        clock = clock,
    )

    @Test
    fun `starts empty then loads the bundled catalog`() = runTest {
        val repo = repository(File(tmp.root, "catalog-refreshed.json"))
        assertTrue(repo.catalog.value.isEmpty)
        assertFalse(repo.loaded.value)

        val catalog = repo.awaitLoaded()
        assertTrue(repo.loaded.value)
        assertEquals(32, catalog.sections.size)
        assertEquals(560, catalog.pageCount)
        assertEquals(0L, catalog.savedAt)
        assertEquals(catalog, repo.catalog.value)
    }

    @Test
    fun `lookups search and kinds use the current catalog`() = runTest {
        val repo = repository(File(tmp.root, "catalog-refreshed.json"))
        repo.awaitLoaded()

        val page = repo.pageByHref("gk/Medical-GK-Master.pdf")
        assertNotNull(page)
        assertEquals(ContentType.PDF, page!!.type)
        assertEquals(page, repo.pageByUrl(page.url + "#page=2"))
        assertNull(repo.pageByUrl("https://example.com/gk/Medical-GK-Master.pdf"))
        assertEquals("সাধারণ জ্ঞান", repo.section("gk")?.title)
        assertEquals(22, repo.search("", kinds = setOf("ফুল মডেল টেস্ট")).size)
        assertEquals(repo.search("ফ্ল্যাশকার্ড"), repo.search("ফ্ল্যাশকার্ড"))
        assertEquals("পেপার ফাইনাল", repo.kinds().first().kind)
    }

    @Test
    fun `save persists the catalog and the next start prefers it`() = runTest {
        val file = File(tmp.root, "catalog-refreshed.json")
        val repo = repository(file)
        repo.awaitLoaded()

        repo.save(small("নতুন পেজ"))
        assertEquals(clock.now(), repo.catalog.value.savedAt)
        assertEquals(listOf("new/page.html"), repo.catalog.value.pages.map { it.href })
        assertTrue(file.isFile)
        assertTrue(repo.search("নতুন পেজ").isNotEmpty())
        assertTrue(repo.search("ফুল মডেল টেস্ট").isEmpty())

        val restarted = repository(file).awaitLoaded()
        assertEquals("নতুন পেজ", restarted.pages.single().name)
        assertEquals(clock.now(), restarted.savedAt)
    }

    @Test
    fun `a refreshed copy older than the installed app is ignored`() = runTest {
        val file = File(tmp.root, "catalog-refreshed.json")
        repository(file).apply { awaitLoaded() }.save(small("পুরনো কপি"))

        val afterUpdate = repository(file, bundledTimestamp = clock.now() + 1).awaitLoaded()
        assertEquals(560, afterUpdate.pageCount)
    }

    @Test
    fun `a corrupt refreshed copy falls back to the bundled catalog`() = runTest {
        val file = File(tmp.root, "catalog-refreshed.json").apply { writeText("<html>Vercel Security Checkpoint</html>") }
        assertEquals(560, repository(file).awaitLoaded().pageCount)
    }

    @Test
    fun `an empty catalog is never saved`() = runTest {
        val file = File(tmp.root, "catalog-refreshed.json")
        val repo = repository(file)
        repo.awaitLoaded()
        assertThrows(IllegalArgumentException::class.java) {
            kotlinx.coroutines.runBlocking { repo.save(Catalog.EMPTY) }
        }
        assertFalse(file.exists())
        assertEquals(560, repo.catalog.value.pageCount)
    }
}
