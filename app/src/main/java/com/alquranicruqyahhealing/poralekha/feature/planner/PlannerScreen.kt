package com.alquranicruqyahhealing.poralekha.feature.planner

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.NotificationsOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationChannels
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.feature.timer.NotificationPermission
import com.alquranicruqyahhealing.poralekha.feature.timer.NotificationRationaleDialog
import com.alquranicruqyahhealing.poralekha.feature.timer.TimerNotifier
import com.alquranicruqyahhealing.poralekha.feature.timer.rememberNotificationPermissionRequest
import kotlinx.coroutines.launch

private enum class PlannerPane { MAIN, PAGE_PICKER, AUTO_PLAN }

/** Daily study plan: tasks per day, daily goal, exam countdown, auto plan and the daily reminder. */
@Composable
fun PlannerScreen() {
    val navigator = LocalAppNavigator.current
    val context = LocalContext.current
    val vm = appViewModel { c ->
        PlannerViewModel(c.database.plannerDao(), c.settings, c.studyRepository, c.catalogRepository, c.reminderScheduler, c.clock)
    }
    val ui by vm.ui.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var pane by rememberSaveable { mutableStateOf(PlannerPane.MAIN) }

    var showAdd by rememberSaveable { mutableStateOf(false) }
    var renamingId by rememberSaveable { mutableStateOf<Long?>(null) }
    var movingId by rememberSaveable { mutableStateOf<Long?>(null) }
    var showExam by rememberSaveable { mutableStateOf(false) }
    var showGoal by rememberSaveable { mutableStateOf(false) }
    var showTime by rememberSaveable { mutableStateOf(false) }
    var showRationale by rememberSaveable { mutableStateOf(false) }
    var canNotify by remember { mutableStateOf(true) }

    LifecycleResumeEffect(Unit) {
        vm.refreshToday()
        canNotify = TimerNotifier.canNotify(context, NotificationChannels.REMINDER)
        onPauseOrDispose { }
    }
    LaunchedEffect(vm) {
        vm.messages.collect { message ->
            val result = snackbar.showSnackbar(
                message = message.text,
                actionLabel = if (message.undo != null) "ফিরিয়ে আনো" else null,
                duration = SnackbarDuration.Short,
            )
            if (result == SnackbarResult.ActionPerformed) message.undo?.let(vm::restore)
        }
    }

    val requestPermission = rememberNotificationPermissionRequest { granted ->
        canNotify = TimerNotifier.canNotify(context, NotificationChannels.REMINDER)
        if (granted) {
            vm.setReminderEnabled(true)
        } else {
            // Without the permission a reminder could never be shown, so it stays off. After two
            // refusals Android stops asking, hence the way into the system settings.
            scope.launch {
                val result = snackbar.showSnackbar(
                    message = "অনুমতি ছাড়া রিমাইন্ডার দেখানো যায় না, তাই চালু হয়নি।",
                    actionLabel = "সেটিংস খোলো",
                    duration = SnackbarDuration.Long,
                )
                if (result == SnackbarResult.ActionPerformed) NotificationPermission.openSettings(context)
            }
        }
    }
    val onReminderToggle: (Boolean) -> Unit = { enabled ->
        when {
            !enabled -> vm.setReminderEnabled(false)
            NotificationPermission.needsRequest(context) -> showRationale = true
            else -> vm.setReminderEnabled(true)
        }
    }

    BackHandler(enabled = pane != PlannerPane.MAIN) { pane = PlannerPane.MAIN }

    when (pane) {
        PlannerPane.PAGE_PICKER -> PagePickerPane(
            dayLabel = "${Bn.dateWithWeekday(ui.selectedDay)}-এর জন্য",
            search = vm::searchPages,
            snackbar = snackbar,
            onAdd = { pages ->
                vm.addPages(pages)
                pane = PlannerPane.MAIN
            },
            onClose = { pane = PlannerPane.MAIN },
        )

        PlannerPane.AUTO_PLAN -> AutoPlanPane(
            vm = vm,
            snackbar = snackbar,
            onClose = { pane = PlannerPane.MAIN },
        )

        PlannerPane.MAIN -> Scaffold(
            topBar = {
                GradientTopBar(
                    title = "প্ল্যানার",
                    subtitle = "আজ ${Bn.dateWithWeekday(ui.today)}",
                    onBack = { navigator.back() },
                    actions = {
                        IconButton(onClick = {
                            vm.openAutoPlan()
                            pane = PlannerPane.AUTO_PLAN
                        }) {
                            Icon(Icons.Outlined.AutoAwesome, contentDescription = "অটো প্ল্যান বানাও")
                        }
                    },
                )
            },
            floatingActionButton = {
                // A plain FAB with its own row: the label is then always part of the button's
                // semantics (TalkBack reads "কাজ যোগ করো"), which the extended FAB does not guarantee.
                FloatingActionButton(onClick = { showAdd = true }) {
                    Row(Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Add, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("কাজ যোগ করো", style = MaterialTheme.typography.labelLarge)
                    }
                }
            },
            snackbarHost = { SnackbarHost(snackbar) },
        ) { padding ->
            if (ui.loading) {
                LoadingState(Modifier.padding(padding))
            } else {
                PlannerList(
                    ui = ui,
                    canNotify = canNotify,
                    contentPadding = padding,
                    onEditExam = { showExam = true },
                    onEditGoal = { showGoal = true },
                    onSelectDay = vm::selectDay,
                    onShiftWeek = vm::shiftWeek,
                    onToday = vm::goToday,
                    onCarryOver = vm::carryOverdue,
                    onAdd = { showAdd = true },
                    onToggle = vm::setDone,
                    onOpen = { item ->
                        val url = item.task.pageUrl
                        if (url != null) navigator.openReader(url, item.task.pageTitle ?: item.task.title) else renamingId = item.task.id
                    },
                    onRename = { renamingId = it.id },
                    onReorder = vm::reorder,
                    onMoveTo = vm::moveTo,
                    onPickDay = { movingId = it.id },
                    onDelete = vm::delete,
                    onReminderToggle = onReminderToggle,
                    onReminderTime = { showTime = true },
                    onNotificationSettings = { NotificationPermission.openSettings(context) },
                )
            }
        }
    }

    if (showAdd) {
        TaskTextDialog(
            title = "নতুন কাজ",
            subtitle = Bn.dateWithWeekday(ui.selectedDay),
            initial = "",
            confirmLabel = "যোগ করো",
            onConfirm = {
                vm.addTask(it)
                showAdd = false
            },
            onDismiss = { showAdd = false },
            onPickPages = {
                showAdd = false
                pane = PlannerPane.PAGE_PICKER
            },
        )
    }
    renamingId?.let { id ->
        val task = ui.tasks.firstOrNull { it.task.id == id }?.task
        if (task == null) {
            renamingId = null
        } else {
            TaskTextDialog(
                title = "কাজ বদলাও",
                subtitle = null,
                initial = task.title,
                confirmLabel = "সেভ করো",
                onConfirm = {
                    vm.rename(task, it)
                    renamingId = null
                },
                onDismiss = { renamingId = null },
            )
        }
    }
    movingId?.let { id ->
        val task = ui.tasks.firstOrNull { it.task.id == id }?.task
        if (task == null) {
            movingId = null
        } else {
            DayPickerDialog(
                initialDay = Days.fromKey(task.date) ?: ui.selectedDay,
                minDay = null,
                onPick = {
                    vm.moveTo(task, it)
                    movingId = null
                },
                onDismiss = { movingId = null },
            )
        }
    }
    if (showExam) {
        ExamDialog(
            initialName = ui.examName,
            initialDay = ui.examDate,
            today = ui.today,
            onSave = { name, day ->
                vm.setExam(name, day)
                showExam = false
            },
            onDismiss = { showExam = false },
        )
    }
    if (showGoal) {
        GoalDialog(
            initialMinutes = ui.goalMinutes,
            onSave = {
                vm.setGoalMinutes(it)
                showGoal = false
            },
            onDismiss = { showGoal = false },
        )
    }
    if (showTime) {
        ReminderTimeDialog(
            hour = ui.reminderHour,
            minute = ui.reminderMinute,
            onPick = { hour, minute ->
                vm.setReminderTime(hour, minute)
                showTime = false
            },
            onDismiss = { showTime = false },
        )
    }
    if (showRationale) {
        NotificationRationaleDialog(
            message = "প্রতিদিন ঠিক করা সময়ে পড়তে বসার কথা মনে করিয়ে দিতে নোটিফিকেশনের অনুমতি লাগবে। অনুমতি না দিলে রিমাইন্ডার চালু হবে না; অ্যাপের বাকি সব আগের মতোই চলবে।",
            onAllow = {
                showRationale = false
                requestPermission()
            },
            onSkip = { showRationale = false },
        )
    }
}

