package com.alquranicruqyahhealing.poralekha.feature.settings

import android.os.SystemClock
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Backup
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.DeleteForever
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.DownloadDone
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.NotificationsOff
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Sync
import androidx.compose.material.icons.outlined.Wifi
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.BuildConfig
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.notify.NotificationChannels
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

private enum class SettingsDialog { NONE, NAME, EXAM, EXAM_DATE, REMINDER_TIME, CLEAR_DOWNLOADS, CLEAR_HISTORY, RESET, RESET_FINAL }

/** Everything the student can tune, in groups: profile, look, study, reminders, timer, downloads, content, data. */
@Composable
fun SettingsScreen() {
    val navigator = LocalAppNavigator.current
    val context = LocalContext.current
    val viewModel = appViewModel { c ->
        SettingsViewModel(
            settings = c.settings,
            studyRepository = c.studyRepository,
            offlineManager = c.offlineManager,
            catalogRefresher = c.catalogRefresher,
            catalogPages = c.catalogRepository.catalog.map { it.pageCount },
            clock = c.clock,
            rescheduleReminder = { c.reminderScheduler.schedule() },
            wipeEverything = { c.resetAllData() },
        )
    }
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var dialog by rememberSaveable { mutableStateOf(SettingsDialog.NONE) }

    LaunchedEffect(viewModel) { viewModel.messages.collect { snackbar.showSnackbar(it) } }

    // Notification access can change while the app is in the background (system settings).
    var notifications by remember { mutableStateOf(NotificationAccess.state(context, NotificationChannels.REMINDER)) }
    LifecycleResumeEffect(Unit) {
        notifications = NotificationAccess.state(context, NotificationChannels.REMINDER)
        onPauseOrDispose {}
    }
    var askedAt by remember { mutableLongStateOf(0L) }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        notifications = NotificationAccess.state(context, NotificationChannels.REMINDER)
        if (!granted) {
            // Android answers at once, without a dialog, when the permission was refused for good:
            // then only the system settings can switch it on.
            val activity = context.findActivity()
            val answeredSilently = SystemClock.elapsedRealtime() - askedAt < 500
            val canAskAgain = activity != null &&
                ActivityCompat.shouldShowRequestPermissionRationale(activity, NotificationAccess.PERMISSION)
            if (answeredSilently && !canAskAgain) {
                NotificationAccess.openSystemSettings(context, NotificationChannels.REMINDER, notifications)
            } else {
                scope.launch { snackbar.showSnackbar("অনুমতি ছাড়া রিমাইন্ডারের নোটিফিকেশন দেখানো যাবে না") }
            }
        }
    }
    val fixNotifications: () -> Unit = {
        if (notifications == NotificationState.PERMISSION_NEEDED) {
            askedAt = SystemClock.elapsedRealtime()
            permissionLauncher.launch(NotificationAccess.PERMISSION)
        } else if (!NotificationAccess.openSystemSettings(context, NotificationChannels.REMINDER, notifications)) {
            scope.launch { snackbar.showSnackbar("ফোনের সেটিংস থেকে পড়ালেখার নোটিফিকেশন চালু করো") }
        }
    }

    Scaffold(
        topBar = { GradientTopBar(title = "সেটিংস", onBack = { navigator.back() }) },
        snackbarHost = { SnackbarHost(snackbar) },
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { padding ->
        if (!state.loaded) {
            LoadingState(Modifier.padding(padding))
            return@Scaffold
        }
        val settings = state.settings
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                Modifier
                    .widthIn(max = 640.dp)
                    .padding(bottom = 24.dp),
            ) {
                ProfileGroup(settings, state.today, onOpen = { dialog = it }, onClearDate = { viewModel.setExamDate(null) })
                AppearanceGroup(settings, viewModel::setThemeMode, viewModel::setReaderTextZoom)
                StudyGroup(settings, viewModel::stepDailyGoal, viewModel::setKeepScreenOn)
                ReminderGroup(
                    settings = settings,
                    notifications = notifications,
                    onToggle = { on ->
                        viewModel.setReminderEnabled(on)
                        if (on && notifications == NotificationState.PERMISSION_NEEDED) fixNotifications()
                    },
                    onPickTime = { dialog = SettingsDialog.REMINDER_TIME },
                    onFix = fixNotifications,
                )
                TimerGroup(settings, viewModel)
                DownloadsGroup(
                    state = state,
                    onWifiOnly = viewModel::setWifiOnlyDownloads,
                    onOpenDownloads = { navigator.openDownloads() },
                    onClear = { dialog = SettingsDialog.CLEAR_DOWNLOADS },
                )
                ContentGroup(state, onRefresh = viewModel::refreshCatalog)
                SettingsGroup("তোমার ডেটা") {
                    SettingsRow(
                        title = "ব্যাকআপ ও রিস্টোর",
                        summary = "সব ডেটা একটা ফাইলে রাখো, বা ফাইল থেকে ফিরিয়ে আনো",
                        icon = Icons.Outlined.Backup,
                        onClick = { navigator.openBackup() },
                        trailing = { Chevron() },
                    )
                    SettingsRow(
                        title = "পড়ার ইতিহাস মুছে ফেলো",
                        summary = "কোন পেজ কখন খুলেছ সেই তালিকা; শেষ করা পেজ আর পড়ার সময় থাকবে",
                        icon = Icons.Outlined.History,
                        enabled = !state.working,
                        onClick = { dialog = SettingsDialog.CLEAR_HISTORY },
                    )
                    SettingsRow(
                        title = "সব ডেটা রিসেট করো",
                        summary = "অ্যাপ একদম নতুনের মতো হয়ে যাবে",
                        icon = Icons.Outlined.RestartAlt,
                        enabled = !state.working,
                        onClick = { dialog = SettingsDialog.RESET },
                    )
                }
                SettingsGroup("ক্লাউড সিঙ্ক") {
                    Row(Modifier.padding(start = 16.dp, top = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.CloudOff, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.width(12.dp))
                        Text("অ্যাপে এখনো নেই", style = MaterialTheme.typography.titleSmall)
                    }
                    SettingsNote(
                        "ওয়েবসাইটের «☁ লগইন» দিয়ে গুগল অ্যাকাউন্টে যে সিঙ্ক হয়, সেটা অ্যাপের ভেতরে এখনো কাজ করে না — " +
                            "গুগল অ্যাপের ভেতরের ব্রাউজারে লগইন করতে দেয় না। তাই তোমার অগ্রগতি শুধু এই ফোনেই থাকে। " +
                            "অন্য ফোনে নিতে চাইলে বা হারানোর ভয় থাকলে উপরের «ব্যাকআপ ও রিস্টোর» ব্যবহার করো।",
                    )
                }
                SettingsGroup("অ্যাপ") {
                    SettingsRow(
                        title = "অ্যাপ সম্পর্কে",
                        summary = "ভার্সন ${Bn.digits(BuildConfig.VERSION_NAME)} · কৃতজ্ঞতা, গোপনীয়তা, লাইসেন্স",
                        icon = Icons.Outlined.Info,
                        onClick = { navigator.openAbout() },
                        trailing = { Chevron() },
                    )
                }
            }
        }
    }

    val close = { dialog = SettingsDialog.NONE }
    when (dialog) {
        SettingsDialog.NONE -> Unit
        SettingsDialog.NAME -> TextEntryDialog(
            title = "তোমার নাম",
            label = "নাম (না দিলেও চলবে)",
            initial = state.settings.userName,
            maxLength = SettingsOptions.MAX_NAME_LENGTH,
            onConfirm = { viewModel.setUserName(it); close() },
            onDismiss = close,
        )
        SettingsDialog.EXAM -> ExamPickerDialog(
            initial = state.settings.examName,
            onConfirm = { viewModel.setExamName(it); close() },
            onDismiss = close,
        )
        SettingsDialog.EXAM_DATE -> ExamDateDialog(
            initialDay = state.settings.examDate,
            today = state.today,
            onConfirm = { viewModel.setExamDate(it); close() },
            onDismiss = close,
        )
        SettingsDialog.REMINDER_TIME -> ReminderTimeDialog(
            hour = state.settings.reminderHour,
            minute = state.settings.reminderMinute,
            onConfirm = { hour, minute -> viewModel.setReminderTime(hour, minute); close() },
            onDismiss = close,
        )
        SettingsDialog.CLEAR_DOWNLOADS -> ConfirmDialog(
            title = "সব ডাউনলোড মুছবে?",
            text = "অফলাইনে পড়ার জন্য সেভ করা ${Bn.count(state.downloadCount, "পেজ")} (${Bn.bytes(state.downloadBytes)}) ফোন থেকে " +
                "মুছে যাবে। ইন্টারনেট থাকলে পেজগুলো আগের মতোই খোলা যাবে, চাইলে আবার সেভ করতে পারবে।",
            confirmLabel = "মুছে ফেলো",
            destructive = true,
            onConfirm = { viewModel.clearDownloads(); close() },
            onDismiss = close,
        )
        SettingsDialog.CLEAR_HISTORY -> ConfirmDialog(
            title = "পড়ার ইতিহাস মুছবে?",
            text = "সম্প্রতি খোলা পেজের তালিকা খালি হয়ে যাবে। বুকমার্ক, শেষ করা পেজ, পড়ার সময় আর স্ট্রিক যেমন আছে তেমনই থাকবে।",
            confirmLabel = "মুছে ফেলো",
            destructive = true,
            onConfirm = { viewModel.clearHistory(); close() },
            onDismiss = close,
        )
        SettingsDialog.RESET -> ConfirmDialog(
            title = "সব ডেটা রিসেট করবে?",
            text = "বুকমার্ক, পড়ার অগ্রগতি ও সময়, স্ট্রিক, পরীক্ষার ফলাফল, নোট, ফ্ল্যাশকার্ড, পরিকল্পনা, অফলাইনে সেভ করা পেজ, " +
                "পেজের ভেতরে দাগানো উত্তর আর সব সেটিংস মুছে যাবে। রাখতে চাইলে আগে ব্যাকআপ নিয়ে নাও।",
            confirmLabel = "এগিয়ে যাও",
            destructive = true,
            onConfirm = { dialog = SettingsDialog.RESET_FINAL },
            onDismiss = close,
        )
        SettingsDialog.RESET_FINAL -> ResetFinalDialog(
            onConfirm = { viewModel.resetEverything(); close() },
            onBackup = { close(); navigator.openBackup() },
            onDismiss = close,
        )
    }
}

