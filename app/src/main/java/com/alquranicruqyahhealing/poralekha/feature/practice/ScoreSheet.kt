package com.alquranicruqyahhealing.poralekha.feature.practice

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

/**
 * What the "ফলাফল লিখে রাখো" sheet records a result for.
 *
 * @param url the test's page key; null lets the student pick a test in the sheet first
 * @param attempt set when an existing result is being edited
 * @param suggestedTotal full marks to pre-fill (the question count the site states)
 */
data class ScoreSheetRequest(
    val url: String?,
    val title: String,
    val attempt: ExamAttemptEntity? = null,
    val suggestedTotal: Int? = null,
) {
    companion object {
        /** Keeps the open sheet, and with it what was typed, through rotation and process death. */
        val Saver: Saver<ScoreSheetRequest?, Any> = listSaver(
            save = { request ->
                if (request == null) emptyList()
                else listOf(
                    request.url,
                    request.title,
                    request.attempt?.let { Json.encodeToString(ExamAttemptEntity.serializer(), it) },
                    request.suggestedTotal,
                )
            },
            restore = { saved ->
                if (saved.isEmpty()) null
                else ScoreSheetRequest(
                    url = saved[0] as String?,
                    title = saved[1] as String,
                    attempt = (saved[2] as String?)?.let { Json.decodeFromString(ExamAttemptEntity.serializer(), it) },
                    suggestedTotal = saved[3] as Int?,
                )
            },
        )
    }
}

/**
 * Bottom sheet for writing down a test result by hand: marks, full marks, optional
 * correct / wrong / skipped counts, time taken and a note. Validates before saving.
 *
 * @param searchTests looks practice pages up for the picker shown when the request has no test
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScoreSheet(
    request: ScoreSheetRequest,
    onDismiss: () -> Unit,
    onSave: (url: String, title: String, entry: ScoreEntry) -> Unit,
    searchTests: (suspend (String) -> List<CatalogPage>)? = null,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val initial = remember(request) {
        request.attempt?.let(ScoreValidator::formOf)
            ?: ScoreForm(total = request.suggestedTotal?.let { Bn.num(it) }.orEmpty())
    }
    var form by rememberSaveable(request, stateSaver = ScoreFormSaver) { mutableStateOf(initial) }
    var errors by remember(request) { mutableStateOf(emptyMap<ScoreField, String>()) }
    var pickedUrl by rememberSaveable(request) { mutableStateOf(request.url) }
    var pickedTitle by rememberSaveable(request) { mutableStateOf(request.title) }
    var pickError by remember(request) { mutableStateOf(false) }
    var saved by remember(request) { mutableStateOf(false) }

    fun edit(field: ScoreField, change: ScoreForm.() -> ScoreForm) {
        form = form.change()
        if (field in errors) errors = errors - field
    }

    fun close() {
        scope.launch { sheetState.hide() }.invokeOnCompletion { onDismiss() }
    }

    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = if (request.attempt != null) "ফলাফল ঠিক করো" else "ফলাফল লিখে রাখো",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.semantics { heading() },
            )

            val url = pickedUrl
            if (url == null) {
                TestPicker(
                    searchTests = searchTests,
                    showError = pickError,
                    onPick = { page ->
                        pickedUrl = SiteUrls.normalise(page.url)
                        pickedTitle = page.name
                        pickError = false
                        if (form.total.isBlank()) {
                            PracticeCatalog.questionCount(page.desc)?.let { count -> form = form.copy(total = Bn.num(count)) }
                        }
                    },
                )
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = pickedTitle,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    if (request.url == null) {
                        IconButton(onClick = { pickedUrl = null }) {
                            Icon(Icons.Filled.Close, contentDescription = "অন্য টেস্ট বেছে নাও")
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                NumberField(
                    value = form.score,
                    onValueChange = { edit(ScoreField.SCORE) { copy(score = it) } },
                    label = "প্রাপ্ত নম্বর",
                    error = errors[ScoreField.SCORE],
                    decimal = true,
                    modifier = Modifier.weight(1f),
                )
                NumberField(
                    value = form.total,
                    onValueChange = { edit(ScoreField.TOTAL) { copy(total = it) } },
                    label = "পূর্ণমান",
                    error = errors[ScoreField.TOTAL],
                    decimal = true,
                    modifier = Modifier.weight(1f),
                )
            }
            val preview = previewPercent(form)
            if (preview != null) {
                Text(
                    text = "মানে ${ExamMath.percentText(preview)} নম্বর",
                    style = MaterialTheme.typography.labelLarge,
                    color = scoreColor(preview),
                )
            }

            Text(
                text = "চাইলে আরও লিখে রাখো",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                NumberField(
                    value = form.correct,
                    onValueChange = { edit(ScoreField.CORRECT) { copy(correct = it) } },
                    label = "সঠিক",
                    error = errors[ScoreField.CORRECT],
                    modifier = Modifier.weight(1f),
                )
                NumberField(
                    value = form.wrong,
                    onValueChange = { edit(ScoreField.WRONG) { copy(wrong = it) } },
                    label = "ভুল",
                    error = errors[ScoreField.WRONG],
                    modifier = Modifier.weight(1f),
                )
                NumberField(
                    value = form.skipped,
                    onValueChange = { edit(ScoreField.SKIPPED) { copy(skipped = it) } },
                    label = "বাদ",
                    error = errors[ScoreField.SKIPPED],
                    modifier = Modifier.weight(1f),
                )
            }
            NumberField(
                value = form.minutes,
                onValueChange = { edit(ScoreField.MINUTES) { copy(minutes = it) } },
                label = "কত মিনিট লেগেছে",
                error = errors[ScoreField.MINUTES],
                decimal = true,
                modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = form.note,
                onValueChange = { edit(ScoreField.NOTE) { copy(note = it) } },
                label = { Text("নোট (কোথায় ভুল হলো, কী শিখলে)") },
                isError = ScoreField.NOTE in errors,
                supportingText = errors[ScoreField.NOTE]?.let { message -> { Text(message) } },
                minLines = 2,
                maxLines = 4,
                modifier = Modifier.fillMaxWidth(),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.End),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TextButton(onClick = ::close) { Text("বাদ দাও") }
                Button(
                    onClick = {
                        val target = pickedUrl
                        val result = ScoreValidator.validate(form)
                        pickError = target == null
                        errors = (result as? ScoreResult.Invalid)?.errors.orEmpty()
                        if (target != null && result is ScoreResult.Valid && !saved) {
                            saved = true // a second tap while the sheet slides away must not save twice
                            onSave(target, pickedTitle, result.entry)
                            close()
                        }
                    },
                ) { Text(if (request.attempt != null) "ঠিক করে রাখো" else "লিখে রাখো") }
            }
        }
    }
}

/** Live "that is 73%" hint while typing; null until both numbers make sense. */
private fun previewPercent(form: ScoreForm): Double? {
    val total = ScoreValidator.parseNumber(form.total)?.takeIf { it > 0 } ?: return null
    val score = ScoreValidator.parseNumber(form.score)?.takeIf { it <= total && it >= -total } ?: return null
    return ExamMath.percent(score, total)
}

