package com.alquranicruqyahhealing.poralekha.feature.flashcards

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BulkCardParserTest {

    @Test
    fun `pipe separated lines become cards with trimmed sides`() {
        val result = BulkCardParser.parse(
            """
            কোষের শক্তিঘর কোনটি? | মাইটোকন্ড্রিয়া
              পানির সংকেত|H₂O  
            """.trimIndent(),
        )
        assertEquals(
            listOf(
                ParsedCard(1, "কোষের শক্তিঘর কোনটি?", "মাইটোকন্ড্রিয়া"),
                ParsedCard(2, "পানির সংকেত", "H₂O"),
            ),
            result.cards,
        )
        assertTrue(result.skipped.isEmpty())
        assertFalse(result.isEmpty)
    }

    @Test
    fun `tab separated columns are accepted and a tab wins over a pipe`() {
        val result = BulkCardParser.parse("DNA\tDeoxyribonucleic acid\n|x| এর মান কী?\tপরম মান | সবসময় অঋণাত্মক")
        assertEquals(
            listOf(
                ParsedCard(1, "DNA", "Deoxyribonucleic acid"),
                ParsedCard(2, "|x| এর মান কী?", "পরম মান | সবসময় অঋণাত্মক"),
            ),
            result.cards,
        )
    }

    @Test
    fun `only the first separator splits, so answers may contain pipes and tabs`() {
        val result = BulkCardParser.parse("তিনটি অবস্থা | কঠিন | তরল | বায়বীয়\nক\tখ\tগ")
        assertEquals("কঠিন | তরল | বায়বীয়", result.cards[0].back)
        assertEquals("ক", result.cards[1].front)
        assertEquals("খ\tগ", result.cards[1].back)
    }

    @Test
    fun `blank lines are ignored but line numbers follow the pasted text`() {
        val result = BulkCardParser.parse("\n\nক | খ\n   \n\nগ | ঘ\n")
        assertEquals(listOf(3, 6), result.cards.map { it.line })
    }

    @Test
    fun `windows line endings and a byte order mark do not leak into cards`() {
        val result = BulkCardParser.parse("\uFEFFক | খ\r\nগ | ঘ\r\n")
        assertEquals(listOf(ParsedCard(1, "ক", "খ"), ParsedCard(2, "গ", "ঘ")), result.cards)
    }

    @Test
    fun `lines that cannot become a card are reported with the reason`() {
        val result = BulkCardParser.parse(
            listOf(
                "শুধু একটা লাইন",
                "| উত্তর আছে প্রশ্ন নেই",
                "প্রশ্ন আছে উত্তর নেই |",
                "ঠিক আছে | হ্যাঁ",
            ).joinToString("\n"),
        )
        assertEquals(listOf(ParsedCard(4, "ঠিক আছে", "হ্যাঁ")), result.cards)
        assertEquals(
            listOf(
                SkippedLine(1, "শুধু একটা লাইন", BulkCardParser.REASON_NO_SEPARATOR),
                SkippedLine(2, "| উত্তর আছে প্রশ্ন নেই", BulkCardParser.REASON_NO_FRONT),
                SkippedLine(3, "প্রশ্ন আছে উত্তর নেই |", BulkCardParser.REASON_NO_BACK),
            ),
            result.skipped,
        )
    }

    @Test
    fun `a question repeated in the paste is imported once`() {
        val result = BulkCardParser.parse("ATP কী? | শক্তির মুদ্রা\natp   কী? | আবার\nঅন্য | প্রশ্ন")
        assertEquals(listOf("ATP কী?", "অন্য"), result.cards.map { it.front })
        assertEquals(listOf(SkippedLine(2, "atp   কী? | আবার", BulkCardParser.REASON_REPEATED)), result.skipped)
    }

    @Test
    fun `questions already in the deck are skipped`() {
        val result = BulkCardParser.parse(
            "রাজধানী | ঢাকা\nনতুন প্রশ্ন | নতুন উত্তর",
            existingFronts = listOf("  রাজধানী ", "অন্য কিছু"),
        )
        assertEquals(listOf("নতুন প্রশ্ন"), result.cards.map { it.front })
        assertEquals(BulkCardParser.REASON_EXISTS, result.skipped.single().reason)
    }

    @Test
    fun `full width and broken bar separators work too`() {
        val result = BulkCardParser.parse("ক ｜ খ\nগ ¦ ঘ")
        assertEquals(listOf("ক" to "খ", "গ" to "ঘ"), result.cards.map { it.front to it.back })
    }

    @Test
    fun `empty input gives an empty result`() {
        assertTrue(BulkCardParser.parse("").isEmpty)
        assertTrue(BulkCardParser.parse(" \n\t\n").isEmpty)
    }
}
