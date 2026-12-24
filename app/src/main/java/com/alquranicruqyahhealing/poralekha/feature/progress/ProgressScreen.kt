package com.alquranicruqyahhealing.poralekha.feature.progress

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.TopLevelTab
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientHeader
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.components.StatTile
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import kotlin.math.abs
import kotlin.math.roundToInt

/** How many sections are listed before "show all" is tapped. */
private const val SECTION_PREVIEW = 6

/**
 * Tab 5, the dashboard: study time (today, this week, in total), the daily goal, streaks, a
 * 7/30-day chart, a calendar of study days, where the time went, finished pages per section,
 * exam results and the countdown to the exam.
 */
@Composable
fun ProgressScreen() {
    val vm = appViewModel { c ->
        ProgressViewModel(c.studyRepository, c.settings, c.catalogRepository, c.database.examAttemptDao(), c.clock)
    }
    val state by vm.state.collectAsStateWithLifecycle()
    val nav = LocalAppNavigator.current

    // The date can change while the app sits in the background.
    LifecycleResumeEffect(vm) {
        vm.refreshToday()
        onPauseOrDispose { }
    }

    Scaffold(
        topBar = {
            GradientHeader(
                title = "প্রগ্রেস",
                subtitle = if (state.userName.isBlank()) "তোমার পড়ার হিসাব" else "${state.userName}, এই হলো তোমার হিসাব",
                actions = {
                    IconButton(onClick = nav::openSettings) {
                        Icon(Icons.Filled.Settings, contentDescription = "সেটিংস")
                    }
                },
            ) {
                if (!state.loading && !state.error) TodayHero(state)
            }
        },
    ) { padding ->
        when {
            state.loading -> LoadingState(Modifier.padding(padding))
            state.error -> ErrorState(
                message = "তোমার হিসাব আনা গেল না।",
                modifier = Modifier.padding(padding),
                onRetry = vm::retry,
            )
            else -> Dashboard(
                state = state,
                contentPadding = padding,
                onChartDays = vm::setChartDays,
                onShiftMonth = vm::shiftMonth,
                onOpenSection = nav::openSection,
                onOpenLibrary = { nav.openTab(TopLevelTab.LIBRARY) },
                onOpenPractice = { nav.openTab(TopLevelTab.PRACTICE) },
                onOpenExamHistory = nav::openExamHistory,
                onOpenSettings = nav::openSettings,
            )
        }
    }
}

