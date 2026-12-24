package com.alquranicruqyahhealing.poralekha.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.StickyNote2
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.nav.AppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.nav.TopLevelTab
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientHeader
import com.alquranicruqyahhealing.poralekha.core.ui.components.KindChip
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.components.PageCard
import com.alquranicruqyahhealing.poralekha.core.ui.components.SectionHeader
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.feature.library.SavedPage
import com.alquranicruqyahhealing.poralekha.feature.library.SectionTile
import com.alquranicruqyahhealing.poralekha.feature.library.SnackbarMessages
import com.alquranicruqyahhealing.poralekha.feature.library.StoredPageRow
import com.alquranicruqyahhealing.poralekha.feature.library.catalogUpdater

/** Tab 1: today at a glance — goal, streak, where the student left off, and every subject. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val navigator = LocalAppNavigator.current
    val viewModel = appViewModel { c ->
        HomeViewModel(
            settings = c.settings,
            catalogRepository = c.catalogRepository,
            study = c.studyRepository,
            offline = c.offlineManager,
            flashcardDao = c.database.flashcardDao(),
            plannerDao = c.database.plannerDao(),
            updater = c.catalogUpdater(),
            clock = c.clock,
        )
    }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    SnackbarMessages(viewModel.messages, snackbar)

    Scaffold(
        topBar = {
            GradientHeader(
                title = HomeLogic.greeting(state.hour, state.userName),
                subtitle = if (state.today > 0) Bn.dateWithWeekday(state.today) else null,
                actions = {
                    IconButton(onClick = { navigator.openSettings() }) {
                        Icon(Icons.Filled.Settings, contentDescription = "সেটিংস")
                    }
                },
            ) {
                Spacer(Modifier.height(12.dp))
                SearchPill(onClick = { navigator.openSearch() })
            }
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
                state.sections.isEmpty() -> ErrorState(
                    title = "বিষয়ের তালিকা পাওয়া যায়নি",
                    message = "ইন্টারনেট চালু রেখে আবার চেষ্টা করো।",
                    onRetry = viewModel::refresh,
                )
                else -> PullToRefreshBox(
                    isRefreshing = state.refreshing,
                    onRefresh = viewModel::refresh,
                    modifier = Modifier.fillMaxSize(),
                ) {
                    HomeContent(state, navigator, onRefresh = viewModel::refresh, onDismissNew = viewModel::dismissNewPages)
                }
            }
        }
    }
}

/** Looks like a search field; tapping it opens the search screen. */
@Composable
private fun SearchPill(onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = Color.White.copy(alpha = 0.18f),
        contentColor = PoralekhaTheme.brand.onGradient,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .heightIn(min = 48.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Filled.Search, contentDescription = null)
            Spacer(Modifier.width(12.dp))
            Text("বিষয়, অধ্যায় বা টেস্ট খুঁজো", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun HomeContent(
    state: HomeUiState,
    navigator: AppNavigator,
    onRefresh: () -> Unit,
    onDismissNew: () -> Unit,
) {
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp)) {
        item(key = "today") {
            TodayCard(state, onClick = { navigator.openTab(TopLevelTab.PROGRESS) })
        }
        item(key = "actions") {
            QuickActions(state.dueCards, navigator)
        }

        item(key = "recent-title") {
            SectionHeader(
                title = "যেখানে ছিলে",
                actionLabel = if (state.recent.isNotEmpty()) "সব দেখো" else null,
                onAction = { navigator.openHistory() },
            )
        }
        item(key = "recent") {
            if (state.recent.isEmpty()) {
                HintCard(
                    text = "এখনো কোনো পেজ খোলোনি। একটা বিষয় বেছে নিয়ে পড়া শুরু করো — পরে এখান থেকেই আবার ধরতে পারবে।",
                    actionLabel = "পড়া শুরু করো",
                    onAction = { navigator.openTab(TopLevelTab.LIBRARY) },
                )
            } else {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    items(state.recent, key = { it.url }) { item ->
                        ContinueCard(item, state.now, onClick = { navigator.openReader(item.url, item.title) })
                    }
                }
            }
        }

        item(key = "plan-title") {
            SectionHeader(title = "আজকের প্ল্যান", actionLabel = "প্ল্যানার", onAction = { navigator.openPlanner() })
        }
        item(key = "plan") {
            PlanPreview(state.tasks, state.pendingTasks, onOpen = { navigator.openPlanner() })
        }

        if (state.newPages.isNotEmpty()) {
            item(key = "new-title") {
                SectionHeader(
                    title = "নতুন এসেছে · ${Bn.count(state.newPages.size, "পেজ")}",
                    actionLabel = "দেখেছি",
                    onAction = onDismissNew,
                )
            }
            item(key = "new") {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    items(state.newPages, key = { it.href }) { page: CatalogPage ->
                        PageCard(page = page, onClick = { navigator.openPage(page) }, modifier = Modifier.width(280.dp))
                    }
                }
            }
        }

        if (state.bookmarks.isNotEmpty()) {
            item(key = "bookmarks-title") {
                SectionHeader(
                    title = "বুকমার্ক",
                    actionLabel = "সব দেখো (${Bn.num(state.bookmarkCount)})",
                    onAction = { navigator.openBookmarks() },
                )
            }
            item(key = "bookmarks") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                ) {
                    state.bookmarks.forEachIndexed { index, item ->
                        if (index > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        StoredPageRow(
                            title = item.title,
                            kind = item.kind,
                            type = item.type,
                            meta = item.sectionTitle,
                            onClick = { navigator.openReader(item.url, item.title) },
                            badges = item.badges,
                        )
                    }
                }
            }
        }

        item(key = "subjects-title") {
            SectionHeader(
                title = "সব বিষয় · ${Bn.num(state.sections.size)}",
                actionLabel = "তালিকা",
                onAction = { navigator.openTab(TopLevelTab.LIBRARY) },
            )
        }
        items(state.sections.chunked(2), key = { row -> "row:${row.first().id}" }) { row ->
            SubjectRow(row, state.doneBySection, onOpen = { navigator.openSection(it.id) })
        }

        item(key = "refresh") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                OutlinedButton(onClick = onRefresh, enabled = !state.refreshing) {
                    Icon(Icons.Outlined.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(if (state.refreshing) "খোঁজা হচ্ছে…" else "নতুন কনটেন্ট খোঁজো")
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    text = if (state.lastRefreshAt > 0) {
                        "সাইট থেকে শেষ মিলিয়ে দেখা: ${Bn.relativeTime(state.lastRefreshAt, state.now)} · ${Bn.count(state.pageCount, "পেজ")}"
                    } else {
                        "অ্যাপের সাথে আসা তালিকা দেখাচ্ছে · ${Bn.count(state.pageCount, "পেজ")}"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
private fun TodayCard(state: HomeUiState, onClick: () -> Unit) {
    val fraction = HomeLogic.goalFraction(state.todaySeconds, state.goalMinutes)
    val exam = HomeLogic.examLine(state.examName, state.examDate, state.today)
    val studied = Bn.duration(state.todaySeconds)
    val goal = Bn.duration(state.goalMinutes * 60L)
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(84.dp)
                    .clearAndSetSemantics { contentDescription = "আজ $studied পড়েছ, লক্ষ্য $goal" },
            ) {
                CircularProgressIndicator(
                    progress = { fraction },
                    modifier = Modifier.fillMaxSize(),
                    strokeWidth = 8.dp,
                    strokeCap = StrokeCap.Round,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    gapSize = 0.dp,
                )
                Text(
                    text = Bn.percent((fraction * 100).toInt()),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )
            }
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text = "আজ পড়েছ",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = "$studied / $goal",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = HomeLogic.goalLine(state.todaySeconds, state.goalMinutes),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(8.dp))
                InfoLine(
                    icon = Icons.Filled.LocalFireDepartment,
                    text = HomeLogic.streakLine(state.streak),
                    tint = if (state.streak.current > 0) PoralekhaTheme.brand.warning else MaterialTheme.colorScheme.outline,
                )
                if (exam != null) {
                    Spacer(Modifier.height(4.dp))
                    InfoLine(icon = Icons.Outlined.Event, text = exam, tint = MaterialTheme.colorScheme.secondary)
                }
            }
        }
    }
}

