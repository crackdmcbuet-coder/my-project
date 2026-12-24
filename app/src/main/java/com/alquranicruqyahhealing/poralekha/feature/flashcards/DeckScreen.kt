package com.alquranicruqyahhealing.poralekha.feature.flashcards

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.PlaylistAdd
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import java.util.TimeZone
import kotlinx.coroutines.launch

/**
 * Keeps the pasted cards through rotation and process death. A saved state may not grow beyond
 * about a megabyte (the app would crash when leaving it), so a huge paste is not kept.
 */
internal val BulkTextSaver: Saver<String, String> = Saver(
    save = { it.takeIf { text -> text.length <= MAX_SAVED_BULK_TEXT } },
    restore = { it },
)
internal const val MAX_SAVED_BULK_TEXT = 100_000

/** One deck: its statistics, its cards (search, add, edit, delete) and bulk import. */
@Composable
fun DeckScreen(deckId: Long) {
    val navigator = LocalAppNavigator.current
    val zone = LocalAppContainer.current.clock.zone()
    val vm = appViewModel(key = "deck:$deckId") { c -> DeckViewModel(deckId, c.database.flashcardDao(), c.clock) }
    val state by vm.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var bulkOpen by rememberSaveable { mutableStateOf(false) }
    var bulkText by rememberSaveable(stateSaver = BulkTextSaver) { mutableStateOf("") }
    var adding by rememberSaveable { mutableStateOf(false) }
    var editingId by rememberSaveable { mutableStateOf<Long?>(null) }
    var renaming by rememberSaveable { mutableStateOf(false) }
    var confirmDelete by rememberSaveable { mutableStateOf(false) }
    var deleted by remember { mutableStateOf(false) }
    val deck = state.deck

    fun deleteWithUndo(card: CardEntity) {
        vm.deleteCard(card)
        scope.launch {
            val result = snackbar.showSnackbar(
                message = "কার্ডটা মুছে ফেলা হয়েছে",
                actionLabel = "ফিরিয়ে আনো",
                duration = SnackbarDuration.Short,
            )
            if (result == SnackbarResult.ActionPerformed) vm.restoreCard(card)
        }
    }

    if (bulkOpen && deck != null) {
        BackHandler { bulkOpen = false }
        BulkAddPane(
            deckName = deck.name,
            text = bulkText,
            onTextChange = { bulkText = it },
            preview = remember(bulkText, state.cards) { vm.previewImport(bulkText) },
            onClose = { bulkOpen = false },
            onImport = {
                vm.importCards(bulkText) { added ->
                    bulkOpen = false
                    bulkText = ""
                    scope.launch {
                        snackbar.showSnackbar(
                            if (added > 0) "${Bn.count(added, "কার্ড")} যোগ হয়েছে" else "কোনো কার্ড যোগ হয়নি",
                        )
                    }
                }
            },
        )
        return
    }

    Scaffold(
        topBar = {
            GradientTopBar(
                title = deck?.name ?: "ডেক",
                subtitle = deck?.description?.takeIf { it.isNotBlank() },
                onBack = { navigator.back() },
                actions = {
                    if (deck != null) {
                        IconButton(onClick = { bulkOpen = true }) {
                            Icon(Icons.AutoMirrored.Filled.PlaylistAdd, contentDescription = "একসাথে অনেক কার্ড যোগ করো")
                        }
                        Box {
                            var menuOpen by remember { mutableStateOf(false) }
                            IconButton(onClick = { menuOpen = true }) {
                                Icon(Icons.Filled.MoreVert, contentDescription = "আরও অপশন")
                            }
                            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                                DropdownMenuItem(
                                    text = { Text("ডেকের নাম বদলাও") },
                                    onClick = {
                                        menuOpen = false
                                        renaming = true
                                    },
                                )
                                DropdownMenuItem(
                                    text = { Text("ডেক মুছে ফেলো") },
                                    onClick = {
                                        menuOpen = false
                                        confirmDelete = true
                                    },
                                )
                            }
                        }
                    }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            if (deck != null && !deleted) {
                ExtendedFloatingActionButton(
                    onClick = { adding = true },
                    // The FAB clears the semantics of its text, so the icon carries the label for TalkBack.
                    icon = { Icon(Icons.Filled.Add, contentDescription = "কার্ড যোগ করো") },
                    text = { Text("কার্ড যোগ করো") },
                )
            }
        },
    ) { padding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            when {
                state.loading || deleted -> LoadingState()
                state.error != null -> ErrorState(message = state.error.orEmpty())
                deck == null -> EmptyState(
                    title = "ডেকটা পাওয়া যায়নি",
                    message = "হয়তো এটা মুছে ফেলা হয়েছে।",
                    actionLabel = "সব ডেক দেখো",
                    onAction = { if (!navigator.back()) navigator.openDecks() },
                )
                else -> LazyColumn(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    item(key = "stats") { StatsCard(state.stats) }
                    item(key = "review") {
                        Button(
                            onClick = { navigator.openReview(deckId) },
                            enabled = state.stats.due > 0,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp),
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                when {
                                    state.stats.due > 0 -> "রিভিউ শুরু করো · ${Bn.num(state.stats.due)}টি বাকি"
                                    state.stats.total == 0 -> "রিভিউ করতে আগে কার্ড যোগ করো"
                                    else -> "এখন রিভিউয়ের কোনো কার্ড নেই"
                                },
                            )
                        }
                    }
                    if (state.cards.isEmpty()) {
                        item(key = "empty") {
                            EmptyState(
                                title = "এই ডেকে এখনো কার্ড নেই",
                                message = "একটা একটা করে যোগ করো, অথবা “প্রশ্ন | উত্তর” আকারে অনেকগুলো একসাথে পেস্ট করো।",
                                icon = Icons.Outlined.Style,
                                actionLabel = "একসাথে অনেক কার্ড",
                                onAction = { bulkOpen = true },
                                modifier = Modifier.fillParentMaxHeight(0.6f),
                            )
                        }
                    } else {
                        item(key = "search") {
                            OutlinedTextField(
                                value = state.query,
                                onValueChange = vm::setQuery,
                                placeholder = { Text("কার্ড খুঁজো") },
                                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                                trailingIcon = {
                                    if (state.query.isNotEmpty()) {
                                        IconButton(onClick = { vm.setQuery("") }) {
                                            Icon(Icons.Filled.Close, contentDescription = "খোঁজা মুছে ফেলো")
                                        }
                                    }
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        if (state.visibleCards.isEmpty()) {
                            item(key = "no-results") {
                                EmptyState(
                                    title = "কিছু পাওয়া যায়নি",
                                    message = "“${state.query.trim()}” দিয়ে কোনো কার্ড মেলেনি।",
                                    icon = Icons.Outlined.SearchOff,
                                    modifier = Modifier.fillParentMaxHeight(0.5f),
                                )
                            }
                        }
                        items(state.visibleCards, key = { it.id }) { card ->
                            CardRow(
                                card = card,
                                now = state.now,
                                zone = zone,
                                onEdit = { editingId = card.id },
                                onDelete = { deleteWithUndo(card) },
                            )
                        }
                    }
                }
            }
        }
    }

    if (adding && deck != null) {
        CardEditDialog(
            title = "নতুন কার্ড",
            initialFront = "",
            initialBack = "",
            confirmLabel = "যোগ করো",
            onDismiss = { adding = false },
            onSave = { front, back ->
                adding = false
                vm.addCard(front, back)
            },
        )
    }
    state.cards.firstOrNull { it.id == editingId }?.let { card ->
        CardEditDialog(
            title = "কার্ড বদলাও",
            initialFront = card.front,
            initialBack = card.back,
            confirmLabel = "সেভ করো",
            onDismiss = { editingId = null },
            onSave = { front, back ->
                editingId = null
                vm.editCard(card, front, back)
            },
            onDelete = {
                editingId = null
                deleteWithUndo(card)
            },
        )
    }
    if (renaming && deck != null) {
        DeckEditDialog(
            title = "ডেকের নাম বদলাও",
            initialName = deck.name,
            initialDescription = deck.description,
            confirmLabel = "সেভ করো",
            onDismiss = { renaming = false },
            onSave = { name, description ->
                renaming = false
                vm.renameDeck(name, description)
            },
        )
    }
    if (confirmDelete && deck != null) {
        DeleteDeckDialog(
            deckName = deck.name,
            cardCount = state.stats.total,
            onDismiss = { confirmDelete = false },
            onConfirm = {
                confirmDelete = false
                deleted = true
                vm.deleteDeck { if (!navigator.back()) navigator.openDecks() }
            },
        )
    }
}

@Composable
private fun StatsCard(stats: DeckStats) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(vertical = 12.dp, horizontal = 4.dp)) {
            StatCell(CardStage.NEW.label, stats.new, Modifier.weight(1f))
            StatCell(CardStage.LEARNING.label, stats.learning, Modifier.weight(1f))
            StatCell(CardStage.MATURE.label, stats.mature, Modifier.weight(1f))
            StatCell("বাকি", stats.due, Modifier.weight(1f), highlight = stats.due > 0)
        }
    }
}

