package com.alquranicruqyahhealing.poralekha.feature.settings.backup

import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** The backup file format: what is written, and how forgiving the reader is. */
class BackupCodecTest {
    private val sample = BackupSamples.full

    private fun ok(text: String): BackupReadResult.Ok = BackupCodec.decode(text) as BackupReadResult.Ok

    private fun error(text: String): BackupError = (BackupCodec.decode(text) as BackupReadResult.Invalid).error

    /** The encoded sample as an editable JSON tree. */
    private fun tree(): MutableMap<String, kotlinx.serialization.json.JsonElement> =
        Json.parseToJsonElement(BackupCodec.encodeToString(sample)).jsonObject.toMutableMap()

    private fun text(tree: Map<String, kotlinx.serialization.json.JsonElement>): String = JsonObject(tree).toString()

    @Test
    fun `a backup survives being written and read back`() {
        val result = ok(BackupCodec.encodeToString(sample))
        assertEquals(sample, result.backup)
        assertEquals(0, result.skippedRows)
        assertFalse(result.backup.isFromNewerApp)
    }

    @Test
    fun `the file is one versioned JSON object with every list`() {
        val root = Json.parseToJsonElement(BackupCodec.encodeToString(sample)).jsonObject
        assertEquals("poralekha-backup", root.getValue("format").jsonPrimitive.content)
        assertEquals(1, root.getValue("schemaVersion").jsonPrimitive.content.toInt())
        assertEquals(1, root.getValue("minReaderVersion").jsonPrimitive.content.toInt())
        assertEquals("1.0.0", root.getValue("appVersion").jsonPrimitive.content)
        assertEquals(sample.createdAt, root.getValue("createdAt").jsonPrimitive.content.toLong())
        for (list in listOf("bookmarks", "pageStates", "studySessions", "examAttempts", "notes", "decks", "cards", "plannerTasks")) {
            assertTrue("$list is missing", root.getValue(list).jsonArray.isNotEmpty())
        }
        val goal = root.getValue("settings").jsonObject.getValue("daily_goal_minutes").jsonObject
        assertEquals("int", goal.getValue("type").jsonPrimitive.content)
        assertEquals("90", goal.getValue("value").jsonPrimitive.content)
    }

    @Test
    fun `counts describe the content`() {
        assertEquals(
            BackupCounts(bookmarks = 2, pages = 2, sessions = 3, exams = 1, notes = 2, decks = 2, cards = 3, tasks = 2, settings = 7),
            sample.counts,
        )
        assertEquals(17, sample.counts.rows)
        assertTrue(Backup().counts.isEmpty)
    }

    @Test
    fun `unknown keys from a later version are ignored`() {
        val tree = tree()
        tree["schemaVersion"] = JsonPrimitive(3)
        tree["achievements"] = JsonArray(listOf(JsonPrimitive("first-streak")))
        tree["device"] = JsonObject(mapOf("model" to JsonPrimitive("X")))
        val notes = tree.getValue("notes").jsonArray.map { JsonObject(it.jsonObject + ("colour" to JsonPrimitive("yellow"))) }
        tree["notes"] = JsonArray(notes)

        val result = ok(text(tree))
        assertEquals(sample.copy(schemaVersion = 3), result.backup)
        assertEquals(0, result.skippedRows)
        assertTrue(result.backup.isFromNewerApp)
    }

    @Test
    fun `a file that needs a newer reader is refused`() {
        val tree = tree()
        tree["schemaVersion"] = JsonPrimitive(5)
        tree["minReaderVersion"] = JsonPrimitive(2)
        assertEquals(BackupError.TOO_NEW, error(text(tree)))
    }

    @Test
    fun `missing lists and fields take their defaults`() {
        val result = ok("""{"format":"poralekha-backup","schemaVersion":1,"bookmarks":[{"url":"${BackupSamples.BIO}","title":"জীব","createdAt":5}]}""")
        assertEquals(1, result.backup.bookmarks.size)
        assertEquals("", result.backup.bookmarks.single().sectionTitle)
        assertEquals(BackupCounts(bookmarks = 1), result.backup.counts)
        assertEquals(0L, result.backup.createdAt)
    }

    @Test
    fun `text that is not JSON or is cut short is corrupt`() {
        assertEquals(BackupError.CORRUPT, error(""))
        assertEquals(BackupError.CORRUPT, error("<!DOCTYPE html><title>Vercel Security Checkpoint</title>"))
        assertEquals(BackupError.CORRUPT, error("[1, 2, 3]"))
        val whole = BackupCodec.encodeToString(sample)
        assertEquals(BackupError.CORRUPT, error(whole.take(whole.length / 2)))
        // A list that is not a list cannot be read at all.
        assertEquals(BackupError.CORRUPT, error("""{"format":"poralekha-backup","schemaVersion":1,"notes":"oops"}"""))
    }