@Composable
private fun InfoLine(icon: ImageVector, text: String, tint: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(6.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun QuickActions(dueCards: Int, navigator: AppNavigator) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp, end = 8.dp, top = 12.dp),
    ) {
        QuickAction(Icons.AutoMirrored.Filled.MenuBook, "পড়ো") { navigator.openTab(TopLevelTab.LIBRARY) }
        QuickAction(Icons.Outlined.Quiz, "অনুশীলন") { navigator.openTab(TopLevelTab.PRACTICE) }
        QuickAction(
            icon = Icons.Outlined.Style,
            label = "ফ্ল্যাশকার্ড",
            badge = dueCards,
            description = if (dueCards > 0) "ফ্ল্যাশকার্ড রিভিউ, ${Bn.count(dueCards, "কার্ড")} বাকি" else "ফ্ল্যাশকার্ড রিভিউ",
        ) { navigator.openReview() }
        QuickAction(Icons.Outlined.Timer, "টাইমার") { navigator.openTimer() }
        QuickAction(Icons.AutoMirrored.Outlined.StickyNote2, "নোট") { navigator.openNotes() }
    }
}

@Composable
private fun RowScope.QuickAction(
    icon: ImageVector,
    label: String,
    badge: Int = 0,
    description: String = label,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .weight(1f)
            .clickable(onClick = onClick, role = Role.Button, onClickLabel = description)
            .clearAndSetSemantics { contentDescription = description }
            .padding(vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        BadgedBox(badge = { if (badge > 0) Badge { Text(Bn.num(badge.coerceAtMost(99)) + if (badge > 99) "+" else "") } }) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(48.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
            ) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(text = label, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
private fun ContinueCard(item: SavedPage, now: Long, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.width(232.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(
            Modifier
                .heightIn(min = 132.dp)
                .padding(12.dp),
        ) {
            KindChip(item.kind, item.type)
            Spacer(Modifier.height(6.dp))
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = listOf(item.sectionTitle, Bn.relativeTime(item.time, now)).filter { it.isNotBlank() }.joinToString(" · "),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.weight(1f))
            Spacer(Modifier.height(8.dp))
            val percent = item.badges.scrollPercent.coerceIn(0, 100)
            if (item.badges.done) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = PoralekhaTheme.brand.success,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(Modifier.width(6.dp))
                    Text("পড়া শেষ", style = MaterialTheme.typography.labelSmall)
                }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LinearProgressIndicator(
                        progress = { percent / 100f },
                        modifier = Modifier
                            .weight(1f)
                            .height(4.dp),
                        drawStopIndicator = {},
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(Bn.percent(percent), style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
private fun PlanPreview(tasks: List<PlannerTaskEntity>, pending: Int, onOpen: () -> Unit) {
    if (tasks.isEmpty()) {
        HintCard(
            text = "আজকের জন্য কোনো কাজ ঠিক করোনি। কী কী পড়বে লিখে রাখলে দিনটা গোছানো থাকে।",
            actionLabel = "প্ল্যান বানাও",
            onAction = onOpen,
        )
        return
    }
    Card(
        onClick = onOpen,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Text(
                text = if (pending == 0) "আজকের সব কাজ শেষ — সাবাশ!" else "${Bn.count(tasks.size, "কাজ")}ের মধ্যে ${Bn.num(pending)}টি বাকি",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(4.dp))
            tasks.take(HomeLogic.TASK_PREVIEW).forEach { task ->
                Row(
                    modifier = Modifier
                        .heightIn(min = 36.dp)
                        .clearAndSetSemantics {
                            contentDescription = "${task.title}, ${if (task.done) "শেষ" else "বাকি"}"
                        },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = if (task.done) Icons.Filled.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                        contentDescription = null,
                        tint = if (task.done) PoralekhaTheme.brand.success else MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = task.title,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (task.done) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            if (tasks.size > HomeLogic.TASK_PREVIEW) {
                Text(
                    text = "আরও ${Bn.count(tasks.size - HomeLogic.TASK_PREVIEW, "কাজ")} আছে",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
    }
}

@Composable
private fun HintCard(text: String, actionLabel: String, onAction: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 4.dp)) {
            Text(text = text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            TextButton(onClick = onAction, modifier = Modifier.align(Alignment.End)) { Text(actionLabel) }
        }
    }
}

@Composable
private fun SubjectRow(row: List<CatalogSection>, doneBySection: Map<String, Int>, onOpen: (CatalogSection) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        row.forEach { section ->
            SectionTile(
                section = section,
                onClick = { onOpen(section) },
                doneCount = doneBySection[section.id] ?: 0,
                modifier = Modifier.weight(1f),
            )
        }
        if (row.size == 1) Spacer(Modifier.weight(1f))
    }
}
