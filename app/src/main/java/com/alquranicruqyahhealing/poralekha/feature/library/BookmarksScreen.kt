package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.TopLevelTab
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** Bookmarked pages, newest first. Swipe a row (or tap its bookmark) to remove it. */
@Composable
fun BookmarksScreen() {
    val navigator = LocalAppNavigator.current
    val viewModel = appViewModel { c ->
        BookmarksViewModel(c.studyRepository, c.database.bookmarkDao(), c.catalogRepository, c.offlineManager, c.clock)
    }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    UndoRemovals(viewModel.removed, snackbar, message = "বুকমার্ক থেকে সরানো হয়েছে", onUndo = viewModel::restore)

    Scaffold(
        topBar = {
            GradientTopBar(
                title = "বুকমার্ক",
                subtitle = if (state.items.isNotEmpty()) Bn.count(state.items.size, "পেজ") else null,
                onBack = { navigator.back() },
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
                    title = "এখনো কোনো বুকমার্ক নেই",
                    message = "যে পেজে বারবার ফিরতে চাও, তালিকায় সেটা চেপে ধরে “বুকমার্কে রাখো” বেছে নাও।",
                    icon = Icons.Outlined.BookmarkBorder,
                    actionLabel = "পড়ার তালিকায় যাও",
                    onAction = { navigator.openTabRoot(TopLevelTab.LIBRARY) },
                )
                else -> LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 24.dp)) {
                    item(key = "hint") {
                        Text(
                            text = "সরাতে চাইলে পাশে টেনে দাও",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 4.dp),
                        )
                    }
                    items(state.items, key = { it.url }) { item ->
                        SwipeToRemove(onRemove = { viewModel.remove(item) }, modifier = Modifier.animateItem()) {
                            StoredPageRow(
                                title = item.title,
                                kind = item.kind,
                                type = item.type,
                                meta = listOf(item.sectionTitle, Bn.relativeTime(item.time, state.now))
                                    .filter { it.isNotBlank() }.joinToString(" · "),
                                onClick = { navigator.openReader(item.url, item.title) },
                                badges = item.badges,
                                trailing = {
                                    IconButton(onClick = { viewModel.remove(item) }) {
                                        Icon(
                                            Icons.Filled.Bookmark,
                                            contentDescription = "${item.title}: বুকমার্ক থেকে সরাও",
                                            tint = MaterialTheme.colorScheme.tertiary,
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
