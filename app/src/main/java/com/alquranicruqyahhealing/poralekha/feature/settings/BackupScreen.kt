package com.alquranicruqyahhealing.poralekha.feature.settings

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.Context
import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.FileOpen
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.BuildConfig
import com.alquranicruqyahhealing.poralekha.core.di.appViewModel
import com.alquranicruqyahhealing.poralekha.core.nav.LocalAppNavigator
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupCounts
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupManager
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.RestoreMode
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.RestoreReport
import kotlinx.coroutines.launch

/**
 * Backup and restore: all of the student's data and settings in one JSON file, saved or opened
 * with the system file picker (no storage permission needed) or sent through the share sheet.
 */
@Composable
fun BackupScreen() {
    val navigator = LocalAppNavigator.current
    val context = LocalContext.current
    val viewModel = appViewModel { c ->
        BackupViewModel(
            context = c.appContext,
            manager = BackupManager(c.database, c.settingsStore, c.clock, BuildConfig.VERSION_NAME),
            settings = c.settings,
            clock = c.clock,
            rescheduleReminder = { c.reminderScheduler.schedule() },
        )
    }
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is BackupEvent.Message -> launch { snackbar.showSnackbar(event.text) }
                is BackupEvent.Share -> if (!shareBackup(context, event)) {
                    launch { snackbar.showSnackbar("শেয়ার করার মতো কোনো অ্যাপ পাওয়া যায়নি") }
                }
            }
        }
    }

    val createDocument = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument(BackupViewModel.MIME_TYPE)) { uri ->
        if (uri != null) viewModel.exportTo(uri)
    }
    val openDocument = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) viewModel.open(uri)
    }
    val noFilePicker = { scope.launch { snackbar.showSnackbar("এই ফোনে ফাইল বাছার অ্যাপ পাওয়া যায়নি। «শেয়ার করো» ব্যবহার করে দেখো।") } }

    val pending = state.pending
    BackHandler(enabled = pending != null) { viewModel.cancelRestore() }

    Scaffold(
        topBar = {
            GradientTopBar(
                title = if (pending != null) "রিস্টোরের আগে দেখে নাও" else "ব্যাকআপ ও রিস্টোর",
                onBack = { if (pending != null) viewModel.cancelRestore() else navigator.back() },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { padding ->
        val local = state.local
        if (local == null) {
            LoadingState(Modifier.padding(padding))
            return@Scaffold
        }
        Column(Modifier.padding(padding)) {
            val busy = state.busy
            if (busy != null) {
                LinearProgressIndicator(Modifier.fillMaxWidth())
                Text(
                    text = when (busy) {
                        BackupBusy.EXPORTING -> "ব্যাকআপ লেখা হচ্ছে…"
                        BackupBusy.SHARING -> "ব্যাকআপ ফাইল বানানো হচ্ছে…"
                        BackupBusy.READING -> "ফাইল পড়া ও যাচাই করা হচ্ছে…"
                        BackupBusy.RESTORING -> "রিস্টোর হচ্ছে, অ্যাপ বন্ধ কোরো না…"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                contentAlignment = Alignment.TopCenter,
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    if (pending != null) {
                        RestoreReview(
                            pending = pending,
                            local = local,
                            now = state.now,
                            enabled = busy == null,
                            onRestore = viewModel::restore,
                            onCancel = viewModel::cancelRestore,
                        )
                    } else {
                        state.report?.let { ReportCard(it, onDismiss = viewModel::dismissReport) }
                        LocalDataCard(local, state.lastBackupAt, state.now)
                        InfoCard(title = "ব্যাকআপ নাও", icon = Icons.Outlined.Save) {
                            Text(
                                "তোমার বুকমার্ক, পড়ার অগ্রগতি ও সময়, পরীক্ষার ফলাফল, নোট, ফ্ল্যাশকার্ড, পরিকল্পনা আর সেটিংস একটা " +
                                    "ফাইলে জমা হবে। ফাইলটা ফোনে, মেমোরি কার্ডে বা ড্রাইভে রেখে দাও।",
                                style = MaterialTheme.typography.bodyMedium,
                            )
                            Spacer(Modifier.height(12.dp))
                            ActionButtons {
                                Button(
                                    onClick = {
                                        try {
                                            createDocument.launch(viewModel.suggestedFileName())
                                        } catch (e: ActivityNotFoundException) {
                                            noFilePicker()
                                        }
                                    },
                                    enabled = busy == null,
                                    modifier = Modifier.heightIn(min = 48.dp),
                                ) { ButtonLabel(Icons.Outlined.Save, "ফাইলে সেভ করো") }
                                OutlinedButton(
                                    onClick = viewModel::share,
                                    enabled = busy == null,
                                    modifier = Modifier.heightIn(min = 48.dp),
                                ) { ButtonLabel(Icons.Outlined.Share, "শেয়ার করো") }
                            }
                        }
                        InfoCard(title = "রিস্টোর করো", icon = Icons.Outlined.FileOpen) {
                            Text(
                                "আগে নেওয়া ব্যাকআপ ফাইল বেছে দাও। ভেতরে কী আছে দেখিয়ে তারপর জিজ্ঞেস করব — এই ফোনের ডেটার সঙ্গে " +
                                    "মিলিয়ে নেবে, নাকি বদলে ফেলবে।",
                                style = MaterialTheme.typography.bodyMedium,
                            )
                            Spacer(Modifier.height(12.dp))
                            OutlinedButton(
                                onClick = {
                                    try {
                                        // Any type: file managers and chat apps label .json files in many ways.
                                        openDocument.launch(arrayOf("*/*"))
                                    } catch (e: ActivityNotFoundException) {
                                        noFilePicker()
                                    }
                                },
                                enabled = busy == null,
                                modifier = Modifier.heightIn(min = 48.dp),
                            ) { ButtonLabel(Icons.Outlined.FileOpen, "ব্যাকআপ ফাইল বাছো") }
                        }
                        Text(
                            text = "যা ব্যাকআপে আসে না: অফলাইনে সেভ করা পেজ (আবার নামিয়ে নিতে হবে) আর সাইটের পেজের ভেতরে থাকা " +
                                "জিনিস, যেমন মডেল টেস্টে দাগানো উত্তর। ফাইলে তোমার নোটও থাকে, তাই বুঝে শেয়ার কোরো।",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp),
                        )
                    }
                }
            }
        }
    }
}

private fun shareBackup(context: Context, event: BackupEvent.Share): Boolean {
    val send = Intent(Intent.ACTION_SEND)
        .setType(BackupViewModel.MIME_TYPE)
        .putExtra(Intent.EXTRA_STREAM, event.uri)
        .putExtra(Intent.EXTRA_SUBJECT, event.fileName)
        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    // The clip data is what carries the read grant to the app picked in the chooser.
    send.clipData = ClipData.newRawUri(event.fileName, event.uri)
    val chooser = Intent.createChooser(send, "ব্যাকআপ শেয়ার করো").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    if (context.findActivity() == null) chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    return try {
        context.startActivity(chooser)
        true
    } catch (e: ActivityNotFoundException) {
        false
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ActionButtons(content: @Composable () -> Unit) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) { content() }
}

@Composable
private fun ButtonLabel(icon: ImageVector, text: String) {
    Icon(icon, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
    Spacer(Modifier.width(ButtonDefaults.IconSpacing))
    Text(text)
}

@Composable
private fun InfoCard(
    title: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (icon != null) {
                    Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(12.dp))
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.semantics { heading() },
                )
            }
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}

/** The non-empty kinds of data as "label … count" lines. */
@Composable
private fun CountLines(counts: BackupCounts, showSettings: Boolean) {
    val lines = listOf(
        "বুকমার্ক" to counts.bookmarks,
        "পেজের অগ্রগতি" to counts.pages,
        "পড়ার সময়ের হিসাব" to counts.sessions,
        "পরীক্ষার ফলাফল" to counts.exams,
        "নোট" to counts.notes,
        "ফ্ল্যাশকার্ডের ডেক" to counts.decks,
        "ফ্ল্যাশকার্ড" to counts.cards,
        "পরিকল্পনার কাজ" to counts.tasks,
        "সেটিংস" to if (showSettings) counts.settings else 0,
    ).filter { it.second > 0 }
    Column {
        for ((label, count) in lines) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp)
                    .semantics(mergeDescendants = true) {},
            ) {
                Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                Text("${Bn.num(count)}টি", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun LocalDataCard(local: BackupCounts, lastBackupAt: Long?, now: Long) {
    InfoCard(title = "এই ফোনে এখন যা আছে") {
        if (local.isEmpty) {
            Text(
                "এখনো ব্যাকআপ নেওয়ার মতো কিছু জমেনি। পড়া শুরু করলে এখানে হিসাব দেখাবে।",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        } else {
            CountLines(local, showSettings = false)
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = if (lastBackupAt == null) "এই ফোন থেকে এখনো ব্যাকআপ নেওয়া হয়নি" else "শেষ ব্যাকআপ: ${Bn.relativeTime(lastBackupAt, now)}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun ReportCard(report: RestoreReport, onDismiss: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = PoralekhaTheme.brand.success)
                Spacer(Modifier.width(12.dp))
                Text("রিস্টোর হয়ে গেছে", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            }
            Spacer(Modifier.height(6.dp))
            val added = report.added.rows
            val text = when (report.mode) {
                RestoreMode.REPLACE -> "ব্যাকআপ থেকে ${Bn.count(added, "তথ্য")} বসানো হয়েছে; এই ফোনের আগের ডেটা সরিয়ে দেওয়া হয়েছে।"
                RestoreMode.MERGE -> when {
                    added == 0 && report.updated == 0 -> "ব্যাকআপের সবকিছু আগে থেকেই এই ফোনে ছিল, নতুন কিছু যোগ করতে হয়নি।"
                    report.updated == 0 -> "${Bn.count(added, "নতুন তথ্য")} যোগ হয়েছে। আগের সব ডেটা যেমন ছিল তেমনই আছে।"
                    else -> "${Bn.count(added, "নতুন তথ্য")} যোগ হয়েছে, ${Bn.num(report.updated)}টি হালনাগাদ হয়েছে।"
                }
            }
            Text(text, style = MaterialTheme.typography.bodyMedium)
            TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) { Text("ঠিক আছে") }
        }
    }
}

/** What the picked file holds, the merge-or-replace choice, and the button that does it. */
@Composable
private fun RestoreReview(
    pending: PendingRestore,
    local: BackupCounts,
    now: Long,
    enabled: Boolean,
    onRestore: (RestoreMode) -> Unit,
    onCancel: () -> Unit,
) {
    val backup = pending.backup
    var mode by rememberSaveable(pending.backup.createdAt, pending.fileName) { mutableStateOf(pending.suggestedMode) }
    var confirmReplace by rememberSaveable { mutableStateOf(false) }

    InfoCard(title = "ব্যাকআপে যা আছে", icon = Icons.Outlined.FileOpen) {
        val made = if (backup.createdAt > 0L) "বানানো হয়েছে: ${Bn.relativeTime(backup.createdAt, now)}" else null
        val version = backup.appVersion.takeIf { it.isNotBlank() }?.let { "অ্যাপ ভার্সন ${Bn.digits(it)}" }
        Text(
            text = listOfNotNull(pending.fileName.takeIf { it.isNotBlank() }, made, version).joinToString(" · "),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(8.dp))
        CountLines(backup.counts, showSettings = true)
        if (pending.skippedRows > 0) {
            Notice("${Bn.num(pending.skippedRows)}টি তথ্য নষ্ট বা অচেনা, ওগুলো বাদ যাবে। বাকি সব ঠিকঠাক আসবে।")
        }
        if (backup.isFromNewerApp) {
            Notice("এই ব্যাকআপ অ্যাপের নতুন ভার্সনে বানানো। নতুন ধরনের কিছু তথ্য থাকলে এই ভার্সনে সেগুলো আসবে না।")
        }
    }

    InfoCard(title = "কীভাবে রিস্টোর করবে?") {
        Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ModeOption(
                selected = mode == RestoreMode.MERGE,
                title = "মিলিয়ে নাও",
                text = "এই ফোনে যা আছে সব থাকবে; ব্যাকআপে যা বাড়তি আছে শুধু সেটুকু যোগ হবে। সেটিংস এই ফোনেরটাই থাকবে।",
                onClick = { mode = RestoreMode.MERGE },
            )
            ModeOption(
                selected = mode == RestoreMode.REPLACE,
                title = "বদলে ফেলো",
                text = "এই ফোনের এখনকার ডেটা ও সেটিংস মুছে গিয়ে ব্যাকআপেরটা বসবে। নতুন ফোনে বা নতুন করে ইনস্টল করার পর এটা বেছে নাও।",
                onClick = { mode = RestoreMode.REPLACE },
            )
        }
        Spacer(Modifier.height(12.dp))
        ActionButtons {
            Button(
                onClick = { if (mode == RestoreMode.REPLACE && !local.isEmpty) confirmReplace = true else onRestore(mode) },
                enabled = enabled,
                modifier = Modifier.heightIn(min = 48.dp),
            ) { Text("রিস্টোর করো") }
            TextButton(onClick = onCancel, enabled = enabled, modifier = Modifier.heightIn(min = 48.dp)) { Text("বাতিল") }
        }
    }

    if (confirmReplace) {
        ConfirmDialog(
            title = "এই ফোনের ডেটা বদলে ফেলবে?",
            text = "এই ফোনে এখন থাকা ${Bn.count(local.rows, "তথ্য")} মুছে গিয়ে ব্যাকআপেরটা বসবে। এটা আর ফেরানো যাবে না।",
            confirmLabel = "বদলে ফেলো",
            destructive = true,
            onConfirm = {
                confirmReplace = false
                onRestore(RestoreMode.REPLACE)
            },
            onDismiss = { confirmReplace = false },
        )
    }
}

@Composable
private fun Notice(text: String) {
    Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Outlined.WarningAmber, contentDescription = null, tint = PoralekhaTheme.brand.warning, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        Text(text, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun ModeOption(selected: Boolean, title: String, text: String, onClick: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = if (selected) scheme.primaryContainer else scheme.surfaceContainerLow,
        border = BorderStroke(1.dp, if (selected) scheme.primary else scheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick),
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = selected, onClick = null)
            Spacer(Modifier.width(12.dp))
            Column {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(text, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
