package com.alquranicruqyahhealing.poralekha.feature.offline.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadResourceEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import kotlinx.coroutines.flow.Flow

/** Owned by the offline feature: add queries freely, but keep the existing ones (others use them). */
@Dao
interface DownloadDao {
    @Query("SELECT * FROM downloads ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<DownloadEntity>>

    @Query("SELECT * FROM downloads WHERE url = :url")
    fun observe(url: String): Flow<DownloadEntity?>

    @Query("SELECT * FROM downloads WHERE url = :url")
    suspend fun get(url: String): DownloadEntity?

    @Query("SELECT * FROM downloads WHERE status = :status ORDER BY createdAt")
    suspend fun byStatus(status: DownloadStatus): List<DownloadEntity>

    @Upsert
    suspend fun upsert(download: DownloadEntity)

    @Query("UPDATE downloads SET status = :status, updatedAt = :updatedAt, error = :error WHERE url = :url")
    suspend fun updateStatus(url: String, status: DownloadStatus, updatedAt: Long, error: String?): Int

    @Query("UPDATE downloads SET bytes = :bytes, fileCount = :fileCount, updatedAt = :updatedAt WHERE url = :url")
    suspend fun updateProgress(url: String, bytes: Long, fileCount: Int, updatedAt: Long): Int

    @Query("DELETE FROM downloads WHERE url = :url")
    suspend fun delete(url: String): Int

    @Query("SELECT COALESCE(SUM(bytes), 0) FROM downloads")
    suspend fun totalBytes(): Long

    @Upsert
    suspend fun upsertResources(resources: List<DownloadResourceEntity>)

    /** Blocking on purpose: called from the WebView IO thread by OfflineManager.intercept. */
    @Query("SELECT * FROM download_resources WHERE resourceUrl = :resourceUrl")
    fun findResource(resourceUrl: String): DownloadResourceEntity?

    @Query("SELECT * FROM download_resources WHERE pageUrl = :pageUrl")
    suspend fun resourcesForPage(pageUrl: String): List<DownloadResourceEntity>

    @Query("DELETE FROM download_resources WHERE pageUrl = :pageUrl")
    suspend fun deleteResourcesForPage(pageUrl: String): Int

    @Query("SELECT * FROM downloads")
    suspend fun getAll(): List<DownloadEntity>

    @Query("SELECT * FROM download_resources")
    suspend fun getAllResources(): List<DownloadResourceEntity>

    @Upsert
    suspend fun upsertAll(items: List<DownloadEntity>)

    @Query("DELETE FROM downloads")
    suspend fun deleteAll()

    @Query("DELETE FROM download_resources")
    suspend fun deleteAllResources()

    /** Bytes really used on disk: a file shared by several pages is counted once. */
    @Query("SELECT COALESCE(SUM(bytes), 0) FROM download_resources")
    suspend fun totalResourceBytes(): Long

    /** At most 500 URLs per call (SQLite's variable limit). */
    @Query("DELETE FROM download_resources WHERE resourceUrl IN (:resourceUrls)")
    suspend fun deleteResources(resourceUrls: List<String>): Int

    @Query("SELECT COUNT(*) FROM downloads WHERE status IN (:statuses)")
    suspend fun countByStatus(statuses: List<DownloadStatus>): Int

    /** Changes the status only when it currently is [from]; returns the number of rows changed. */
    @Query("UPDATE downloads SET status = :to, updatedAt = :updatedAt WHERE url = :url AND status = :from")
    suspend fun moveStatus(url: String, from: DownloadStatus, to: DownloadStatus, updatedAt: Long): Int
}
