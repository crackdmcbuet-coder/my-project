package com.alquranicruqyahhealing.poralekha.feature.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Timelapse
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.TopLevelTab
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientHeader
import com.alquranicruqyahhealing.poralekha.core.ui.components.KindChip
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.components.SectionHeader
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** How many tests of a shelf are shown before "show more" is tapped. */
private const val PREVIEW_ROWS = 3

/**
 * Tab 3, the practice hub: today's suggestion, weak spots to retry, and every test, drill and
 * flashcard page of the site on shelves, with a subject filter and the student's own scores.
 */
@Composable
fun PracticeScreen() {
    val vm = appViewModel { c ->
        PracticeViewModel(c.catalogRepository, c.studyRepository, c.database.examAttemptDao(), c.settings)
    }
    val state by vm.state.collectAsStateWithLifecycle()
    val message by vm.message.collectAsStateWithLifecycle()
    val nav = LocalAppNavigator.current
    val snackbar = remember { SnackbarHostState() }
    var sheet by rememberSaveable(stateSaver = ScoreSheetRequest.Saver) { mutableStateOf<ScoreSheetRequest?>(null) }

    LaunchedEffect(message) {
        message?.let {
            snackbar.showSnackbar(it)
            vm.messageShown()
        }
    }

    Scaffold(
        topBar = {
            GradientHeader(
                title = "অনুশীলন",
                subtitle = "টেস্ট দাও, ড্রিল করো, নিজেকে যাচাই করো",
                actions = {
                    IconButton(onClick = nav::openExamHistory) {
                        Icon(Icons.Filled.History, contentDescription = "আগের ফলাফল দেখো")
                    }
                },
            ) {
                if (!state.loading && !state.empty && !state.error) {
                    Spacer(Modifier.height(8.dp))
                    Text(text = headerSummary(state), style = MaterialTheme.typography.bodyMedium)
                }
            }
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        when {
            state.loading -> LoadingState(Modifier.padding(padding))
            state.error -> ErrorState(
                message = "অনুশীলনের তালিকা আনা গেল না।",
                modifier = Modifier.padding(padding),
                onRetry = vm::retry,
            )
            state.empty -> EmptyState(
                title = "অনুশীলনের কোনো পেজ পাওয়া যায়নি",
                message = "পড়ার তালিকা নতুন করে আনলে টেস্টগুলো এখানে চলে আসবে।",
                modifier = Modifier.padding(padding),
                icon = Icons.Outlined.Quiz,
                actionLabel = "পড়ার তালিকায় যাও",
                onAction = { nav.openTabRoot(TopLevelTab.LIBRARY) },
            )
            else -> PracticeList(
                state = state,
                contentPadding = padding,
                onOpen = { item -> nav.openPage(item.page) },
                onOpenUrl = nav::openReader,
                onLogScore = { item ->
                    sheet = ScoreSheetRequest(
                        url = item.url,
                        title = item.page.name,
                        suggestedTotal = PracticeCatalog.questionCount(item.page.desc),
                    )
                },
                onSubject = vm::selectSubject,
                onPendingOnly = vm::setPendingOnly,
                onToggleGroup = vm::toggleExpanded,
                onHistory = nav::openExamHistory,
            )
        }
    }

    sheet?.let { request ->
        ScoreSheet(request = request, onDismiss = { sheet = null }, onSave = vm::saveScore)
    }
}

private fun headerSummary(state: PracticeUiState): String {
    val done = "${Bn.num(state.totalCount)}টির মধ্যে ${Bn.num(state.doneCount)}টি শেষ"
    val average = state.averagePercent?.let { " · গড় ${ExamMath.percentText(it)}" }.orEmpty()
    return done + average
}

@Composable
private fun PracticeList(
    state: PracticeUiState,
    contentPadding: PaddingValues,
    onOpen: (PracticeItem) -> Unit,
    onOpenUrl: (String, String) -> Unit,
    onLogScore: (PracticeItem) -> Unit,
    onSubject: (PracticeSubject?) -> Unit,
    onPendingOnly: (Boolean) -> Unit,
    onToggleGroup: (PracticeGroup) -> Unit,
    onHistory: () -> Unit,
) {
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = contentPadding) {
        state.suggestion?.let { suggestion ->
            item(key = "suggestion") {
                SuggestionCard(suggestion, onOpen = { onOpen(suggestion.item) })
            }
        }

        if (state.weakSpots.isNotEmpty()) {
            item(key = "weak-header") {
                SectionHeader(title = "দুর্বল জায়গা", actionLabel = "সব ফলাফল", onAction = onHistory)
            }
            items(state.weakSpots, key = { "weak:${it.url}" }) { spot ->
                WeakSpotRow(spot, onRetry = { onOpenUrl(spot.url, spot.title) })
            }
        }

        item(key = "filters") {
            Column {
                SectionHeader(title = "সব অনুশীলন")
                FilterRow(state, onSubject, onPendingOnly)
            }
        }

        state.groups.forEach { group ->
            val expanded = group.group in state.filter.expanded
            val shown = if (expanded) group.items else group.items.take(PREVIEW_ROWS)
            item(key = "group:${group.group.name}") { GroupHeader(group) }
            if (group.items.isEmpty()) {
                item(key = "group-done:${group.group.name}") {
                    Text(
                        text = "এই ভাগের সবগুলো শেষ করে ফেলেছ!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PoralekhaTheme.brand.success,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                }
            }
            items(shown, key = { "page:${it.page.href}" }) { item ->
                PracticeRow(item, onClick = { onOpen(item) }, onLogScore = { onLogScore(item) })
                HorizontalDivider(Modifier.padding(start = 16.dp), color = MaterialTheme.colorScheme.outlineVariant)
            }
            if (group.items.size > PREVIEW_ROWS) {
                item(key = "group-more:${group.group.name}") {
                    TextButton(
                        onClick = { onToggleGroup(group.group) },
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .heightIn(min = 48.dp),
                    ) {
                        Text(
                            if (expanded) "কম দেখাও" else "আরও ${Bn.num(group.items.size - PREVIEW_ROWS)}টি দেখাও",
                        )
                    }
                }
            }
        }
        item(key = "bottom-space") { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun SuggestionCard(suggestion: Suggestion, onOpen: () -> Unit) {
    val item = suggestion.item
    val reason = when (suggestion.reason) {
        SuggestionReason.MOST_STUDIED -> "তুমি সবচেয়ে বেশি সময় দিয়েছ «${item.page.sectionTitle}»-এ। এর পরের বাকি টেস্ট এটা।"
        SuggestionReason.EXAM_TRACK -> "তোমার পরীক্ষার প্রস্তুতিতে পরের বাকি টেস্ট এটা।"
        SuggestionReason.START_HERE -> "কোথা থেকে শুরু করবে ভাবছ? এটা দিয়ে শুরু করো।"
        SuggestionReason.RETRY_WEAKEST ->
            "সব টেস্ট শেষ! সবচেয়ে কম নম্বর (${ExamMath.percentText(item.lastPercent ?: 0.0)}) এটায়, আরেকবার দাও।"
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        ),
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = "আজকের অনুশীলন",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.semantics { heading() },
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = item.page.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(text = reason, style = MaterialTheme.typography.bodySmall)
            if (item.page.desc.isNotBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = item.page.desc,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Spacer(Modifier.height(12.dp))
            Button(onClick = onOpen) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(if (suggestion.reason == SuggestionReason.RETRY_WEAKEST) "আবার দাও" else "শুরু করো")
            }
        }
    }
}

@Composable
private fun WeakSpotRow(spot: WeakSpot, onRetry: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .padding(start = 16.dp, end = 12.dp, top = 6.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.TrendingDown,
            contentDescription = null,
            tint = scoreColor(spot.lastPercent),
            modifier = Modifier.size(22.dp),
        )
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = spot.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            val best = if (spot.attemptCount > 1) " · সেরা ${ExamMath.percentText(spot.bestPercent)}" else ""
            Text(
                text = "শেষবার ${ExamMath.percentText(spot.lastPercent)}$best · ${Bn.num(spot.attemptCount)} বার দিয়েছ",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.width(8.dp))
        OutlinedButton(onClick = onRetry, modifier = Modifier.heightIn(min = 48.dp)) { Text("আবার দাও") }
    }
}

@Composable
private fun FilterRow(
    state: PracticeUiState,
    onSubject: (PracticeSubject?) -> Unit,
    onPendingOnly: (Boolean) -> Unit,
) {
    val filter = state.filter
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item(key = "pending") {
            FilterChip(
                selected = filter.pendingOnly,
                onClick = { onPendingOnly(!filter.pendingOnly) },
                label = { Text("শুধু বাকিগুলো") },
            )
        }
        item(key = "all") {
            FilterChip(selected = filter.subject == null, onClick = { onSubject(null) }, label = { Text("সব বিষয়") })
        }
        items(state.subjects, key = { it.name }) { subject ->
            FilterChip(
                selected = filter.subject == subject,
                onClick = { onSubject(if (filter.subject == subject) null else subject) },
                label = { Text(subject.label) },
            )
        }
    }
}

@Composable
private fun GroupHeader(group: PracticeGroupUi) {
    Surface(color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.padding(top = 12.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 56.dp)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = group.group.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.semantics { heading() },
                )
                Text(
                    text = group.group.hint,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                text = "${Bn.num(group.doneCount)}টি শেষ",
                style = MaterialTheme.typography.labelLarge,
                color = if (group.doneCount > 0) PoralekhaTheme.brand.success else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PracticeRow(item: PracticeItem, onClick: () -> Unit, onLogScore: () -> Unit) {
    Surface(onClick = onClick, color = Color.Transparent, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .heightIn(min = 72.dp)
                .padding(start = 16.dp, end = 4.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = item.page.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (item.page.desc.isNotBlank()) {
                    Text(
                        text = item.page.desc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(Modifier.height(4.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    KindChip(item.page.kind, item.page.type)
                    Text(
                        text = item.page.sectionTitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.align(Alignment.CenterVertically),
                    )
                }
                Spacer(Modifier.height(4.dp))
                StatusLine(item)
            }
            IconButton(onClick = onLogScore) {
                Icon(Icons.Filled.EditNote, contentDescription = "ফলাফল লিখে রাখো")
            }
        }
    }
}

@Composable
private fun StatusLine(item: PracticeItem) {
    val icon: ImageVector
    val tint: Color
    when (item.status) {
        TestStatus.DONE -> {
            icon = Icons.Filled.CheckCircle
            tint = PoralekhaTheme.brand.success
        }
        TestStatus.OPENED -> {
            icon = Icons.Filled.Timelapse
            tint = PoralekhaTheme.brand.warning
        }
        TestStatus.NOT_STARTED -> {
            icon = Icons.Filled.RadioButtonUnchecked
            tint = MaterialTheme.colorScheme.outline
        }
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(14.dp))
        Spacer(Modifier.width(4.dp))
        Text(
            text = statusText(item),
            style = MaterialTheme.typography.labelMedium,
            color = if (item.status == TestStatus.NOT_STARTED) MaterialTheme.colorScheme.onSurfaceVariant else tint,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/** "শেষ · সেরা ৮৫% · শেষবার ৭২% · ৩ বার" */
internal fun statusText(item: PracticeItem): String {
    val best = item.bestPercent
    val last = item.lastPercent
    if (item.status != TestStatus.DONE || best == null || last == null) return item.status.label
    return if (item.attemptCount <= 1) {
        "${item.status.label} · পেয়েছ ${ExamMath.percentText(last)}"
    } else {
        "${item.status.label} · সেরা ${ExamMath.percentText(best)} · শেষবার ${ExamMath.percentText(last)} · ${Bn.num(item.attemptCount)} বার"
    }
}
