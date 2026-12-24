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
import kotlinx.coroutines.launch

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
                        when (settings?.onboardingDone) {
                            null -> Box(Modifier.fillMaxSize())
                            false -> {
                                val scope = rememberCoroutineScope()
                                OnboardingScreen(onDone = { scope.launch { container.settings.setOnboardingDone(true) } })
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
        return url.takeIf { SiteUrls.isSiteUrl(it) }
    }
}
