package com.alquranicruqyahhealing.poralekha.feature.tools

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.EventNote
import androidx.compose.material.icons.automirrored.outlined.StickyNote2
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.DownloadForOffline
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.AppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.util.Bn

internal enum class Tint { PRIMARY, SECONDARY, TERTIARY }

internal class Tool(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val tint: Tint,
    /** A number that wants attention (cards due, tasks left); 0 shows no badge. */
    val badge: Int = 0,
    val open: (AppNavigator) -> Unit,
)

/** The cards of the tools tab with their live subtitles; pure, so it can be tested without Compose. */
internal fun toolsFor(state: ToolsUiState): List<Tool> = listOf(
    Tool(
        title = "নোট",
        subtitle = if (state.noteCount > 0) "${Bn.count(state.noteCount, "নোট")} লেখা আছে" else "পড়তে পড়তে নিজের ভাষায় লিখে রাখো",
        icon = Icons.AutoMirrored.Outlined.StickyNote2,
        tint = Tint.PRIMARY,
        open = { it.openNotes() },
    ),
    Tool(
        title = "ফ্ল্যাশকার্ড",
        subtitle = when {
            state.dueCards > 0 -> "${Bn.num(state.dueCards)}টি কার্ড রিভিউ বাকি"
            state.deckCount > 0 -> "${Bn.count(state.deckCount, "ডেক")} · এখন রিভিউ বাকি নেই"
            else -> "নিজের কার্ড বানিয়ে বারবার ঝালিয়ে নাও"
        },
        icon = Icons.Outlined.Style,
        tint = Tint.SECONDARY,
        badge = state.dueCards,
        open = { it.openDecks() },
    ),
    Tool(
        title = "টাইমার",
        subtitle = "${Bn.num(state.timerFocusMinutes)} মিনিট মন দিয়ে পড়া, তারপর বিরতি",
        icon = Icons.Outlined.Timer,
        tint = Tint.TERTIARY,
        open = { it.openTimer() },
    ),
    Tool(
        title = "পরিকল্পনা",
        subtitle = if (state.tasksLeftToday > 0) "আজ ${Bn.num(state.tasksLeftToday)}টি কাজ বাকি" else "কবে কী পড়বে ঠিক করে রাখো",
        icon = Icons.AutoMirrored.Outlined.EventNote,
        tint = Tint.PRIMARY,
        badge = state.tasksLeftToday,
        open = { it.openPlanner() },
    ),
    Tool(
        title = "অফলাইন সেভ",
        subtitle = if (state.downloadCount > 0) {
            "${Bn.count(state.downloadCount, "পেজ")} · ${Bn.bytes(state.downloadBytes)}"
        } else {
            "নেট ছাড়া পড়ার জন্য পেজ সেভ করে রাখো"
        },
        icon = Icons.Outlined.DownloadForOffline,
        tint = Tint.SECONDARY,
        open = { it.openDownloads() },
    ),
    Tool(
        title = "বুকমার্ক",
        subtitle = if (state.bookmarkCount > 0) "${Bn.count(state.bookmarkCount, "পেজ")} রাখা আছে" else "দরকারি পেজ চিহ্ন দিয়ে রাখো",
        icon = Icons.Outlined.Bookmarks,
        tint = Tint.TERTIARY,
        open = { it.openBookmarks() },
    ),
    Tool(
        title = "ইতিহাস",
        subtitle = state.lastPageTitle?.let { "শেষ পড়েছ: $it" } ?: "সম্প্রতি খোলা পেজগুলো এখানে পাবে",
        icon = Icons.Outlined.History,
        tint = Tint.PRIMARY,
        open = { it.openHistory() },
    ),
    Tool(
        title = "পরীক্ষার ফলাফল",
        subtitle = if (state.examCount > 0) "${Bn.count(state.examCount, "পরীক্ষা")} দিয়েছ" else "মডেল টেস্ট দিলে ফল এখানে জমবে",
        icon = Icons.Outlined.EmojiEvents,
        tint = Tint.SECONDARY,
        open = { it.openExamHistory() },
    ),
)

/** Tab 4: every study tool one tap away, each card showing what is waiting inside. */
@Composable
fun ToolsScreen() {
    val navigator = LocalAppNavigator.current
    val viewModel = appViewModel { c -> ToolsViewModel(c.database, c.studyRepository, c.offlineManager, c.settings, c.clock) }
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val tools = toolsFor(state)

    Scaffold(
        topBar = {
            GradientTopBar(
                title = "টুলস",
                subtitle = "পড়ার সঙ্গী সবকিছু এক জায়গায়",
                actions = {
                    IconButton(onClick = { navigator.openSettings() }) {
                        Icon(Icons.Outlined.Settings, contentDescription = "সেটিংস")
                    }
                },
            )
        },
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { padding ->
        val gridState = rememberLazyGridState()
        val showReview = state.dueCards > 0
        // A lazy grid keeps its first visible card in place when an item is inserted above it, which
        // would leave the banner hidden above the top edge: bring it into view if the grid was at the top.
        LaunchedEffect(showReview) {
            if (showReview && gridState.firstVisibleItemIndex <= 1 && gridState.firstVisibleItemScrollOffset == 0) {
                gridState.scrollToItem(0)
            }
        }
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 156.dp),
            state = gridState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (showReview) {
                item(key = "review", span = { GridItemSpan(maxLineSpan) }) {
                    ReviewBanner(state.dueCards, onReview = { navigator.openReview() })
                }
            }
            items(tools, key = { it.title }) { tool -> ToolCard(tool, onClick = { tool.open(navigator) }) }
        }
    }
}

@Composable
private fun ReviewBanner(dueCards: Int, onReview: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
    ) {
        Row(Modifier.padding(start = 16.dp, end = 12.dp, top = 12.dp, bottom = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = "${Bn.num(dueCards)}টি ফ্ল্যাশকার্ড রিভিউয়ের অপেক্ষায়",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(text = "এখনই ঝালিয়ে নিলে মনে থাকবে বেশি দিন", style = MaterialTheme.typography.bodySmall)
            }
            Spacer(Modifier.width(12.dp))
            Button(onClick = onReview, modifier = Modifier.heightIn(min = 48.dp)) { Text("রিভিউ করো") }
        }
    }
}

@Composable
private fun ToolCard(tool: Tool, onClick: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    val (container, content) = when (tool.tint) {
        Tint.PRIMARY -> scheme.primaryContainer to scheme.onPrimaryContainer
        Tint.SECONDARY -> scheme.secondaryContainer to scheme.onSecondaryContainer
        Tint.TERTIARY -> scheme.tertiaryContainer to scheme.onTertiaryContainer
    }
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 132.dp),
        colors = CardDefaults.cardColors(containerColor = scheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                ToolIcon(tool.icon, container, content)
                Spacer(Modifier.weight(1f))
                if (tool.badge > 0) {
                    // The subtitle already says the number in words; do not read it twice.
                    Badge(Modifier.clearAndSetSemantics {}) { Text(Bn.num(tool.badge.coerceAtMost(999))) }
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = tool.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = tool.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = scheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun ToolIcon(icon: ImageVector, container: Color, content: Color) {
    Box(
        modifier = Modifier
            .size(44.dp)
            .background(container, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = null, tint = content, modifier = Modifier.size(24.dp))
    }
}
