package com.alquranicruqyahhealing.poralekha

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import kotlinx.serialization.Serializable

// Toolchain probe (Room + KSP + serialization); the foundation step replaces this file.
@Serializable data class ProbeDto(val a: Int)
@Entity data class ProbeEntity(@PrimaryKey val id: Long, val v: String)
@Dao interface ProbeDao { @Query("SELECT * FROM ProbeEntity") suspend fun all(): List<ProbeEntity> }
@Database(entities = [ProbeEntity::class], version = 1, exportSchema = false)
abstract class ProbeDb : RoomDatabase() { abstract fun dao(): ProbeDao }
