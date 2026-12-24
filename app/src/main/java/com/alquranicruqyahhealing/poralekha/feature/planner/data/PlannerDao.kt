package com.alquranicruqyahhealing.poralekha.feature.planner.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import kotlinx.coroutines.flow.Flow

/** Owned by the planner feature: add queries freely, but keep the existing ones (others use them). */
@Dao
interface PlannerDao {
    /** Tasks of one day ("yyyy-MM-dd"), unfinished first. */
    @Query("SELECT * FROM planner_tasks WHERE date = :date ORDER BY done, createdAt")
    fun observeForDate(date: String): Flow<List<PlannerTaskEntity>>

    @Query("SELECT * FROM planner_tasks WHERE date BETWEEN :fromDate AND :toDate ORDER BY date, done, createdAt")
    fun observeRange(fromDate: String, toDate: String): Flow<List<PlannerTaskEntity>>

    @Query("SELECT * FROM planner_tasks ORDER BY date, done, createdAt")
    fun observeAll(): Flow<List<PlannerTaskEntity>>

    @Query("SELECT COUNT(*) FROM planner_tasks WHERE date = :date AND done = 0")
    fun observePendingCount(date: String): Flow<Int>

    @Query("SELECT COUNT(*) FROM planner_tasks WHERE date = :date AND done = 0")
    suspend fun pendingCount(date: String): Int

    @Query("SELECT * FROM planner_tasks WHERE id = :id")
    suspend fun get(id: Long): PlannerTaskEntity?

    @Insert
    suspend fun insert(task: PlannerTaskEntity): Long

    @Update
    suspend fun update(task: PlannerTaskEntity): Int

    @Query("UPDATE planner_tasks SET done = :done, doneAt = :doneAt WHERE id = :id")
    suspend fun setDone(id: Long, done: Boolean, doneAt: Long?): Int

    @Query("DELETE FROM planner_tasks WHERE id = :id")
    suspend fun delete(id: Long): Int

    @Query("SELECT * FROM planner_tasks")
    suspend fun getAll(): List<PlannerTaskEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<PlannerTaskEntity>)

    @Query("DELETE FROM planner_tasks")
    suspend fun deleteAll()
}
