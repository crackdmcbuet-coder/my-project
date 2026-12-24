package com.alquranicruqyahhealing.poralekha.feature.practice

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingFlat
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Leaderboard
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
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
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.di.LocalAppContainer
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.TopLevelTab
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.util.TimeZone
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Every stored test result as a timeline, with subject / test filters, the average, best and
 * trend of what is shown, and edit / delete / add-by-hand for single results.
 */
@Composable
fun ExamHistoryScreen() {
    val vm = appViewModel { c ->
        ExamHistoryViewModel(c.database.examAttemptDao(), c.catalogRepository, c.studyRepository, c.clock)
    }
    val state by vm.state.collectAsStateWithLifecycle()
    val message by vm.message.collectAsStateWithLifecycle()
    val nav = LocalAppNavigator.current
    val zone = LocalAppContainer.current.clock.zone()
    val snackbar = remember { SnackbarHostState() }
    var sheet by rememberSaveable(stateSaver = ScoreSheetRequest.Saver) { mutableStateOf<ScoreSheetRequest?>(null) }
    var deleting by remember { mutableStateOf<ExamAttemptEntity?>(null) }

    LaunchedEffect(message) {
        message?.let {
            snackbar.showSnackbar(it)
            vm.messageShown()
        }
    }

    fun newResult() {
        val test = state.selectedTest
        sheet = ScoreSheetRequest(url = test?.url, title = test?.title.orEmpty())
    }

    Scaffold(
        topBar = {
            GradientTopBar(
                title = "পরীক্ষার ফলাফল",
                subtitle = state.stats?.let { "${Bn.num(it.count)}টি ফলাফল দেখাচ্ছে" },
                onBack = { nav.back() },
            )
        },
        floatingActionButton = {
            if (!state.loading && !state.error) {
                // The content-slot overload keeps the label readable by screen readers.
                ExtendedFloatingActionButton(onClick = ::newResult) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("ফলাফল লিখে রাখো")
                }
            }
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        when {
            state.loading -> LoadingState(Modifier.padding(padding))
            state.error -> ErrorState(
                message = "ফলাফলগুলো আনা গেল না।",
                modifier = Modifier.padding(padding),
                onRetry = vm::retry,
            )
            state.empty -> EmptyState(
                title = "এখনো কোনো ফলাফল নেই",
                message = "একটা টেস্ট দিয়ে এসো, অথবা নিচের বোতাম চেপে নিজের নম্বর লিখে রাখো। " +
                    "এখানে তোমার উন্নতির ধারা দেখাবে।",
                modifier = Modifier.padding(padding),
                icon = Icons.Outlined.Leaderboard,
                actionLabel = "অনুশীলনে যাও",
                onAction = { nav.openTabRoot(TopLevelTab.PRACTICE) },
            )
            else -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = padding,
            ) {
                item(key = "filters") {
                    HistoryFilters(state, onSubject = vm::selectSubject, onTest = vm::selectTest)
                }
                item(key = "summary") {
                    SummaryCard(
                        state = state,
                        onOpenTest = { test -> nav.openReader(test.url, test.title) },
                    )
                }
                state.days.forEach { day ->
                    item(key = "day:${day.day}") { DayHeader(day.day, state.today) }
                    items(day.attempts, key = { "attempt:${it.id}" }) { attempt ->
                        AttemptCard(
                            attempt = attempt,
                            zone = zone,
                            onOpen = { nav.openReader(attempt.url, attempt.title) },
                            onEdit = { sheet = ScoreSheetRequest(url = attempt.url, title = attempt.title, attempt = attempt) },
                            onDelete = { deleting = attempt },
                        )
                    }
                }
                // Room for the floating button, so the last card's menu stays reachable.
                item(key = "bottom-space") { Spacer(Modifier.height(96.dp)) }
            }
        }
    }

    sheet?.let { request ->
        ScoreSheet(
            request = request,
            onDismiss = { sheet = null },
            onSave = { url, title, entry -> vm.save(url, title, entry, request.attempt) },
            searchTests = vm::searchTests,
        )
    }

    deleting?.let { attempt ->
        AlertDialog(
            onDismissRequest = { deleting = null },
            title = { Text("ফলাফলটা মুছে ফেলবে?") },
            text = {
                Text("«${attempt.title}» — ${ExamMath.scoreText(attempt.score, attempt.total)}। মুছলে আর ফেরত আনা যাবে না।")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        vm.delete(attempt)
                        deleting = null
                    },
                ) { Text("মুছে ফেলো", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { deleting = null }) { Text("থাক") } },
        )
    }
}

