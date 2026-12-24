package com.alquranicruqyahhealing.poralekha.feature.planner

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.feature.timer.MinuteStepper

private const val MAX_TASK_LENGTH = 200
private const val MAX_EXAM_NAME_LENGTH = 60

/** Text entry for a new task or a rename. [onPickPages] adds the "choose pages from the books" way in. */
@Composable
internal fun TaskTextDialog(
    title: String,
    subtitle: String?,
    initial: String,
    confirmLabel: String,
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit,
    onPickPages: (() -> Unit)? = null,
) {
    var text by rememberSaveable { mutableStateOf(initial) }
    val focus = remember { FocusRequester() }
    val valid = text.isNotBlank()
    LaunchedEffect(Unit) { runCatching { focus.requestFocus() } }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column {
                if (subtitle != null) {
                    Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(12.dp))
                }
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it.take(MAX_TASK_LENGTH) },
                    label = { Text("কী করবে?") },
                    placeholder = { Text("যেমন: রসায়ন ২য় পত্র অধ্যায় ৩ রিভিশন") },
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences, imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { if (valid) onConfirm(text) }),
                    maxLines = 4,
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focus),
                )
                if (onPickPages != null) {
                    Spacer(Modifier.height(12.dp))
                    OutlinedButton(onClick = onPickPages, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.AutoMirrored.Outlined.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("বইয়ের পেজ বেছে নাও")
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = { onConfirm(text) }, enabled = valid) { Text(confirmLabel) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("বাদ দাও") } },
    )
}

/** A calendar date picker working in epoch days. [minDay] greys out everything before it. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DayPickerDialog(initialDay: Long, minDay: Long?, onPick: (Long) -> Unit, onDismiss: () -> Unit) {
    val start = if (minDay != null) maxOf(initialDay, minDay) else initialDay
    val selectable = remember(minDay) {
        object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean =
                minDay == null || Math.floorDiv(utcTimeMillis, Days.MILLIS_PER_DAY) >= minDay

            override fun isSelectableYear(year: Int): Boolean = minDay == null || year >= Days.ymd(minDay).year
        }
    }
    // The picker works in UTC midnights, which is exactly an epoch day times the day length.
    val state = rememberDatePickerState(initialSelectedDateMillis = start * Days.MILLIS_PER_DAY, selectableDates = selectable)
    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = { state.selectedDateMillis?.let { onPick(Math.floorDiv(it, Days.MILLIS_PER_DAY)) } },
                enabled = state.selectedDateMillis != null,
            ) { Text("ঠিক আছে") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("বাদ দাও") } },
    ) {
        DatePicker(state = state)
    }
}

/** Exam name and date for the countdown; "মুছে ফেলো" clears both. */
@Composable
internal fun ExamDialog(
    initialName: String,
    initialDay: Long?,
    today: Long,
    onSave: (name: String, day: Long?) -> Unit,
    onDismiss: () -> Unit,
) {
    var name by rememberSaveable { mutableStateOf(initialName) }
    var day by rememberSaveable { mutableStateOf(initialDay) }
    var pickingDay by rememberSaveable { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("পরীক্ষার কাউন্টডাউন") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it.take(MAX_EXAM_NAME_LENGTH) },
                    label = { Text("কোন পরীক্ষা?") },
                    placeholder = { Text("যেমন: মেডিকেল ভর্তি পরীক্ষা") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(12.dp))
                OutlinedButton(onClick = { pickingDay = true }, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Outlined.Event, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(day?.let { "তারিখ: ${Bn.date(it)}" } ?: "তারিখ বেছে নাও")
                }
                day?.let {
                    Text(
                        text = Bn.daysLeft(it, today),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp),
                    )
                }
                if (initialDay != null) {
                    TextButton(onClick = { onSave("", null) }, modifier = Modifier.padding(top = 4.dp)) { Text("কাউন্টডাউন মুছে ফেলো") }
                }
            }
        },
        confirmButton = { TextButton(onClick = { onSave(name, day) }, enabled = day != null) { Text("সেভ করো") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("বাদ দাও") } },
    )
    if (pickingDay) {
        DayPickerDialog(
            initialDay = day ?: today,
            minDay = today,
            onPick = {
                day = it
                pickingDay = false
            },
            onDismiss = { pickingDay = false },
        )
    }
}

@Composable
internal fun GoalDialog(initialMinutes: Int, onSave: (Int) -> Unit, onDismiss: () -> Unit) {
    var minutes by rememberSaveable { mutableStateOf(initialMinutes) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("দিনে কতক্ষণ পড়তে চাও?") },
        text = {
            Column {
                MinuteStepper(label = "দিনের লক্ষ্য", minutes = minutes, step = 15, range = 15..720, onChange = { minutes = it })
                Text(
                    text = "${Bn.durationLong(minutes * 60L)} — অ্যাপের ভেতরে পড়া, অনুশীলন, ফোকাস টাইমার আর ফ্ল্যাশকার্ডের সময় মিলিয়ে গোনা হয়।",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
        },
        confirmButton = { TextButton(onClick = { onSave(minutes) }) { Text("সেভ করো") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("বাদ দাও") } },
    )
}

/** Time of the daily reminder: a clock dial where it fits, plain hour and minute fields otherwise. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ReminderTimeDialog(hour: Int, minute: Int, onPick: (hour: Int, minute: Int) -> Unit, onDismiss: () -> Unit) {
    val state = rememberTimePickerState(initialHour = hour, initialMinute = minute, is24Hour = false)
    val configuration = LocalConfiguration.current
    val roomForDial = configuration.screenWidthDp >= 360 && configuration.screenHeightDp >= 640
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("কখন মনে করিয়ে দেব?") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                if (roomForDial) TimePicker(state = state) else TimeInput(state = state)
                Row(Modifier.padding(top = 8.dp)) {
                    Text(
                        text = "বেছে নেওয়া সময়: ${Bn.timeOfDay(state.hour, state.minute)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        },
        confirmButton = { TextButton(onClick = { onPick(state.hour, state.minute) }) { Text("ঠিক আছে") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("বাদ দাও") } },
    )
}
