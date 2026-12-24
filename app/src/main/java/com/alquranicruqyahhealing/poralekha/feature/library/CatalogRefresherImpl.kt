package com.alquranicruqyahhealing.poralekha.feature.library

import android.content.Context
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogParseException
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogParser
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRefresher
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/**
 * Refreshes the catalog from the live home page.
 *
 * A plain HTTP request is tried first (it carries the WebView's cookies). Vercel's bot protection
 * can answer that with its checkpoint, so when it does the page is loaded in an offscreen WebView
 * instead, which passes the challenge like a browser. Whatever comes back must parse as the
 * catalog and be plausibly complete before it replaces the stored one.
 */
class CatalogRefresherImpl(
    private val context: Context,
    private val parser: CatalogParser,
    private val repository: CatalogRepository,
    private val siteHttp: SiteHttp,
    private val settings: SettingsRepository,
    private val clock: Clock,
) : CatalogRefresher {

    /** Loads the home page in a WebView; replaced by a fake in tests. */
    internal var pageLoader: HomePageLoader = WebViewHomePageLoader(context.applicationContext)

    private val mutex = Mutex()

    @Volatile
    private var lastSuccessAt = 0L

    override suspend fun refresh(): Result<Catalog> = mutex.withLock {
        // A second caller that waited for the lock gets the result of the refresh it waited for.
        val sinceLast = clock.now() - lastSuccessAt
        if (lastSuccessAt > 0 && sinceLast in 0 until REUSE_WINDOW_MS) return@withLock Result.success(repository.catalog.value)
        try {
            val catalog = download()
            repository.save(catalog)
            val now = clock.now()
            settings.setLastCatalogRefreshAt(now)
            lastSuccessAt = now
            Result.success(repository.catalog.value)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private suspend fun download(): Catalog {
        val url = SiteUrls.SITE_URL
        val native = try {
            parseChecked(siteHttp.getText(url))
        } catch (e: SiteBlockedException) {
            null
        } catch (e: CatalogRefreshException) {
            // A 200 answer that is not the catalog (some other interstitial): a real browser may fare better.
            null
        }
        return native ?: parseChecked(pageLoader.load(url))
    }

    /** @throws CatalogRefreshException when [html] is not a complete catalog */
    private suspend fun parseChecked(html: String): Catalog = withContext(Dispatchers.Default) {
        if (SiteHttp.isCheckpointBody(html)) throw CatalogRefreshException(RefreshFailure.BLOCKED, "Checkpoint page")
        val catalog = try {
            parser.parse(html, SiteUrls.SITE_URL)
        } catch (e: CatalogParseException) {
            throw CatalogRefreshException(RefreshFailure.INVALID, e.message ?: "Not the catalog", e)
        }
        checkPlausible(catalog)
        catalog
    }

    companion object {
        const val MIN_SECTIONS = 20
        const val MIN_PAGES = 300
        private const val REUSE_WINDOW_MS = 30_000L

        /**
         * The site has 32 sections and 560 links; a page with far fewer is a broken or partial
         * download and must not replace the stored catalog.
         * @throws CatalogRefreshException when the catalog is too small to be real
         */
        fun checkPlausible(catalog: Catalog) {
            if (catalog.sections.size < MIN_SECTIONS || catalog.pageCount < MIN_PAGES) {
                throw CatalogRefreshException(
                    RefreshFailure.INVALID,
                    "Catalog too small: ${catalog.sections.size} sections, ${catalog.pageCount} pages",
                )
            }
        }
    }
}
