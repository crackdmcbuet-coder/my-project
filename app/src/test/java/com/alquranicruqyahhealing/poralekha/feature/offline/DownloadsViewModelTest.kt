package com.alquranicruqyahhealing.poralekha.feature.offline

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** The pure parts of the downloads screen: row titles and the "save a whole section" sums. */
class DownloadsViewModelTest {
    private fun page(href: String, name: String, size: String, type: ContentType = ContentType.READING) = CatalogPage(
        href = href,
        url = SiteUrls.resolve(href),
        name = name,
        kind = "ওয়ান-লাইন",
        desc = "",
        sizeLabel = size,
        sectionId = "bio",
        sectionTitle = "জীববিজ্ঞান",
        type = type,
    )

    private val pages = listOf(
        page("bio/ch1.html", "অধ্যায় ১", "১০ KB"),
        page("bio/ch2.html", "অধ্যায় ২", "২ MB"),
        page("bio/ch3.html", "অধ্যায় ৩", ""),
        page("bio/hub.html", "হাব", "৪ KB", ContentType.HUB),
    )
    private val catalog = Catalog("test", listOf(CatalogSection("bio", "🧬", "জীববিজ্ঞান", "৪টি পেজ · ২ MB", pages)))

    private fun info(href: String, status: DownloadStatus, title: String = "") =
        DownloadInfo(SiteUrls.normalise(SiteUrls.resolve(href)), title, status, 0L, 0, 0L, null)

    @Test
    fun `a section offers only the pages that are neither saved nor on their way`() {
        val downloads = listOf(
            info("bio/ch1.html", DownloadStatus.DONE),
            info("bio/ch2.html", DownloadStatus.FAILED),
            info("bio/hub.html", DownloadStatus.QUEUED),
        )
        val choice = DownloadsViewModel.sectionChoices(catalog, downloads).single()

        assertEquals(listOf("bio/ch2.html", "bio/ch3.html"), choice.pending.map { it.href })
        assertEquals(2, choice.savedCount)
        assertEquals(4, choice.pageCount)
        // Only sizes the site states are summed; the page without one adds nothing.
        assertEquals(2L * 1024 * 1024, choice.pendingBytes)
        assertTrue(choice.hasHubs)
    }

    @Test
    fun `a fully saved section has nothing left to queue`() {
        val downloads = pages.map { info(it.href, DownloadStatus.DONE) }
        val choice = DownloadsViewModel.sectionChoices(catalog, downloads).single()

        assertTrue(choice.pending.isEmpty())
        assertEquals(0L, choice.pendingBytes)
    }

    @Test
    fun `a row is titled by its stored title, else the catalog name, else the file name`() {
        val stored = DownloadsViewModel.row(info("bio/ch1.html", DownloadStatus.DONE, "আমার শিরোনাম"), catalog, null)
        assertEquals("আমার শিরোনাম", stored.title)
        assertEquals("জীববিজ্ঞান · ওয়ান-লাইন", stored.context)

        assertEquals("অধ্যায় ২", DownloadsViewModel.row(info("bio/ch2.html", DownloadStatus.DONE), catalog, null).title)

        val unknown = DownloadsViewModel.row(info("physics/sub/page-7.html", DownloadStatus.DONE), catalog, null)
        assertEquals("page-7.html", unknown.title)
        assertNull(unknown.context)
    }

    @Test
    fun `live progress is shown only while the page is running`() {
        val progress = DownloadProgress(3, 10)
        assertEquals(progress, DownloadsViewModel.row(info("bio/ch1.html", DownloadStatus.RUNNING), catalog, progress).progress)
        assertNull(DownloadsViewModel.row(info("bio/ch1.html", DownloadStatus.QUEUED), catalog, progress).progress)
    }

    @Test
    fun `downloads wait for wifi only when the student asked for that and there is none`() {
        val queued = listOf(DownloadsViewModel.row(info("bio/ch1.html", DownloadStatus.QUEUED), catalog, null))
        val mobile = NetworkState(online = true, unmetered = false)

        assertTrue(DownloadsUiState(rows = queued, wifiOnly = true, network = mobile).waitingForWifi)
        assertFalse(DownloadsUiState(rows = queued, wifiOnly = false, network = mobile).waitingForWifi)
        assertFalse(DownloadsUiState(rows = queued, wifiOnly = true, network = NetworkState(true, true)).waitingForWifi)
        assertFalse(DownloadsUiState(rows = emptyList(), wifiOnly = true, network = mobile).waitingForWifi)
    }
}
