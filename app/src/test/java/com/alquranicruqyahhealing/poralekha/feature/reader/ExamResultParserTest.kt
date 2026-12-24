package com.alquranicruqyahhealing.poralekha.feature.reader

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The fixtures are what the injected observer really posted when the site's own test engine
 * (from the saved pages class8-admission/bangla-01.html and medical-model-test/full-01.html) was
 * driven to a submission; the expected numbers are the ones those pages showed on their result
 * screen for the same answers.
 */
class ExamResultParserTest {
    private fun fixture(name: String): String =
        checkNotNull(javaClass.getResource("/fixtures/$name")) { name }.readText(Charsets.UTF_8)

    @Test
    fun `class 8 test without negative marking`() {
        // The page showed "২৯ / ৫৪": ২৯ সঠিক, ১৪ ভুল, ১১ উত্তর দেননি, ৮ মি.
        val result = checkNotNull(ExamResultParser.parse(fixture("reader-exam-c8.json")))
        assertEquals("c8.c8-bangla-01", result.key)
        assertEquals("বাংলা · মডেল টেস্ট ১", result.title)
        assertEquals(29.0, result.score, 0.0)
        assertEquals(54.0, result.total, 0.0)
        assertEquals(29, result.correct)
        assertEquals(14, result.wrong)
        assertEquals(11, result.skipped)
        assertEquals(486, result.durationSeconds)
        assertEquals(0.0, result.negative, 0.0)
        assertFalse(result.autoSubmitted)
        assertEquals("", result.note)
        assertEquals("c8.c8-bangla-01@1798100486000", result.submissionId)
    }

    @Test
    fun `medical model test with negative marking`() {
        // The page showed "৪৬.২৫ / ১০০": ৫৩ সঠিক, ২৭ ভুল (−০.২৫), ২০ উত্তর দেননি, ১৫ মি.
        val result = checkNotNull(ExamResultParser.parse(fixture("reader-exam-mts-negative.json")))
        assertEquals("mts.full-01", result.key)
        assertEquals("ফুল মডেল টেস্ট ১", result.title)
        assertEquals(46.25, result.score, 0.0)
        assertEquals(100.0, result.total, 0.0)
        assertEquals(53, result.correct)
        assertEquals(27, result.wrong)
        assertEquals(20, result.skipped)
        assertEquals(900, result.durationSeconds)
        assertEquals(0.25, result.negative, 0.0)
        assertEquals("ভুল উত্তরে −০.২৫", result.note)
    }

    @Test
    fun `a test submitted by the page when time ran out uses the full duration`() {
        // The page showed "৫৩ / ১০০" and ৬০ মি with the chip "সময় শেষে নিজে থেকে জমা".
        val result = checkNotNull(ExamResultParser.parse(fixture("reader-exam-mts-auto.json")))
        assertEquals(53.0, result.score, 0.0)
        assertEquals(60 * 60, result.durationSeconds)
        assertTrue(result.autoSubmitted)
        assertEquals("সময় শেষে নিজে থেকে জমা", result.note)
    }

    private fun payload(
        key: String = "c8.t1",
        answers: String = "[0,1,-1,2]",
        answerKey: String = "[0,2,1,2]",
        startedAt: String = "1798100000000",
        submittedAt: String = "1798100090500",
        neg: String = "0.25",
        id: String = "\"t1\"",
        minutes: String = "40",
        type: String = "exam",
        extra: String = "",
    ) = """{"type":"$type","key":"$key","state":{"answers":$answers,"startedAt":$startedAt,"submittedAt":$submittedAt,"neg":$neg,"auto":false$extra},"answerKey":$answerKey,"meta":{"id":$id,"title":" পরীক্ষা ","minutes":$minutes}}"""

    @Test
    fun `scores like the page does - correct minus wrong times the penalty, out of the question count`() {
        val result = checkNotNull(ExamResultParser.parse(payload()))
        assertEquals(2, result.correct)
        assertEquals(1, result.wrong)
        assertEquals(1, result.skipped)
        assertEquals(1.75, result.score, 0.0)
        assertEquals(4.0, result.total, 0.0)
        assertEquals(90, result.durationSeconds)
        assertEquals("পরীক্ষা", result.title)
    }

    @Test
    fun `score can go below zero and is rounded to two decimals like the page`() {
        val result = checkNotNull(ExamResultParser.parse(payload(answers = "[1,1,0]", answerKey = "[0,0,1]", neg = "0.333")))
        assertEquals(0, result.correct)
        assertEquals(3, result.wrong)
        assertEquals(-1.0, result.score, 0.0)
    }

    @Test
    fun `time used never exceeds the length of the test`() {
        val result = checkNotNull(ExamResultParser.parse(payload(submittedAt = "1798109999000", minutes = "40")))
        assertEquals(40 * 60, result.durationSeconds)
    }

    @Test
    fun `anything that is not exactly a submitted test is dropped, not guessed`() {
        val bad = mapOf(
            "not json" to "certainly not json",
            "an array" to "[1,2,3]",
            "another message type" to payload(type = "scroll"),
            "answers and key of different length" to payload(answers = "[0,1]"),
            "no questions" to payload(answers = "[]", answerKey = "[]"),
            "an answer that is not a number" to payload(answers = "[0,\"1\",-1,2]"),
            "a fractional answer" to payload(answers = "[0,1.5,-1,2]"),
            "an answer out of range" to payload(answers = "[0,99,-1,2]"),
            "a missing answer key entry" to payload(answerKey = "[0,null,1,2]"),
            "an answer key that is not a list" to payload(answerKey = "{}"),
            "not submitted" to payload(submittedAt = "null"),
            "submitted before it started" to payload(submittedAt = "1798099999999"),
            "a start time that is no timestamp" to payload(startedAt = "12"),
            "no penalty information" to payload(neg = "null"),
            "a negative penalty" to payload(neg = "-1"),
            "a penalty given as text" to payload(neg = "\"0.25\""),
            "no test length" to payload(minutes = "null"),
            "a zero test length" to payload(minutes = "0"),
            "a key that belongs to another test" to payload(key = "c8.other"),
            "a key that is only the id" to payload(key = "t1"),
            "a key with odd characters" to payload(key = "c8.<script>t1"),
            "no id" to payload(id = "\"\""),
            "an id that is not text" to payload(id = "7"),
        )
        for ((why, message) in bad) assertNull(why, ExamResultParser.parse(message))
        assertNotNull(ExamResultParser.parse(payload()))
    }

    @Test
    fun `oversized messages are refused before parsing`() {
        val padding = "\"x\":\"" + "a".repeat(ExamResultParser.MAX_PAYLOAD_CHARS) + "\""
        assertNull(ExamResultParser.parse(payload(extra = ",$padding")))
    }
}
