package com.alquranicruqyahhealing.poralekha.feature.timer

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.NotificationsOff
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.components.StatTile
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** Focus (Pomodoro) timer: focus, short break, and a long break after every fourth focus. */
@Composable
fun TimerScreen() {
    val navigator = LocalAppNavigator.current
    val context = LocalContext.current
    val vm = appViewModel { c -> TimerViewModel(TimerController.from(c), c.settings, c.catalogRepository, c.clock) }
    val ui by vm.ui.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    var showLengths by rememberSaveable { mutableStateOf(false) }
    var showSubjects by rememberSaveable { mutableStateOf(false) }
    var showRationale by rememberSaveable { mutableStateOf(false) }
    var canNotify by remember { mutableStateOf(true) }
    var exactAlerts by remember { mutableStateOf(true) }

    // While the screen is in front the timer speaks for itself: no notification, and whatever
    // ended while the app was away is settled now.
    LifecycleResumeEffect(Unit) {
        val notifier = TimerNotifier.from(context)
        notifier.screenVisible = true
        notifier.cancelNotification()
        canNotify = TimerNotifier.canNotify(context)
        exactAlerts = WakeAlarm.isExact(context)
        vm.refresh()
        onPauseOrDispose { notifier.screenVisible = false }
    }
    LaunchedEffect(vm) { vm.messages.collect { snackbar.showSnackbar(it) } }

    val requestPermission = rememberNotificationPermissionRequest { granted ->
        canNotify = granted && TimerNotifier.canNotify(context)
        vm.start()
    }
    val onStart = {
        if (ui.state.isIdle && !ui.permissionAsked && NotificationPermission.needsRequest(context)) {
            showRationale = true
        } else {
            vm.start()
        }
    }

    Scaffold(
        topBar = {
            GradientTopBar(
                title = "ফোকাস টাইমার",
                subtitle = "মন দিয়ে পড়ো, তারপর একটু বিরতি",
                onBack = { navigator.back() },
                actions = {
                    IconButton(onClick = { showLengths = true }) {
                        Icon(Icons.Outlined.Tune, contentDescription = "সময় ঠিক করো")
                    }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        if (ui.loading) {
            LoadingState(Modifier.padding(padding))
        } else {
            TimerContent(
                ui = ui,
                canNotify = canNotify,
                exactAlerts = exactAlerts,
                onStart = onStart,
                onPause = vm::pause,
                onSkip = vm::skip,
                onReset = vm::reset,
                onSelectPhase = vm::select,
                onPickSubject = { showSubjects = true },
                onOpenNotificationSettings = { NotificationPermission.openSettings(context) },
                modifier = Modifier.padding(padding),
            )
        }
    }

    if (showLengths) {
        LengthsDialog(
            config = ui.config,
            running = !ui.state.isIdle,
            onFocus = vm::setFocusMinutes,
            onBreak = vm::setBreakMinutes,
            onLongBreak = vm::setLongBreakMinutes,
            onDismiss = { showLengths = false },
        )
    }
    if (showSubjects) {
        SubjectDialog(
            subjects = ui.subjects,
            loaded = ui.subjectsLoaded,
            selectedId = ui.state.labelSectionId,
            onSelect = {
                vm.setSubject(it)
                showSubjects = false
            },
            onDismiss = { showSubjects = false },
        )
    }
    if (showRationale) {
        NotificationRationaleDialog(
            message = "টাইমার শেষ হলে — অ্যাপ বন্ধ থাকলেও — তোমাকে জানাতে নোটিফিকেশনের অনুমতি লাগবে। অনুমতি না দিলেও টাইমার ঠিকই চলবে।",
            onAllow = {
                showRationale = false
                vm.markPermissionAsked()
                requestPermission()
            },
            onSkip = {
                showRationale = false
                vm.markPermissionAsked()
                vm.start()
            },
        )
    }
}

@Composable
private fun TimerContent(
    ui: TimerUiState,
    canNotify: Boolean,
    exactAlerts: Boolean,
    onStart: () -> Unit,
    onPause: () -> Unit,
    onSkip: () -> Unit,
    onReset: () -> Unit,
    onSelectPhase: (TimerPhase) -> Unit,
    onPickSubject: () -> Unit,
    onOpenNotificationSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state = ui.state
    val scheme = MaterialTheme.colorScheme
    val ringColor = if (state.phase.isBreak) scheme.tertiary else scheme.primary
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
    // The ring shrinks on short screens (small phones, landscape) so the buttons stay in view.
    val ringSize = minOf(300.dp, maxWidth * 0.82f, maxOf(160.dp, maxHeight * 0.42f))
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (phase in TimerPhase.entries) {
                FilterChip(
                    selected = state.phase == phase,
                    onClick = { onSelectPhase(phase) },
                    enabled = state.isIdle || state.phase == phase,
                    label = { Text(phase.label) },
                )
            }
        }
        Spacer(Modifier.height(16.dp))

        val timeText = Bn.clock(ui.remainingSeconds)
        val statusText = when (state.status) {
            TimerStatus.RUNNING -> if (state.phase.isBreak) "বিরতি চলছে" else "ফোকাস চলছে"
            TimerStatus.PAUSED -> "থেমে আছে"
            TimerStatus.IDLE -> "শুরু করতে প্রস্তুত"
        }
        CountdownRing(
            fraction = ui.fraction,
            color = ringColor,
            modifier = Modifier
                .size(ringSize)
                .clearAndSetSemantics {
                    contentDescription = "${state.phase.label}, $statusText, বাকি ${Bn.durationLong(ui.remainingSeconds)}"
                },
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = timeText,
                    style = (if (ringSize < 220.dp) MaterialTheme.typography.displaySmall else MaterialTheme.typography.displayLarge)
                        .copy(fontFeatureSettings = "tnum"),
                    fontWeight = FontWeight.Bold,
                    color = scheme.onBackground,
                    maxLines = 1,
                )
                Text(
                    text = statusText,
                    style = if (ringSize < 220.dp) MaterialTheme.typography.bodyMedium else MaterialTheme.typography.titleMedium,
                    color = scheme.onSurfaceVariant,
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        CycleDots(done = state.focusesInCycle, total = ui.config.focusesPerCycle, inLongBreak = state.phase == TimerPhase.LONG_BREAK)
        Spacer(Modifier.height(16.dp))

        // The middle button takes what the two round ones leave, so all three fit a 320dp screen.
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            FilledTonalIconButton(onClick = onReset, enabled = !state.isIdle, modifier = Modifier.size(56.dp)) {
                Icon(Icons.Filled.Replay, contentDescription = "আবার শুরু থেকে")
            }
            Button(
                onClick = if (state.isRunning) onPause else onStart,
                modifier = Modifier
                    .weight(1f, fill = false)
                    .heightIn(min = 56.dp)
                    .widthIn(min = 132.dp),
            ) {
                Icon(if (state.isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(
                    text = when (state.status) {
                        TimerStatus.RUNNING -> "থামাও"
                        TimerStatus.PAUSED -> "আবার চালাও"
                        TimerStatus.IDLE -> "শুরু করো"
                    },
                    style = MaterialTheme.typography.titleMedium,
                )
            }
            FilledTonalIconButton(onClick = onSkip, modifier = Modifier.size(56.dp)) {
                Icon(Icons.Filled.SkipNext, contentDescription = "এই পর্ব বাদ দিয়ে পরেরটায় যাও")
            }
        }
        Spacer(Modifier.height(16.dp))

        AssistChip(
            onClick = onPickSubject,
            label = {
                Text(
                    text = if (state.label.isBlank()) "কী পড়ছ? বেছে নাও" else "পড়ছ: ${state.label}",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            },
            leadingIcon = { Icon(Icons.AutoMirrored.Outlined.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp)) },
            modifier = Modifier.heightIn(min = 48.dp),
        )
        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            StatTile(
                label = "আজকের ফোকাস",
                value = Bn.count(ui.stats.focuses, "পর্ব"),
                icon = Icons.Outlined.CheckCircle,
                modifier = Modifier.weight(1f),
            )
            StatTile(
                label = "আজ ফোকাসে পড়েছ",
                value = Bn.duration(ui.stats.seconds),
                icon = Icons.Outlined.Timer,
                modifier = Modifier.weight(1f),
            )
        }

        if (!canNotify) {
            Spacer(Modifier.height(16.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = scheme.surfaceContainerLow),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.NotificationsOff, contentDescription = null, tint = PoralekhaTheme.brand.warning)
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = "নোটিফিকেশন বন্ধ আছে। অ্যাপ থেকে বের হলে টাইমার শেষ হওয়ার খবর পাবে না।",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f),
                    )
                    TextButton(onClick = onOpenNotificationSettings) { Text("চালু করো") }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = "টাইমার চালু রেখে অন্য পেজে গিয়ে পড়তে পারো — সময় ঠিকই গোনা হবে।" +
                // Android gives this app no exact alarms, so do not promise a punctual one.
                if (canNotify && !exactAlerts) " অ্যাপ বন্ধ থাকলে শেষ হওয়ার নোটিফিকেশন কয়েক মিনিট দেরিতে আসতে পারে।" else "",
            style = MaterialTheme.typography.bodySmall,
            color = scheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = 8.dp),
        )
    }
    }
}

