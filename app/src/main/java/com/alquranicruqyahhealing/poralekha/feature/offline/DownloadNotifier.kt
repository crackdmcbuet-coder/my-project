package com.alquranicruqyahhealing.poralekha.feature.offline

import android.Manifest
import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationChannels
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationIds
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/**
 * The single "saving for offline" notification on the downloads channel. It is only ever posted
 * when the student has allowed notifications; nothing here asks for the permission.
 */
internal class DownloadNotifier(context: Context) {
    private val appContext = context.applicationContext
    private val manager = NotificationManagerCompat.from(appContext)

    fun isAllowed(): Boolean {
        val granted = Build.VERSION.SDK_INT < 33 ||
            ContextCompat.checkSelfPermission(appContext, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
        return granted && manager.areNotificationsEnabled()
    }

    /** [done] of [total] pages of the current batch are saved; [title] is the page being saved now. */
    fun progress(done: Int, total: Int, title: String?) {
        val text = buildString {
            append(Bn.fraction(done, total)).append("টি পেজ")
            if (!title.isNullOrBlank()) append(" · ").append(title)
        }
        post(
            builder("অফলাইনে সেভ হচ্ছে…", text)
                .setProgress(total.coerceAtLeast(1), done.coerceIn(0, total.coerceAtLeast(1)), false)
                .setOnlyAlertOnce(true),
        )
    }

    /** The queue is empty: sums the batch up, or just clears the notification when nothing happened. */
    fun finished(done: Int, failed: Int) {
        if (done + failed == 0) return cancel()
        val (title, text) = when {
            failed == 0 -> "অফলাইনে সেভ হয়েছে" to "${Bn.count(done, "পেজ")} এখন নেট ছাড়াই পড়া যাবে।"
            done == 0 -> "সেভ করা যায়নি" to "${Bn.count(failed, "পেজ")} নামানো যায়নি। ডাউনলোড থেকে আবার চেষ্টা করো।"
            else -> "অফলাইনে সেভ হয়েছে" to "${Bn.count(done, "পেজ")} সেভ হয়েছে, ${Bn.num(failed)}টি হয়নি।"
        }
        post(builder(title, text).setAutoCancel(true))
    }

    fun cancel() {
        runCatching { manager.cancel(NotificationIds.DOWNLOADS) }
    }

    private fun builder(title: String, text: String): NotificationCompat.Builder =
        NotificationCompat.Builder(appContext, NotificationChannels.DOWNLOADS)
            .setSmallIcon(NotificationChannels.SMALL_ICON)
            .setContentTitle(title)
            .setContentText(text)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setCategory(NotificationCompat.CATEGORY_PROGRESS)
            .setContentIntent(launchIntent())

    private fun launchIntent(): PendingIntent? {
        val intent = appContext.packageManager.getLaunchIntentForPackage(appContext.packageName) ?: return null
        return PendingIntent.getActivity(
            appContext,
            NotificationIds.DOWNLOADS,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    @SuppressLint("MissingPermission") // checked by isAllowed()
    private fun post(builder: NotificationCompat.Builder) {
        if (!isAllowed()) return
        runCatching { manager.notify(NotificationIds.DOWNLOADS, builder.build()) }
    }
}