    @Test
    fun `other JSON files are not backups`() {
        assertEquals(BackupError.NOT_A_BACKUP, error("{}"))
        assertEquals(BackupError.NOT_A_BACKUP, error("""{"source":"https://example.org","sections":[]}"""))
        assertEquals(BackupError.NOT_A_BACKUP, error("""{"format":"someone-else","schemaVersion":1}"""))
    }

    @Test
    fun `a format version from before the first release is not supported`() {
        assertEquals(BackupError.UNSUPPORTED_VERSION, error("""{"format":"poralekha-backup","schemaVersion":0}"""))
        assertEquals(BackupError.UNSUPPORTED_VERSION, error("""{"format":"poralekha-backup"}"""))
    }

    @Test
    fun `damaged and unknown rows are skipped and counted, the rest is kept`() {
        val tree = tree()
        val sessions = tree.getValue("studySessions").jsonArray.toMutableList()
        sessions[0] = JsonObject(sessions[0].jsonObject + ("source" to JsonPrimitive("PODCAST"))) // a source this version does not know
        sessions += JsonPrimitive("not an object")
        sessions += JsonObject(mapOf("date" to JsonPrimitive("2026-12-24"))) // required fields missing
        tree["studySessions"] = JsonArray(sessions)
        val notes = tree.getValue("notes").jsonArray.toMutableList()
        notes[1] = JsonObject(notes[1].jsonObject + ("createdAt" to JsonPrimitive("yesterday")))
        tree["notes"] = JsonArray(notes)

        val result = ok(text(tree))
        assertEquals(4, result.skippedRows)
        assertEquals(sample.studySessions.drop(1), result.backup.studySessions)
        assertEquals(sample.notes.take(1), result.backup.notes)
        assertEquals(sample.cards, result.backup.cards)
    }

    @Test
    fun `rows that decode but make no sense are dropped`() {
        val backup = sample.copy(
            bookmarks = sample.bookmarks + sample.bookmarks[0].copy(title = "একই পেজ আবার") + sample.bookmarks[0].copy(url = " "),
            pageStates = listOf(sample.pageStates[0].copy(scrollPercent = 400, totalSeconds = -5, openCount = -1, doneAt = 77)),
            studySessions = sample.studySessions + listOf(
                sample.studySessions[0].copy(id = 10, seconds = 0),
                sample.studySessions[0].copy(id = 11, date = "24/12/2026"),
                sample.studySessions[1].copy(seconds = 1), // id 2 again
            ),
            cards = sample.cards + sample.cards[0].copy(id = 9, deckId = 99),
            plannerTasks = sample.plannerTasks + sample.plannerTasks[0].copy(id = 9, date = "2026-02-30"),
        )
        val result = ok(BackupCodec.encodeToString(backup))

        assertEquals(sample.bookmarks, result.backup.bookmarks)
        assertEquals(
            sample.pageStates[0].copy(scrollPercent = 100, totalSeconds = 0, openCount = 0, doneAt = null),
            result.backup.pageStates.single(),
        )
        assertEquals(sample.studySessions, result.backup.studySessions)
        assertEquals("a card without its deck cannot be restored", sample.cards, result.backup.cards)
        assertEquals(sample.plannerTasks, result.backup.plannerTasks)
        assertEquals(2 + 3 + 1 + 1, result.skippedRows)
    }

    @Test
    fun `rows without ids are all kept`() {
        val backup = Backup(
            notes = sample.notes.map { it.copy(id = 0) },
            studySessions = sample.studySessions.map { it.copy(id = 0) },
        )
        val result = ok(BackupCodec.encodeToString(backup))
        assertEquals(2, result.backup.notes.size)
        assertEquals(3, result.backup.studySessions.size)
        assertEquals(0, result.skippedRows)
    }

    @Test
    fun `an oversized file is refused before it is loaded`() {
        val bytes = BackupCodec.encodeToString(sample).toByteArray()
        val result = BackupCodec.decode(ByteArrayInputStream(bytes), maxBytes = 200)
        assertEquals(BackupReadResult.Invalid(BackupError.TOO_LARGE), result)
        assertTrue(BackupCodec.decode(ByteArrayInputStream(bytes), maxBytes = bytes.size.toLong()) is BackupReadResult.Ok)
    }

    @Test
    fun `a stream that fails is reported, not thrown`() {
        val broken = object : InputStream() {
            override fun read(): Int = throw IOException("card removed")
        }
        assertEquals(BackupReadResult.Invalid(BackupError.UNREADABLE), BackupCodec.decode(broken))
    }
}
