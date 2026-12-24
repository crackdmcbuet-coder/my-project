package com.alquranicruqyahhealing.poralekha.feature.settings.backup

import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySessionEntity

/**
 * Everything a backup file carries: the student's own data and settings. Downloaded pages are not
 * part of it (they can be downloaded again), and neither is what site pages keep in the WebView.
 */
data class Backup(
    /** Version of the format the file was written with. */
    val schemaVersion: Int = BackupCodec.SCHEMA_VERSION,
    /** Epoch millis when the backup was made. */
    val createdAt: Long = 0L,
    val appVersion: String = "",
    val settings: Map<String, SettingValue> = emptyMap(),
    val bookmarks: List<BookmarkEntity> = emptyList(),
    val pageStates: List<PageStateEntity> = emptyList(),
    val studySessions: List<StudySessionEntity> = emptyList(),
    val examAttempts: List<ExamAttemptEntity> = emptyList(),
    val notes: List<NoteEntity> = emptyList(),
    val decks: List<DeckEntity> = emptyList(),
    val cards: List<CardEntity> = emptyList(),
    val plannerTasks: List<PlannerTaskEntity> = emptyList(),
) {
    val counts: BackupCounts
        get() = BackupCounts(
            bookmarks = bookmarks.size,
            pages = pageStates.size,
            sessions = studySessions.size,
            exams = examAttempts.size,
            notes = notes.size,
            decks = decks.size,
            cards = cards.size,
            tasks = plannerTasks.size,
            settings = settings.size,
        )

    /** Written by a newer app: it may hold things this version does not know and will not restore. */
    val isFromNewerApp: Boolean get() = schemaVersion > BackupCodec.SCHEMA_VERSION
}

/** How many rows of each kind a backup (or the device, or a restore) has. */
data class BackupCounts(
    val bookmarks: Int = 0,
    val pages: Int = 0,
    val sessions: Int = 0,
    val exams: Int = 0,
    val notes: Int = 0,
    val decks: Int = 0,
    val cards: Int = 0,
    val tasks: Int = 0,
    val settings: Int = 0,
) {
    /** Data rows, settings not counted. */
    val rows: Int get() = bookmarks + pages + sessions + exams + notes + decks + cards + tasks

    val isEmpty: Boolean get() = rows == 0
}

/** One stored preference with the exact type DataStore needs to read it back. */
sealed interface SettingValue {
    data class Text(val value: String) : SettingValue
    data class IntNumber(val value: Int) : SettingValue
    data class LongNumber(val value: Long) : SettingValue
    data class Flag(val value: Boolean) : SettingValue
    data class FloatNumber(val value: Float) : SettingValue
    data class DoubleNumber(val value: Double) : SettingValue
    data class TextSet(val value: Set<String>) : SettingValue
}

enum class RestoreMode {
    /** Keep what is on the device and add what the backup has on top. */
    MERGE,

    /** Wipe the device's data and settings and use the backup only. */
    REPLACE,
}

/** What a restore did. */
data class RestoreReport(
    val mode: RestoreMode,
    /** Rows that were not on the device before. */
    val added: BackupCounts,
    /** Rows that existed and were brought up to date from the backup (merge only). */
    val updated: Int = 0,
    val settingsApplied: Int = 0,
)

/** Why a picked file cannot be restored. */
enum class BackupError {
    /** Not JSON, cut short, or the wrong shape. */
    CORRUPT,

    /** Valid JSON that is not a backup of this app. */
    NOT_A_BACKUP,

    /** Written in a format older than anything this app can read. */
    UNSUPPORTED_VERSION,

    /** Needs a newer version of the app. */
    TOO_NEW,
    TOO_LARGE,

    /** The file could not be opened or read. */
    UNREADABLE,
}

sealed interface BackupReadResult {
    /** [skippedRows] rows were damaged or unknown and are left out of [backup]. */
    data class Ok(val backup: Backup, val skippedRows: Int = 0) : BackupReadResult

    data class Invalid(val error: BackupError) : BackupReadResult
}
