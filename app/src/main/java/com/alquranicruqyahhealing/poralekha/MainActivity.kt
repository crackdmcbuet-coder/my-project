package com.alquranicruqyahhealing.poralekha

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.di.appContainer
import com.alquranicruqyahhealing.poralekha.core.nav.AppShell
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.ui.theme.isDark
import com.alquranicruqyahhealing.poralekha.feature.onboarding.OnboardingScreen
import java.io.IOException
import kotlinx.coroutines.launch
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull

/**
 * The single activity: theme from settings, the onboarding gate, then the app shell. Site links
 * opened from outside the app (ACTION_VIEW) land in the in-app reader.
 */
class MainActivity : ComponentActivity() {
    /** A site URL waiting to be opened in the reader once the shell is on screen. */
    private val pendingUrl = mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (savedInstanceState == null) pendingUrl.value = siteUrlOf(intent)

        val container = appContainer
        setContent {
            val settings: AppSettings? by container.settings.settings.collectAsStateWithLifecycle(initialValue = null)
            val themeMode = settings?.themeMode ?: ThemeMode.AUTO
            val dark = themeMode.isDark()
            var skipOnboarding by rememberSaveable { mutableStateOf(false) }

            // Every screen draws the brand gradient behind the status bar, so its icons are always
            // light; the navigation bar follows the theme.
            DisposableEffect(dark) {
                enableEdgeToEdge(
                    statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
                    navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT) { dark },
                )
                onDispose {}
            }

            CompositionLocalProvider(LocalAppContainer provides container) {
                PoralekhaTheme(themeMode) {
                    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                        when (settings?.onboardingDone?.let { it || skipOnboarding }) {
                            null -> Box(Modifier.fillMaxSize())
                            false -> {
                                val scope = rememberCoroutineScope()
                                OnboardingScreen(
                                    onDone = {
                                        scope.launch {
                                            try {
                                                container.settings.setOnboardingDone(true)
                                            } catch (_: IOException) {
                                                // Storage is full or failing: go on for this run, ask again next time.
                                                skipOnboarding = true
                                            }
                                        }
                                    },
                                )
                            }
                            true -> AppShell(
                                pendingUrl = pendingUrl.value,
                                onPendingUrlHandled = { pendingUrl.value = null },
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        siteUrlOf(intent)?.let { pendingUrl.value = it }
    }

    private fun siteUrlOf(intent: Intent?): String? {
        if (intent?.action != Intent.ACTION_VIEW) return null
        val url = intent.dataString ?: return null
        return url.takeIf { isOpenableSiteUrl(it) }
    }
}

/**
 * True for a well-formed URL on the study site itself. An explicit port other than 443 is refused:
 * the app always goes to the site over https, where nothing else answers.
 */
internal fun isOpenableSiteUrl(url: String): Boolean {
    if (!SiteUrls.isSiteUrl(url) || url.trim().toHttpUrlOrNull() == null) return false
    val authority = url.substringAfter("://").takeWhile { it !in "/?#" }.substringAfterLast('@')
    val port = authority.substringAfter(':', "")
    return port.isEmpty() || port == "443"
}
