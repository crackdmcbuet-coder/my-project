package com.alquranicruqyahhealing.poralekha.feature.notes

import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class NoteTextTest {
    private fun note(
        id: Long,
        title: String = "",
        body: String = "",
        tag: String = "",
        pageUrl: String? = null,
        pageTitle: String? = null,
    ) = NoteEntity(id = id, title = title, body = body, tag = tag, pageUrl = pageUrl, pageTitle = pageTitle, createdAt = id, updatedAt = id)

    private val notes = listOf(
        note(1, title = "কোষ বিভাজন", body = "মাইটোসিসের ৫টি ধাপ", tag = "জীববিজ্ঞান"),
        note(2, title = "Newton's laws", body = "F = ma", tag = "পদার্থ", pageUrl = "https://x/physics.html", pageTitle = "Physics মাইন্ডম্যাপ"),
        note(3, body = "শুধু লেখা, শিরোনাম নেই\nদ্বিতীয় লাইন", tag = "জীববিজ্ঞান", pageUrl = "https://x/bio.html"),
        note(4, title = "বাজারের ফর্দ"),
    )

    private fun ids(query: NoteQuery) = NoteFilter.apply(notes, query).map { it.id }

    @Test
    fun `no filter returns the same list in the same order`() {
        assertSame(notes, NoteFilter.apply(notes, NoteQuery()))
        assertSame(notes, NoteFilter.apply(notes, NoteQuery(text = "   ")))
        assertFalse(NoteQuery().isActive)
        assertTrue(NoteQuery(linkedOnly = true).isActive)
    }

    @Test
    fun `search looks in title, body, tag and page title`() {
        assertEquals(listOf(1L), ids(NoteQuery(text = "বিভাজন")))
        assertEquals(listOf(2L), ids(NoteQuery(text = "f = MA")))
        assertEquals(listOf(1L, 3L), ids(NoteQuery(text = "জীববিজ্ঞান")))
        assertEquals(listOf(2L), ids(NoteQuery(text = "মাইন্ডম্যাপ")))
        assertEquals(emptyList<Long>(), ids(NoteQuery(text = "রসায়ন")))
    }

    @Test
    fun `every word must match, in any field, and digits match in either script`() {
        assertEquals(listOf(1L), ids(NoteQuery(text = "কোষ ধাপ")))
        assertEquals(listOf(1L), ids(NoteQuery(text = "জীববিজ্ঞান 5টি")))
        assertEquals(emptyList<Long>(), ids(NoteQuery(text = "কোষ newton")))
        assertEquals(listOf(2L), ids(NoteQuery(text = "NEWTON'S পদার্থ")))
    }

    @Test
    fun `tag and linked filters combine with the search`() {
        assertEquals(listOf(1L, 3L), ids(NoteQuery(tag = "জীববিজ্ঞান")))
        assertEquals(listOf(2L, 3L), ids(NoteQuery(linkedOnly = true)))
        assertEquals(listOf(3L), ids(NoteQuery(tag = "জীববিজ্ঞান", linkedOnly = true)))
        assertEquals(listOf(3L), ids(NoteQuery(text = "লাইন", tag = "জীববিজ্ঞান")))
        assertEquals(emptyList<Long>(), ids(NoteQuery(text = "মাইটোসিস", linkedOnly = true)))
        assertEquals(emptyList<Long>(), ids(NoteQuery(tag = "নেই")))
    }

    @Test
    fun `list title falls back to the first line and the preview does not repeat it`() {
        assertEquals("কোষ বিভাজন", notes[0].displayTitle())
        assertEquals("মাইটোসিসের ৫টি ধাপ", notes[0].previewText())

        assertEquals("শুধু লেখা, শিরোনাম নেই", notes[2].displayTitle())
        assertEquals("দ্বিতীয় লাইন", notes[2].previewText())

        val leadingBlank = note(9, body = "\n\n  প্রথম আসল লাইন  \nবাকি")
        assertEquals("প্রথম আসল লাইন", leadingBlank.displayTitle())
        assertEquals("বাকি", leadingBlank.previewText())

        assertEquals(UNTITLED_NOTE, note(10, title = "  ", body = " \n ").displayTitle())
        assertEquals("", notes[3].previewText())
        assertEquals(MAX_NOTE_TITLE, note(11, body = "ক".repeat(500)).displayTitle().length)
    }

    @Test
    fun `a flashcard from a selection uses the selection as the answer`() {
        val body = "মাইটোসিস: দেহকোষে হয়।\nমিয়োসিস: জননকোষে হয়।"
        val start = body.indexOf("মিয়োসিস")
        val draft = NoteFlashcard.draft("কোষ বিভাজন", body, start, body.length)
        assertEquals(FlashcardDraft("কোষ বিভাজন", "মিয়োসিস: জননকোষে হয়।"), draft)

        // A selection made backwards (end before start) is the same selection.
        assertEquals(draft, NoteFlashcard.draft("কোষ বিভাজন", body, body.length, start))
        assertTrue(NoteFlashcard.hasSelection(body, body.length, start))

        // Without a title the question is left for the student to write.
        assertEquals(FlashcardDraft("", "মিয়োসিস: জননকোষে হয়।"), NoteFlashcard.draft(" ", body, start, body.length))
    }

    @Test
    fun `a flashcard from the whole note uses title and body, or first line and the rest`() {
        assertEquals(FlashcardDraft("শিরোনাম", "পুরো লেখা\nদুই লাইন"), NoteFlashcard.draft("শিরোনাম ", "পুরো লেখা\nদুই লাইন\n"))
        assertEquals(FlashcardDraft("প্রশ্নটা কী?", "উত্তরটা এই\nআরও কথা"), NoteFlashcard.draft("", "প্রশ্নটা কী?\nউত্তরটা এই\nআরও কথা"))
        assertEquals(FlashcardDraft("এক লাইন", ""), NoteFlashcard.draft("", "এক লাইন"))
        assertEquals(FlashcardDraft("", ""), NoteFlashcard.draft("", ""))
    }

    @Test
    fun `selection ranges outside the text and blank selections are handled`() {
        val body = "ছোট লেখা"
        assertFalse(NoteFlashcard.hasSelection(body, 3, 3))
        assertFalse(NoteFlashcard.hasSelection(body, 3, 4)) // only the space
        assertTrue(NoteFlashcard.hasSelection(body, -5, 999))
        assertEquals(FlashcardDraft("শি", "ছোট লেখা"), NoteFlashcard.draft("শি", body, -5, 999))
        // A blank selection falls back to the whole note.
        assertEquals(FlashcardDraft("শি", "ছোট লেখা"), NoteFlashcard.draft("শি", body, 3, 4))
        assertEquals(MAX_CARD_TEXT, NoteFlashcard.draft("শি", "ক".repeat(9000)).back.length)
    }

    @Test
    fun `shared text has title, body and the page it was taken on`() {
        assertEquals(
            "কোষ বিভাজন\n\nমাইটোসিসের ৫টি ধাপ\n\n— জীববিজ্ঞান ১ম পত্র\nhttps://example.com/bio.html",
            NoteShare.text(" কোষ বিভাজন ", "মাইটোসিসের ৫টি ধাপ\n", "জীববিজ্ঞান ১ম পত্র", "https://example.com/bio.html"),
        )
        assertEquals("শুধু লেখা", NoteShare.text("", "শুধু লেখা", null, null))
        assertEquals("শুধু শিরোনাম", NoteShare.text("শুধু শিরোনাম", "  ", "পেজ", ""))
        assertEquals("লেখা\n\n— https://example.com/a.html", NoteShare.text("", "লেখা", " ", "https://example.com/a.html"))
        assertEquals("", NoteShare.text("", "", null, null))
    }
}
