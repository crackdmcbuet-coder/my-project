package com.alquranicruqyahhealing.poralekha.feature.offline

import android.content.Context
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.alquranicruqyahhealing.poralekha.core.di.appContainer
import java.util.concurrent.TimeUnit

/** Hands page downloads to something that outlives the screen. */
internal interface DownloadScheduler {
    /**
     * Makes sure a download job for [pageKey] exists. With [replace] an existing job is stopped
     * and started again (used when the Wi-Fi-only rule changes).
     * @return false when the job could not be handed over
     */
    fun schedule(pageKey: String, wifiOnly: Boolean, replace: Boolean): Boolean

    fun cancel(pageKey: String)

    fun cancelAll()
}

/**
 * One unique WorkManager job per page, held back until a network (an unmetered one when the
 * student chose Wi-Fi only) is connected. WorkManager keeps the queue across app restarts and
 * reboots and restarts a job the system stopped; the download then resumes from the files
 * already stored.
 */
internal class WorkManagerScheduler(context: Context) : DownloadScheduler {
    private val appContext = context.applicationContext

    override fun schedule(pageKey: String, wifiOnly: Boolean, replace: Boolean): Boolean = runCatching {
        val request = OneTimeWorkRequestBuilder<DownloadWorker>()
            .setInputData(workDataOf(DownloadWorker.KEY_URL to pageKey))
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(if (wifiOnly) NetworkType.UNMETERED else NetworkType.CONNECTED)
                    .build(),
            )
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30, TimeUnit.SECONDS)
            .addTag(TAG)
            .build()
        val policy = if (replace) ExistingWorkPolicy.REPLACE else ExistingWorkPolicy.KEEP
        WorkManager.getInstance(appContext).enqueueUniqueWork(workName(pageKey), policy, request)
    }.isSuccess

    override fun cancel(pageKey: String) {
        runCatching { WorkManager.getInstance(appContext).cancelUniqueWork(workName(pageKey)) }
    }

    override fun cancelAll() {
        runCatching { WorkManager.getInstance(appContext).cancelAllWorkByTag(TAG) }
    }

    companion object {
        const val TAG = "offline-download"

        fun workName(pageKey: String): String = "offline:$pageKey"
    }
}

/**
 * Downloads one page. All the work is done by [OfflineManagerImpl.runDownload]; this class only
 * translates its outcome for WorkManager. No foreground service is used (the app declares none),
 * so the system may stop a long download after about ten minutes; WorkManager then runs it again
 * and it continues with the files that are still missing.
 */
class DownloadWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val url = inputData.getString(KEY_URL) ?: return Result.failure()
        val manager = runCatching { applicationContext.appContainer.offlineManager as? OfflineManagerImpl }.getOrNull()
            ?: return Result.failure()
        return when (manager.runDownload(url, finalAttempt = runAttemptCount >= MAX_RETRIES)) {
            RunOutcome.RETRY -> Result.retry()
            RunOutcome.FAILED -> Result.failure()
            RunOutcome.DONE, RunOutcome.GONE -> Result.success()
        }
    }

    companion object {
        const val KEY_URL = "url"

        /** WorkManager retries after a connection failure (30 s, 60 s) before the page is marked failed. */
        const val MAX_RETRIES = 2
    }
}
