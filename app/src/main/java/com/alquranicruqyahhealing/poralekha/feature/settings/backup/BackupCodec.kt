package com.alquranicruqyahhealing.poralekha.feature.settings.backup

import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySessionEntity
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.FilterInputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromStream
import kotlinx.serialization.json.encodeToStream

/**
 * Reads and writes the backup file: one JSON object.
 *
 * ```
 * { "format": "poralekha-backup", "schemaVersion": 1, "minReaderVersion": 1,
 *   "createdAt": 1798092000000, "appVersion": "1.0.0",
 *   "settings": { "daily_goal_minutes": { "type": "int", "value": 90 }, … },
 *   "bookmarks": [ … ], "pageStates": [ … ], "studySessions": [ … ], "examAttempts": [ … ],
 *   "notes": [ … ], "decks": [ … ], "cards": [ … ], "plannerTasks": [ … ] }
 * ```
 *
 * Compatibility rules: unknown keys are ignored and missing ones take their defaults, so later
 * versions may add fields and lists freely without touching [SCHEMA_VERSION]'s readers. A writer
 * raises `minReaderVersion` only when an older app would misread the file; such files are refused
 * with [BackupError.TOO_NEW]. A row that cannot be decoded (damaged, or using a value this version
 * does not know) is skipped and counted, it does not fail the file.
 */
object BackupCodec {
    const val FORMAT = "poralekha-backup"
    const val SCHEMA_VERSION = 1

    /** Oldest reader that understands what this version writes. */
    const val MIN_READER_VERSION = 1

    /** Files beyond this are refused instead of being read into memory. */
    const val MAX_BYTES = 64L * 1024 * 1024

    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    @OptIn(ExperimentalSerializationApi::class)
    fun encode(backup: Backup, out: OutputStream) {
        json.encodeToStream(Wire.serializer(), backup.toWire(), out)
    }

    fun encodeToString(backup: Backup): String =
        ByteArrayOutputStream().also { encode(backup, it) }.toString(Charsets.UTF_8.name())

    fun decode(text: String): BackupReadResult = decode(ByteArrayInputStream(text.toByteArray(Charsets.UTF_8)))

    /** Never throws: every failure comes back as [BackupReadResult.Invalid]. The caller closes [input]. */
    @OptIn(ExperimentalSerializationApi::class)
    fun decode(input: InputStream, maxBytes: Long = MAX_BYTES): BackupReadResult {
        val wire = try {
            json.decodeFromStream(Wire.serializer(), LimitedInputStream(input, maxBytes))
        } catch (e: TooLargeException) {
            return BackupReadResult.Invalid(BackupError.TOO_LARGE)
        } catch (e: SerializationException) {
            return BackupReadResult.Invalid(BackupError.CORRUPT)
        } catch (e: IOException) {
            return BackupReadResult.Invalid(BackupError.UNREADABLE)
        } catch (e: IllegalArgumentException) {
            return BackupReadResult.Invalid(BackupError.CORRUPT)
        }
        return when {
            wire.format != FORMAT -> BackupReadResult.Invalid(BackupError.NOT_A_BACKUP)
            wire.schemaVersion < 1 -> BackupReadResult.Invalid(BackupError.UNSUPPORTED_VERSION)
            wire.minReaderVersion > SCHEMA_VERSION -> BackupReadResult.Invalid(BackupError.TOO_NEW)
            else -> wire.toResult()
        }
    }

    private fun Backup.toWire() = Wire(
        format = FORMAT,
        schemaVersion = SCHEMA_VERSION,
        minReaderVersion = MIN_READER_VERSION,
        createdAt = createdAt,
        appVersion = appVersion,
        settings = BackupSettings.toJson(settings),
        bookmarks = Rows(bookmarks),
        pageStates = Rows(pageStates),
        studySessions = Rows(studySessions),
        examAttempts = Rows(examAttempts),
        notes = Rows(notes),
        decks = Rows(decks),
        cards = Rows(cards),
        plannerTasks = Rows(plannerTasks),
    )

