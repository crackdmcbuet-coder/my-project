package com.alquranicruqyahhealing.poralekha.feature.practice

import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import java.util.Locale
import kotlin.math.roundToInt

/** The text the student typed into the "ফলাফল লিখে রাখো" sheet. Digits may be Bengali or ASCII. */
data class ScoreForm(
    val score: String = "",
    val total: String = "",
    val correct: String = "",
    val wrong: String = "",
    val skipped: String = "",
    val minutes: String = "",
    val note: String = "",
)

enum class ScoreField { SCORE, TOTAL, CORRECT, WRONG, SKIPPED, MINUTES, NOTE }

/** A validated result, ready to be stored. */
data class ScoreEntry(
    val score: Double,
    val total: Double,
    val correct: Int?,
    val wrong: Int?,
    val skipped: Int?,
    val durationSeconds: Int,
    val note: String,
)

sealed interface ScoreResult {
    data class Valid(val entry: ScoreEntry) : ScoreResult

    /** Bengali message per field that needs fixing. */
    data class Invalid(val errors: Map<ScoreField, String>) : ScoreResult
}

/** Pure validation of the manual score form. */
object ScoreValidator {
    const val MAX_TOTAL = 10_000.0
    const val MAX_COUNT = 10_000
    const val MAX_MINUTES = 600.0
    const val MAX_NOTE = 500

    private val NUMBER = Regex("""-?\d{1,7}(\.\d{1,4})?""")
    private val WHOLE = Regex("""\d{1,7}""")

    /** Plain decimal in Bengali or ASCII digits ("৭২.৫", "-3.25", "72,5"); null when not a number. */
    fun parseNumber(text: String): Double? {
        val t = Bn.toAsciiDigits(text).trim().replace(',', '.').replace('−', '-')
        return if (NUMBER.matches(t)) t.toDoubleOrNull() else null
    }

    fun parseWhole(text: String): Int? {
        val t = Bn.toAsciiDigits(text).trim()
        return if (WHOLE.matches(t)) t.toIntOrNull() else null
    }

    fun validate(form: ScoreForm): ScoreResult {
        val errors = LinkedHashMap<ScoreField, String>()

        val total = parseNumber(form.total)
        when {
            form.total.isBlank() -> errors[ScoreField.TOTAL] = "পূর্ণমান লেখো"
            total == null -> errors[ScoreField.TOTAL] = "শুধু সংখ্যা লেখো"
            total <= 0.0 -> errors[ScoreField.TOTAL] = "পূর্ণমান শূন্যের বেশি হতে হবে"
            total > MAX_TOTAL -> errors[ScoreField.TOTAL] = "পূর্ণমান খুব বেশি হয়ে গেছে"
        }

        val score = parseNumber(form.score)
        val validTotal = total?.takeIf { ScoreField.TOTAL !in errors }
        when {
            form.score.isBlank() -> errors[ScoreField.SCORE] = "কত পেয়েছ লেখো"
            score == null -> errors[ScoreField.SCORE] = "শুধু সংখ্যা লেখো"
            validTotal != null && score > validTotal -> errors[ScoreField.SCORE] = "প্রাপ্ত নম্বর পূর্ণমানের বেশি হতে পারে না"
            validTotal != null && score < -validTotal -> errors[ScoreField.SCORE] = "নম্বরটা ঠিক আছে তো? আবার দেখো"
        }

        val correct = count(form.correct, ScoreField.CORRECT, errors)
        val wrong = count(form.wrong, ScoreField.WRONG, errors)
        val skipped = count(form.skipped, ScoreField.SKIPPED, errors)

        var seconds = 0
        if (form.minutes.isNotBlank()) {
            val minutes = parseNumber(form.minutes)
            when {
                minutes == null -> errors[ScoreField.MINUTES] = "মিনিটে সংখ্যা লেখো"
                minutes < 0.0 -> errors[ScoreField.MINUTES] = "সময় শূন্যের কম হতে পারে না"
                minutes > MAX_MINUTES -> errors[ScoreField.MINUTES] = "${Bn.num(MAX_MINUTES.toInt())} মিনিটের বেশি লেখা যাবে না"
                else -> seconds = (minutes * 60).roundToInt()
            }
        }

        val note = form.note.trim()
        if (note.length > MAX_NOTE) errors[ScoreField.NOTE] = "নোট ${Bn.num(MAX_NOTE)} অক্ষরের মধ্যে রাখো"

        if (errors.isNotEmpty()) return ScoreResult.Invalid(errors)
        return ScoreResult.Valid(
            ScoreEntry(
                score = score!!,
                total = total!!,
                correct = correct,
                wrong = wrong,
                skipped = skipped,
                durationSeconds = seconds,
                note = note,
            ),
        )
    }

    private fun count(text: String, field: ScoreField, errors: MutableMap<ScoreField, String>): Int? {
        if (text.isBlank()) return null
        val value = parseWhole(text)
        when {
            value == null -> errors[field] = "পূর্ণ সংখ্যা লেখো"
            value > MAX_COUNT -> errors[field] = "সংখ্যাটা খুব বড়"
            else -> return value
        }
        return null
    }

    /** The form pre-filled from a stored attempt (for editing). */
    fun formOf(attempt: ExamAttemptEntity): ScoreForm = ScoreForm(
        score = plain(attempt.score),
        total = plain(attempt.total),
        correct = attempt.correct?.let { Bn.num(it) }.orEmpty(),
        wrong = attempt.wrong?.let { Bn.num(it) }.orEmpty(),
        skipped = attempt.skipped?.let { Bn.num(it) }.orEmpty(),
        minutes = if (attempt.durationSeconds > 0) plain(attempt.durationSeconds / 60.0) else "",
        note = attempt.note,
    )

    /** Number as editable text in Bengali digits, without a trailing ".0". */
    fun plain(value: Double): String {
        val text = String.format(Locale.US, "%.2f", value).trimEnd('0').trimEnd('.')
        return Bn.digits(if (text == "-0" || text.isEmpty()) "0" else text)
    }
}