/** A ring that empties as the period runs out, with [content] in the middle. */
@Composable
private fun CountdownRing(fraction: Float, color: Color, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val track = MaterialTheme.colorScheme.surfaceVariant
    Box(modifier = modifier.aspectRatio(1f), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val stroke = 14.dp.toPx()
            val topLeft = Offset(stroke / 2f, stroke / 2f)
            val arcSize = Size(size.width - stroke, size.height - stroke)
            drawArc(color = track, startAngle = 0f, sweepAngle = 360f, useCenter = false, topLeft = topLeft, size = arcSize, style = Stroke(stroke))
            if (fraction > 0f) {
                drawArc(
                    color = color,
                    startAngle = -90f,
                    sweepAngle = 360f * fraction,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(stroke, cap = StrokeCap.Round),
                )
            }
        }
        content()
    }
}

/** One dot per focus period of the cycle; filled dots are finished. */
@Composable
private fun CycleDots(done: Int, total: Int, inLongBreak: Boolean) {
    val scheme = MaterialTheme.colorScheme
    val shown = done.coerceIn(0, total)
    val text = if (inLongBreak) "চক্র শেষ — এবার বড় বিরতি" else "বড় বিরতির আগে ${Bn.fraction(shown, total)} ফোকাস শেষ"
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clearAndSetSemantics { contentDescription = text },
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            repeat(total) { index ->
                Box(
                    Modifier
                        .size(12.dp)
                        .background(if (index < shown) scheme.primary else scheme.surfaceVariant, CircleShape),
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(text = text, style = MaterialTheme.typography.bodySmall, color = scheme.onSurfaceVariant)
    }
}

@Composable
private fun LengthsDialog(
    config: TimerConfig,
    running: Boolean,
    onFocus: (Int) -> Unit,
    onBreak: (Int) -> Unit,
    onLongBreak: (Int) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("সময় ঠিক করো") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                MinuteStepper("ফোকাস", config.focusMinutes, step = 5, range = 5..180, onChange = onFocus)
                MinuteStepper("ছোট বিরতি", config.breakMinutes, step = 1, range = 1..60, onChange = onBreak)
                MinuteStepper("বড় বিরতি", config.longBreakMinutes, step = 5, range = 5..120, onChange = onLongBreak)
                Text(
                    text = if (running) "চলমান পর্বের সময় বদলাবে না; নতুন সময় পরের পর্ব থেকে ধরা হবে।"
                    else "প্রতি ${Bn.num(config.focusesPerCycle)}টি ফোকাসের পর একটা বড় বিরতি আসে।",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("ঠিক আছে") } },
    )
}

