package com.alquranicruqyahhealing.poralekha.feature.library

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogParseException
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRefresher
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.net.SiteBlockedException
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttpException
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

/** Why a catalog refresh did not happen, in terms the student can act on. */
enum class RefreshFailure(val message: String) {
    OFFLINE("ইন্টারনেট সংযোগ পাওয়া যায়নি। সংযোগ চালু করে আবার চেষ্টা করো।"),
    BLOCKED("সাইট এই মুহূর্তে নিরাপত্তা যাচাই করছে। একটু পরে আবার চেষ্টা করো।"),
    INVALID("সাইট থেকে তালিকাটা ঠিকমতো পাওয়া যায়নি। আগের তালিকাই রাখা হয়েছে।"),
    OTHER("নতুন কনটেন্ট আনা যায়নি। একটু পরে আবার চেষ্টা করো।");

    companion object {
        fun of(error: Throwable): RefreshFailure = when (error) {
            is CatalogRefreshException -> error.reason
            is SiteBlockedException -> BLOCKED
            is CatalogParseException -> INVALID
            is SiteHttpException -> OTHER
            is IOException -> OFFLINE
            else -> OTHER
        }
    }
}

class CatalogRefreshException(val reason: RefreshFailure, message: String, cause: Throwable? = null) :
    Exception(message, cause)

/** What a refreshed catalog changed compared with the one the app had. */
data class CatalogDiff(val newPages: List<CatalogPage>, val removedCount: Int) {
    companion object {
        fun between(old: Catalog, new: Catalog): CatalogDiff {
            // The very first catalog is not "new content".
            if (old.isEmpty) return CatalogDiff(emptyList(), 0)
            val oldHrefs = old.pages.mapTo(HashSet()) { it.href }
            val newHrefs = new.pages.mapTo(HashSet()) { it.href }
            return CatalogDiff(
                newPages = new.pages.filter { it.href !in oldHrefs },
                removedCount = oldHrefs.count { it !in newHrefs },
            )
        }
    }
}

sealed interface RefreshOutcome {
    val message: String

    data class Updated(val newPages: List<CatalogPage>, val removedCount: Int, val pageCount: Int) : RefreshOutcome {
        override val message: String
            get() = if (newPages.isEmpty()) "নতুন কিছু আসেনি — তোমার তালিকা হালনাগাদ আছে (${Bn.count(pageCount, "পেজ")})"
            else "${Bn.count(newPages.size, "নতুন পেজ")} পাওয়া গেছে"
    }

    data class Failed(val reason: RefreshFailure) : RefreshOutcome {
        override val message: String get() = reason.message
    }
}

/** When the app looks for new content by itself. */
object RefreshPolicy {
    const val AUTO_INTERVAL_MS = Days.MILLIS_PER_DAY
    const val RETRY_INTERVAL_MS = 3 * 3_600_000L
    const val NEW_BADGE_MS = 7 * Days.MILLIS_PER_DAY

    /**
     * At most one successful refresh a day, and after a failed attempt no new one for a few
     * hours. A clock that was set back counts as "long ago".
     */
    fun shouldAutoRefresh(now: Long, lastSuccessAt: Long, lastAttemptAt: Long, online: Boolean): Boolean {
        if (!online) return false
        if (lastSuccessAt > 0 && (now - lastSuccessAt) in 0 until AUTO_INTERVAL_MS) return false
        if (lastAttemptAt > 0 && (now - lastAttemptAt) in 0 until RETRY_INTERVAL_MS) return false
        return true
    }
}

/**
 * Refreshes the catalog for a screen and tells it what changed. The hrefs of newly found pages
 * are remembered for a week so the home screen can point at them.
 */