@Composable
private fun PlannerList(
    ui: PlannerUiState,
    canNotify: Boolean,
    contentPadding: PaddingValues,
    onEditExam: () -> Unit,
    onEditGoal: () -> Unit,
    onSelectDay: (Long) -> Unit,
    onShiftWeek: (Int) -> Unit,
    onToday: () -> Unit,
    onCarryOver: () -> Unit,
    onAdd: () -> Unit,
    onToggle: (PlannerTaskEntity, Boolean) -> Unit,
    onOpen: (PlannerTaskItem) -> Unit,
    onRename: (PlannerTaskEntity) -> Unit,
    onReorder: (PlannerTaskEntity, Int) -> Unit,
    onMoveTo: (PlannerTaskEntity, Long) -> Unit,
    onPickDay: (PlannerTaskEntity) -> Unit,
    onDelete: (PlannerTaskEntity) -> Unit,
    onReminderToggle: (Boolean) -> Unit,
    onReminderTime: () -> Unit,
    onNotificationSettings: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        contentPadding = PaddingValues(top = 12.dp, bottom = 96.dp),
    ) {
        item(key = "exam") { ExamCard(ui, onEditExam, Modifier.padding(horizontal = 16.dp)) }
        item(key = "goal") { GoalCard(ui, onEditGoal, Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) }
        item(key = "week") { WeekStrip(ui, onSelectDay, onShiftWeek, onToday) }
        if (ui.overdueCount > 0) {
            item(key = "overdue") { OverdueCard(ui.overdueCount, onCarryOver, Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp)) }
        }
        item(key = "day-title") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "${Bn.relativeDay(ui.selectedDay, ui.today)} · ${Bn.dateWithWeekday(ui.selectedDay)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .weight(1f)
                        .semantics { heading() },
                )
                if (ui.tasks.isNotEmpty()) {
                    Text(
                        text = if (ui.pendingCount == 0) "সব শেষ" else "${Bn.num(ui.pendingCount)}টি বাকি",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (ui.pendingCount == 0) PoralekhaTheme.brand.success else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        if (ui.tasks.isEmpty()) {
            item(key = "empty") {
                EmptyState(
                    title = if (ui.isToday) "আজকের জন্য কোনো কাজ নেই" else "এই দিনে কোনো কাজ নেই",
                    message = "নিজে লিখে কাজ যোগ করো, বইয়ের পেজ বেছে নাও, অথবা উপরের অটো প্ল্যান বোতাম দিয়ে পুরো অধ্যায় দিন ধরে ভাগ করে নাও।",
                    icon = Icons.Outlined.EventAvailable,
                    actionLabel = "কাজ যোগ করো",
                    onAction = onAdd,
                    modifier = Modifier.fillParentMaxWidth(),
                )
            }
        } else {
            val pending = ui.tasks.filter { !it.task.done }
            items(ui.tasks, key = { it.task.id }) { item ->
                val group = if (item.task.done) emptyList() else pending
                val index = group.indexOf(item)
                TaskRow(
                    item = item,
                    today = ui.today,
                    canMoveUp = index > 0,
                    canMoveDown = index in 0 until group.lastIndex,
                    onToggle = { onToggle(item.task, it) },
                    onOpen = { onOpen(item) },
                    onRename = { onRename(item.task) },
                    onReorder = { onReorder(item.task, it) },
                    onMoveTo = { onMoveTo(item.task, it) },
                    onPickDay = { onPickDay(item.task) },
                    onDelete = { onDelete(item.task) },
                    modifier = Modifier.animateItem(),
                )
            }
        }
        item(key = "reminder") {
            ReminderCard(
                ui = ui,
                canNotify = canNotify,
                onToggle = onReminderToggle,
                onTime = onReminderTime,
                onNotificationSettings = onNotificationSettings,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp),
            )
        }
    }
}

