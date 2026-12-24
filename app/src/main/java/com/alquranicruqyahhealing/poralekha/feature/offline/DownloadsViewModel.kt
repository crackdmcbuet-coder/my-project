package com.alquranicruqyahhealing.poralekha.feature.offline

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import java.io.IOException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** One saved (or queued, or failed) page as the list shows it. */
internal data class DownloadRow(
    val info: DownloadInfo,
    /** Never blank: the stored title, else the catalog name, else the file name. */
    val title: String,
    /** "জীববিজ্ঞান · ওয়ান-লাইন" for catalog pages; null otherwise. */
    val context: String?,
    val progress: DownloadProgress?,
)

/** A catalog section in the "save a whole section" picker. */
internal data class SectionChoice(
    val section: CatalogSection,
    /** Pages already saved or on their way. */
    val savedCount: Int,
    /** Pages a confirmation would queue: not saved, not queued, or failed earlier. */
    val pending: List<CatalogPage>,
) {
    val pageCount: Int get() = section.pages.size

    /** Sum of the sizes the site states for the [pending] pages (their HTML; images come on top). */
    val pendingBytes: Long get() = pending.sumOf { it.approxBytes ?: 0L }

    /** Hubs link to pages that are not in the catalog; those are not part of a section download. */
    val hasHubs: Boolean get() = section.pages.any { it.type == ContentType.HUB }
}

internal data class DownloadsUiState(
    val loading: Boolean = true,
    val failed: Boolean = false,
    val rows: List<DownloadRow> = emptyList(),
    /** Bytes on disk (a file shared by several pages counts once). */
    val totalBytes: Long = 0L,
    val wifiOnly: Boolean = true,
    val network: NetworkState = NetworkState(online = true, unmetered = true),
    val catalogLoaded: Boolean = false,
    val sections: List<SectionChoice> = emptyList(),
    val now: Long = 0L,
) {
    val savedCount: Int get() = rows.count { it.info.isDone }
    val activeCount: Int get() = rows.count { it.info.status == DownloadStatus.QUEUED || it.info.status == DownloadStatus.RUNNING }

    /** Downloads are waiting only because the student allowed Wi-Fi alone and there is none. */
    val waitingForWifi: Boolean get() = wifiOnly && !network.unmetered && activeCount > 0
}

@OptIn(ExperimentalCoroutinesApi::class)
internal class DownloadsViewModel(
    private val offline: OfflineManager,
    private val catalog: CatalogRepository,
    private val settings: SettingsRepository,
    private val clock: Clock,
    private val appScope: CoroutineScope,
) : ViewModel() {
    private val retries = MutableStateFlow(0)
    private val messages = Channel<String>(Channel.BUFFERED)

    /** One-off confirmations for the snackbar. */
    val events: Flow<String> = messages.receiveAsFlow()

    /** Asked once: whether the notification permission prompt was already shown from this screen. */
    val askedForNotifications: Flow<Boolean> = settings.value(ASKED_NOTIFICATIONS, false)

    private val impl = offline as? OfflineManagerImpl
    private val progress: Flow<Map<String, DownloadProgress>> = impl?.progress ?: flowOf(emptyMap())
    private val network: Flow<NetworkState> = impl?.network?.state ?: flowOf(NetworkState(online = true, unmetered = true))

    private val downloads: Flow<Pair<List<DownloadInfo>, Long>> =
        offline.observeAll().mapLatest { list -> list to offline.totalBytes() }

    val state: StateFlow<DownloadsUiState> = retries.flatMapLatest {
        combine(
            combine(downloads, progress, ::Pair),
            settings.wifiOnlyDownloads,
            network,
            catalog.catalog,
            catalog.loaded,
        ) { (downloads, progress), wifiOnly, network, catalog, catalogLoaded ->
            val (list, totalBytes) = downloads
            DownloadsUiState(
                loading = false,
                rows = list.map { row(it, catalog, progress[it.url]) },
                totalBytes = totalBytes,
                wifiOnly = wifiOnly,
                network = network,
                catalogLoaded = catalogLoaded,
                sections = sectionChoices(catalog, list),
                now = clock.now(),
            )
        }.catch { emit(DownloadsUiState(loading = false, failed = true)) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DownloadsUiState())

    fun reload() {
        retries.value++
    }

    fun setWifiOnly(enabled: Boolean) {
        viewModelScope.launch {
            try {
                settings.setWifiOnlyDownloads(enabled)
            } catch (_: IOException) {
                messages.send("সেভ করা গেল না। আবার চেষ্টা করো।")
            }
        }
    }

    fun markAskedForNotifications() {
        viewModelScope.launch {
            try {
                settings.set(ASKED_NOTIFICATIONS, true)
            } catch (_: IOException) {
                // Only means the question may come once more.
            }
        }
    }

    fun retry(row: DownloadRow) {
        viewModelScope.launch { offline.enqueue(row.info.url, row.title) }
    }

    fun delete(row: DownloadRow) {
        viewModelScope.launch {
            offline.remove(row.info.url)
            messages.send("‘${row.title}’ মুছে ফেলা হয়েছে")
        }
    }

    fun deleteAll() {
        viewModelScope.launch {
            offline.removeAll()
            messages.send("সব ডাউনলোড মুছে ফেলা হয়েছে")
        }
    }

    /**
     * Queues every page of the section that is not saved yet, in catalog order. On the application
     * scope: a large section takes a while and must be queued completely even when the student
     * leaves this screen right after confirming.
     */
    fun saveSection(choice: SectionChoice) {
        appScope.launch {
            choice.pending.forEach { offline.enqueue(it.url, it.name) }
            messages.send("${Bn.count(choice.pending.size, "পেজ")} সেভ করার সারিতে যোগ হয়েছে")
        }
    }

    companion object {
        val ASKED_NOTIFICATIONS = booleanPreferencesKey("offline.asked_notifications")

        fun row(info: DownloadInfo, catalog: Catalog, progress: DownloadProgress?): DownloadRow {
            val page = catalog.pageByUrl(info.url)
            val fallback = SiteUrls.toHref(info.url)?.substringAfterLast('/')?.ifBlank { null } ?: info.url
            return DownloadRow(
                info = info,
                title = info.title.ifBlank { page?.name ?: fallback },
                context = page?.let { listOf(it.sectionTitle, it.kind).filter(String::isNotBlank).joinToString(" · ") }?.ifBlank { null },
                progress = progress?.takeIf { info.status == DownloadStatus.RUNNING },
            )
        }

        fun sectionChoices(catalog: Catalog, downloads: List<DownloadInfo>): List<SectionChoice> {
            val status = downloads.associate { it.url to it.status }
            return catalog.sections.map { section ->
                val pending = section.pages.filter { page ->
                    val current = status[SiteUrls.normalise(page.url)]
                    current == null || current == DownloadStatus.FAILED
                }
                SectionChoice(section, savedCount = section.pages.size - pending.size, pending = pending)
            }
        }
    }
}
