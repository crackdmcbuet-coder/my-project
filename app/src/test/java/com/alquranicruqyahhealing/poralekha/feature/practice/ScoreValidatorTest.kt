package com.alquranicruqyahhealing.poralekha.feature.practice

import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ScoreValidatorTest {
    private fun valid(form: ScoreForm): ScoreEntry {
        val result = ScoreValidator.validate(form)
        assertTrue("expected valid but was $result", result is ScoreResult.Valid)
        return (result as ScoreResult.Valid).entry
    }

    private fun errors(form: ScoreForm): Map<ScoreField, String> {
        val result = ScoreValidator.validate(form)
        assertTrue("expected invalid but was $result", result is ScoreResult.Invalid)
        return (result as ScoreResult.Invalid).errors
    }

    @Test
    fun `numbers may be typed in Bengali or ASCII digits`() {
        assertEquals(72.5, ScoreValidator.parseNumber("৭২.৫")!!, 1e-9)
        assertEquals(72.5, ScoreValidator.parseNumber(" 72.5 ")!!, 1e-9)
        assertEquals(72.5, ScoreValidator.parseNumber("72,5")!!, 1e-9)
        assertEquals(-3.25, ScoreValidator.parseNumber("-৩.২৫")!!, 1e-9)
        assertEquals(100.0, ScoreValidator.parseNumber("১০০")!!, 1e-9)
        assertEquals(45, ScoreValidator.parseWhole("৪৫"))
    }

    @Test
    fun `things that only look like numbers are rejected`() {
        for (text in listOf("", " ", "abc", "১২ক", "1e3", "NaN", "Infinity", "0x10", "1.2.3", "--5", "5-", ".5", "5.", "12345678")) {
            assertNull(text, ScoreValidator.parseNumber(text))
        }
        for (text in listOf("", "-1", "1.5", "১.৫", "ten")) assertNull(text, ScoreValidator.parseWhole(text))
    }

    @Test
    fun `score and full marks are enough`() {
        val entry = valid(ScoreForm(score = "৭২.৫", total = "১০০"))
        assertEquals(ScoreEntry(72.5, 100.0, null, null, null, 0, ""), entry)
    }

    @Test
    fun `every optional field is parsed`() {
        val entry = valid(
            ScoreForm(score = "68.75", total = "100", correct = "৭৫", wrong = "২৫", skipped = "0", minutes = "৪৭.৫", note = "  জীববিজ্ঞানে ভুল বেশি  "),
        )
        assertEquals(68.75, entry.score, 1e-9)
        assertEquals(75, entry.correct)
        assertEquals(25, entry.wrong)
        assertEquals(0, entry.skipped)
        assertEquals(47 * 60 + 30, entry.durationSeconds)
        assertEquals("জীববিজ্ঞানে ভুল বেশি", entry.note)
    }

    @Test
    fun `negative marking can push the score below zero but not below minus full marks`() {
        assertEquals(-12.5, valid(ScoreForm(score = "-12.5", total = "100")).score, 1e-9)
        assertEquals(setOf(ScoreField.SCORE), errors(ScoreForm(score = "-101", total = "100")).keys)
    }

    @Test
    fun `missing and impossible values are reported per field`() {
        assertEquals(setOf(ScoreField.TOTAL, ScoreField.SCORE), errors(ScoreForm()).keys)
        assertEquals("পূর্ণমান লেখো", errors(ScoreForm(score = "5")).getValue(ScoreField.TOTAL))
        assertEquals("কত পেয়েছ লেখো", errors(ScoreForm(total = "100")).getValue(ScoreField.SCORE))
        assertEquals(setOf(ScoreField.SCORE), errors(ScoreForm(score = "101", total = "100")).keys)
        assertEquals(setOf(ScoreField.TOTAL), errors(ScoreForm(score = "0", total = "0")).keys)
        assertEquals(setOf(ScoreField.TOTAL), errors(ScoreForm(score = "5", total = "-10")).keys)
        assertEquals(setOf(ScoreField.TOTAL), errors(ScoreForm(score = "5", total = "10001")).keys)
        assertEquals(setOf(ScoreField.SCORE), errors(ScoreForm(score = "বারো", total = "100")).keys)
    }

    @Test
    fun `a wrong total does not also blame the score`() {
        // The score cannot be judged against a total that is itself invalid.
        assertEquals(setOf(ScoreField.TOTAL), errors(ScoreForm(score = "50", total = "abc")).keys)
    }

    @Test
    fun `optional fields are validated when filled in`() {
        val base = ScoreForm(score = "50", total = "100")
        assertEquals(setOf(ScoreField.CORRECT), errors(base.copy(correct = "1.5")).keys)
        assertEquals(setOf(ScoreField.WRONG), errors(base.copy(wrong = "-2")).keys)
        assertEquals(setOf(ScoreField.SKIPPED), errors(base.copy(skipped = "অনেক")).keys)
        assertEquals(setOf(ScoreField.CORRECT), errors(base.copy(correct = "10001")).keys)
        assertEquals(setOf(ScoreField.MINUTES), errors(base.copy(minutes = "-1")).keys)
        assertEquals(setOf(ScoreField.MINUTES), errors(base.copy(minutes = "601")).keys)
        assertEquals(setOf(ScoreField.MINUTES), errors(base.copy(minutes = "এক ঘণ্টা")).keys)
        assertEquals(setOf(ScoreField.NOTE), errors(base.copy(note = "ক".repeat(501))).keys)
        assertEquals(500, valid(base.copy(note = "ক".repeat(500))).note.length)
        assertEquals(600 * 60, valid(base.copy(minutes = "600")).durationSeconds)
    }

    @Test
    fun `a stored attempt becomes an editable form and validates back to the same values`() {
        val attempt = ExamAttemptEntity(
            id = 7,
            url = "u",
            title = "ফুল মডেল টেস্ট ১",
            takenAt = 1_000,
            score = 68.75,
            total = 100.0,
            correct = 75,
            wrong = 25,
            skipped = null,
            durationSeconds = 45 * 60,
            note = "নোট",
        )
        val form = ScoreValidator.formOf(attempt)
        assertEquals(ScoreForm(score = "৬৮.৭৫", total = "১০০", correct = "৭৫", wrong = "২৫", skipped = "", minutes = "৪৫", note = "নোট"), form)
        assertEquals(ScoreEntry(68.75, 100.0, 75, 25, null, 45 * 60, "নোট"), valid(form))

        val untimed = ScoreValidator.formOf(attempt.copy(durationSeconds = 0, score = -2.0))
        assertEquals("", untimed.minutes)
        assertEquals("-২", untimed.score)
    }
}