@Composable
private fun ExamCard(ui: PlannerUiState, onEdit: () -> Unit, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    Card(
        onClick = onEdit,
        colors = CardDefaults.cardColors(containerColor = scheme.primaryContainer, contentColor = scheme.onPrimaryContainer),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.Event, contentDescription = null)
            Spacer(Modifier.width(12.dp))
            val examDate = ui.examDate
            if (examDate == null) {
                Column(Modifier.weight(1f)) {
                    Text("পরীক্ষা কবে?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text("তারিখ দিলে এখানে কাউন্টডাউন দেখাবে", style = MaterialTheme.typography.bodyMedium)
                }
                Text("ঠিক করো", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            } else {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = ui.examName.ifBlank { "পরীক্ষা" },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(Bn.dateWithWeekday(examDate) + " " + Bn.num(Days.ymd(examDate).year), style = MaterialTheme.typography.bodyMedium)
                }
                Text(
                    text = Bn.daysLeft(examDate, ui.today),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Outlined.Edit, contentDescription = "পরীক্ষার তারিখ বদলাও", modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
private fun GoalCard(ui: PlannerUiState, onEdit: () -> Unit, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    val goalSeconds = ui.goalMinutes * 60L
    val met = ui.todaySeconds >= goalSeconds
    val status = when {
        met -> "আজকের লক্ষ্য পূরণ হয়েছে!"
        ui.todaySeconds <= 0L -> "আজ এখনো পড়া শুরু হয়নি"
        else -> "আর ${Bn.duration(goalSeconds - ui.todaySeconds)} পড়লেই লক্ষ্য পূরণ"
    }
    Card(
        onClick = onEdit,
        colors = CardDefaults.cardColors(containerColor = scheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Flag, contentDescription = null, tint = scheme.primary)
                Spacer(Modifier.width(12.dp))
                Text("আজকের লক্ষ্য", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                Text(
                    text = "${Bn.duration(ui.todaySeconds)} / ${Bn.duration(goalSeconds)}",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (met) PoralekhaTheme.brand.success else scheme.onSurface,
                )
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Outlined.Edit, contentDescription = "দিনের লক্ষ্য বদলাও", modifier = Modifier.size(20.dp), tint = scheme.onSurfaceVariant)
            }
            Spacer(Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { ui.goalFraction },
                color = if (met) PoralekhaTheme.brand.success else scheme.primary,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clearAndSetSemantics { },
            )
            Spacer(Modifier.height(8.dp))
            Text(status, style = MaterialTheme.typography.bodyMedium, color = scheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun WeekStrip(ui: PlannerUiState, onSelect: (Long) -> Unit, onShiftWeek: (Int) -> Unit, onToday: () -> Unit) {
    val selected = Days.ymd(ui.selectedDay)
    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(start = 16.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "${Bn.MONTHS[selected.month - 1]} ${Bn.num(selected.year)}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f),
            )
            if (!ui.isToday) TextButton(onClick = onToday) { Text("আজ") }
            IconButton(onClick = { onShiftWeek(-1) }) {
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "আগের সপ্তাহ")
            }
            IconButton(onClick = { onShiftWeek(1) }) {
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "পরের সপ্তাহ")
            }
        }
        Row(Modifier.padding(horizontal = 12.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            for (cell in ui.week) {
                DayCell(
                    cell = cell,
                    selected = cell.day == ui.selectedDay,
                    isToday = cell.day == ui.today,
                    onClick = { onSelect(cell.day) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun DayCell(cell: PlannerDayCell, selected: Boolean, isToday: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(12.dp)
    val content = if (selected) scheme.onPrimary else scheme.onSurface
    val dot = when {
        cell.total == 0 -> Color.Transparent
        cell.pending == 0 -> if (selected) scheme.onPrimary else PoralekhaTheme.brand.success
        else -> if (selected) scheme.onPrimary else PoralekhaTheme.brand.warning
    }
    val summary = when {
        cell.total == 0 -> "কোনো কাজ নেই"
        cell.pending == 0 -> "সব কাজ শেষ"
        else -> "${Bn.num(cell.pending)}টি কাজ বাকি"
    }
    Column(
        modifier = modifier
            .clip(shape)
            .background(if (selected) scheme.primary else Color.Transparent)
            .then(if (isToday && !selected) Modifier.border(1.5.dp, scheme.primary, shape) else Modifier)
            .selectable(selected = selected, role = Role.Tab, onClick = onClick)
            .heightIn(min = 64.dp)
            .padding(vertical = 8.dp)
            .clearAndSetSemantics {
                contentDescription = "${Bn.dateWithWeekday(cell.day)}${if (isToday) ", আজ" else ""}, $summary"
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(Bn.weekdayShort(cell.day), style = MaterialTheme.typography.labelSmall, color = content.copy(alpha = 0.8f), maxLines = 1)
        Text(
            text = Bn.num(Days.ymd(cell.day).day),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = if (isToday || selected) FontWeight.Bold else FontWeight.Normal,
            color = content,
        )
        Spacer(Modifier.height(2.dp))
        Box(
            Modifier
                .size(6.dp)
                .background(dot, CircleShape),
        )
    }
}

@Composable
private fun OverdueCard(count: Int, onCarryOver: () -> Unit, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    Card(colors = CardDefaults.cardColors(containerColor = scheme.surfaceContainerLow), modifier = modifier.fillMaxWidth()) {
        Row(Modifier.padding(start = 16.dp, top = 4.dp, bottom = 4.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.History, contentDescription = null, tint = PoralekhaTheme.brand.warning)
            Spacer(Modifier.width(12.dp))
            Text(
                text = "আগের দিনের ${Bn.num(count)}টি কাজ শেষ হয়নি",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f),
            )
            TextButton(onClick = onCarryOver) { Text("আজকে আনো") }
        }
    }
}

@Composable
private fun TaskRow(
    item: PlannerTaskItem,
    today: Long,
    canMoveUp: Boolean,
    canMoveDown: Boolean,
    onToggle: (Boolean) -> Unit,
    onOpen: () -> Unit,
    onRename: () -> Unit,
    onReorder: (Int) -> Unit,
    onMoveTo: (Long) -> Unit,
    onPickDay: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val task = item.task
    val scheme = MaterialTheme.colorScheme
    var menu by remember { mutableStateOf(false) }
    val hasPage = task.pageUrl != null
    val taskDay = Days.fromKey(task.date) ?: today
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClickLabel = if (hasPage) "পেজ খোলো" else "কাজ বদলাও", onClick = onOpen)
            .heightIn(min = 56.dp)
            .padding(start = 4.dp, end = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(
            checked = task.done,
            onCheckedChange = onToggle,
            modifier = Modifier.semantics {
                contentDescription = task.title
                stateDescription = if (task.done) "শেষ" else "বাকি"
            },
        )
        Column(
            Modifier
                .weight(1f)
                .padding(vertical = 8.dp),
        ) {
            Text(
                text = task.title,
                style = MaterialTheme.typography.bodyLarge,
                color = if (task.done) scheme.onSurfaceVariant else scheme.onSurface,
                textDecoration = if (task.done) TextDecoration.LineThrough else null,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
            if (hasPage) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.AutoMirrored.Outlined.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = scheme.primary,
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = item.page?.let { listOf(it.sectionTitle, it.kind).filter(String::isNotBlank).joinToString(" · ") }
                            ?.ifBlank { null } ?: "চাপ দিলে পেজ খুলবে",
                        style = MaterialTheme.typography.bodySmall,
                        color = scheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
        Box {
            IconButton(onClick = { menu = true }) {
                Icon(Icons.Filled.MoreVert, contentDescription = "আরও: ${task.title}")
            }
            DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                fun pick(action: () -> Unit) {
                    menu = false
                    action()
                }
                DropdownMenuItem(text = { Text(if (hasPage) "নাম বদলাও" else "বদলাও") }, onClick = { pick(onRename) })
                if (canMoveUp) DropdownMenuItem(text = { Text("উপরে তোলো") }, onClick = { pick { onReorder(-1) } })
                if (canMoveDown) DropdownMenuItem(text = { Text("নিচে নামাও") }, onClick = { pick { onReorder(1) } })
                if (taskDay != today) DropdownMenuItem(text = { Text("আজকে আনো") }, onClick = { pick { onMoveTo(today) } })
                DropdownMenuItem(
                    text = { Text(if (taskDay == today) "আগামীকাল সরাও" else "পরের দিনে সরাও") },
                    onClick = { pick { onMoveTo(taskDay + 1) } },
                )
                DropdownMenuItem(text = { Text("অন্য দিনে সরাও…") }, onClick = { pick(onPickDay) })
                DropdownMenuItem(text = { Text("মুছে ফেলো") }, onClick = { pick(onDelete) })
            }
        }
    }
}

@Composable
private fun ReminderCard(
    ui: PlannerUiState,
    canNotify: Boolean,
    onToggle: (Boolean) -> Unit,
    onTime: () -> Unit,
    onNotificationSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    val time = Bn.timeOfDay(ui.reminderHour, ui.reminderMinute)
    Card(
        colors = CardDefaults.cardColors(containerColor = scheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(start = 16.dp, end = 12.dp, top = 8.dp, bottom = 8.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Outlined.Notifications, contentDescription = null, tint = scheme.primary)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("প্রতিদিনের রিমাইন্ডার", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(
                        text = if (ui.reminderEnabled) "প্রতিদিন $time-এ পড়তে বসার কথা মনে করিয়ে দেবে" else "চালু করলে প্রতিদিন $time-এ মনে করিয়ে দেবে",
                        style = MaterialTheme.typography.bodyMedium,
                        color = scheme.onSurfaceVariant,
                    )
                }
                Spacer(Modifier.width(8.dp))
                Switch(
                    checked = ui.reminderEnabled,
                    onCheckedChange = onToggle,
                    modifier = Modifier.semantics { contentDescription = "প্রতিদিনের রিমাইন্ডার" },
                )
            }
            TextButton(onClick = onTime) { Text("সময় বদলাও · $time") }
            if (ui.reminderEnabled && !canNotify) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.NotificationsOff, contentDescription = null, tint = PoralekhaTheme.brand.warning)
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = "ফোনের সেটিংসে এই অ্যাপের নোটিফিকেশন বন্ধ, তাই রিমাইন্ডার দেখাবে না।",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f),
                    )
                    TextButton(onClick = onNotificationSettings) { Text("সেটিংস খোলো") }
                }
            }
        }
    }
}
