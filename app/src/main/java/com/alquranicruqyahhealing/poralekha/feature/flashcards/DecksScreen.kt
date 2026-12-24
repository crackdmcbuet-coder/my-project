package com.alquranicruqyahhealing.poralekha.feature.flashcards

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.DeckWithCounts

/** The student's flashcard decks, with how many cards wait for review in each. */
@Composable
fun DecksScreen() {
    val navigator = LocalAppNavigator.current
    val vm = appViewModel { c -> DecksViewModel(c.database.flashcardDao(), c.clock) }
    val state by vm.state.collectAsStateWithLifecycle()

    var creating by rememberSaveable { mutableStateOf(false) }
    var renamingId by rememberSaveable { mutableStateOf<Long?>(null) }
    var deletingId by rememberSaveable { mutableStateOf<Long?>(null) }

    Scaffold(
        topBar = {
            GradientTopBar(
                title = "ফ্ল্যাশকার্ড",
                subtitle = if (state.loading || state.decks.isEmpty()) null
                else "${Bn.count(state.decks.size, "ডেক")} · ${Bn.count(state.totalCards, "কার্ড")}",
                onBack = { navigator.back() },
            )
        },
        floatingActionButton = {
            if (!state.loading && state.error == null && state.decks.isNotEmpty()) {
                ExtendedFloatingActionButton(
                    onClick = { creating = true },
                    // The FAB clears the semantics of its text, so the icon carries the label for TalkBack.
                    icon = { Icon(Icons.Filled.Add, contentDescription = "নতুন ডেক") },
                    text = { Text("নতুন ডেক") },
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
                state.loading -> LoadingState()
                state.error != null -> ErrorState(message = state.error.orEmpty(), onRetry = vm::retry)
                state.decks.isEmpty() -> EmptyState(
                    title = "এখনো কোনো ডেক নেই",
                    message = "যা মনে রাখা কঠিন, তা কার্ডে লিখে রাখো। অ্যাপ ঠিক সময়ে আবার জিজ্ঞেস করবে, যাতে ভুলে না যাও।",
                    icon = Icons.Outlined.Style,
                    actionLabel = "প্রথম ডেক বানাও",
                    onAction = { creating = true },
                )
                else -> LazyColumn(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    item(key = "due") {
                        DueSummaryCard(totalDue = state.totalDue, onReviewAll = { navigator.openReview(null) })
                    }
                    items(state.decks, key = { it.deck.id }) { item ->
                        DeckCard(
                            item = item,
                            onOpen = { navigator.openDeck(item.deck.id) },
                            onRename = { renamingId = item.deck.id },
                            onDelete = { deletingId = item.deck.id },
                        )
                    }
                }
            }
        }
    }

    if (creating) {
        DeckEditDialog(
            title = "নতুন ডেক",
            initialName = "",
            initialDescription = "",
            confirmLabel = "বানাও",
            onDismiss = { creating = false },
            onSave = { name, description ->
                creating = false
                vm.createDeck(name, description) { id -> navigator.openDeck(id) }
            },
        )
    }
    state.decks.firstOrNull { it.deck.id == renamingId }?.let { item ->
        DeckEditDialog(
            title = "ডেকের নাম বদলাও",
            initialName = item.deck.name,
            initialDescription = item.deck.description,
            confirmLabel = "সেভ করো",
            onDismiss = { renamingId = null },
            onSave = { name, description ->
                renamingId = null
                vm.renameDeck(item.deck, name, description)
            },
        )
    }
    state.decks.firstOrNull { it.deck.id == deletingId }?.let { item ->
        DeleteDeckDialog(
            deckName = item.deck.name,
            cardCount = item.cardCount,
            onDismiss = { deletingId = null },
            onConfirm = {
                deletingId = null
                vm.deleteDeck(item.deck.id)
            },
        )
    }
}

@Composable
private fun DueSummaryCard(totalDue: Int, onReviewAll: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        ),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = if (totalDue > 0) "এখন ${Bn.count(totalDue, "কার্ড")} রিভিউ বাকি" else "এখন রিভিউয়ের কোনো কার্ড নেই",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = if (totalDue > 0) "প্রতিদিন একটু করে রিভিউ করলে পড়া মনে থাকে।"
                else "দারুণ! সময় হলে কার্ডগুলো আবার এখানে আসবে।",
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(Modifier.height(12.dp))
            Button(onClick = onReviewAll, enabled = totalDue > 0, modifier = Modifier.heightIn(min = 48.dp)) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text("সব বাকি কার্ড রিভিউ")
            }
        }
    }
}

@Composable
private fun DeckCard(item: DeckWithCounts, onOpen: () -> Unit, onRename: () -> Unit, onDelete: () -> Unit) {
    var menuOpen by remember { mutableStateOf(false) }
    Card(
        onClick = onOpen,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = item.deck.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (item.deck.description.isNotBlank()) {
                    Text(
                        text = item.deck.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (item.cardCount == 0) "কোনো কার্ড নেই" else Bn.count(item.cardCount, "কার্ড"),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (item.dueCount > 0) {
                        Text(
                            text = "  ·  ${Bn.num(item.dueCount)}টি বাকি",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = PoralekhaTheme.brand.warning,
                        )
                    }
                }
            }
            Box {
                IconButton(onClick = { menuOpen = true }) {
                    Icon(Icons.Filled.MoreVert, contentDescription = "“${item.deck.name}” ডেকের আরও অপশন")
                }
                DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                    DropdownMenuItem(
                        text = { Text("নাম বদলাও") },
                        onClick = {
                            menuOpen = false
                            onRename()
                        },
                    )
                    DropdownMenuItem(
                        text = { Text("মুছে ফেলো") },
                        onClick = {
                            menuOpen = false
                            onDelete()
                        },
                    )
                }
            }
        }
    }
}