@Composable
private fun NumberField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    error: String?,
    modifier: Modifier = Modifier,
    decimal: Boolean = false,
) {
    OutlinedTextField(
        value = value,
        onValueChange = { if (it.length <= 12) onValueChange(it) },
        label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        isError = error != null,
        supportingText = error?.let { message -> { Text(message) } },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (decimal) KeyboardType.Decimal else KeyboardType.Number,
            imeAction = ImeAction.Next,
        ),
        modifier = modifier,
    )
}

/** Search box plus a short result list for choosing which test the result belongs to. */
@Composable
private fun TestPicker(
    searchTests: (suspend (String) -> List<CatalogPage>)?,
    showError: Boolean,
    onPick: (CatalogPage) -> Unit,
) {
    var query by rememberSaveable { mutableStateOf("") }
    val results by produceState<List<CatalogPage>?>(initialValue = null, query, searchTests) {
        if (searchTests == null) {
            value = emptyList()
        } else {
            delay(150) // let fast typing settle
            value = searchTests(query)
        }
    }
    OutlinedTextField(
        value = query,
        onValueChange = { query = it },
        label = { Text("কোন টেস্টের ফলাফল?") },
        placeholder = { Text("টেস্টের নাম লিখে খুঁজো") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        isError = showError,
        supportingText = if (showError) {
            { Text("আগে নিচের তালিকা থেকে একটা টেস্ট বেছে নাও") }
        } else {
            null
        },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
    )
    val found = results
    when {
        found == null -> Text(
            text = "খোঁজা হচ্ছে…",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        found.isEmpty() -> Text(
            text = "এই নামে কোনো টেস্ট পাওয়া যায়নি",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        else -> Column {
            found.forEach { page ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClickLabel = "এই টেস্ট বেছে নাও") { onPick(page) }
                        .heightIn(min = 48.dp)
                        .padding(vertical = 6.dp),
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(page.name, style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(
                        text = listOf(page.kind, page.sectionTitle).filter { it.isNotBlank() }.joinToString(" · "),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                HorizontalDivider()
            }
            Spacer(Modifier.height(4.dp))
        }
    }
}
