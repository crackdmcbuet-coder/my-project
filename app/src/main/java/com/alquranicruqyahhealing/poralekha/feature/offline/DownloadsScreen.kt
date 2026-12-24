package com.alquranicruqyahhealing.poralekha.feature.offline

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.LibraryAdd
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Wifi
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.components.SectionHeader
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/** Pages saved for reading without a connection: what is saved, what is on its way, and how to save more. */
@Composable
fun DownloadsScreen() {
    val navigator = LocalAppNavigator.current
    val context = LocalContext.current
    val viewModel = appViewModel { c -> DownloadsViewModel(c.offlineManager, c.catalogRepository, c.settings, c.clock, c.appScope) }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val askedForNotifications by viewModel.askedForNotifications.collectAsStateWithLifecycle(initialValue = true)
    val snackbar = remember { SnackbarHostState() }

    var showSections by rememberSaveable { mutableStateOf(false) }
    var confirmDeleteAll by rememberSaveable { mutableStateOf(false) }
    var sectionToSave by rememberSaveable { mutableStateOf<String?>(null) }
    var urlToDelete by rememberSaveable { mutableStateOf<String?>(null) }

    LaunchedEffect(viewModel) { viewModel.events.collect { snackbar.showSnackbar(it) } }

    // Progress notifications are optional. The first time a whole section is queued the student is
    // asked once whether they want them (Android 13+); downloads run the same either way.
    val notificationPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}
    val askForNotificationsOnce = {
        val missing = Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        if (missing && !askedForNotifications) {
            viewModel.markAskedForNotifications()
            runCatching { notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS) }
        }
    }

    Scaffold(
        topBar = {
            GradientTopBar(
                title = "ডাউনলোড",
                subtitle = if (state.rows.isEmpty()) "অফলাইনে পড়ার জন্য সেভ করা পেজ" else "${Bn.count(state.rows.size, "পেজ")} · ${Bn.bytes(state.totalBytes)}",
                onBack = { navigator.back() },
                actions = {
                    IconButton(onClick = { showSections = true }) {
                        Icon(Icons.Outlined.LibraryAdd, contentDescription = "পুরো অধ্যায় সেভ করো")
                    }
                    if (state.rows.isNotEmpty()) {
                        IconButton(onClick = { confirmDeleteAll = true }) {
                            Icon(Icons.Outlined.DeleteSweep, contentDescription = "সব ডাউনলোড মুছে ফেলো")
                        }
                    }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        when {
            state.loading -> LoadingState(Modifier.padding(padding))
            state.failed -> ErrorState(
                message = "ডাউনলোডের তালিকা আনা যায়নি।",
                modifier = Modifier.padding(padding),
                onRetry = viewModel::reload,
            )
            else -> DownloadList(
                state = state,
                contentPadding = padding,
                onOpen = { navigator.openReader(it.info.url, it.title) },
                onRetry = viewModel::retry,
                onDelete = { urlToDelete = it.info.url },
                onWifiOnly = viewModel::setWifiOnly,
                onPickSection = { showSections = true },
            )
        }
    }

    if (showSections) {
        SectionPickerDialog(
            state = state,
            onPick = { choice ->
                showSections = false
                sectionToSave = choice.section.id
            },
            onDismiss = { showSections = false },
        )
    }
    state.sections.firstOrNull { it.section.id == sectionToSave }?.let { choice ->
        SaveSectionDialog(
            choice = choice,
            state = state,
            onConfirm = {
                sectionToSave = null
                askForNotificationsOnce()
                viewModel.saveSection(choice)
            },
            onDismiss = { sectionToSave = null },
        )
    }
    state.rows.firstOrNull { it.info.url == urlToDelete }?.let { row ->
        ConfirmDialog(
            title = "মুছে ফেলবে?",
            text = "‘${row.title}’ ফোন থেকে মুছে যাবে। পরে চাইলে আবার নামাতে পারবে। তোমার উত্তর আর অগ্রগতি থেকে যাবে।",
            confirmLabel = "মুছে ফেলো",
            onConfirm = {
                urlToDelete = null
                viewModel.delete(row)
            },
            onDismiss = { urlToDelete = null },
        )
    }
    if (confirmDeleteAll) {
        ConfirmDialog(
            title = "সব ডাউনলোড মুছে ফেলবে?",
            text = "সেভ করা ${Bn.count(state.rows.size, "পেজ")} (${Bn.bytes(state.totalBytes)}) ফোন থেকে মুছে যাবে, চলতি ডাউনলোডও থেমে যাবে। তোমার উত্তর আর অগ্রগতি থেকে যাবে।",
            confirmLabel = "সব মুছে ফেলো",
            onConfirm = {
                confirmDeleteAll = false
                viewModel.deleteAll()
            },
            onDismiss = { confirmDeleteAll = false },
        )
    }
}

@Composable
private fun DownloadList(
    state: DownloadsUiState,
    contentPadding: PaddingValues,
    onOpen: (DownloadRow) -> Unit,
    onRetry: (DownloadRow) -> Unit,
    onDelete: (DownloadRow) -> Unit,
    onWifiOnly: (Boolean) -> Unit,
    onPickSection: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item(key = "summary") { SummaryCard(state, onWifiOnly, onPickSection) }
        if (state.rows.isEmpty()) {
            item(key = "empty") {
                EmptyState(
                    title = "এখনো কিছু সেভ করা হয়নি",
                    message = "একটা অধ্যায় বেছে নিলে তার সব পেজ ফোনে জমা হবে, তারপর নেট ছাড়াই পড়তে আর অনুশীলন করতে পারবে।",
                    icon = Icons.Outlined.CloudDownload,
                    actionLabel = "অধ্যায় বেছে নাও",
                    onAction = onPickSection,
                    modifier = Modifier.fillParentMaxHeight(0.5f),
                )
            }
        } else {
            item(key = "header") { SectionHeader("সেভ করা পেজ") }
            items(state.rows, key = { it.info.url }) { row ->
                DownloadCard(
                    row = row,
                    state = state,
                    onOpen = { onOpen(row) },
                    onRetry = { onRetry(row) },
                    onDelete = { onDelete(row) },
                    modifier = Modifier.padding(horizontal = 16.dp),
                )
            }
        }
        item(key = "how") { HowItWorksCard() }
        item(key = "bottom") { Spacer(Modifier.height(8.dp)) }
    }
}

@Composable
private fun SummaryCard(state: DownloadsUiState, onWifiOnly: (Boolean) -> Unit, onPickSection: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
    ) {
        Column(Modifier.padding(top = 16.dp, bottom = 12.dp)) {
            Column(Modifier.padding(horizontal = 16.dp)) {
                Text("ফোনে জায়গা নিয়েছে", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(Bn.bytes(state.totalBytes), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text(
                    text = buildString {
                        append(Bn.count(state.savedCount, "পেজ")).append(" সেভ করা")
                        if (state.activeCount > 0) append(" · ").append(Bn.num(state.activeCount)).append("টি নামছে বা অপেক্ষায়")
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(Modifier.height(8.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .toggleable(value = state.wifiOnly, role = Role.Switch, onValueChange = onWifiOnly)
                    .heightIn(min = 56.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Outlined.Wifi, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("শুধু ওয়াই-ফাইতে নামাও", style = MaterialTheme.typography.bodyLarge)
                    Text(
                        text = when {
                            state.waitingForWifi -> "ওয়াই-ফাই পেলেই শুরু হবে। মোবাইল ডেটায় নামাতে এটা বন্ধ করো।"
                            state.wifiOnly -> "মোবাইল ডেটা খরচ হবে না।"
                            else -> "মোবাইল ডেটাতেও নামবে — ডেটা খরচ হবে।"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = if (state.waitingForWifi) PoralekhaTheme.brand.warning else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Spacer(Modifier.width(8.dp))
                Switch(checked = state.wifiOnly, onCheckedChange = null)
            }
            Button(
                onClick = onPickSection,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .heightIn(min = 48.dp),
            ) {
                Icon(Icons.Outlined.LibraryAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("পুরো অধ্যায় সেভ করো")
            }
        }
    }
}

@Composable
private fun DownloadCard(
    row: DownloadRow,
    state: DownloadsUiState,
    onOpen: () -> Unit,
    onRetry: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val info = row.info
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
    ) {
        Row(
            modifier = Modifier
                .clickable(onClickLabel = "পেজটা খোলো", onClick = onOpen)
                .padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StatusIcon(info.status)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text = row.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (row.context != null) {
                    Text(
                        text = row.context,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(Modifier.height(2.dp))
                when (info.status) {
                    DownloadStatus.DONE -> StatusLine(
                        "${Bn.bytes(info.bytes)} · ${Bn.count(info.fileCount, "ফাইল")} · ${Bn.relativeTime(info.updatedAt, state.now)}",
                    )
                    DownloadStatus.RUNNING -> {
                        val progress = row.progress
                        StatusLine(
                            if (progress == null) "নামছে…"
                            else "নামছে… ${Bn.fraction(progress.done, progress.total)}টি ফাইল",
                        )
                        Spacer(Modifier.height(6.dp))
                        if (progress == null || progress.total <= 0) {
                            LinearProgressIndicator(Modifier.fillMaxWidth())
                        } else {
                            LinearProgressIndicator(
                                progress = { (progress.done.toFloat() / progress.total).coerceIn(0f, 1f) },
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                    DownloadStatus.QUEUED -> StatusLine(
                        when {
                            state.waitingForWifi -> "ওয়াই-ফাইয়ের অপেক্ষায়"
                            !state.network.online -> "নেট সংযোগের অপেক্ষায়"
                            info.fileCount > 0 -> "সারিতে আছে · ${Bn.count(info.fileCount, "ফাইল")} নেমেছে"
                            else -> "সারিতে আছে"
                        },
                    )
                    DownloadStatus.FAILED -> {
                        Text(
                            text = info.error ?: OfflineManagerImpl.MESSAGE_FAILED,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                        )
                        TextButton(onClick = onRetry, contentPadding = PaddingValues(horizontal = 0.dp)) {
                            Text("আবার চেষ্টা করো")
                        }
                    }
                }
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Outlined.Delete, contentDescription = "‘${row.title}’ মুছে ফেলো")
            }
        }
    }
}

@Composable
private fun StatusIcon(status: DownloadStatus) {
    Box(Modifier.size(28.dp), contentAlignment = Alignment.Center) {
        when (status) {
            DownloadStatus.DONE -> Icon(Icons.Filled.DownloadDone, contentDescription = "সেভ হয়েছে", tint = PoralekhaTheme.brand.success)
            DownloadStatus.RUNNING -> CircularProgressIndicator(Modifier.size(22.dp), strokeWidth = 2.5.dp)
            DownloadStatus.QUEUED -> Icon(Icons.Outlined.Schedule, contentDescription = "অপেক্ষায়", tint = MaterialTheme.colorScheme.onSurfaceVariant)
            DownloadStatus.FAILED -> Icon(Icons.Outlined.ErrorOutline, contentDescription = "সেভ হয়নি", tint = MaterialTheme.colorScheme.error)
        }
    }
}

@Composable
private fun StatusLine(text: String) {
    Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun HowItWorksCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                "অফলাইন যেভাবে কাজ করে",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.semantics { heading() },
            )
            for (line in HOW_IT_WORKS) {
                Row {
                    Text("•", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(8.dp))
                    Text(line, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

private val HOW_IT_WORKS = listOf(
    "কোনো পেজ সেভ করলে তার লেখা, ছবি আর ফন্ট ফোনে জমা হয়। এরপর নেট ছাড়াই পেজটা এই অ্যাপে খুলবে।",
    "নেট থাকলে অ্যাপ দেখে নেয় পেজটা সাইটে বদলেছে কি না। বদলালে নতুনটা দেখায়; নেট দুর্বল হলে সেভ করা কপিই খোলে।",
    "ডাউনলোড পেছনে চলে — এই পাতা ছেড়ে গেলেও থামে না। নেট চলে গেলে যেখানে থেমেছিল সেখান থেকে আবার শুরু হয়।",
    "মডেল টেস্টের উত্তর আর তোমার অগ্রগতি সব সময় ফোনেই থাকে, তাই অফলাইনেও অনুশীলন করা যায়।",
    "‘নিরাপত্তা যাচাই বাকি’ দেখালে পেজটা একবার অ্যাপে খুলে তারপর আবার চেষ্টা করো।",
    "সাইটের ক্লাউড লগইন অ্যাপের ভেতরে নেই, তাই সেভ করা পেজ শুধু এই ফোনেই থাকে।",
)

@Composable
private fun SectionPickerDialog(state: DownloadsUiState, onPick: (SectionChoice) -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("কোন অধ্যায় সেভ করবে?") },
        text = {
            when {
                !state.catalogLoaded -> LoadingState(Modifier.height(160.dp))
                state.sections.isEmpty() -> Text("অধ্যায়ের তালিকা পাওয়া যায়নি। ‘পড়ো’ ট্যাব থেকে তালিকা রিফ্রেশ করে আবার এসো।")
                else -> LazyColumn(Modifier.heightIn(max = 420.dp)) {
                    items(state.sections, key = { it.section.id }) { choice ->
                        val complete = choice.pending.isEmpty()
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !complete, onClickLabel = "এই অধ্যায় সেভ করো") { onPick(choice) }
                                .heightIn(min = 56.dp)
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(choice.section.emoji.ifBlank { "📘" }, style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(
                                    choice.section.title,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = when {
                                        complete -> "সব ${Bn.count(choice.pageCount, "পেজ")} সেভ করা আছে"
                                        choice.savedCount > 0 -> "${sectionSize(choice)} · ${Bn.fraction(choice.savedCount, choice.pageCount)}টি সেভ করা"
                                        else -> sectionSize(choice)
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            if (complete) {
                                Icon(Icons.Filled.DownloadDone, contentDescription = null, tint = PoralekhaTheme.brand.success)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("বন্ধ করো") } },
    )
}

/** The size the site itself states for the section ("১৯টি পেজ · ১.৬ MB"), else the page count. */
private fun sectionSize(choice: SectionChoice): String =
    choice.section.note.ifBlank { Bn.count(choice.pageCount, "পেজ") }

@Composable
private fun SaveSectionDialog(choice: SectionChoice, state: DownloadsUiState, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    val lines = buildList {
        add("সাইটের হিসাবে এই অধ্যায়: ${sectionSize(choice)}।")
        add(
            buildString {
                append("এখন নামবে ").append(Bn.count(choice.pending.size, "পেজ"))
                if (choice.pendingBytes > 0) append(" — প্রায় ").append(Bn.bytes(choice.pendingBytes))
                append("। ছবিওয়ালা পেজে এর চেয়ে বেশি লাগতে পারে।")
            },
        )
        if (choice.hasHubs) add("হাব পেজের ভেতরের আলাদা পেজগুলো এর মধ্যে পড়ে না; সেগুলো খুলে আলাদা করে সেভ করতে হবে।")
        add(
            when {
                state.wifiOnly && !state.network.unmetered -> "এখন ওয়াই-ফাই নেই — ওয়াই-ফাই পেলে নিজে থেকেই শুরু হবে।"
                state.wifiOnly -> "শুধু ওয়াই-ফাইতে নামবে, মোবাইল ডেটা খরচ হবে না।"
                !state.network.unmetered -> "মোবাইল ডেটায় নামবে — ডেটা খরচ হবে।"
                else -> "ওয়াই-ফাইতে নামবে।"
            },
        )
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("‘${choice.section.title}’ সেভ করবে?") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                lines.forEach { Text(it) }
            }
        },
        confirmButton = { TextButton(onClick = onConfirm) { Text("সেভ করো") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("থাক") } },
    )
}

@Composable
private fun ConfirmDialog(title: String, text: String, confirmLabel: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(text) },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text(confirmLabel, color = MaterialTheme.colorScheme.error) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("থাক") } },
    )
}
