package com.alquranicruqyahhealing.poralekha.feature.reader

import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File

/** Everything the reader hands to other apps. Always through a chooser, never a named component. */
object ReaderIntents {
    private val UNSAFE_DATA_SCHEMES = setOf("file", "content", "javascript", "android.resource", "data", "blob")
    private const val GRANT_FLAGS = Intent.FLAG_GRANT_READ_URI_PERMISSION or
        Intent.FLAG_GRANT_WRITE_URI_PERMISSION or
        Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION or
        Intent.FLAG_GRANT_PREFIX_URI_PERMISSION

    /**
     * The intent for an app link found in a page (mailto:, tel:, intent:, market:…), or null
     * when it must not be started. Guarded the way browsers do it: only ACTION_VIEW of a
     * BROWSABLE activity, no explicit component or selector (a page cannot aim at a private
     * activity), no URI permission grants, and never a file:/content: payload.
     */
    fun systemIntent(url: String): Intent? {
        if (LinkPolicy.classify(url) !is LinkTarget.System) return null
        val intent = if (LinkPolicy.schemeOf(url) == "intent") {
            runCatching { Intent.parseUri(url, Intent.URI_INTENT_SCHEME) }.getOrNull() ?: return null
        } else {
            Intent(Intent.ACTION_VIEW, Uri.parse(url))
        }
        if (intent.action != null && intent.action != Intent.ACTION_VIEW) return null
        val dataScheme = intent.data?.scheme?.lowercase() ?: return null
        if (dataScheme in UNSAFE_DATA_SCHEMES) return null
        intent.action = Intent.ACTION_VIEW
        intent.addCategory(Intent.CATEGORY_BROWSABLE)
        intent.component = null
        intent.selector = null
        intent.clipData = null
        intent.flags = intent.flags and GRANT_FLAGS.inv()
        return intent
    }

    /** @return false when the link cannot be opened by any app. */
    fun openSystem(context: Context, url: String): Boolean {
        val intent = systemIntent(url) ?: return false
        return start(context, Intent.createChooser(intent, "কোন অ্যাপে খুলবে?"))
    }

    /** Opens a web URL in a browser; this app itself is left out of the list. */
    fun openInBrowser(context: Context, url: String): Boolean {
        val scheme = LinkPolicy.schemeOf(url)
        if (scheme != "http" && scheme != "https") return false
        val view = Intent(Intent.ACTION_VIEW, Uri.parse(url)).addCategory(Intent.CATEGORY_BROWSABLE)
        val chooser = Intent.createChooser(view, "ব্রাউজারে খোলো").putExtra(
            Intent.EXTRA_EXCLUDE_COMPONENTS,
            arrayOf(ComponentName(context.packageName, MAIN_ACTIVITY)),
        )
        return start(context, chooser)
    }

    fun share(context: Context, url: String, title: String): Boolean {
        val send = Intent(Intent.ACTION_SEND)
            .setType("text/plain")
            .putExtra(Intent.EXTRA_TEXT, if (title.isBlank()) url else "$title\n$url")
        if (title.isNotBlank()) send.putExtra(Intent.EXTRA_SUBJECT, title)
        return start(context, Intent.createChooser(send, "লিংক শেয়ার করো"))
    }

    /** Opens a file of the app's shared cache (see res/xml/file_paths.xml) in another app. */
    fun viewFile(context: Context, file: File, mimeType: String): Boolean {
        val uri = runCatching {
            FileProvider.getUriForFile(context, context.packageName + ".files", file)
        }.getOrNull() ?: return false
        val view = Intent(Intent.ACTION_VIEW)
            .setDataAndType(uri, mimeType)
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        return start(context, Intent.createChooser(view, "অন্য অ্যাপে খোলো").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION))
    }

    private fun start(context: Context, intent: Intent): Boolean {
        if (context.findActivity() == null) intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        return runCatching { context.startActivity(intent) }.isSuccess
    }

    private const val MAIN_ACTIVITY = "com.alquranicruqyahhealing.poralekha.MainActivity"
}

fun Context.findActivity(): Activity? {
    var current: Context? = this
    while (current is ContextWrapper) {
        if (current is Activity) return current
        current = current.baseContext
    }
    return null
}
