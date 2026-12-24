package com.alquranicruqyahhealing.poralekha.core.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.FlashcardDao
import com.alquranicruqyahhealing.poralekha.feature.notes.data.NoteDao
import com.alquranicruqyahhealing.poralekha.feature.offline.data.DownloadDao
import com.alquranicruqyahhealing.poralekha.feature.planner.data.PlannerDao
import com.alquranicruqyahhealing.poralekha.feature.practice.data.ExamAttemptDao

/**
 * Version 1 schema (exported to app/schemas). Entities and this class are core-owned and frozen:
 * features extend their own DAO files, never the entity list.
 */
@Database(
    entities = [
        BookmarkEntity::class,
        PageStateEntity::class,
        StudySessionEntity::class,
        ExamAttemptEntity::class,
        NoteEntity::class,
        DeckEntity::class,
        CardEntity::class,
        DownloadEntity::class,
        DownloadResourceEntity::class,
        PlannerTaskEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun pageStateDao(): PageStateDao
    abstract fun studySessionDao(): StudySessionDao
    abstract fun examAttemptDao(): ExamAttemptDao
    abstract fun noteDao(): NoteDao
    abstract fun flashcardDao(): FlashcardDao
    abstract fun downloadDao(): DownloadDao
    abstract fun plannerDao(): PlannerDao

    companion object {
        const val NAME = "poralekha.db"

        fun create(context: Context): AppDatabase =
            Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, NAME).build()

        /** For tests: nothing is written to disk and main-thread queries are allowed. */
        fun inMemory(context: Context): AppDatabase =
            Room.inMemoryDatabaseBuilder(context.applicationContext, AppDatabase::class.java)
                .allowMainThreadQueries()
                .build()
    }
}
