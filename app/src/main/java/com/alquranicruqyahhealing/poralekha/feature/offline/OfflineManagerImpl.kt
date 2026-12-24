package com.alquranicruqyahhealing.poralekha.feature.offline

import android.content.Context
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineResource
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import okhttp3.OkHttpClient

/**
 * Stub — owned by the offline feature. Nothing is downloaded and nothing is served yet. The
 * constructor is the contract with AppContainer; keep its parameter list.
 */
@Suppress("unused")
class OfflineManagerImpl(
    private val context: Context,
    private val database: AppDatabase,
    private val httpClient: OkHttpClient,
    private val siteHttp: SiteHttp,
    private val settings: SettingsRepository,
    private val appScope: CoroutineScope,
    private val clock: Clock,
) : OfflineManager {
    override fun intercept(url: String): OfflineResource? = null

    override fun observe(url: String): Flow<DownloadInfo?> = flowOf(null)

    override fun observeAll(): Flow<List<DownloadInfo>> = flowOf(emptyList())

    override suspend fun enqueue(url: String, title: String) = Unit

    override suspend fun remove(url: String) = Unit

    override suspend fun removeAll() = Unit

    override suspend fun totalBytes(): Long = 0L
}