class CatalogUpdater(
    private val refresher: CatalogRefresher,
    private val repository: CatalogRepository,
    private val settings: SettingsRepository,
    private val clock: Clock,
    private val isOnline: () -> Boolean,
) {
    private val _refreshing = MutableStateFlow(false)
    val refreshing: StateFlow<Boolean> = _refreshing.asStateFlow()

    /** Pages found by a recent refresh that are still in the catalog, newest catalog order. */
    fun newPages(): Flow<List<CatalogPage>> = combine(
        settings.value(NEW_HREFS, ""),
        settings.value(NEW_FOUND_AT, 0L),
        repository.catalog,
    ) { raw, foundAt, catalog ->
        if (foundAt <= 0 || (clock.now() - foundAt) !in 0 until RefreshPolicy.NEW_BADGE_MS) emptyList()
        else decodeHrefs(raw).mapNotNull(catalog::pageByHref)
    }

    /** Refreshes now (pull-to-refresh, the "নতুন কনটেন্ট খোঁজো" button). */
    suspend fun refresh(): RefreshOutcome {
        _refreshing.update { true }
        try {
            val before = repository.awaitLoaded()
            settings.set(LAST_ATTEMPT_AT, clock.now())
            val result = refresher.refresh()
            val after = result.getOrElse { return RefreshOutcome.Failed(RefreshFailure.of(it)) }
            val diff = CatalogDiff.between(before, after)
            if (diff.newPages.isNotEmpty()) rememberNew(diff.newPages.map { it.href })
            return RefreshOutcome.Updated(diff.newPages, diff.removedCount, after.pageCount)
        } finally {
            _refreshing.update { false }
        }
    }

    /** The once-a-day background refresh; null when it is not due or the device is offline. */
    suspend fun autoRefreshIfDue(): RefreshOutcome? {
        val due = RefreshPolicy.shouldAutoRefresh(
            now = clock.now(),
            lastSuccessAt = settings.lastCatalogRefreshAt.first(),
            lastAttemptAt = settings.value(LAST_ATTEMPT_AT, 0L).first(),
            online = isOnline(),
        )
        return if (due) refresh() else null
    }

    /** Hides the "new" list (the student has seen it). */
    suspend fun dismissNewPages() {
        settings.store.edit {
            it.remove(NEW_HREFS)
            it.remove(NEW_FOUND_AT)
        }
    }

    private suspend fun rememberNew(hrefs: List<String>) {
        val now = clock.now()
        settings.store.edit { prefs ->
            val fresh = (prefs[NEW_FOUND_AT] ?: 0L).let { it > 0 && (now - it) in 0 until RefreshPolicy.NEW_BADGE_MS }
            val earlier = if (fresh) decodeHrefs(prefs[NEW_HREFS].orEmpty()) else emptyList()
            prefs[NEW_HREFS] = encodeHrefs((hrefs + earlier).distinct().take(MAX_NEW))
            prefs[NEW_FOUND_AT] = now
        }
    }

    companion object {
        val LAST_ATTEMPT_AT = longPreferencesKey("library.last_refresh_attempt_at")
        val NEW_HREFS = stringPreferencesKey("library.new_page_hrefs")
        val NEW_FOUND_AT = longPreferencesKey("library.new_pages_found_at")
        private const val MAX_NEW = 60
        private val hrefList = ListSerializer(String.serializer())

        fun encodeHrefs(hrefs: List<String>): String = Json.encodeToString(hrefList, hrefs)

        fun decodeHrefs(raw: String): List<String> =
            if (raw.isBlank()) emptyList() else runCatching { Json.decodeFromString(hrefList, raw) }.getOrDefault(emptyList())
    }
}

/** Network state, for deciding whether a background refresh or a big download is a good idea. */
object Connectivity {
    fun isOnline(context: Context): Boolean = runCatching {
        val manager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val capabilities = manager.getNetworkCapabilities(manager.activeNetwork) ?: return false
        capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }.getOrDefault(false)

    /** True on mobile data and other connections where the student pays per megabyte. */
    fun isMetered(context: Context): Boolean = runCatching {
        (context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager).isActiveNetworkMetered
    }.getOrDefault(false)
}