@Composable
private fun Chevron() {
    Icon(
        imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@Composable
private fun ProfileGroup(settings: AppSettings, today: Long, onOpen: (SettingsDialog) -> Unit, onClearDate: () -> Unit) {
    SettingsGroup("তোমার কথা") {
        SettingsRow(
            title = "নাম",
            summary = settings.userName.ifBlank { "দেওয়া হয়নি" },
            icon = Icons.Outlined.Person,
            onClick = { onOpen(SettingsDialog.NAME) },
        )
        SettingsRow(
            title = "কোন পরীক্ষার প্রস্তুতি",
            summary = settings.examName.ifBlank { "ঠিক করা হয়নি" },
            icon = Icons.Outlined.School,
            onClick = { onOpen(SettingsDialog.EXAM) },
        )
        val examDate = settings.examDate
        SettingsRow(
            title = "পরীক্ষার তারিখ",
            summary = examDate?.let { examDateSummary(it, today) } ?: "ঠিক করা হয়নি",
            icon = Icons.Outlined.Event,
            onClick = { onOpen(SettingsDialog.EXAM_DATE) },
            trailing = if (examDate == null) {
                null
            } else {
                { IconButton(onClick = onClearDate) { Icon(Icons.Outlined.Close, contentDescription = "পরীক্ষার তারিখ মুছে ফেলো") } }
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppearanceGroup(settings: AppSettings, onTheme: (ThemeMode) -> Unit, onZoom: (Int) -> Unit) {
    SettingsGroup("চেহারা") {
        Column(Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.LightMode, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(16.dp))
                Text("থিম", style = MaterialTheme.typography.bodyLarge)
            }
            Spacer(Modifier.height(8.dp))
            val modes = listOf(ThemeMode.AUTO to "ফোনের মতো", ThemeMode.LIGHT to "লাইট", ThemeMode.DARK to "ডার্ক")
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                modes.forEachIndexed { index, (mode, label) ->
                    SegmentedButton(
                        selected = settings.themeMode == mode,
                        onClick = { onTheme(mode) },
                        shape = SegmentedButtonDefaults.itemShape(index, modes.size),
                        modifier = Modifier.heightIn(min = 48.dp),
                    ) { Text(label, maxLines = 1) }
                }
            }
        }
        HorizontalDivider(Modifier.padding(horizontal = 16.dp))
        TextSizeSetting(settings.readerTextZoom, onZoom)
    }
}

/** Slider for the reader's text zoom with a sample line that grows and shrinks as it moves. */
@Composable
private fun TextSizeSetting(stored: Int, onZoom: (Int) -> Unit) {
    var position by remember(stored) { mutableFloatStateOf(stored.toFloat()) }
    val zoom = SettingsOptions.snapTextZoom(position)
    val range = SettingsOptions.TEXT_ZOOM_RANGE
    Column(Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("পড়ার পেজের লেখার আকার", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            Text(Bn.percent(zoom), style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
        }
        Slider(
            value = position,
            onValueChange = { position = it },
            onValueChangeFinished = { onZoom(zoom) },
            valueRange = range.first.toFloat()..range.last.toFloat(),
            steps = (range.last - range.first) / SettingsOptions.TEXT_ZOOM_STEP - 1,
            modifier = Modifier.semantics {
                contentDescription = "পড়ার পেজের লেখার আকার"
                stateDescription = Bn.percent(zoom)
            },
        )
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth(),
        ) {
            val size = 15.sp * (zoom / 100f)
            Text(
                text = "কোষ হলো জীবদেহের গঠন ও কাজের একক। পড়ার পেজের লেখা এই আকারে দেখাবে।",
                fontSize = size,
                lineHeight = size * 1.5f,
                modifier = Modifier.padding(12.dp),
            )
        }
    }
}

@Composable
private fun StudyGroup(settings: AppSettings, onStepGoal: (Boolean) -> Unit, onKeepScreenOn: (Boolean) -> Unit) {
    SettingsGroup("পড়াশোনা") {
        val goal = settings.dailyGoalMinutes
        StepperRow(
            title = "প্রতিদিনের লক্ষ্য",
            valueText = Bn.duration(goal * 60L),
            icon = Icons.Outlined.Flag,
            onDown = { onStepGoal(false) },
            onUp = { onStepGoal(true) },
            canGoDown = SettingsOptions.DAILY_GOAL.canGoDown(goal),
            canGoUp = SettingsOptions.DAILY_GOAL.canGoUp(goal),
        )
        SwitchRow(
            title = "পড়ার সময় স্ক্রিন জ্বালিয়ে রাখো",
            summary = "পেজ খোলা থাকলে স্ক্রিন নিজে থেকে বন্ধ হবে না",
            icon = Icons.Outlined.LightMode,
            checked = settings.keepScreenOn,
            onCheckedChange = onKeepScreenOn,
        )
    }
}

@Composable
private fun ReminderGroup(
    settings: AppSettings,
    notifications: NotificationState,
    onToggle: (Boolean) -> Unit,
    onPickTime: () -> Unit,
    onFix: () -> Unit,
) {
    SettingsGroup("রিমাইন্ডার") {
        SwitchRow(
            title = "প্রতিদিন পড়তে বসার রিমাইন্ডার",
            summary = "ঠিক করা সময়ে একটা নোটিফিকেশন আসবে",
            icon = Icons.Outlined.NotificationsActive,
            checked = settings.reminderEnabled,
            onCheckedChange = onToggle,
        )
        SettingsRow(
            title = "রিমাইন্ডারের সময়",
            summary = Bn.timeOfDay(settings.reminderHour, settings.reminderMinute),
            icon = Icons.Outlined.Schedule,
            enabled = settings.reminderEnabled,
            onClick = onPickTime,
        )
        if (settings.reminderEnabled && notifications != NotificationState.READY) {
            val problem = when (notifications) {
                NotificationState.PERMISSION_NEEDED -> "নোটিফিকেশনের অনুমতি দেওয়া নেই, তাই রিমাইন্ডার দেখাবে না।"
                NotificationState.APP_BLOCKED -> "ফোনের সেটিংসে পড়ালেখার নোটিফিকেশন বন্ধ করা আছে, তাই রিমাইন্ডার দেখাবে না।"
                else -> "ফোনের সেটিংসে «পড়ার রিমাইন্ডার» নোটিফিকেশন বন্ধ করা আছে।"
            }
            Surface(
                color = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
            ) {
                Row(Modifier.padding(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.NotificationsOff, contentDescription = null)
                    Spacer(Modifier.width(12.dp))
                    Text(problem, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                    TextButton(onClick = onFix) {
                        Text(if (notifications == NotificationState.PERMISSION_NEEDED) "অনুমতি দাও" else "চালু করো")
                    }
                }
            }
        }
    }
}

@Composable
private fun TimerGroup(settings: AppSettings, viewModel: SettingsViewModel) {
    SettingsGroup("ফোকাস টাইমার") {
        StepperRow(
            title = "একটানা পড়া",
            valueText = Bn.duration(settings.timerFocusMinutes * 60L),
            onDown = { viewModel.stepTimerFocus(false) },
            onUp = { viewModel.stepTimerFocus(true) },
            canGoDown = SettingsOptions.TIMER_FOCUS.canGoDown(settings.timerFocusMinutes),
            canGoUp = SettingsOptions.TIMER_FOCUS.canGoUp(settings.timerFocusMinutes),
        )
        StepperRow(
            title = "ছোট বিরতি",
            valueText = Bn.duration(settings.timerBreakMinutes * 60L),
            onDown = { viewModel.stepTimerBreak(false) },
            onUp = { viewModel.stepTimerBreak(true) },
            canGoDown = SettingsOptions.TIMER_BREAK.canGoDown(settings.timerBreakMinutes),
            canGoUp = SettingsOptions.TIMER_BREAK.canGoUp(settings.timerBreakMinutes),
        )
        StepperRow(
            title = "লম্বা বিরতি",
            valueText = Bn.duration(settings.timerLongBreakMinutes * 60L),
            onDown = { viewModel.stepTimerLongBreak(false) },
            onUp = { viewModel.stepTimerLongBreak(true) },
            canGoDown = SettingsOptions.TIMER_LONG_BREAK.canGoDown(settings.timerLongBreakMinutes),
            canGoUp = SettingsOptions.TIMER_LONG_BREAK.canGoUp(settings.timerLongBreakMinutes),
        )
    }
}

@Composable
private fun DownloadsGroup(
    state: SettingsUiState,
    onWifiOnly: (Boolean) -> Unit,
    onOpenDownloads: () -> Unit,
    onClear: () -> Unit,
) {
    SettingsGroup("অফলাইন ডাউনলোড") {
        SwitchRow(
            title = "শুধু Wi-Fi-তে ডাউনলোড",
            summary = "মোবাইল ডেটায় পেজ সেভ হবে না",
            icon = Icons.Outlined.Wifi,
            checked = state.settings.wifiOnlyDownloads,
            onCheckedChange = onWifiOnly,
        )
        SettingsRow(
            title = "সেভ করা পেজ",
            summary = if (state.downloadCount == 0) {
                "এখনো কিছু সেভ করোনি"
            } else {
                "${Bn.count(state.downloadCount, "পেজ")} · ${Bn.bytes(state.downloadBytes)} জায়গা নিয়েছে"
            },
            icon = Icons.Outlined.DownloadDone,
            onClick = onOpenDownloads,
            trailing = { Chevron() },
        )
        SettingsRow(
            title = "সব ডাউনলোড মুছে ফেলো",
            icon = Icons.Outlined.DeleteSweep,
            enabled = state.downloadCount > 0 && !state.working,
            onClick = onClear,
        )
    }
}

@Composable
private fun ContentGroup(state: SettingsUiState, onRefresh: () -> Unit) {
    SettingsGroup("পেজের তালিকা") {
        val refreshedAt = state.settings.lastCatalogRefreshAt
        SettingsRow(
            title = Bn.count(state.catalogPages, "পেজ"),
            summary = if (refreshedAt > 0L) {
                "সাইট থেকে শেষ আপডেট: ${Bn.relativeTime(refreshedAt, state.now)}"
            } else {
                "অ্যাপের সঙ্গে আসা তালিকা চলছে; সাইট থেকে এখনো আপডেট করা হয়নি"
            },
            icon = Icons.Outlined.Sync,
        )
        val running = state.refresh == RefreshState.Running
        Row(Modifier.padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            FilledTonalButton(onClick = onRefresh, enabled = !running, modifier = Modifier.heightIn(min = 48.dp)) {
                if (running) {
                    CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
                    Spacer(Modifier.width(10.dp))
                    Text("সাইট থেকে আনা হচ্ছে…")
                } else {
                    Text("এখনই আপডেট করো")
                }
            }
        }
        when (val refresh = state.refresh) {
            is RefreshState.Done -> Text(
                text = "তালিকা আপডেট হয়েছে: এখন ${Bn.count(refresh.pageCount, "পেজ")} আছে।",
                style = MaterialTheme.typography.bodyMedium,
                color = PoralekhaTheme.brand.success,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )
            is RefreshState.Failed -> Text(
                text = refresh.reason.message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )
            else -> Unit
        }
    }
}

/** The second, deliberate step of "reset all data": a box to tick before the button works. */
@Composable
private fun ResetFinalDialog(onConfirm: () -> Unit, onBackup: () -> Unit, onDismiss: () -> Unit) {
    var understood by rememberSaveable { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Outlined.DeleteForever, contentDescription = null, tint = MaterialTheme.colorScheme.error) },
        title = { Text("শেষবার জিজ্ঞেস করছি") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text("রিসেট করলে কিছুই আর ফেরানো যাবে না, আর অ্যাপ আবার শুরুর পরিচিতি থেকে চালু হবে।")
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .toggleable(value = understood, role = Role.Checkbox, onValueChange = { understood = it }),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Checkbox(checked = understood, onCheckedChange = null)
                    Spacer(Modifier.width(12.dp))
                    Text("বুঝেছি, আমার সব ডেটা মুছে যাবে")
                }
                TextButton(onClick = onBackup) { Text("আগে ব্যাকআপ নিয়ে নিই") }
            }
        },
        confirmButton = {
            TextButton(onClick = onConfirm, enabled = understood) {
                Text("সব মুছে ফেলো", color = if (understood) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("থাক") } },
    )
}