@Composable
private fun StatCell(label: String, value: Int, modifier: Modifier = Modifier, highlight: Boolean = false) {
    Column(
        modifier = modifier.clearAndSetSemantics { contentDescription = "$label: ${Bn.num(value)}" },
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = Bn.num(value),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = if (highlight) PoralekhaTheme.brand.warning else MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
        )
    }
}

@Composable
private fun CardRow(card: CardEntity, now: Long, zone: TimeZone, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        onClick = onEdit,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp)) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = card.front,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = card.back,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(6.dp))
                val due = card.dueAt <= now
                Text(
                    text = if (card.lastReviewedAt == null) "নতুন কার্ড"
                    else "${CardStage.of(card).label} · ${if (due) "এখন রিভিউ বাকি" else "আবার আসবে ${dueLabel(card, now, zone)}"}",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (due) PoralekhaTheme.brand.warning else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Outlined.Delete,
                    contentDescription = "কার্ডটা মুছে ফেলো",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

/** Paste many cards at once and see exactly what will be imported before confirming. */
@Composable
private fun BulkAddPane(
    deckName: String,
    text: String,
    onTextChange: (String) -> Unit,
    preview: BulkParseResult,
    onClose: () -> Unit,
    onImport: () -> Unit,
) {
    Scaffold(
        topBar = { GradientTopBar(title = "একসাথে অনেক কার্ড", subtitle = deckName, onBack = onClose) },
        bottomBar = {
            Surface(color = MaterialTheme.colorScheme.background) {
                Button(
                    onClick = onImport,
                    enabled = preview.cards.isNotEmpty(),
                    modifier = Modifier
                        .navigationBarsPadding()
                        .imePadding()
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .heightIn(min = 48.dp),
                ) {
                    Text(
                        if (preview.cards.isEmpty()) "যোগ করার মতো কার্ড নেই"
                        else "${Bn.count(preview.cards.size, "কার্ড")} যোগ করো",
                    )
                }
            }
        },
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item(key = "help") {
                Text(
                    text = "প্রতি লাইনে একটা কার্ড লেখো বা পেস্ট করো:  প্রশ্ন | উত্তর\n" +
                        "স্প্রেডশিট থেকে কপি করা দুই কলামও (ট্যাব দিয়ে আলাদা) চলবে।",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            item(key = "input") {
                OutlinedTextField(
                    value = text,
                    onValueChange = onTextChange,
                    placeholder = { Text("কোষের শক্তিঘর কোনটি? | মাইটোকন্ড্রিয়া\nপানির সংকেত | H₂O") },
                    minLines = 5,
                    maxLines = 10,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            if (!preview.isEmpty) {
                item(key = "summary") {
                    Text(
                        text = buildString {
                            append("${Bn.count(preview.cards.size, "কার্ড")} যোগ হবে")
                            if (preview.skipped.isNotEmpty()) append(" · ${Bn.count(preview.skipped.size, "লাইন")} বাদ যাবে")
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(top = 8.dp),
                    )
                }
            }
            items(preview.skipped, key = { "s${it.line}" }) { skipped ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.onErrorContainer,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(
                            text = "লাইন ${Bn.num(skipped.line)} বাদ: ${skipped.reason}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                        )
                        Text(
                            text = skipped.text,
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
            items(preview.cards, key = { "c${it.line}" }) { card ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(
                            text = card.front,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = card.back,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
            if (preview.isEmpty) {
                item(key = "hint") {
                    Text(
                        text = "লেখা শুরু করলে এখানে দেখাবে কোন কোন কার্ড যোগ হবে।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                    )
                }
            }
        }
    }
}