@Composable
private fun HistoryFilters(
    state: ExamHistoryUiState,
    onSubject: (PracticeSubject?) -> Unit,
    onTest: (String?) -> Unit,
) {
    Column(Modifier.padding(top = 8.dp)) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item(key = "all") {
                FilterChip(
                    selected = state.filter.subject == null,
                    onClick = { onSubject(null) },
                    label = { Text("সব বিষয়") },
                )
            }
            items(state.subjects, key = { it.name }) { subject ->
                FilterChip(
                    selected = state.filter.subject == subject,
                    onClick = { onSubject(if (state.filter.subject == subject) null else subject) },
                    label = { Text(subject.label) },
                )
            }
        }
        var menuOpen by remember { mutableStateOf(false) }
        Box(Modifier.padding(horizontal = 16.dp)) {
            FilterChip(
                selected = state.selectedTest != null,
                onClick = { menuOpen = true },
                label = {
                    Text(
                        text = state.selectedTest?.title ?: "সব টেস্ট",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.widthIn(max = 260.dp),
                    )
                },
                trailingIcon = { Icon(Icons.Filled.ArrowDropDown, contentDescription = "টেস্ট বেছে নাও") },
            )
            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                DropdownMenuItem(
                    text = { Text("সব টেস্ট") },
                    onClick = {
                        onTest(null)
                        menuOpen = false
                    },
                )
                state.tests.forEach { test ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "${test.title} (${Bn.num(test.count)})",
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.widthIn(max = 280.dp),
                            )
                        },
                        onClick = {
                            onTest(test.url)
                            menuOpen = false
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun SummaryCard(state: ExamHistoryUiState, onOpenTest: (TestOption) -> Unit) {
    val stats = state.stats ?: return
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = state.selectedTest?.title ?: state.filter.subject?.label ?: "সব ফলাফল মিলিয়ে",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.semantics { heading() },
            )
            Spacer(Modifier.height(10.dp))
            Row(Modifier.fillMaxWidth()) {
                Figure("ফলাফল", "${Bn.num(stats.count)}টি", Modifier.weight(1f))
                Figure("গড়", ExamMath.percentText(stats.average), Modifier.weight(1f))
                Figure("সেরা", ExamMath.percentText(stats.best), Modifier.weight(1f))
                Figure("শেষবার", ExamMath.percentText(stats.last), Modifier.weight(1f))
            }
            Spacer(Modifier.height(12.dp))
            if (state.series.size >= 2) {
                TrendLine(
                    series = state.series,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                )
                Spacer(Modifier.height(6.dp))
                TrendText(state.trend, state.trendDelta)
            } else {
                Text(
                    text = "আরেকটা ফলাফল জমলে এখানে উন্নতির রেখা দেখাবে।",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            state.selectedTest?.let { test ->
                Spacer(Modifier.height(8.dp))
                OutlinedButton(onClick = { onOpenTest(test) }, modifier = Modifier.heightIn(min = 48.dp)) {
                    Text("টেস্টটা আবার দাও")
                }
            }
        }
    }
}

@Composable
private fun Figure(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.clearAndSetSemantics { contentDescription = "$label: $value" }) {
        Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, maxLines = 1)
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
        )
    }
}

