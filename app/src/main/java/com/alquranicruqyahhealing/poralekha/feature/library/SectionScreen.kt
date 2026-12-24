package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FilterAltOff
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.TopLevelTab
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/**
 * The pages of one catalog section. [sectionId] is a `CatalogSection.id`, optionally carrying the
 * library's content-type filter (see [SectionArgs]).
 */
@Composable
fun SectionScreen(sectionId: String) {
    val navigator = LocalAppNavigator.current
    val viewModel = appViewModel(key = "section:$sectionId") { c ->
        SectionViewModel(sectionId, c.catalogRepository, c.studyRepository, c.offlineManager, PageActions(c))
    }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    var sortMenuOpen by remember { mutableStateOf(false) }
    var sheetPage by remember { mutableStateOf<CatalogPage?>(null) }
    val section = state.section

    SnackbarMessages(viewModel.messages, snackbar)

    Scaffold(
        topBar = {
            GradientTopBar(
                title = section?.let { "${it.emoji} ${it.title}".trim() } ?: "বিষয়",
                subtitle = section?.note,
                onBack = { navigator.back() },
                actions = {
                    IconButton(onClick = { navigator.openSearch() }) {
                        Icon(Icons.Filled.Search, contentDescription = "খুঁজো")
                    }
                    if (section != null) {
                        Box {
                            IconButton(onClick = { sortMenuOpen = true }) {
                                Icon(Icons.AutoMirrored.Filled.Sort, contentDescription = "সাজানোর ধরন")
                            }
                            DropdownMenu(expanded = sortMenuOpen, onDismissRequest = { sortMenuOpen = false }) {
                                SectionSort.entries.forEach { sort ->
                                    DropdownMenuItem(
                                        text = { Text(sort.label) },
                                        leadingIcon = {
                                            if (sort == state.filters.sort) Icon(Icons.Filled.Check, contentDescription = "বাছাই করা")
                                            else Spacer(Modifier.size(24.dp))
                                        },
                                        onClick = { sortMenuOpen = false; viewModel.setSort(sort) },
                                    )
                                }
                            }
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
                section == null -> EmptyState(
                    title = "এই বিষয়টা তালিকায় নেই",
                    message = "সাইটে হয়তো নাম বদলেছে। সব বিষয়ের তালিকা থেকে খুঁজে নাও।",
                    icon = Icons.Outlined.SearchOff,
                    actionLabel = "সব বিষয় দেখো",
                    onAction = { navigator.openTabRoot(TopLevelTab.LIBRARY) },
                )
                else -> SectionList(
                    state = state,
                    onSelectKind = viewModel::selectKind,
                    onClearType = viewModel::clearType,
                    onClearFilters = viewModel::clearFilters,
                    onOpen = navigator::openPage,
                    onMore = { sheetPage = it },
                )
            }
        }
    }

    PageActionSheet(page = sheetPage, marks = state.marks, viewModel = viewModel, onDismiss = { sheetPage = null })
}

@Composable
private fun SectionList(
    state: SectionUiState,
    onSelectKind: (String?) -> Unit,
    onClearType: () -> Unit,
    onClearFilters: () -> Unit,
    onOpen: (CatalogPage) -> Unit,
    onMore: (CatalogPage) -> Unit,
) {
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 24.dp)) {
        item(key = "progress") {
            Column(Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp)) {
                Text(
                    text = if (state.doneCount > 0) {
                        "${Bn.count(state.total, "পেজ")}ের মধ্যে ${Bn.count(state.doneCount, "শেষ")} (${Bn.percent(state.doneCount, state.total)})"
                    } else {
                        "${Bn.count(state.total, "পেজ")} · পেজে চেপে ধরলে বুকমার্ক, “শেষ” চিহ্ন আর অফলাইনের অপশন পাবে"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (state.doneCount > 0 && state.total > 0) {
                    Spacer(Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { (state.doneCount.toFloat() / state.total).coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp),
                        drawStopIndicator = {},
                    )
                }
            }
        }
        if (state.kinds.size > 1 || state.filters.type != null) {
            item(key = "filters") {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    state.filters.type?.let { type ->
                        item(key = "type") {
                            InputChip(
                                selected = true,
                                onClick = onClearType,
                                label = { Text("শুধু ${type.label}") },
                                trailingIcon = {
                                    Icon(Icons.Filled.Close, contentDescription = "এই ফিল্টার সরাও", Modifier.size(18.dp))
                                },
                            )
                        }
                    }
                    item(key = "all") {
                        FilterChip(
                            selected = state.filters.kind == null,
                            onClick = { onSelectKind(null) },
                            label = { Text("সব (${Bn.num(state.kinds.sumOf { it.count })})") },
                        )
                    }
                    items(state.kinds, key = { "kind:${it.kind}" }) { option ->
                        FilterChip(
                            selected = state.filters.kind == option.kind,
                            onClick = { onSelectKind(option.kind) },
                            label = { Text("${option.kind} (${Bn.num(option.count)})") },
                        )
                    }
                }
            }
        }
        if (state.pages.isEmpty()) {
            item(key = "empty") {
                EmptyState(
                    title = "এই ফিল্টারে কোনো পেজ নেই",
                    icon = Icons.Outlined.FilterAltOff,
                    actionLabel = "ফিল্টার সরাও",
                    onAction = onClearFilters,
                    modifier = Modifier.fillParentMaxHeight(0.7f),
                )
            }
        }
        items(state.pages, key = { it.href }) { page ->
            LibraryPageRow(
                page = page,
                onClick = { onOpen(page) },
                onMore = { onMore(page) },
                badges = state.marks.badges(page),
                downloading = state.marks.isDownloading(page),
                modifier = Modifier.animateItem(),
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
        }
    }
}