    /** Drops rows that decoded but make no sense, so a restore can never trip over them. */
    private fun Wire.toResult(): BackupReadResult.Ok {
        var skipped = listOf(bookmarks, pageStates, studySessions, examAttempts, notes, decks, cards, plannerTasks)
            .sumOf { it.skipped }

        fun <T, K> List<T>.clean(key: (T) -> K, valid: (T) -> Boolean = { true }): List<T> {
            val seen = HashSet<K>()
            val kept = filter { valid(it) && seen.add(key(it)) }
            skipped += size - kept.size
            return kept
        }

        // Rows without an id (hand-made files) are all distinct: Room gives them fresh ids.
        var blankIds = 0L
        fun idKey(id: Long): Long = if (id == 0L) --blankIds else id

        val cleanDecks = decks.items.clean({ idKey(it.id) })
        val deckIds = cleanDecks.mapTo(HashSet()) { it.id }
        val backup = Backup(
            schemaVersion = schemaVersion,
            createdAt = createdAt.coerceAtLeast(0L),
            appVersion = appVersion.take(40),
            settings = BackupSettings.fromJson(settings),
            bookmarks = bookmarks.items.clean({ it.url }) { it.url.isNotBlank() },
            pageStates = pageStates.items.clean({ it.url }) { it.url.isNotBlank() }.map {
                it.copy(
                    openCount = it.openCount.coerceAtLeast(0),
                    scrollPercent = it.scrollPercent.coerceIn(0, 100),
                    totalSeconds = it.totalSeconds.coerceAtLeast(0L),
                    lastOpenedAt = it.lastOpenedAt.coerceAtLeast(0L),
                    doneAt = if (it.done) it.doneAt else null,
                )
            },
            studySessions = studySessions.items.clean({ idKey(it.id) }) { it.seconds > 0 && Days.fromKey(it.date) != null },
            examAttempts = examAttempts.items.clean({ idKey(it.id) }) { it.url.isNotBlank() },
            notes = notes.items.clean({ idKey(it.id) }),
            decks = cleanDecks,
            // A card needs its deck, and a deck without an id cannot be pointed at.
            cards = cards.items.clean({ idKey(it.id) }) { it.deckId != 0L && it.deckId in deckIds },
            plannerTasks = plannerTasks.items.clean({ idKey(it.id) }) { it.title.isNotBlank() && Days.fromKey(it.date) != null },
        )
        return BackupReadResult.Ok(backup, skipped)
    }

    @Serializable
    private class Wire(
        val format: String = "",
        val schemaVersion: Int = 0,
        val minReaderVersion: Int = 1,
        val createdAt: Long = 0L,
        val appVersion: String = "",
        val settings: JsonObject = JsonObject(emptyMap()),
        val bookmarks: Rows<BookmarkEntity> = Rows(),
        val pageStates: Rows<PageStateEntity> = Rows(),
        val studySessions: Rows<StudySessionEntity> = Rows(),
        val examAttempts: Rows<ExamAttemptEntity> = Rows(),
        val notes: Rows<NoteEntity> = Rows(),
        val decks: Rows<DeckEntity> = Rows(),
        val cards: Rows<CardEntity> = Rows(),
        val plannerTasks: Rows<PlannerTaskEntity> = Rows(),
    )
}

/** A JSON array that is read element by element: bad elements are counted instead of thrown. */
@Serializable(with = RowsSerializer::class)
internal class Rows<T>(val items: List<T> = emptyList(), val skipped: Int = 0)

internal class RowsSerializer<T>(private val element: KSerializer<T>) : KSerializer<Rows<T>> {
    private val list = ListSerializer(element)
    private val raw = ListSerializer(JsonElement.serializer())

    @OptIn(ExperimentalSerializationApi::class)
    override val descriptor: SerialDescriptor = SerialDescriptor("poralekha.backup.Rows", list.descriptor)

    override fun serialize(encoder: Encoder, value: Rows<T>) = encoder.encodeSerializableValue(list, value.items)

    override fun deserialize(decoder: Decoder): Rows<T> {
        val json = (decoder as? JsonDecoder)?.json ?: return Rows(decoder.decodeSerializableValue(list))
        val items = ArrayList<T>()
        var skipped = 0
        val composite = decoder.beginStructure(raw.descriptor)
        while (true) {
            val index = composite.decodeElementIndex(raw.descriptor)
            if (index == CompositeDecoder.DECODE_DONE) break
            val row = composite.decodeSerializableElement(raw.descriptor, index, JsonElement.serializer())
            try {
                items += json.decodeFromJsonElement(element, row)
            } catch (e: IllegalArgumentException) { // SerializationException included
                skipped++
            }
        }
        composite.endStructure(raw.descriptor)
        return Rows(items, skipped)
    }
}

private class TooLargeException : IOException("backup file is too large")

/** Fails with [TooLargeException] once more than [limit] bytes have been read. */
private class LimitedInputStream(input: InputStream, private val limit: Long) : FilterInputStream(input) {
    private var count = 0L

    override fun read(): Int = super.read().also { if (it >= 0) add(1) }

    override fun read(b: ByteArray, off: Int, len: Int): Int = super.read(b, off, len).also { if (it > 0) add(it) }

    private fun add(n: Int) {
        count += n
        if (count > limit) throw TooLargeException()
    }
}