@Composable
private fun TrendText(trend: Trend?, delta: Double?) {
    if (trend == null || delta == null) return
    val points = Bn.num(abs(delta).roundToInt())
    val (icon, color, text) = when (trend) {
        Trend.UP -> Triple(
            Icons.AutoMirrored.Filled.TrendingUp,
            PoralekhaTheme.brand.success,
            "আগের চেয়ে গড়ে $points পয়েন্ট বেড়েছে। চালিয়ে যাও!",
        )
        Trend.DOWN -> Triple(
            Icons.AutoMirrored.Filled.TrendingDown,
            PoralekhaTheme.brand.warning,
            "আগের চেয়ে গড়ে $points পয়েন্ট কমেছে। ভুলগুলো আরেকবার দেখে নাও।",
        )
        Trend.FLAT -> Triple(
            Icons.AutoMirrored.Filled.TrendingFlat,
            MaterialTheme.colorScheme.onSurfaceVariant,
            "নম্বর মোটামুটি একই জায়গায় আছে।",
        )
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(6.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, color = color)
    }
}

@Composable
private fun DayHeader(day: Long, today: Long) {
    Text(
        text = dayTitle(day, today),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 4.dp)
            .semantics { heading() },
    )
}

/** "আজ · বৃহস্পতিবার, ২৪ ডিসেম্বর", "গতকাল · …", otherwise the date (with the year when it differs). */
internal fun dayTitle(day: Long, today: Long): String {
    val date = if (Days.ymd(day).year == Days.ymd(today).year) Bn.dateWithWeekday(day) else "${Bn.weekday(day)}, ${Bn.date(day)}"
    return when (day - today) {
        0L, -1L, 1L -> "${Bn.relativeDay(day, today)} · $date"
        else -> date
    }
}

@Composable
private fun AttemptCard(
    attempt: ExamAttemptEntity,
    zone: TimeZone,
    onOpen: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    val percent = ExamMath.percent(attempt)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(Modifier.padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp)) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = attempt.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    ScorePill(percent)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "${ExamMath.scoreText(attempt.score, attempt.total)} নম্বর",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                val details = attemptDetails(attempt, zone)
                if (details.isNotEmpty()) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = details,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (attempt.note.isNotBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = attempt.note,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            var menuOpen by remember { mutableStateOf(false) }
            Box {
                IconButton(onClick = { menuOpen = true }) {
                    Icon(Icons.Filled.MoreVert, contentDescription = "এই ফলাফলের আরও কাজ")
                }
                DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                    DropdownMenuItem(
                        text = { Text("টেস্টটা খোলো") },
                        onClick = {
                            menuOpen = false
                            onOpen()
                        },
                    )
                    DropdownMenuItem(
                        text = { Text("ঠিক করো") },
                        onClick = {
                            menuOpen = false
                            onEdit()
                        },
                    )
                    DropdownMenuItem(
                        text = { Text("মুছে ফেলো", color = MaterialTheme.colorScheme.error) },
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

/** "সকাল ১০:৩০ · সঠিক ৭০ · ভুল ২০ · বাদ ১০ · ৪৫ মি" */
internal fun attemptDetails(attempt: ExamAttemptEntity, zone: TimeZone): String {
    val minuteOfDay = Math.floorMod(attempt.takenAt + zone.getOffset(attempt.takenAt), Days.MILLIS_PER_DAY) / 60_000L
    return listOfNotNull(
        Bn.timeOfDay((minuteOfDay / 60).toInt(), (minuteOfDay % 60).toInt()),
        attempt.correct?.let { "সঠিক ${Bn.num(it)}" },
        attempt.wrong?.let { "ভুল ${Bn.num(it)}" },
        attempt.skipped?.let { "বাদ ${Bn.num(it)}" },
        attempt.durationSeconds.takeIf { it > 0 }?.let { Bn.duration(it) },
    ).joinToString(" · ")
}
