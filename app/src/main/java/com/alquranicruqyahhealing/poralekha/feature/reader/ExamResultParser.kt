package com.alquranicruqyahhealing.poralekha.feature.reader

import com.alquranicruqyahhealing.poralekha.core.util.Bn
import kotlin.math.roundToInt
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.doubleOrNull

/** A submitted test of the site, scored exactly the way the page's own result view scores it. */
data class ExamResult(
    /** localStorage key of the test, e.g. "c8.c8-bangla-01" or "mts.full-01". */
    val key: String,
    val submittedAt: Long,
    val title: String,
    val score: Double,
    val total: Double,
    val correct: Int,
    val wrong: Int,
    val skipped: Int,
    val durationSeconds: Int,
    /** Marks cut per wrong answer (0 = none). */
    val negative: Double,
    val autoSubmitted: Boolean,
) {
    /** One submission of one test: used to record it only once. */
    val submissionId: String get() = "$key@$submittedAt"

    val note: String
        get() = listOfNotNull(
            if (negative > 0) "ভুল উত্তরে −${Bn.num(negative, 2)}" else null,
            if (autoSubmitted) "সময় শেষে নিজে থেকে জমা" else null,
        ).joinToString(" · ")
}

/**
 * Validates and scores the message the injected observer posts when a test is submitted.
 *
 * The site's timed tests (class 8: key `c8.<id>`, medical model tests: key `mts.<id>`) share one
 * engine. On submit it stores `{answers:[…], flags, cur, endsAt, startedAt, neg, submittedAt,
 * auto}` in localStorage; the answer key lives in the page (`EXAM[i].a`) and the length of the
 * test in `META.minutes`. The page shows `correct − wrong × neg` out of the question count and
 * `min(duration, submittedAt − startedAt)` as the time used. The observer sends the stored
 * state together with the answer key and META; everything is checked here, and anything that
 * does not fit this exact shape is dropped rather than guessed.
 */
object ExamResultParser {
    const val MAX_PAYLOAD_CHARS = 200_000
    const val TYPE = "exam"
    private const val MAX_QUESTIONS = 500
    private const val MAX_OPTION = 25
    private const val MAX_MINUTES = 24 * 60
    private const val MIN_EPOCH_MS = 1_500_000_000_000L // 2017
    private const val MAX_EPOCH_MS = 4_102_444_800_000L // 2100
    private val KEY = Regex("^[A-Za-z0-9][A-Za-z0-9_.:-]{0,99}$")
    private val json = Json

    fun parse(payload: String): ExamResult? {
        if (payload.length > MAX_PAYLOAD_CHARS) return null
        val root = runCatching { json.parseToJsonElement(payload) }.getOrNull() as? JsonObject ?: return null
        return runCatching { parse(root) }.getOrNull()
    }

    private fun parse(root: JsonObject): ExamResult? {
        if (root.string("type") != TYPE) return null
        val key = root.string("key")?.takeIf { KEY.matches(it) } ?: return null
        val state = root["state"] as? JsonObject ?: return null
        val meta = root["meta"] as? JsonObject ?: return null
        val answerKey = (root["answerKey"] as? JsonArray)?.ints(0..MAX_OPTION) ?: return null
        val answers = (state["answers"] as? JsonArray)?.ints(-1..MAX_OPTION) ?: return null
        if (answerKey.isEmpty() || answerKey.size > MAX_QUESTIONS || answers.size != answerKey.size) return null

        // The key is "<prefix>.<META.id>": the stored state must belong to the test on screen.
        val id = meta.string("id")?.takeIf { it.isNotBlank() } ?: return null
        if (!key.endsWith(id) || key.length <= id.length) return null

        val startedAt = state.epochMillis("startedAt") ?: return null
        val submittedAt = state.epochMillis("submittedAt") ?: return null
        if (submittedAt < startedAt) return null
        val negative = state.number("neg")?.takeIf { it in 0.0..5.0 } ?: return null
        val minutes = meta.number("minutes")?.takeIf { it > 0 && it <= MAX_MINUTES } ?: return null

        var correct = 0
        var wrong = 0
        for (i in answers.indices) {
            val answer = answers[i]
            if (answer == answerKey[i]) correct++ else if (answer >= 0) wrong++
        }
        val total = answers.size
        val usedMs = minOf((minutes * 60_000).toLong(), submittedAt - startedAt)
        return ExamResult(
            key = key,
            submittedAt = submittedAt,
            title = meta.string("title").orEmpty().trim().take(200),
            score = ((correct - wrong * negative) * 100).roundToInt() / 100.0,
            total = total.toDouble(),
            correct = correct,
            wrong = wrong,
            skipped = total - correct - wrong,
            durationSeconds = (usedMs / 1000).toInt(),
            negative = negative,
            autoSubmitted = (state["auto"] as? JsonPrimitive)?.booleanOrNull == true,
        )
    }

    private fun JsonObject.string(name: String): String? =
        (this[name] as? JsonPrimitive)?.takeIf { it.isString }?.content

    private fun JsonObject.number(name: String): Double? =
        (this[name] as? JsonPrimitive)?.takeIf { !it.isString }?.doubleOrNull?.takeIf { it.isFinite() }

    private fun JsonObject.epochMillis(name: String): Long? =
        number(name)?.takeIf { it >= MIN_EPOCH_MS && it <= MAX_EPOCH_MS }?.toLong()

    /** All elements as whole numbers inside [range]; null when any element is something else. */
    private fun JsonArray.ints(range: IntRange): List<Int>? {
        val out = ArrayList<Int>(size)
        for (element: JsonElement in this) {
            val value = (element as? JsonPrimitive)?.takeIf { !it.isString }?.doubleOrNull ?: return null
            if (value != Math.floor(value) || value < range.first || value > range.last) return null
            out += value.toInt()
        }
        return out
    }
}
