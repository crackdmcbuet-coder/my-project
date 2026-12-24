package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.AssistChip
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.components.SectionHeader
import com.alquranicruqyahhealing.poralekha.core.ui.components.brandGradient
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** Catalog search; [initialQuery] may be blank. */
@Composable
fun SearchScreen(initialQuery: String) {
    val navigator = LocalAppNavigator.current
    val viewModel = appViewModel(key = "search:$initialQuery") { c ->
        SearchViewModel(
            initialQuery = initialQuery,
            catalogRepository = c.catalogRepository,
            study = c.studyRepository,
            offline = c.offlineManager,
            recentSearches = RecentSearchStore(c.settingsStore),
            actions = PageActions(c),
        )
    }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val focusManager = LocalFocusManager.current
    var sheetPage by remember { mutableStateOf<CatalogPage?>(null) }

    SnackbarMessages(viewModel.messages, snackbar)

    Scaffold(
        topBar = {
            SearchBar(
                query = viewModel.query,
                autoFocus = initialQuery.isBlank(),
                onQueryChange = viewModel::onQueryChange,
                onSubmit = {
                    viewModel.submit()
                    focusManager.clearFocus()
                },
                onBack = { navigator.back() },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        Box(
            Modifier
                .padding(padding)
                .consumeWindowInsets(padding)
                .fillMaxSize()
                .imePadding(),
        ) {
            if (state.loading) {
                LoadingState()
            } else {
                SearchContent(
                    state = state,
                    viewModel = viewModel,
                    onOpen = { page ->
                        viewModel.onResultOpened()
                        navigator.openPage(page)
                    },
                    onMore = { sheetPage = it },
                    onPick = { text ->
                        viewModel.search(text)
                        focusManager.clearFocus()
                    },
                )
            }
        }
    }

    PageActionSheet(page = sheetPage, marks = state.marks, viewModel = viewModel, onDismiss = { sheetPage = null })
}

@Composable
private fun SearchBar(
    query: String,
    autoFocus: Boolean,
    onQueryChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit,
) {
    val brand = PoralekhaTheme.brand
    val focusRequester = remember { FocusRequester() }
    if (autoFocus) {
        LaunchedEffect(Unit) { runCatching { focusRequester.requestFocus() } }
    }
    CompositionLocalProvider(LocalContentColor provides brand.onGradient) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .brandGradient(brand)
                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal))
                .heightIn(min = 56.dp)
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "পেছনে যাও")
            }
            val soft = brand.onGradient.copy(alpha = 0.75f)
            TextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .weight(1f)
                    .focusRequester(focusRequester),
                placeholder = { Text("বিষয়, অধ্যায় বা টেস্টের নাম লিখে খুঁজো") },
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onSubmit() }),
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(Icons.Filled.Close, contentDescription = "লেখা মুছো")
                        }
                    }
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedTextColor = brand.onGradient,
                    unfocusedTextColor = brand.onGradient,
                    cursorColor = brand.onGradient,
                    focusedIndicatorColor = soft,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedPlaceholderColor = soft,
                    unfocusedPlaceholderColor = soft,
                    focusedTrailingIconColor = brand.onGradient,
                    unfocusedTrailingIconColor = brand.onGradient,
                ),
            )
        }
    }
}

@Composable
private fun SearchContent(
    state: SearchUiState,
    viewModel: SearchViewModel,
    onOpen: (CatalogPage) -> Unit,
    onMore: (CatalogPage) -> Unit,
    onPick: (String) -> Unit,
) {
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 24.dp)) {
        item(key = "types") {
            LazyRow(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(state.typeOptions, key = { it.type.name }) { option ->
                    FilterChip(
                        selected = option.type in state.types,
                        onClick = { viewModel.toggleType(option.type) },
                        label = { Text(option.type.label) },
                    )
                }
            }
        }
        item(key = "kinds") {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // Chosen kinds first, so an active filter is never scrolled out of sight.
                val ordered = state.kindOptions.sortedByDescending { it.kind in state.kinds }
                items(ordered, key = { it.kind }) { option ->
                    FilterChip(
                        selected = option.kind in state.kinds,
                        onClick = { viewModel.toggleKind(option.kind) },
                        label = { Text("${option.kind} (${Bn.num(option.count)})") },
                    )
                }
            }
        }

        when {
            state.isIdle -> idleItems(state, viewModel, onPick)
            state.results.isEmpty() -> item(key = "none") { NoResults(state, viewModel, onPick) }
            else -> {
                item(key = "count") {
                    Text(
                        text = "${Bn.count(state.results.size, "পেজ")} পাওয়া গেছে",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                    )
                }
                items(state.results, key = { it.href }) { page ->
                    LibraryPageRow(
                        page = page,
                        onClick = { onOpen(page) },
                        onMore = { onMore(page) },
                        badges = state.marks.badges(page),
                        downloading = state.marks.isDownloading(page),
                        showSection = true,
                        highlight = state.words,
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                }
            }
        }
    }
}

private fun LazyListScope.idleItems(
    state: SearchUiState,
    viewModel: SearchViewModel,
    onPick: (String) -> Unit,
) {
    if (state.recent.isNotEmpty()) {
        item(key = "recent-title") {
            SectionHeader(title = "সম্প্রতি যা খুঁজেছ", actionLabel = "সব মুছো", onAction = viewModel::clearRecent)
        }
        items(state.recent, key = { "recent:$it" }) { text ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(role = Role.Button) { onPick(text) }
                    .heightIn(min = 48.dp)
                    .padding(start = 16.dp, end = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Outlined.History, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.width(16.dp))
                Text(text = text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f), maxLines = 1)
                IconButton(onClick = { viewModel.removeRecent(text) }) {
                    Icon(
                        Icons.Filled.Close,
                        contentDescription = "“$text” তালিকা থেকে সরাও",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
    item(key = "suggestions") {
        Column {
            SectionHeader(title = "যা খুঁজে দেখতে পারো")
            Suggestions(state.suggestions, onPick)
            Text(
                text = "বাংলা বা ইংরেজি — যেকোনো সংখ্যায় লিখলেই চলবে। উপরের চিপ দিয়ে ধরন বেছে নিতে পারো।",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            )
        }
    }
}

@Composable
private fun NoResults(state: SearchUiState, viewModel: SearchViewModel, onPick: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            Icons.Outlined.SearchOff,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.outline,
            modifier = Modifier.padding(bottom = 12.dp),
        )
        Text(
            text = if (state.query.isBlank()) "এই ফিল্টারে কিছু নেই" else "“${state.query}” দিয়ে কিছু পাওয়া যায়নি",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 24.dp),
        )
        Text(
            text = if (state.hasFilters) "ফিল্টার সরিয়ে দেখো, অথবা ছোট করে অন্য শব্দে লেখো।"
            else "বানানটা দেখে নাও, অথবা ছোট করে অন্য শব্দে লেখো।",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp),
        )
        if (state.hasFilters) {
            TextButton(onClick = viewModel::clearFilters) { Text("ফিল্টার সরাও") }
        }
        SectionHeader(title = "এগুলো খুঁজে দেখতে পারো")
        Suggestions(state.suggestions, onPick)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Suggestions(suggestions: List<String>, onPick: (String) -> Unit) {
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        suggestions.forEach { text ->
            AssistChip(onClick = { onPick(text) }, label = { Text(text) })
        }
    }
}
