package com.alquranicruqyahhealing.poralekha.core.offline

import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import java.io.InputStream
import kotlinx.coroutines.flow.Flow

/** A locally stored copy of a web resource, ready to be served to the WebView. */
class OfflineResource(
    val mimeType: String,
    /** Text encoding such as "utf-8"; null for binary resources. */
    val encoding: String?,
    /** Opens a fresh stream each time; the caller closes it. */
    val open: () -> InputStream,
)

data class DownloadInfo(
    val url: String,
    val title: String,
    val status: DownloadStatus,
    val bytes: Long,
    val fileCount: Int,
    val updatedAt: Long,
    val error: String? = null,
) {
    val isDone: Boolean get() = status == DownloadStatus.DONE
}

/**
 * Offline copies of site pages. Used by the reader (to serve saved pages) and by every screen
 * that shows or starts downloads. Implemented by feature/offline/OfflineManagerImpl.
 */
interface OfflineManager {
    /**
     * Returns the saved copy of [url] (a page or one of its sub-resources), or null to let the
     * request go to the network. Called on the WebView IO thread for every request: must be
     * cheap, thread-safe and must never throw.
     */
    fun intercept(url: String): OfflineResource?

    /** Download state of one page; null when it was never queued. */
    fun observe(url: String): Flow<DownloadInfo?>

    /** All downloads, newest first. */
    fun observeAll(): Flow<List<DownloadInfo>>

    /** Queues a page for download (a no-op when it is already queued, running or done). */
    suspend fun enqueue(url: String, title: String)

    /** Cancels and deletes a download together with its files. */
    suspend fun remove(url: String)

    /** Deletes every download. */
    suspend fun removeAll()

    /** Bytes used on disk by all downloads. */
    suspend fun totalBytes(): Long
}
