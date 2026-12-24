package com.alquranicruqyahhealing.poralekha.core.data.db

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

// All entities are @Serializable so the backup screen can export/import them as JSON directly.
// Times are epoch milliseconds; `date` columns are local "yyyy-MM-dd" keys (see core/util/Days).
// Page URLs are stored normalised (SiteUrls.normalise).

enum class StudySource { READING, PRACTICE, TIMER, FLASHCARD }

enum class DownloadStatus { QUEUED, RUNNING, DONE, FAILED }

@Serializable
@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val url: String,
    val title: String,
    val sectionTitle: String = "",
    val kind: String = "",
    val createdAt: Long,
)

/** Per-page reading state: history, progress and the "done" mark. */
@Serializable
@Entity(tableName = "page_states")
data class PageStateEntity(
    @PrimaryKey val url: String,
    val title: String,
    val sectionTitle: String = "",
    val kind: String = "",
    /** 0 when the page was marked done without ever being opened. */
    val lastOpenedAt: Long = 0L,
    val openCount: Int = 0,
    /** 0..100 */
    val scrollPercent: Int = 0,
    val totalSeconds: Long = 0L,
    val done: Boolean = false,
    val doneAt: Long? = null,
)

/** One stretch of study time; the source of today's total, the weekly chart and the streak. */
@Serializable
@Entity(tableName = "study_sessions", indices = [Index("date")])
data class StudySessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val date: String,
    val startedAt: Long,
    val seconds: Int,
    val source: StudySource,
    val url: String? = null,
    val title: String? = null,
)

@Serializable
@Entity(tableName = "exam_attempts", indices = [Index("url"), Index("takenAt")])
data class ExamAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val url: String,
    val title: String,
    val takenAt: Long,
    /** Marks obtained (can be fractional or negative with negative marking). */
    val score: Double,
    /** Full marks. */
    val total: Double,
    val correct: Int? = null,
    val wrong: Int? = null,
    val skipped: Int? = null,
    val durationSeconds: Int = 0,
    val note: String = "",
)

@Serializable
@Entity(tableName = "notes", indices = [Index("pageUrl"), Index("updatedAt")])
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val body: String,
    val pageUrl: String? = null,
    val pageTitle: String? = null,
    val tag: String = "",
    val pinned: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long,
)

@Serializable
@Entity(tableName = "decks")
data class DeckEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val name: String,
    val description: String = "",
    val createdAt: Long,
)

/** A flashcard with its spaced-repetition (SM-2 style) scheduling state. */
@Serializable
@Entity(
    tableName = "cards",
    foreignKeys = [
        ForeignKey(
            entity = DeckEntity::class,
            parentColumns = ["id"],
            childColumns = ["deckId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("deckId"), Index("dueAt")],
)
data class CardEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val deckId: Long,
    val front: String,
    val back: String,
    val createdAt: Long,
    /** Epoch millis from which the card is due; new cards are due immediately. */
    val dueAt: Long,
    val intervalDays: Int = 0,
    val easeFactor: Double = 2.5,
    val repetitions: Int = 0,
    val lapses: Int = 0,
    val lastReviewedAt: Long? = null,
)

/** A page saved for offline reading. */
@Serializable
@Entity(tableName = "downloads")
data class DownloadEntity(
    @PrimaryKey val url: String,
    val title: String,
    val status: DownloadStatus,
    val bytes: Long = 0L,
    val fileCount: Int = 0,
    val createdAt: Long,
    val updatedAt: Long,
    val error: String? = null,
)

/** One stored file (the page itself, an image, a script…) belonging to a downloaded page. */
@Serializable
@Entity(tableName = "download_resources", indices = [Index("pageUrl")])
data class DownloadResourceEntity(
    @PrimaryKey val resourceUrl: String,
    val pageUrl: String,
    val localPath: String,
    val mimeType: String,
    val bytes: Long,
)

@Serializable
@Entity(tableName = "planner_tasks", indices = [Index("date")])
data class PlannerTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val date: String,
    val done: Boolean = false,
    val pageUrl: String? = null,
    val pageTitle: String? = null,
    val createdAt: Long,
    val doneAt: Long? = null,
)
