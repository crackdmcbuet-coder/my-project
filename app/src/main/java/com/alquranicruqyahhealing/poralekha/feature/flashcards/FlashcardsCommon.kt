package com.alquranicruqyahhealing.poralekha.feature.flashcards

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.text.Normalizer
import java.util.TimeZone
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

internal const val MAX_DECK_NAME = 60
internal const val MAX_DECK_DESCRIPTION = 200
internal const val MAX_CARD_TEXT = 4000

/**
 * The current time, emitted again every [periodMillis]: "due" counts are queries against a point
 * in time, so they must be re-asked as time passes (a card answered "again" returns in minutes).
 */
internal fun Clock.ticks(periodMillis: Long = 30_000L): Flow<Long> = flow {
    while (true) {
        emit(now())
        delay(periodMillis)
    }
}

/** Search key: Unicode-normalised, lower-case, Bengali digits folded to ASCII. */
internal fun searchKey(text: String): String =
    Bn.toAsciiDigits(Normalizer.normalize(text, Normalizer.Form.NFKC)).lowercase().trim()

/** Cards whose question or answer contains every word of [query]; all cards for a blank query. */
internal fun filterCards(cards: List<CardEntity>, query: String): List<CardEntity> {
    val words = searchKey(query).split(Regex("\\s+")).filter { it.isNotEmpty() }
    if (words.isEmpty()) return cards
    return cards.filter { card ->
        val haystack = searchKey(card.front + "\n" + card.back)
        words.all { it in haystack }
    }
}

/** "নতুন", "এখন রিভিউ বাকি", "আজ", "আগামীকাল", "৫ দিন পর"… for a card in a list. */
internal fun dueLabel(card: CardEntity, now: Long, zone: TimeZone): String {
    if (card.lastReviewedAt == null) return "নতুন"
    if (card.dueAt <= now) return "এখন রিভিউ বাকি"
    return whenLabel(card.dueAt, now, zone)
}

/** A future moment in words: "১০ মিনিট পর", "২ ঘণ্টা পর", "আগামীকাল", "৫ দিন পর", a date. */
internal fun whenLabel(at: Long, now: Long, zone: TimeZone): String {
    val day = Days.epochDay(at, zone)
    val today = Days.epochDay(now, zone)
    if (day != today) return Bn.relativeDay(day, today)
    val minutes = ((at - now + 59_999L) / 60_000L).coerceAtLeast(1)
    return if (minutes < 60) "${Bn.num(minutes)} মিনিট পর" else "${Bn.num(minutes / 60)} ঘণ্টা পর"
}

/** Create or rename a deck. [onSave] gets the trimmed name and description. */
@Composable
internal fun DeckEditDialog(
    title: String,
    initialName: String,
    initialDescription: String,
    confirmLabel: String,
    onDismiss: () -> Unit,
    onSave: (name: String, description: String) -> Unit,
) {
    var name by rememberSaveable { mutableStateOf(initialName) }
    var description by rememberSaveable { mutableStateOf(initialDescription) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it.take(MAX_DECK_NAME).replace("\n", " ") },
                    label = { Text("ডেকের নাম") },
                    placeholder = { Text("যেমন: জীববিজ্ঞান ১ম পত্র") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it.take(MAX_DECK_DESCRIPTION) },
                    label = { Text("বিবরণ (না দিলেও চলবে)") },
                    maxLines = 3,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onSave(name.trim(), description.trim()) }, enabled = name.isNotBlank()) {
                Text(confirmLabel)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("বাতিল") } },
    )
}

/** Add or edit one card: question and answer, both multi-line. */
@Composable
internal fun CardEditDialog(
    title: String,
    initialFront: String,
    initialBack: String,
    confirmLabel: String,
    onDismiss: () -> Unit,
    onSave: (front: String, back: String) -> Unit,
    onDelete: (() -> Unit)? = null,
) {
    var front by rememberSaveable { mutableStateOf(initialFront) }
    var back by rememberSaveable { mutableStateOf(initialBack) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedTextField(
                    value = front,
                    onValueChange = { front = it.take(MAX_CARD_TEXT) },
                    label = { Text("প্রশ্ন (সামনের পিঠ)") },
                    minLines = 2,
                    maxLines = 6,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 80.dp),
                )
                OutlinedTextField(
                    value = back,
                    onValueChange = { back = it.take(MAX_CARD_TEXT) },
                    label = { Text("উত্তর (পেছনের পিঠ)") },
                    minLines = 2,
                    maxLines = 8,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 80.dp),
                )
                if (onDelete != null) {
                    TextButton(onClick = onDelete) {
                        Text("কার্ডটা মুছে ফেলো", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onSave(front.trim(), back.trim()) },
                enabled = front.isNotBlank() && back.isNotBlank(),
            ) { Text(confirmLabel) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("বাতিল") } },
    )
}

/** "Are you sure" for deleting a deck with everything in it. */
@Composable
internal fun DeleteDeckDialog(deckName: String, cardCount: Int, onDismiss: () -> Unit, onConfirm: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("ডেক মুছে ফেলবে?") },
        text = {
            Text(
                if (cardCount > 0) "“$deckName” ডেক আর এর ${Bn.count(cardCount, "কার্ড")} মুছে যাবে। এটা আর ফেরানো যাবে না।"
                else "“$deckName” ডেকটা মুছে যাবে।",
            )
        },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text("মুছে ফেলো", color = MaterialTheme.colorScheme.error) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("বাতিল") } },
    )
}
