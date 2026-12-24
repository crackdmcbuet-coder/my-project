package com.alquranicruqyahhealing.poralekha.feature.notes

import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import java.text.Normalizer

internal const val MAX_NOTE_TITLE = 120
internal const val MAX_NOTE_BODY = 100_000
internal const val MAX_NOTE_TAG = 30
internal const val MAX_CARD_TEXT = 4000
internal const val UNTITLED_NOTE = "শিরোনামহীন নোট"

/** What the notes list is narrowed by. */
data class NoteQuery(
    val text: String = "",
    /** Null = every tag. */
    val tag: String? = null,
    /** Only notes attached to a page of the site. */
    val linkedOnly: Boolean = false,
) {
    val isActive: Boolean get() = text.isNotBlank() || tag != null || linkedOnly
}

/** Pure search and filter over the notes list; the order of the input (pinned first) is kept. */
object NoteFilter {
    fun apply(notes: List<NoteEntity>, query: NoteQuery): List<NoteEntity> {
        val words = key(query.text).split(Regex("\\s+")).filter { it.isNotEmpty() }
        if (words.isEmpty() && query.tag == null && !query.linkedOnly) return notes
        return notes.filter { note ->
            (query.tag == null || note.tag == query.tag) &&
                (!query.linkedOnly || !note.pageUrl.isNullOrBlank()) &&
                (words.isEmpty() || key(searchable(note)).let { text -> words.all { it in text } })
        }
    }

    private fun searchable(note: NoteEntity): String =
        listOf(note.title, note.body, note.tag, note.pageTitle.orEmpty()).joinToString("\n")

    /** Unicode-normalised, lower-case, Bengali digits folded to ASCII (so "৫" finds "5"). */
    fun key(text: String): String =
        Bn.toAsciiDigits(Normalizer.normalize(text, Normalizer.Form.NFKC)).lowercase().trim()
}

/** The title to show in lists: the note's title, else its first line of text. */
fun NoteEntity.displayTitle(): String =
    title.trim().ifEmpty { firstLine(body).take(MAX_NOTE_TITLE).ifEmpty { UNTITLED_NOTE } }

/** The text under the title in lists; the first line is left out when it already serves as the title. */
fun NoteEntity.previewText(): String {
    val text = body.trim()
    if (title.isNotBlank()) return text
    val first = firstLine(text)
    return text.substringAfter(first, "").trim()
}

private fun firstLine(text: String): String = text.lineSequence().map { it.trim() }.firstOrNull { it.isNotEmpty() }.orEmpty()

/** Front and back of a card proposed from a note. */
data class FlashcardDraft(val front: String, val back: String)

object NoteFlashcard {
    /**
     * Proposes a card from a note. With text selected in the body (a non-empty range
     * [selectionStart]..[selectionEnd]) the selection becomes the answer and the note's title the
     * question. Without a selection the whole note is used: title → question, body → answer; a
     * note without a title gives its first line as the question and the rest as the answer.
     * The student edits both before saving.
     */
    fun draft(title: String, body: String, selectionStart: Int = 0, selectionEnd: Int = 0): FlashcardDraft {
        val from = minOf(selectionStart, selectionEnd).coerceIn(0, body.length)
        val to = maxOf(selectionStart, selectionEnd).coerceIn(0, body.length)
        val selected = body.substring(from, to).trim()
        val heading = title.trim()

        val (front, back) = when {
            selected.isNotEmpty() -> heading to selected
            heading.isNotEmpty() -> heading to body.trim()
            else -> {
                val text = body.trim()
                val first = firstLine(text)
                first to text.substringAfter(first, "").trim()
            }
        }
        return FlashcardDraft(front.take(MAX_CARD_TEXT), back.take(MAX_CARD_TEXT))
    }

    /** True when the range covers some non-blank text of [body]. */
    fun hasSelection(body: String, selectionStart: Int, selectionEnd: Int): Boolean {
        val from = minOf(selectionStart, selectionEnd).coerceIn(0, body.length)
        val to = maxOf(selectionStart, selectionEnd).coerceIn(0, body.length)
        return body.substring(from, to).isNotBlank()
    }
}

object NoteShare {
    /** The plain text handed to other apps: title, body and where the note was taken. */
    fun text(title: String, body: String, pageTitle: String?, pageUrl: String?): String = buildString {
        if (title.isNotBlank()) append(title.trim())
        if (body.isNotBlank()) {
            if (isNotEmpty()) append("\n\n")
            append(body.trim())
        }
        if (!pageUrl.isNullOrBlank()) {
            if (isNotEmpty()) append("\n\n")
            append("— ")
            if (!pageTitle.isNullOrBlank()) append(pageTitle.trim()).append("\n")
            append(pageUrl)
        }
    }
}
