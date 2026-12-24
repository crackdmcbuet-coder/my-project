package com.alquranicruqyahhealing.poralekha.feature.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DisplayMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerLayoutType
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Days

// The building blocks of the settings screens. The onboarding setup page reuses the pickers.

/** A titled card that holds a group of related rows. */
@Composable
internal fun SettingsGroup(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 6.dp)
                .semantics { heading() },
        )
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        ) {
            Column(modifier = Modifier.padding(vertical = 4.dp), content = content)
        }
    }
}

/** The common layout of a row: icon, title + summary, something at the end. */
@Composable
private fun RowFrame(
    title: String,
    summary: String?,
    icon: ImageVector?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    trailing: @Composable (() -> Unit)? = null,
) {
    val alpha = if (enabled) 1f else 0.5f
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary.copy(alpha = alpha),
                modifier = Modifier.size(24.dp),
            )
            Spacer(Modifier.width(16.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = alpha),
            )
            if (!summary.isNullOrBlank()) {
                Text(
                    text = summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = alpha),
                )
            }
        }
        if (trailing != null) {
            Spacer(Modifier.width(12.dp))
            trailing()
        }
    }
}

/** A row that opens something (or, without [onClick], just shows a value). */
@Composable
internal fun SettingsRow(
    title: String,
    modifier: Modifier = Modifier,
    summary: String? = null,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null,
    trailing: @Composable (() -> Unit)? = null,
) {
    val click = if (onClick != null) Modifier.clickable(enabled = enabled, role = Role.Button, onClick = onClick) else Modifier
    RowFrame(title, summary, icon, modifier.then(click), enabled, trailing)
}

/** A row with a switch; the whole row toggles and is announced as one switch. */
@Composable
internal fun SwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    summary: String? = null,
    icon: ImageVector? = null,
    enabled: Boolean = true,
) {
    RowFrame(
        title = title,
        summary = summary,
        icon = icon,
        enabled = enabled,
        modifier = modifier.toggleable(value = checked, enabled = enabled, role = Role.Switch, onValueChange = onCheckedChange),
        trailing = { Switch(checked = checked, onCheckedChange = null, enabled = enabled) },
    )
}

/** "title   −  value  +": a number changed in steps. */
@Composable
internal fun StepperRow(
    title: String,
    valueText: String,
    onDown: () -> Unit,
    onUp: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    canGoDown: Boolean = true,
    canGoUp: Boolean = true,
) {
    RowFrame(
        title = title,
        summary = null,
        icon = icon,
        modifier = modifier,
        trailing = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                FilledTonalIconButton(onClick = onDown, enabled = canGoDown) {
                    Icon(Icons.Filled.Remove, contentDescription = "$title কমাও")
                }
                Text(
                    text = valueText,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .widthIn(min = 76.dp)
                        .padding(horizontal = 6.dp)
                        .clearAndSetSemantics { contentDescription = "$title: $valueText" },
                )
                FilledTonalIconButton(onClick = onUp, enabled = canGoUp) {
                    Icon(Icons.Filled.Add, contentDescription = "$title বাড়াও")
                }
            }
        },
    )
}

/** A paragraph of explanation inside a group. */
@Composable
internal fun SettingsNote(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(horizontal = 16.dp, vertical = 10.dp),
    )
}

@Composable
internal fun ConfirmDialog(
    title: String,
    text: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    destructive: Boolean = false,
    dismissLabel: String = "থাক",
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(text) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(confirmLabel, color = if (destructive) MaterialTheme.colorScheme.error else LocalContentColor.current)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(dismissLabel) } },
    )
}

/** Asks for one short line of text (the student's name). */
@Composable
internal fun TextEntryDialog(
    title: String,
    label: String,
    initial: String,
    maxLength: Int,
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    var text by rememberSaveable { mutableStateOf(initial) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it.take(maxLength) },
                label = { Text(label) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words, imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { onConfirm(text.trim()) }),
                modifier = Modifier.fillMaxWidth(),
            )
        },
        confirmButton = { TextButton(onClick = { onConfirm(text.trim()) }) { Text("সেভ করো") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("থাক") } },
    )
}

