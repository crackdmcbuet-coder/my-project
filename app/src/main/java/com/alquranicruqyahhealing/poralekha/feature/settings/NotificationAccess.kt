package com.alquranicruqyahhealing.poralekha.feature.settings

import android.annotation.SuppressLint
import android.Manifest
import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat

/** Whether a notification of the app can actually reach the student. */
enum class NotificationState {
    READY,

    /** Android 13+: the runtime permission has not been granted. */
    PERMISSION_NEEDED,

    /** Notifications of the whole app are switched off in the system settings. */
    APP_BLOCKED,

    /** Only this notification channel is switched off. */
    CHANNEL_BLOCKED,
}

object NotificationAccess {
    /** The runtime permission exists from Android 13; before that there is nothing to ask. */
    val needsRuntimePermission: Boolean get() = Build.VERSION.SDK_INT >= 33

    // A plain string constant; it is only requested when needsRuntimePermission is true.
    @SuppressLint("InlinedApi")
    const val PERMISSION = Manifest.permission.POST_NOTIFICATIONS

    /** Pure decision, most fixable problem first. */
    fun decide(
        sdk: Int,
        permissionGranted: Boolean,
        appEnabled: Boolean,
        channelEnabled: Boolean,
    ): NotificationState = when {
        sdk >= 33 && !permissionGranted -> NotificationState.PERMISSION_NEEDED
        !appEnabled -> NotificationState.APP_BLOCKED
        !channelEnabled -> NotificationState.CHANNEL_BLOCKED
        else -> NotificationState.READY
    }

    fun state(context: Context, channelId: String): NotificationState {
        val manager = NotificationManagerCompat.from(context)
        val channel = manager.getNotificationChannelCompat(channelId)
        return decide(
            sdk = Build.VERSION.SDK_INT,
            permissionGranted = ContextCompat.checkSelfPermission(context, PERMISSION) == PackageManager.PERMISSION_GRANTED,
            appEnabled = manager.areNotificationsEnabled(),
            // No channel object: before Android 8, or not created yet — nothing is blocked.
            channelEnabled = channel == null || channel.importance != NotificationManagerCompat.IMPORTANCE_NONE,
        )
    }

    /** Opens the system page where the student can switch the notifications back on. */
    fun openSystemSettings(context: Context, channelId: String?, state: NotificationState): Boolean {
        val intents = buildList {
            if (Build.VERSION.SDK_INT >= 26) {
                if (state == NotificationState.CHANNEL_BLOCKED && channelId != null) {
                    add(
                        Intent(Settings.ACTION_CHANNEL_NOTIFICATION_SETTINGS)
                            .putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
                            .putExtra(Settings.EXTRA_CHANNEL_ID, channelId),
                    )
                }
                add(Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName))
            }
            add(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null)))
        }
        for (intent in intents) {
            if (context.findActivity() == null) intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            try {
                context.startActivity(intent)
                return true
            } catch (e: ActivityNotFoundException) {
                // Try the next, more general page.
            } catch (e: SecurityException) {
                // Some vendor builds guard the direct pages.
            }
        }
        return false
    }
}

internal tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