/** "label   −  ২৫ মিনিট  +". Values off the step grid snap to it on the first tap. */
@Composable
fun MinuteStepper(label: String, minutes: Int, step: Int, range: IntRange, onChange: (Int) -> Unit, modifier: Modifier = Modifier) {
    val down = (if (minutes % step == 0) minutes - step else minutes - minutes % step).coerceIn(range.first, range.last)
    val up = (minutes - minutes % step + step).coerceIn(range.first, range.last)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        IconButton(onClick = { onChange(down) }, enabled = minutes > range.first) {
            Icon(Icons.Filled.Remove, contentDescription = "$label কমাও")
        }
        Text(
            text = "${Bn.num(minutes)} মিনিট",
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .widthIn(min = 84.dp)
                .semantics { contentDescription = "$label ${Bn.num(minutes)} মিনিট" },
        )
        IconButton(onClick = { onChange(up) }, enabled = minutes < range.last) {
            Icon(Icons.Filled.Add, contentDescription = "$label বাড়াও")
        }
    }
}

@Composable
private fun SubjectDialog(
    subjects: List<TimerSubject>,
    loaded: Boolean,
    selectedId: String?,
    onSelect: (TimerSubject?) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("কী পড়ছ?") },
        text = {
            Box(Modifier.heightIn(min = 120.dp, max = 420.dp)) {
                when {
                    !loaded -> LoadingState(message = "বিষয়ের তালিকা আসছে…")
                    subjects.isEmpty() -> EmptyState(
                        title = "বিষয়ের তালিকা পাওয়া যায়নি",
                        message = "লাইব্রেরি খুলে তালিকা রিফ্রেশ করে আবার এসো। বিষয় না বেছেও টাইমার চালাতে পারো।",
                    )
                    else -> LazyColumn {
                        item(key = "none") {
                            SubjectRow(text = "কিছু বাছব না", selected = selectedId == null, onClick = { onSelect(null) })
                        }
                        items(subjects, key = { it.id }) { subject ->
                            SubjectRow(
                                text = listOf(subject.emoji, subject.title).filter { it.isNotBlank() }.joinToString(" "),
                                selected = subject.id == selectedId,
                                onClick = { onSelect(subject) },
                            )
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("বন্ধ করো") } },
    )
}

@Composable
private fun SubjectRow(text: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable(role = Role.RadioButton, onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = null)
        Spacer(Modifier.width(12.dp))
        Text(text = text, style = MaterialTheme.typography.bodyLarge, maxLines = 2, overflow = TextOverflow.Ellipsis)
    }
}
