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

    /** One day's tasks, read once, in the order the screen shows them. */
    @Query("SELECT * FROM planner_tasks WHERE date = :date ORDER BY done, createdAt, id")
    suspend fun forDate(date: String): List<PlannerTaskEntity>

    /** Unfinished tasks left behind on days before [today], oldest first. */
    @Query("SELECT * FROM planner_tasks WHERE done = 0 AND date < :today ORDER BY date, createdAt, id")
    fun observeOverdue(today: String): Flow<List<PlannerTaskEntity>>

    @Query("SELECT * FROM planner_tasks WHERE done = 0 AND date < :today ORDER BY date, createdAt, id")
    suspend fun overdue(today: String): List<PlannerTaskEntity>

    /** Pages that already sit in the plan as unfinished tasks (any day). */
    @Query("SELECT DISTINCT pageUrl FROM planner_tasks WHERE done = 0 AND pageUrl IS NOT NULL")
    suspend fun pendingPageUrls(): List<String>

    @Query("SELECT COUNT(*) FROM planner_tasks WHERE date = :date")
    suspend fun countForDate(date: String): Int

    @Insert
    suspend fun insertAll(tasks: List<PlannerTaskEntity>): List<Long>

    @Update
    suspend fun updateAll(tasks: List<PlannerTaskEntity>): Int

    /** Moves a task to another day; [createdAt] doubles as its position within the day. */
    @Query("UPDATE planner_tasks SET date = :date, createdAt = :createdAt WHERE id = :id")
    suspend fun move(id: Long, date: String, createdAt: Long): Int

    @Query("SELECT * FROM planner_tasks")
    suspend fun getAll(): List<PlannerTaskEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<PlannerTaskEntity>)

    @Query("DELETE FROM planner_tasks")
    suspend fun deleteAll()
}
