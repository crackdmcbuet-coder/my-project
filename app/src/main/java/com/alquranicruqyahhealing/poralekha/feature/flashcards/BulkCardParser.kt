package com.alquranicruqyahhealing.poralekha.feature.flashcards

/** One card read from pasted text. [line] is the 1-based line it came from. */
data class ParsedCard(val line: Int, val front: String, val back: String)

/** A line that will not become a card, and why (shown in the import preview). */
data class SkippedLine(val line: Int, val text: String, val reason: String)

data class BulkParseResult(val cards: List<ParsedCard>, val skipped: List<SkippedLine>) {
    val isEmpty: Boolean get() = cards.isEmpty() && skipped.isEmpty()
}

/**
 * Turns pasted lines into cards. Each line is one card, written as `প্রশ্ন | উত্তর` or as two
 * tab-separated columns (what a spreadsheet or Anki export gives). The first separator splits
 * the line, so an answer may itself contain `|`. A tab wins over `|` when a line has both.
 * Blank lines are ignored; lines without a separator, with an empty side, or repeating a
 * question that is already in the paste or in the deck are reported as skipped.
 */
object BulkCardParser {
    const val REASON_NO_SEPARATOR = "‘|’ বা ট্যাব নেই"
    const val REASON_NO_FRONT = "প্রশ্ন ফাঁকা"
    const val REASON_NO_BACK = "উত্তর ফাঁকা"
    const val REASON_REPEATED = "একই প্রশ্ন আবার এসেছে"
    const val REASON_EXISTS = "ডেকে আগে থেকেই আছে"

    private val SEPARATORS = charArrayOf('|', '｜', '¦')

    fun parse(text: String, existingFronts: Collection<String> = emptyList()): BulkParseResult {
        val cards = ArrayList<ParsedCard>()
        val skipped = ArrayList<SkippedLine>()
        val existing = existingFronts.mapTo(HashSet()) { key(it) }
        val seen = HashSet<String>()

        text.lineSequence().forEachIndexed { index, raw ->
            val number = index + 1
            val line = raw.trim().trim('\uFEFF').trim()
            if (line.isEmpty()) return@forEachIndexed

            val tab = line.indexOf('\t')
            val at = if (tab >= 0) tab else line.indexOfAny(SEPARATORS)
            if (at < 0) {
                skipped += SkippedLine(number, line, REASON_NO_SEPARATOR)
                return@forEachIndexed
            }
            val front = line.substring(0, at).trim()
            val back = line.substring(at + 1).trim()
            val reason = when {
                front.isEmpty() -> REASON_NO_FRONT
                back.isEmpty() -> REASON_NO_BACK
                key(front) in existing -> REASON_EXISTS
                !seen.add(key(front)) -> REASON_REPEATED
                else -> null
            }
            if (reason != null) skipped += SkippedLine(number, line, reason) else cards += ParsedCard(number, front, back)
        }
        return BulkParseResult(cards, skipped)
    }

    /** Questions are compared ignoring case and repeated spaces. */
    private fun key(front: String): String = front.trim().lowercase().replace(Regex("\\s+"), " ")
}
