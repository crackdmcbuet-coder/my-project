package com.alquranicruqyahhealing.poralekha.feature.practice.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import kotlinx.coroutines.flow.Flow

/** Owned by the practice feature: add queries freely, but keep the existing ones (others use them). */
@Dao
interface ExamAttemptDao {
    @Query("SELECT * FROM exam_attempts ORDER BY takenAt DESC")
    fun observeAll(): Flow<List<ExamAttemptEntity>>

    @Query("SELECT * FROM exam_attempts ORDER BY takenAt DESC LIMIT :limit")
    fun observeRecent(limit: Int): Flow<List<ExamAttemptEntity>>

    @Query("SELECT * FROM exam_attempts WHERE url = :url ORDER BY takenAt DESC")
    fun observeForUrl(url: String): Flow<List<ExamAttemptEntity>>

    @Query("SELECT COUNT(*) FROM exam_attempts")
    fun observeCount(): Flow<Int>

    @Query("SELECT * FROM exam_attempts WHERE id = :id")
    suspend fun get(id: Long): ExamAttemptEntity?

    @Insert
    suspend fun insert(attempt: ExamAttemptEntity): Long

    /** Rewrites an attempt (the edit action of the results screen). @return rows changed. */
    @Update
    suspend fun update(attempt: ExamAttemptEntity): Int

    @Query("DELETE FROM exam_attempts WHERE id = :id")
    suspend fun delete(id: Long): Int

    @Query("SELECT * FROM exam_attempts")
    suspend fun getAll(): List<ExamAttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<ExamAttemptEntity>)

    @Query("DELETE FROM exam_attempts")
    suspend fun deleteAll()
}