@Composable
private fun TodayHero(state: ProgressUiState) {
    Spacer(Modifier.height(12.dp))
    Row(verticalAlignment = Alignment.CenterVertically) {
        GoalRing(percent = state.goalPercent, modifier = Modifier.size(84.dp))
        Spacer(Modifier.width(16.dp))
        Column {
            Text("আজ পড়েছ", style = MaterialTheme.typography.labelLarge)
            Text(
                text = Bn.duration(state.todaySeconds),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(text = goalLine(state.todaySeconds, state.goalMinutes), style = MaterialTheme.typography.bodyMedium)
        }
    }
}

/** "লক্ষ্য ১ ঘ · আর ১৫ মি বাকি" / "আজকের ১ ঘ লক্ষ্য পূরণ হয়েছে!" */
internal fun goalLine(todaySeconds: Long, goalMinutes: Int): String {
    if (goalMinutes <= 0) return "দৈনিক লক্ষ্য ঠিক করা নেই"
    val goal = goalMinutes * 60L
    val left = goal - todaySeconds
    return when {
        left <= 0 -> "আজকের ${Bn.duration(goal)} লক্ষ্য পূরণ হয়েছে!"
        todaySeconds <= 0 -> "আজকের লক্ষ্য ${Bn.duration(goal)}। শুরু করে দাও!"
        // Round the remainder up to a whole minute so "০ মি বাকি" never shows before the goal is met.
        else -> "লক্ষ্য ${Bn.duration(goal)} · আর ${Bn.duration(maxOf(60L, (left + 59) / 60 * 60))} বাকি"
    }
}

@Composable
private fun Dashboard(
    state: ProgressUiState,
    contentPadding: PaddingValues,
    onChartDays: (Int) -> Unit,
    onShiftMonth: (Int) -> Unit,
    onOpenSection: (String) -> Unit,
    onOpenLibrary: () -> Unit,
    onOpenPractice: () -> Unit,
    onOpenExamHistory: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    var showAllSections by rememberSaveable { mutableStateOf(false) }
    val sections = if (showAllSections) state.sections else state.sections.take(SECTION_PREVIEW)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "top-space") { Spacer(Modifier.height(4.dp)) }
        item(key = "totals") {
            Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatTile("এই সপ্তাহে", Bn.duration(state.weekSeconds), Modifier.weight(1f), icon = Icons.Filled.DateRange)
                StatTile("সব মিলিয়ে", Bn.duration(state.totalSeconds), Modifier.weight(1f), icon = Icons.Filled.Schedule)
            }
        }
        item(key = "streak") {
            Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatTile(
                    label = "টানা পড়ছ",
                    value = "${Bn.num(state.streak.current)} দিন",
                    modifier = Modifier.weight(1f),
                    icon = Icons.Filled.LocalFireDepartment,
                )
                StatTile(
                    label = "সেরা ধারা",
                    value = "${Bn.num(state.streak.longest)} দিন",
                    modifier = Modifier.weight(1f),
                    icon = Icons.Filled.EmojiEvents,
                )
            }
        }
        item(key = "exam-day") { ExamDayCard(state, onOpenSettings) }
        item(key = "chart") { ChartCard(state, onChartDays) }
        item(key = "calendar") { CalendarCard(state, onShiftMonth) }
        item(key = "sources") { SourcesCard(state) }
        item(key = "exams") { ExamsCard(state.exams, onOpenExamHistory, onOpenPractice) }

        item(key = "sections-header") {
            Column(Modifier.padding(horizontal = 16.dp)) {
                Text(
                    text = "কোন অংশের কতটা শেষ",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.semantics { heading() },
                )
                Text(
                    text = if (state.donePages > 0) {
                        "মোট ${Bn.num(state.donePages)}টি পেজ শেষ হিসেবে দাগিয়েছ"
                    } else {
                        "কোনো পেজ পড়া শেষ হলে সেটা «শেষ» দাগিয়ে রাখো, এখানে হিসাব জমবে।"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (state.donePages == 0) {
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(onClick = onOpenLibrary, modifier = Modifier.heightIn(min = 48.dp)) {
                        Text("পড়া শুরু করো")
                    }
                }
            }
        }
        items(sections, key = { "section:${it.sectionId}" }) { section ->
            SectionProgressRow(section, onClick = { onOpenSection(section.sectionId) })
        }
        if (state.sections.size > SECTION_PREVIEW) {
            item(key = "sections-toggle") {
                TextButton(
                    onClick = { showAllSections = !showAllSections },
                    modifier = Modifier
                        .padding(horizontal = 8.dp)
                        .heightIn(min = 48.dp),
                ) {
                    Text(
                        if (showAllSections) "কম দেখাও"
                        else "বাকি ${Bn.num(state.sections.size - SECTION_PREVIEW)}টি অংশ দেখাও",
                    )
                }
            }
        }
        item(key = "settings") {
            Surface(
                onClick = onOpenSettings,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            ) {
                Row(
                    modifier = Modifier
                        .heightIn(min = 56.dp)
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Filled.Settings, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("সেটিংস", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        Text(
                            text = "দৈনিক লক্ষ্য, পরীক্ষার তারিখ, রিমাইন্ডার, থিম",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        item(key = "bottom-space") { Spacer(Modifier.height(12.dp)) }
    }
}

@Composable
private fun DashboardCard(title: String, modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.semantics { heading() },
            )
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
private fun ExamDayCard(state: ProgressUiState, onOpenSettings: () -> Unit) {
    val examDay = state.examDate
    val name = state.examName.ifBlank { "পরীক্ষা" }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
        ),
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.Event, contentDescription = null, modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(12.dp))
            if (examDay == null) {
                Column(Modifier.weight(1f)) {
                    Text("পরীক্ষার তারিখ দাওনি", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                    Text("তারিখ দিলে এখানে কত দিন বাকি তা দেখাবে।", style = MaterialTheme.typography.bodySmall)
                }
                TextButton(onClick = onOpenSettings, modifier = Modifier.heightIn(min = 48.dp)) { Text("তারিখ দাও") }
            } else {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = Bn.daysLeft(examDay, state.today),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "$name · ${Bn.dateWithWeekday(examDay)}",
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
private fun ChartCard(state: ProgressUiState, onChartDays: (Int) -> Unit) {
    // The selection belongs to one range: forget it when the range (or the day) changes.
    var selected by remember(state.chartDays, state.today) { mutableStateOf<Int?>(null) }
    val options = listOf(ProgressViewModel.WEEK_CHART to "৭ দিন", ProgressViewModel.MONTH_CHART to "৩০ দিন")
    DashboardCard("প্রতিদিনের পড়া") {
        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
            options.forEachIndexed { index, (days, label) ->
                SegmentedButton(
                    selected = state.chartDays == days,
                    onClick = { onChartDays(days) },
                    shape = SegmentedButtonDefaults.itemShape(index, options.size),
                ) { Text(label) }
            }
        }
        Spacer(Modifier.height(12.dp))
        StudyBarChart(
            bars = state.bars,
            goalSeconds = state.goalMinutes * 60L,
            selected = selected,
            onSelect = { selected = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp),
        )
        Spacer(Modifier.height(4.dp))
        BarLabels(state.bars)
        Spacer(Modifier.height(8.dp))
        val picked = selected?.let(state.bars::getOrNull)
        Text(
            text = if (picked != null) {
                "${Bn.dateWithWeekday(picked.day)}: ${Bn.duration(picked.seconds)}"
            } else {
                chartSummary(state)
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/** "৭ দিনের ৩ দিন লক্ষ্য পূরণ · পড়ার দিনে গড়ে ৪৫ মি" */
internal fun chartSummary(state: ProgressUiState): String {
    if (state.bars.none { it.seconds > 0 }) return "এই ${Bn.num(state.bars.size)} দিনে এখনো পড়া হয়নি। বারে চাপ দিলে সেদিনের সময় দেখাবে।"
    val goal = if (state.goalMinutes > 0) "${Bn.num(state.bars.size)} দিনের ${Bn.num(state.goalDaysMet)} দিন লক্ষ্য পূরণ · " else ""
    return "${goal}পড়ার দিনে গড়ে ${Bn.duration(state.averageActiveSeconds)} · ড্যাশ দাগটা দৈনিক লক্ষ্য"
}

@Composable
private fun BarLabels(bars: List<DayBar>) {
    if (bars.isEmpty()) return
    val style = MaterialTheme.typography.labelSmall
    val color = MaterialTheme.colorScheme.onSurfaceVariant
    // The chart above already describes every day to screen readers.
    Row(Modifier.fillMaxWidth().clearAndSetSemantics { }) {
        if (bars.size <= 7) {
            bars.forEach { bar ->
                Text(
                    text = Bn.weekdayShort(bar.day),
                    style = style,
                    color = color,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    modifier = Modifier.weight(1f),
                )
            }
        } else {
            Text(Bn.dateShort(bars.first().day), style = style, color = color, modifier = Modifier.weight(1f))
            Text(
                text = Bn.dateShort(bars[bars.size / 2].day),
                style = style,
                color = color,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f),
            )
            Text("আজ", style = style, color = color, textAlign = TextAlign.End, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
private fun CalendarCard(state: ProgressUiState, onShiftMonth: (Int) -> Unit) {
    val grid = state.month ?: return
    var selectedDay by remember(grid.firstDay) { mutableStateOf<Long?>(null) }
    DashboardCard("পড়ার দিনগুলো") {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { onShiftMonth(-1) }) {
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "আগের মাস")
            }
            Text(
                text = "${Bn.MONTHS[grid.month - 1]} ${Bn.num(grid.year)}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f),
            )
            IconButton(onClick = { onShiftMonth(1) }, enabled = state.canGoNextMonth) {
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "পরের মাস")
            }
        }
        Row(Modifier.fillMaxWidth().clearAndSetSemantics { }) {
            ProgressMath.weekdayOrder().forEach { weekday ->
                Text(
                    text = Bn.WEEKDAYS_SHORT[weekday],
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    modifier = Modifier.weight(1f),
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        StudyHeatMap(
            grid = grid,
            seconds = state.monthSeconds,
            goalMinutes = state.goalMinutes,
            today = state.today,
            selectedDay = selectedDay,
            onSelectDay = { selectedDay = it },
        )
        Spacer(Modifier.height(8.dp))
        HeatLegend()
        Spacer(Modifier.height(6.dp))
        val picked = selectedDay
        Text(
            text = if (picked != null) {
                "${Bn.dateWithWeekday(picked)}: ${Bn.duration(state.monthSeconds[picked] ?: 0L)}"
            } else if (state.monthStudyDays == 0) {
                "এই মাসে এখনো পড়া হয়নি।"
            } else {
                "এই মাসে ${Bn.num(state.monthStudyDays)} দিন পড়েছ, মোট ${Bn.duration(state.monthTotalSeconds)}। দিনে চাপ দিলে সেদিনের সময় দেখাবে।"
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun HeatLegend() {
    val colors = heatColors()
    Row(
        modifier = Modifier.clearAndSetSemantics { contentDescription = "রং যত গাঢ়, সেদিন তত বেশি পড়েছ" },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("কম", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.width(6.dp))
        colors.forEach { color ->
            Box(
                Modifier
                    .padding(horizontal = 2.dp)
                    .size(14.dp)
                    .background(color, RoundedCornerShape(4.dp)),
            )
        }
        Spacer(Modifier.width(6.dp))
        Text("বেশি", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun SourcesCard(state: ProgressUiState) {
    DashboardCard("সময়টা কোথায় গেল") {
        if (state.totalSeconds <= 0) {
            Text(
                text = "পড়া, অনুশীলন, টাইমার বা ফ্ল্যাশকার্ডে সময় দিলে এখানে ভাগ দেখাবে।",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            return@DashboardCard
        }
        SourceSplitBar(state.sources)
        Spacer(Modifier.height(10.dp))
        state.sources.forEach { share ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp)
                    .clearAndSetSemantics {
                        contentDescription = "${share.source.label}: ${Bn.duration(share.seconds)}, ${Bn.percent(share.percent)}"
                    },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(Modifier.size(12.dp).background(sourceColor(share.source), CircleShape))
                Spacer(Modifier.width(10.dp))
                Text(share.source.label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                Text(
                    text = Bn.duration(share.seconds),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = Bn.percent(share.percent),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.End,
                    modifier = Modifier.width(52.dp),
                )
            }
        }
    }
}

@Composable
private fun ExamsCard(exams: ExamSummary, onOpenExamHistory: () -> Unit, onOpenPractice: () -> Unit) {
    DashboardCard("পরীক্ষার ফলাফল") {
        val average = exams.averagePercent
        if (exams.count == 0 || average == null) {
            Text(
                text = "এখনো কোনো টেস্টের ফলাফল নেই। একটা টেস্ট দিলে এখানে গড় নম্বর আর উন্নতির রেখা দেখাবে।",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = onOpenPractice, modifier = Modifier.heightIn(min = 48.dp)) { Text("টেস্ট দাও") }
            return@DashboardCard
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = "${Bn.num(exams.count)}টি পরীক্ষা · গড় ${Bn.percent(ProgressMath.round(average))}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = examTrendLine(exams),
                    style = MaterialTheme.typography.bodySmall,
                    color = examTrendColor(exams.delta),
                )
            }
        }
        if (exams.recentPercents.size >= 2) {
            Spacer(Modifier.height(8.dp))
            ScoreSparkline(
                percents = exams.recentPercents,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(96.dp),
            )
        }
        Spacer(Modifier.height(8.dp))
        TextButton(onClick = onOpenExamHistory, modifier = Modifier.heightIn(min = 48.dp)) { Text("সব ফলাফল দেখো") }
    }
}

/** One line about where recent scores are heading. */
internal fun examTrendLine(exams: ExamSummary): String {
    val delta = exams.delta ?: return "আরেকটা পরীক্ষা দিলে উন্নতির রেখা দেখাবে।"
    val points = Bn.num(abs(delta).roundToInt())
    return when {
        delta > 1.0 -> "শেষের পরীক্ষাগুলোয় গড়ে $points পয়েন্ট বেড়েছে"
        delta < -1.0 -> "শেষের পরীক্ষাগুলোয় গড়ে $points পয়েন্ট কমেছে"
        else -> "নম্বর মোটামুটি একই জায়গায় আছে"
    }
}

@Composable
private fun examTrendColor(delta: Double?): Color = when {
    delta == null -> MaterialTheme.colorScheme.onSurfaceVariant
    delta > 1.0 -> PoralekhaTheme.brand.success
    delta < -1.0 -> PoralekhaTheme.brand.warning
    else -> MaterialTheme.colorScheme.onSurfaceVariant
}

@Composable
private fun SectionProgressRow(section: SectionProgress, onClick: () -> Unit) {
    Surface(onClick = onClick, color = Color.Transparent, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .heightIn(min = 56.dp)
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .clearAndSetSemantics {
                    contentDescription = "${section.title}: ${Bn.num(section.total)}টির মধ্যে ${Bn.num(section.done)}টি পেজ শেষ"
                },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = section.emoji.ifBlank { "📄" },
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.width(40.dp),
            )
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = section.title,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = Bn.fraction(section.done, section.total),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Spacer(Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { section.fraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                    drawStopIndicator = {},
                )
            }
        }
    }
}