/** Which exam the student is preparing for: one of the site's three, their own, or none yet. */
@Composable
internal fun ExamPickerDialog(initial: String, onConfirm: (String) -> Unit, onDismiss: () -> Unit) {
    val presets = SettingsOptions.EXAM_PRESETS
    // 0..presets.lastIndex = a preset, presets.size = own text, presets.size + 1 = not decided
    val other = presets.size
    val none = presets.size + 1
    var selected by rememberSaveable {
        mutableStateOf(
            when {
                initial.isBlank() -> none
                initial in presets -> presets.indexOf(initial)
                else -> other
            },
        )
    }
    var custom by rememberSaveable { mutableStateOf(if (initial.isNotBlank() && initial !in presets) initial else "") }
    val chosen = when (selected) {
        none -> ""
        other -> custom.trim()
        else -> presets[selected]
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("কোন পরীক্ষার প্রস্তুতি?") },
        text = {
            Column(
                Modifier
                    .verticalScroll(rememberScrollState())
                    .selectableGroup(),
            ) {
                (presets + listOf("অন্য পরীক্ষা", "এখনো ঠিক করিনি")).forEachIndexed { index, label ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .selectable(selected = selected == index, role = Role.RadioButton, onClick = { selected = index }),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(selected = selected == index, onClick = null)
                        Spacer(Modifier.width(12.dp))
                        Text(label, style = MaterialTheme.typography.bodyLarge)
                    }
                }
                if (selected == other) {
                    OutlinedTextField(
                        value = custom,
                        onValueChange = { custom = it.take(SettingsOptions.MAX_EXAM_NAME_LENGTH) },
                        label = { Text("পরীক্ষার নাম") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(chosen) }, enabled = selected != other || chosen.isNotEmpty()) { Text("সেভ করো") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("থাক") } },
    )
}

/** Clock-face time picker; on short screens (landscape phones) it falls back to typed input. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ReminderTimeDialog(hour: Int, minute: Int, onConfirm: (hour: Int, minute: Int) -> Unit, onDismiss: () -> Unit) {
    val state = rememberTimePickerState(initialHour = hour.coerceIn(0, 23), initialMinute = minute.coerceIn(0, 59), is24Hour = false)
    val short = LocalConfiguration.current.screenHeightDp < 560
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("কখন মনে করিয়ে দেব?") },
        text = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                contentAlignment = Alignment.Center,
            ) {
                if (short) TimeInput(state) else TimePicker(state, layoutType = TimePickerLayoutType.Vertical)
            }
        },
        confirmButton = { TextButton(onClick = { onConfirm(state.hour, state.minute) }) { Text("ঠিক আছে") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("থাক") } },
    )
}

/**
 * Picks the exam date as a local epoch day, today or later. The Material picker works in UTC
 * midnights, which map one-to-one onto epoch days.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ExamDateDialog(initialDay: Long?, today: Long, onConfirm: (Long) -> Unit, onDismiss: () -> Unit) {
    val firstYear = Days.ymd(today).year
    val lastYear = firstYear + 6
    val selectable = remember(today) {
        object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean = utcTimeMillis >= today * Days.MILLIS_PER_DAY
            override fun isSelectableYear(year: Int): Boolean = year in firstYear..lastYear
        }
    }
    // An initial date outside the year range makes the picker throw, so only pass one that fits.
    val initial = initialDay?.takeIf { it >= today && Days.ymd(it).year <= lastYear }
    val short = LocalConfiguration.current.screenHeightDp < 640
    val state = rememberDatePickerState(
        initialSelectedDateMillis = initial?.let { it * Days.MILLIS_PER_DAY },
        yearRange = firstYear..lastYear,
        initialDisplayMode = if (short) DisplayMode.Input else DisplayMode.Picker,
        selectableDates = selectable,
    )
    val picked = state.selectedDateMillis?.let { Math.floorDiv(it, Days.MILLIS_PER_DAY) }
    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = { picked?.let(onConfirm) }, enabled = picked != null && picked >= today) { Text("ঠিক আছে") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("থাক") } },
    ) {
        DatePicker(
            state = state,
            showModeToggle = !short,
            title = {
                Text(
                    text = "পরীক্ষার তারিখ",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(start = 24.dp, end = 12.dp, top = 16.dp),
                )
            },
        )
    }
}

/** "২৪ ডিসেম্বর ২০২৬ · আর ১২ দিন" for a set exam date. */
internal fun examDateSummary(examDay: Long, today: Long): String = "${Bn.date(examDay)} · ${Bn.daysLeft(examDay, today)}"

/** A row of one-tap choices under a label, used for the daily goal. */
@Composable
internal fun LabeledBlock(title: String, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(text = title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        content()
    }
}
