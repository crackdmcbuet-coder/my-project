package com.alquranicruqyahhealing.poralekha.feature.notes.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import kotlinx.coroutines.flow.Flow

/** Owned by the notes feature: add queries freely, but keep the existing ones (others use them). */
@Dao
interface NoteDao {
    @Query("SELECT * FROM notes ORDER BY pinned DESC, updatedAt DESC")
    fun observeAll(): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE pageUrl = :pageUrl ORDER BY pinned DESC, updatedAt DESC")
    fun observeForPage(pageUrl: String): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE id = :id")
    fun observe(id: Long): Flow<NoteEntity?>

    @Query("SELECT COUNT(*) FROM notes")
    fun observeCount(): Flow<Int>

    @Query("SELECT DISTINCT tag FROM notes WHERE tag != '' ORDER BY tag")
    fun observeTags(): Flow<List<String>>

    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun get(id: Long): NoteEntity?

    @Insert
    suspend fun insert(note: NoteEntity): Long

    @Update
    suspend fun update(note: NoteEntity): Int

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun delete(id: Long): Int

    @Query("SELECT * FROM notes")
    suspend fun getAll(): List<NoteEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<NoteEntity>)

    @Query("DELETE FROM notes")
    suspend fun deleteAll()

    // ---- added by the notes feature ----

    /** How many notes are attached to a page (e.g. for a badge on the reader's note button). */
    @Query("SELECT COUNT(*) FROM notes WHERE pageUrl = :pageUrl")
    fun observeCountForPage(pageUrl: String): Flow<Int>

    /** Deletes several notes at once; keep [ids] under SQLite's 999-variable limit. */
    @Query("DELETE FROM notes WHERE id IN (:ids)")
    suspend fun deleteMany(ids: List<Long>): Int

    /** Pins or unpins notes without touching their "last edited" time. */
    @Query("UPDATE notes SET pinned = :pinned WHERE id IN (:ids)")
    suspend fun setPinned(ids: List<Long>, pinned: Boolean): Int
}
