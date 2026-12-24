package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ViewList
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.components.PageRow
import com.alquranicruqyahhealing.poralekha.core.ui.components.SectionCard
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import kotlinx.coroutines.launch

/** A [CatalogUpdater] for a screen's ViewModel. */
fun AppContainer.catalogUpdater(): CatalogUpdater = CatalogUpdater(
    refresher = catalogRefresher,
    repository = catalogRepository,
    settings = settings,
    clock = clock,
    isOnline = { Connectivity.isOnline(appContext) },
)

/** Tab 2: the whole catalog by subject, with content-type filters and per-section progress. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen() {
    val navigator = LocalAppNavigator.current
    val viewModel = appViewModel { c ->
        LibraryViewModel(c.catalogRepository, c.studyRepository, c.settings, c.catalogUpdater())
    }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    var menuOpen by remember { mutableStateOf(false) }
    var newPages by remember { mutableStateOf<List<CatalogPage>>(emptyList()) }

    LaunchedEffect(viewModel, snackbar) {
        viewModel.refreshResults.collect { outcome ->
            snackbar.currentSnackbarData?.dismiss()
            launch {
                val found = (outcome as? RefreshOutcome.Updated)?.newPages.orEmpty()
                val result = snackbar.showSnackbar(
                    message = outcome.message,
                    actionLabel = if (found.isNotEmpty()) "দেখো" else null,
                )
                if (result == SnackbarResult.ActionPerformed) newPages = found
            }
        }
    }

    Scaffold(
        topBar = {
            GradientTopBar(
                title = "পড়ো",
                subtitle = if (state.pageCount > 0) {
                    "${Bn.count(state.sectionCount, "বিষয়")} · ${Bn.count(state.pageCount, "পেজ")}"
                } else null,
                actions = {
                    IconButton(onClick = { navigator.openSearch() }) {
                        Icon(Icons.Filled.Search, contentDescription = "খুঁজো")
                    }
                    IconButton(onClick = { viewModel.setGrid(!state.grid) }) {
                        if (state.grid) Icon(Icons.AutoMirrored.Outlined.ViewList, contentDescription = "তালিকা আকারে দেখো")
                        else Icon(Icons.Outlined.GridView, contentDescription = "গ্রিড আকারে দেখো")
                    }
                    Box {
                        IconButton(onClick = { menuOpen = true }) {
                            Icon(Icons.Filled.MoreVert, contentDescription = "আরও")
                        }
                        DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                            DropdownMenuItem(
                                text = { Text("নতুন কনটেন্ট খোঁজো") },
                                leadingIcon = { Icon(Icons.Outlined.Refresh, contentDescription = null) },
                                enabled = !state.refreshing,
                                onClick = { menuOpen = false; viewModel.refresh() },
                            )
                            DropdownMenuItem(
                                text = { Text("বুকমার্ক") },
                                leadingIcon = { Icon(Icons.Outlined.BookmarkBorder, contentDescription = null) },
                                onClick = { menuOpen = false; navigator.openBookmarks() },
                            )
                            DropdownMenuItem(
                                text = { Text("সম্প্রতি পড়া") },
                                leadingIcon = { Icon(Icons.Outlined.History, contentDescription = null) },
                                onClick = { menuOpen = false; navigator.openHistory() },
                            )
                            DropdownMenuItem(
                                text = { Text("অফলাইন ডাউনলোড") },
                                leadingIcon = { Icon(Icons.Outlined.Download, contentDescription = null) },
                                onClick = { menuOpen = false; navigator.openDownloads() },
                            )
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
                state.loading -> LoadingState(message = "তালিকা লোড হচ্ছে…")
                state.isEmpty -> ErrorState(
                    title = "বিষয়ের তালিকা পাওয়া যায়নি",
                    message = "ইন্টারনেট চালু রেখে আবার চেষ্টা করো।",
                    onRetry = viewModel::refresh,
                )
                else -> PullToRefreshBox(
                    isRefreshing = state.refreshing,
                    onRefresh = viewModel::refresh,
                    modifier = Modifier.fillMaxSize(),
                ) {
                    LibraryList(
                        state = state,
                        onSelectType = viewModel::selectType,
                        onOpenSection = { navigator.openSection(SectionArgs.encode(it.id, state.typeFilter)) },
                    )
                }
            }
        }
    }

    if (newPages.isNotEmpty()) {
        ModalBottomSheet(onDismissRequest = { newPages = emptyList() }) {
            NewPagesList(pages = newPages, onOpen = { page ->
                newPages = emptyList()
                navigator.openPage(page)
            })
        }
    }
}

@Composable
private fun LibraryList(
    state: LibraryUiState,
    onSelectType: (ContentType?) -> Unit,
    onOpenSection: (SectionSummary) -> Unit,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(if (state.grid) 2 else 1),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 12.dp, end = 12.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item(key = "filters", span = { GridItemSpan(maxLineSpan) }) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                item(key = "all") {
                    FilterChip(
                        selected = state.typeFilter == null,
                        onClick = { onSelectType(null) },
                        label = { Text("সব (${Bn.num(state.pageCount)})") },
                    )
                }
                items(state.typeCounts, key = { it.type.name }) { option ->
                    FilterChip(
                        selected = state.typeFilter == option.type,
                        onClick = { onSelectType(option.type) },
                        label = { Text("${option.type.label} (${Bn.num(option.count)})") },
                    )
                }
            }
        }
        item(key = "summary", span = { GridItemSpan(maxLineSpan) }) {
            val shown = state.sections.sumOf { it.total }
            val done = state.sections.sumOf { it.done }
            Text(
                text = if (done > 0) "${Bn.count(shown, "পেজ")}ের মধ্যে ${Bn.count(done, "শেষ")} হয়েছে (${Bn.percent(done, shown)})"
                else "${Bn.count(state.sections.size, "বিষয়")}ে ${Bn.count(shown, "পেজ")} — যেটা পড়া শেষ, সেটায় চিহ্ন দিয়ে রাখো",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
            )
        }
        items(state.sections, key = { it.id }) { summary ->
            if (state.grid) {
                SectionTile(
                    section = summary.display,
                    onClick = { onOpenSection(summary) },
                    doneCount = summary.done,
                    countLabel = if (state.typeFilter == null) LibraryLogic.pageCountLabel(summary.section)
                    else Bn.count(summary.total, state.typeFilter.label),
                )
            } else {
                SectionCard(section = summary.display, onClick = { onOpenSection(summary) }, doneCount = summary.done)
            }
        }
    }
}

/** The pages a refresh found, as a simple list (used in a bottom sheet). */
@Composable
fun NewPagesList(pages: List<CatalogPage>, onOpen: (CatalogPage) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(bottom = 24.dp)) {
        item(key = "title") {
            Text(
                text = "নতুন এসেছে · ${Bn.count(pages.size, "পেজ")}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )
        }
        items(pages, key = { it.href }) { page ->
            PageRow(page = page, onClick = { onOpen(page) }, showSection = true)
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
        }
    }
}
