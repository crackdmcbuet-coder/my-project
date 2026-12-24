package com.alquranicruqyahhealing.poralekha.feature.planner

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.ui.components.EmptyState
import com.alquranicruqyahhealing.poralekha.core.ui.components.ErrorState
import com.alquranicruqyahhealing.poralekha.core.ui.components.GradientTopBar
import com.alquranicruqyahhealing.poralekha.core.ui.components.LoadingState
import com.alquranicruqyahhealing.poralekha.core.util.Bn

/**
 * "Auto plan": pick a section and a last day; the pages of the section that are neither finished
 * nor already planned are spread evenly from today to that day. Nothing is saved until the
 * student has seen the preview and pressed the button.
 */
@Composable
internal fun AutoPlanPane(vm: PlannerViewModel, snackbar: SnackbarHostState, onClose: () -> Unit) {
    val ui by vm.autoPlan.collectAsStateWithLifecycle()
    var pickingSection by rememberSaveable { mutableStateOf(false) }
    var pickingDay by rememberSaveable { mutableStateOf(false) }
    val preview = ui.preview
    val section = ui.sections.firstOrNull { it.id == ui.sectionId }

    Scaffold(
        topBar = {
            GradientTopBar(title = "অটো প্ল্যান", subtitle = "একটা অধ্যায়ের বাকি পেজ দিন ধরে ভাগ করো", onBack = onClose)
        },
        bottomBar = {
            Surface(tonalElevation = 3.dp) {
                Button(
                    onClick = { vm.saveAutoPlan(onSaved = onClose) },
                    enabled = preview != null && preview.pageCount > 0 && !ui.saving,
                    modifier = Modifier
                        .navigationBarsPadding()
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .heightIn(min = 48.dp),
                ) {
                    Text(
                        when {
                            ui.saving -> "সেভ হচ্ছে…"
                            preview != null && preview.pageCount > 0 -> "${Bn.count(preview.pageCount, "পেজ")} প্ল্যানে যোগ করো"
                            else -> "প্ল্যানে যোগ করো"
                        },
                    )
                }
            }
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        when {
            !ui.catalogLoaded -> LoadingState(Modifier.padding(padding), message = "বইয়ের তালিকা আসছে…")
            ui.sections.isEmpty() -> ErrorState(
                message = "বইয়ের তালিকা পাওয়া যায়নি। লাইব্রেরি খুলে রিফ্রেশ করে আবার এসো।",
                title = "তালিকা নেই",
                modifier = Modifier.padding(padding),
            )
            else -> LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            ) {
                item(key = "section") {
                    StepLabel("১. কোন অধ্যায় পড়বে?")
                    OutlinedButton(onClick = { pickingSection = true }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
                        Icon(Icons.AutoMirrored.Outlined.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = section?.let { sectionLabel(it) } ?: "অধ্যায় বেছে নাও",
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                item(key = "end") {
                    StepLabel("২. কবের মধ্যে শেষ করতে চাও?")
                    OutlinedButton(onClick = { pickingDay = true }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
                        Icon(Icons.Outlined.Event, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("${Bn.dateWithWeekday(ui.endDay)} · ${Bn.relativeDay(ui.endDay, ui.today)}")
                    }
                    Text(
                        text = "আজ থেকে ওই দিন পর্যন্ত মোট ${Bn.num(ui.endDay - ui.today + 1)} দিন",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
                item(key = "preview-title") { StepLabel("৩. দেখে নাও") }
                when {
                    ui.sectionId == null -> item(key = "hint") {
                        Text(
                            text = "অধ্যায় বেছে নিলে এখানে দেখাবে কোন দিন কোন পেজ পড়বে।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    preview == null -> item(key = "building") {
                        Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }
                    preview.pageCount == 0 -> item(key = "nothing") {
                        EmptyState(
                            title = "এই অধ্যায়ে প্ল্যান করার মতো পেজ বাকি নেই",
                            message = skippedText(preview) ?: "অন্য একটা অধ্যায় বেছে দেখো।",
                            icon = Icons.Outlined.TaskAlt,
                        )
                    }
                    else -> {
                        item(key = "summary") { PreviewSummary(preview) }
                        items(preview.days, key = { it.day }) { day -> PreviewDay(day, ui.today) }
                    }
                }
            }
        }
    }

    if (pickingSection) {
        SectionPickerDialog(
            sections = ui.sections,
            selectedId = ui.sectionId,
            onSelect = {
                vm.setAutoPlanSection(it)
                pickingSection = false
            },
            onDismiss = { pickingSection = false },
        )
    }
    if (pickingDay) {
        DayPickerDialog(
            initialDay = ui.endDay,
            minDay = ui.today,
            onPick = {
                vm.setAutoPlanEnd(it)
                pickingDay = false
            },
            onDismiss = { pickingDay = false },
        )
    }
}

private fun sectionLabel(section: CatalogSection): String =
    listOf(section.emoji, section.title).filter { it.isNotBlank() }.joinToString(" ")

private fun skippedText(preview: AutoPlanPreview): String? {
    val parts = buildList {
        if (preview.skippedDone > 0) add("${Bn.num(preview.skippedDone)}টি পেজ আগেই পড়া শেষ")
        if (preview.skippedPlanned > 0) add("${Bn.num(preview.skippedPlanned)}টি আগে থেকেই প্ল্যানে আছে")
    }
    return if (parts.isEmpty()) null else parts.joinToString(", ") + " — সেগুলো বাদ গেছে।"
}

@Composable
private fun StepLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier
            .padding(top = 12.dp, bottom = 8.dp)
            .semantics { heading() },
    )
}

@Composable
private fun PreviewSummary(preview: AutoPlanPreview) {
    val scheme = MaterialTheme.colorScheme
    Card(
        colors = CardDefaults.cardColors(containerColor = scheme.primaryContainer, contentColor = scheme.onPrimaryContainer),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = "${Bn.count(preview.pageCount, "পেজ")} · ${Bn.num(preview.dayCount)} দিনে",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "${preview.sectionTitle} — দিনে সর্বোচ্চ ${Bn.count(preview.maxPerDay, "পেজ")}, শেষ ${Bn.dateShort(preview.days.last().day)}",
                style = MaterialTheme.typography.bodyMedium,
            )
            skippedText(preview)?.let {
                Spacer(Modifier.height(4.dp))
                Text(it, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun PreviewDay(day: PlanDay<CatalogPage>, today: Long) {
    val scheme = MaterialTheme.colorScheme
    Column(Modifier.fillMaxWidth().padding(top = 12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "${Bn.relativeDay(day.day, today)} · ${Bn.dateWithWeekday(day.day)}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f),
            )
            Text(Bn.count(day.items.size, "পেজ"), style = MaterialTheme.typography.labelMedium, color = scheme.onSurfaceVariant)
        }
        for (page in day.items) {
            Text(
                text = "• ${page.name}",
                style = MaterialTheme.typography.bodyMedium,
                color = scheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(start = 8.dp, top = 2.dp),
            )
        }
    }
}

@Composable
private fun SectionPickerDialog(
    sections: List<CatalogSection>,
    selectedId: String?,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("অধ্যায় বেছে নাও") },
        text = {
            LazyColumn(Modifier.heightIn(max = 440.dp)) {
                items(sections, key = { it.id }) { section ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp)
                            .clickable(role = Role.RadioButton) { onSelect(section.id) },
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(selected = section.id == selectedId, onClick = null)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(sectionLabel(section), style = MaterialTheme.typography.bodyLarge, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            Text(
                                Bn.count(section.pages.size, "পেজ"),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("বন্ধ করো") } },
    )
}
