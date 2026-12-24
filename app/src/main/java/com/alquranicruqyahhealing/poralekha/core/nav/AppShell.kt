package com.alquranicruqyahhealing.poralekha.core.nav

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import kotlinx.coroutines.flow.first

/**
 * The app frame: the navigation graph plus the bottom bar, which is shown on the five tabs only.
 * It provides [LocalAppNavigator]. Each screen brings its own Scaffold and top bar; the shell
 * hands it the full window minus the bottom bar.
 *
 * @param pendingUrl a site URL the app was asked to open (ACTION_VIEW); opened once the graph is ready
 */
@Composable
fun AppShell(pendingUrl: String? = null, onPendingUrlHandled: () -> Unit = {}) {
    val navController = rememberNavController()
    val navigator = remember(navController) { NavControllerAppNavigator(navController) }
    val backStackEntry by navController.currentBackStackEntryAsState()
    val destination = backStackEntry?.destination
    val currentTab = TopLevelTab.entries.firstOrNull { destination.isTab(it) }

    CompositionLocalProvider(LocalAppNavigator provides navigator) {
        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (currentTab != null) {
                    NavigationBar {
                        TopLevelTab.entries.forEach { tab ->
                            val selected = tab == currentTab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigator.openTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.icon,
                                        contentDescription = null,
                                    )
                                },
                                label = { Text(tab.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            )
                        }
                    }
                }
            },
        ) { padding ->
            AppNavHost(
                navController = navController,
                modifier = Modifier
                    .padding(padding)
                    .consumeWindowInsets(padding),
            )
        }

        LaunchedEffect(pendingUrl) {
            if (pendingUrl != null) {
                // The NavHost sets its graph during the first layout pass; wait for it.
                navController.currentBackStackEntryFlow.first()
                if (!SiteUrls.isHome(pendingUrl)) navigator.openReader(pendingUrl)
                onPendingUrlHandled()
            }
        }
    }
}

private fun NavDestination?.isTab(tab: TopLevelTab): Boolean =
    this?.hierarchy?.any { it.hasRoute(tab.route::class) } == true
