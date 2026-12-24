package com.alquranicruqyahhealing.poralekha.feature.notes

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ViewList
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.PushPin
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material.icons.outlined.SelectAll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import java.util.TimeZone
import kotlinx.coroutines.launch

/** All of the student's notes: search, filter by tag or "taken on a page", pin, multi-select delete. */
@Composable
fun NotesScreen() {
    val navigator = LocalAppNavigator.current
    val zone = LocalAppContainer.current.clock.zone()
    val vm = appViewModel { c -> NotesViewModel(c.database.noteDao(), c.settings, c.clock) }
    val state by vm.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var confirmDelete by rememberSaveable { mutableStateOf(false) }

    BackHandler(enabled = state.selecting) { vm.clearSelection() }

    Scaffold(
        topBar = {
            if (state.selecting) {
                GradientTopBar(
                    title = "${Bn.num(state.selected.size)}টি বাছাই করা",
                    onBack = vm::clearSelection,
                    actions = {
                        IconButton(onClick = { vm.togglePinSelected() }) {
                            Icon(
                                imageVector = if (state.selectionPinned) Icons.Filled.PushPin else Icons.Outlined.PushPin,
                                contentDescription = if (state.selectionPinned) "পিন সরাও" else "পিন করো",
                            )
                        }
                        IconButton(onClick = vm::selectAllVisible) {
                            Icon(Icons.Outlined.SelectAll, contentDescription = "সবগুলো বাছাই করো")
                        }
                        IconButton(onClick = { confirmDelete = true }) {
                            Icon(Icons.Outlined.Delete, contentDescription = "বাছাই করা নোট মুছে ফেলো")
                        }
                    },
                )
            } else {
                GradientTopBar(
                    title = "নোট",
                    subtitle = if (state.total > 0) Bn.count(state.total, "নোট") else null,
                    onBack = { navigator.back() },
                    actions = {
                        if (state.total > 0) {
                            IconButton(onClick = { vm.toggleGrid() }) {
                                Icon(
                                    imageVector = if (state.grid) Icons.AutoMirrored.Outlined.ViewList else Icons.Outlined.GridView,
                                    contentDescription = if (state.grid) "তালিকা আকারে দেখাও" else "গ্রিড আকারে দেখাও",
                                )
                            }
                        }
                    },
                )
            }
        },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            if (!state.loading && state.total > 0 && !state.selecting) {
                ExtendedFloatingActionButton(
                    onClick = { navigator.openNoteEditor() },
                    // The FAB clears the semantics of its text, so the icon carries the label for TalkBack.
                    icon = { Icon(Icons.Filled.Add, contentDescription = "নতুন নোট") },
                    text = { Text("নতুন নোট") },
                )
            }
        },
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            when {
                state.loading -> LoadingState()
                state.error != null -> ErrorState(message = state.error.orEmpty())
                state.total == 0 -> EmptyState(
                    title = "এখনো কোনো নোট নেই",
                    message = "পড়তে পড়তে যা মনে রাখার মতো, লিখে রাখো। যেকোনো পেজ পড়ার সময়ও সেখান থেকে নোট নিতে পারো।",
                    icon = Icons.Outlined.EditNote,
                    actionLabel = "প্রথম নোট লেখো",
                    onAction = { navigator.openNoteEditor() },
                )
                else -> {
                    NotesFilters(state = state, vm = vm)
                    if (state.notes.isEmpty()) {
                        EmptyState(
                            title = "কিছু পাওয়া যায়নি",
                            message = "অন্য শব্দ দিয়ে খুঁজো, অথবা ফিল্টার সরিয়ে দাও।",
                            icon = Icons.Outlined.SearchOff,
                            actionLabel = "সব নোট দেখাও",
                            onAction = vm::clearFilters,
                        )
                    } else {
                        val onClick: (NoteEntity) -> Unit = { note ->
                            if (state.selecting) vm.toggleSelected(note.id) else navigator.openNoteEditor(noteId = note.id)
                        }
                        val listPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 96.dp)
                        if (state.grid) {
                            LazyVerticalStaggeredGrid(
                                columns = StaggeredGridCells.Adaptive(minSize = 160.dp),
                                contentPadding = listPadding,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalItemSpacing = 12.dp,
                                modifier = Modifier.fillMaxSize(),
                            ) {
                                items(state.notes, key = { it.id }) { note ->
                                    NoteCard(
                                        note = note,
                                        selected = note.id in state.selected,
                                        previewLines = 8,
                                        now = state.now,
                                        zone = zone,
                                        onClick = { onClick(note) },
                                        onLongClick = { vm.toggleSelected(note.id) },
                                    )
                                }
                            }
                        } else {
                            LazyColumn(
                                contentPadding = listPadding,
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxSize(),
                            ) {
                                items(state.notes, key = { it.id }) { note ->
                                    NoteCard(
                                        note = note,
                                        selected = note.id in state.selected,
                                        previewLines = 3,
                                        now = state.now,
                                        zone = zone,
                                        onClick = { onClick(note) },
                                        onLongClick = { vm.toggleSelected(note.id) },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (confirmDelete && state.selecting) {
        val count = state.selected.size
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text("${Bn.count(count, "নোট")} মুছে ফেলবে?") },
            text = { Text("মুছে ফেলার পরপরই চাইলে ফিরিয়ে আনতে পারবে।") },
            confirmButton = {
                TextButton(
                    onClick = {
                        confirmDelete = false
                        vm.deleteSelected { deleted ->
                            scope.launch {
                                val result = snackbar.showSnackbar(
                                    message = "${Bn.count(deleted.size, "নোট")} মুছে ফেলা হয়েছে",
                                    actionLabel = "ফিরিয়ে আনো",
                                    duration = SnackbarDuration.Long,
                                )
                                if (result == SnackbarResult.ActionPerformed) vm.restore(deleted)
                            }
                        }
                    },
                ) { Text("মুছে ফেলো", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text("বাতিল") } },
        )
    }
}

@Composable
private fun NotesFilters(state: NotesUiState, vm: NotesViewModel) {
    OutlinedTextField(
        value = state.query.text,
        onValueChange = vm::setSearch,
        placeholder = { Text("নোট খুঁজো") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        trailingIcon = {
            if (state.query.text.isNotEmpty()) {
                IconButton(onClick = { vm.setSearch("") }) {
                    Icon(Icons.Filled.Close, contentDescription = "খোঁজা মুছে ফেলো")
                }
            }
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 12.dp),
    )
    if (state.tags.isNotEmpty() || state.hasLinkedNotes) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            item(key = "all") {
                FilterChip(
                    selected = state.query.tag == null && !state.query.linkedOnly,
                    onClick = {
                        vm.setTag(null)
                        vm.setLinkedOnly(false)
                    },
                    label = { Text("সব") },
                )
            }
            if (state.hasLinkedNotes) {
                item(key = "linked") {
                    FilterChip(
                        selected = state.query.linkedOnly,
                        onClick = { vm.setLinkedOnly(!state.query.linkedOnly) },
                        label = { Text("পেজের সাথে যুক্ত") },
                        leadingIcon = { Icon(Icons.Outlined.Link, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    )
                }
            }
            items(state.tags, key = { "tag:$it" }) { tag ->
                FilterChip(
                    selected = state.query.tag == tag,
                    onClick = { vm.setTag(if (state.query.tag == tag) null else tag) },
                    label = { Text("#$tag") },
                )
            }
        }
    } else {
        Spacer(Modifier.height(8.dp))
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun NoteCard(
    note: NoteEntity,
    selected: Boolean,
    previewLines: Int,
    now: Long,
    zone: TimeZone,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (selected) scheme.primaryContainer else scheme.surfaceContainerLow,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = if (selected) BorderStroke(2.dp, scheme.primary) else null,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .semantics { this.selected = selected }
                .combinedClickable(
                    onClick = onClick,
                    onLongClick = onLongClick,
                    onLongClickLabel = if (selected) "বাছাই থেকে সরাও" else "বাছাই করো",
                )
                .padding(14.dp),
        ) {
            Row(verticalAlignment = Alignment.Top) {
                Text(
                    text = note.displayTitle(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                if (selected) {
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = scheme.primary, modifier = Modifier.size(20.dp))
                } else if (note.pinned) {
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.Filled.PushPin, contentDescription = "পিন করা", tint = scheme.primary, modifier = Modifier.size(18.dp))
                }
            }
            val preview = note.previewText()
            if (preview.isNotEmpty()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = preview,
                    style = MaterialTheme.typography.bodyMedium,
                    color = scheme.onSurfaceVariant,
                    maxLines = previewLines,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            if (!note.pageUrl.isNullOrBlank()) {
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Link, contentDescription = "যে পেজ থেকে নেওয়া", tint = scheme.secondary, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = note.pageTitle?.takeIf { it.isNotBlank() } ?: "সাইটের পেজ",
                        style = MaterialTheme.typography.labelMedium,
                        color = scheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (note.tag.isNotEmpty()) {
                    Text(
                        text = "#${note.tag}",
                        style = MaterialTheme.typography.labelMedium,
                        color = scheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    Text(text = "  ·  ", style = MaterialTheme.typography.labelMedium, color = scheme.onSurfaceVariant)
                }
                Text(
                    text = Bn.relativeTime(note.updatedAt, now, zone),
                    style = MaterialTheme.typography.labelMedium,
                    color = scheme.onSurfaceVariant,
                    maxLines = 1,
                )
            }
        }
    }
}
