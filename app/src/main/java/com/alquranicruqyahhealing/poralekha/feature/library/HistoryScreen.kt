package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.History
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.TopLevelTab
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** Recently opened pages by day. Swipe a row to remove it; the bin clears everything (after asking). */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HistoryScreen() {
    val navigator = LocalAppNavigator.current
    val viewModel = appViewModel { c ->
        HistoryViewModel(c.studyRepository, c.database.pageStateDao(), c.catalogRepository, c.offlineManager, c.clock)
    }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    var confirmClear by remember { mutableStateOf(false) }

    UndoRemovals(viewModel.removed, snackbar, message = "তালিকা থেকে সরানো হয়েছে", onUndo = viewModel::restore)

    Scaffold(
        topBar = {
            GradientTopBar(
                title = "সম্প্রতি পড়া",
                subtitle = if (state.items.isNotEmpty()) Bn.count(state.items.size, "পেজ") else null,
                onBack = { navigator.back() },
                actions = {
                    if (state.items.isNotEmpty()) {
                        IconButton(onClick = { confirmClear = true }) {
                            Icon(Icons.Outlined.DeleteSweep, contentDescription = "পুরো তালিকা মুছো")
                        }
                    }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        Box(
            Modifier
                .padding(padding)
                .fillMaxSize(),
        ) {
            when {
                state.loading -> LoadingState()
                state.items.isEmpty() -> EmptyState(
                    title = "এখনো কিছু পড়া হয়নি",
                    message = "যে পেজ খুলবে, সেটা এখানে জমা থাকবে — পরে এক চাপে ফিরে যেতে পারবে।",
                    icon = Icons.Outlined.History,
                    actionLabel = "পড়া শুরু করো",
                    onAction = { navigator.openTabRoot(TopLevelTab.LIBRARY) },
                )
                else -> LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 24.dp)) {
                    state.groups.forEach { (day, pages) ->
                        stickyHeader(key = "day:$day") {
                            Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    text = day,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .padding(horizontal = 16.dp, vertical = 8.dp)
                                        .semantics { heading() },
                                )
                            }
                        }
                        items(pages, key = { it.url }) { item ->
                            SwipeToRemove(onRemove = { viewModel.remove(item) }, modifier = Modifier.animateItem()) {
                                StoredPageRow(
                                    title = item.title,
                                    kind = item.kind,
                                    type = item.type,
                                    meta = SavedPagesLogic.historyMeta(item),
                                    onClick = { navigator.openReader(item.url, item.title) },
                                    badges = item.badges,
                                    trailing = {
                                        IconButton(onClick = { viewModel.remove(item) }) {
                                            Icon(
                                                Icons.Filled.Close,
                                                contentDescription = "${item.title}: তালিকা থেকে সরাও",
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                    },
                                )
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        }
                    }
                }
            }
        }
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("পুরো তালিকা মুছবে?") },
            text = {
                Text("সম্প্রতি পড়া পেজের তালিকাটা খালি হয়ে যাবে। তোমার “শেষ” চিহ্ন, বুকমার্ক আর পড়ার সময়ের হিসাব যেমন আছে তেমনই থাকবে।")
            },
            confirmButton = {
                TextButton(onClick = {
                    confirmClear = false
                    viewModel.clearAll()
                }) { Text("মুছে ফেলো") }
            },
            dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("থাক") } },
        )
    }
}
