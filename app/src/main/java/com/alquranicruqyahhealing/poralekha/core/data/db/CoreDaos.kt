package com.alquranicruqyahhealing.poralekha.core.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

// Every DAO offers getAll / upsertAll / deleteAll: that trio is the backup & restore contract.

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<BookmarkEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE url = :url)")
    fun observeIsBookmarked(url: String): Flow<Boolean>

    @Query("SELECT url FROM bookmarks")
    fun observeUrls(): Flow<List<String>>

    @Query("SELECT COUNT(*) FROM bookmarks")
    fun observeCount(): Flow<Int>

    @Query("SELECT * FROM bookmarks WHERE url = :url")
    suspend fun get(url: String): BookmarkEntity?

    @Upsert
    suspend fun upsert(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE url = :url")
    suspend fun delete(url: String): Int

    @Query("SELECT * FROM bookmarks")
    suspend fun getAll(): List<BookmarkEntity>

    @Upsert
    suspend fun upsertAll(items: List<BookmarkEntity>)

    @Query("DELETE FROM bookmarks")
    suspend fun deleteAll()
}

@Dao
interface PageStateDao {
    @Query("SELECT * FROM page_states WHERE url = :url")
    fun observe(url: String): Flow<PageStateEntity?>

    @Query("SELECT * FROM page_states WHERE lastOpenedAt > 0 ORDER BY lastOpenedAt DESC LIMIT :limit")
    fun observeRecent(limit: Int): Flow<List<PageStateEntity>>

    @Query("SELECT * FROM page_states")
    fun observeAll(): Flow<List<PageStateEntity>>

    @Query("SELECT COUNT(*) FROM page_states WHERE done = 1")
    fun observeDoneCount(): Flow<Int>

    @Query("SELECT * FROM page_states WHERE url = :url")
    suspend fun get(url: String): PageStateEntity?

    @Upsert
    suspend fun upsert(state: PageStateEntity)

    @Query(
        "UPDATE page_states SET scrollPercent = COALESCE(:scrollPercent, scrollPercent), " +
            "totalSeconds = totalSeconds + :addSeconds WHERE url = :url",
    )
    suspend fun updateProgress(url: String, scrollPercent: Int?, addSeconds: Int): Int

    /** Removes pages from the history list without losing their done mark or time. */
    @Query("UPDATE page_states SET lastOpenedAt = 0, openCount = 0")
    suspend fun clearHistory()

    @Query("DELETE FROM page_states WHERE url = :url")
    suspend fun delete(url: String): Int

    @Query("SELECT * FROM page_states")
    suspend fun getAll(): List<PageStateEntity>

    @Upsert
    suspend fun upsertAll(items: List<PageStateEntity>)

    @Query("DELETE FROM page_states")
    suspend fun deleteAll()
}

data class DateSeconds(val date: String, val seconds: Long)

data class SourceSeconds(val source: StudySource, val seconds: Long)

@Dao
interface StudySessionDao {
    @Insert
    suspend fun insert(session: StudySessionEntity): Long

    /** Sessions sharing some time with the period [from]..[to] (epoch millis). */
    @Query("SELECT * FROM study_sessions WHERE startedAt < :to AND startedAt + seconds * 1000 > :from ORDER BY startedAt")
    suspend fun overlapping(from: Long, to: Long): List<StudySessionEntity>

    @Query("DELETE FROM study_sessions WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("SELECT COALESCE(SUM(seconds), 0) FROM study_sessions WHERE date = :date")
    fun observeSecondsOn(date: String): Flow<Long>

    @Query(
        "SELECT date, SUM(seconds) AS seconds FROM study_sessions " +
            "WHERE date BETWEEN :fromDate AND :toDate GROUP BY date ORDER BY date",
    )
    fun observeSecondsByDate(fromDate: String, toDate: String): Flow<List<DateSeconds>>

    @Query("SELECT source, SUM(seconds) AS seconds FROM study_sessions GROUP BY source")
    fun observeTotalsBySource(): Flow<List<SourceSeconds>>

    @Query(
        "SELECT source, SUM(seconds) AS seconds FROM study_sessions " +
            "WHERE date BETWEEN :fromDate AND :toDate GROUP BY source",
    )
    fun observeTotalsBySource(fromDate: String, toDate: String): Flow<List<SourceSeconds>>

    @Query("SELECT COALESCE(SUM(seconds), 0) FROM study_sessions")
    fun observeTotalSeconds(): Flow<Long>

    /** Dates that have any study time — the input of the streak calculation. */
    @Query("SELECT date FROM study_sessions GROUP BY date HAVING SUM(seconds) > 0 ORDER BY date")
    fun observeStudyDates(): Flow<List<String>>

    @Query("SELECT * FROM study_sessions ORDER BY startedAt DESC LIMIT :limit")
    fun observeRecent(limit: Int): Flow<List<StudySessionEntity>>

    @Query("SELECT * FROM study_sessions")
    suspend fun getAll(): List<StudySessionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<StudySessionEntity>)

    @Query("DELETE FROM study_sessions")
    suspend fun deleteAll()
}
