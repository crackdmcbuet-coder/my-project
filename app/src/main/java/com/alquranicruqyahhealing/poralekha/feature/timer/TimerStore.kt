package com.alquranicruqyahhealing.poralekha.feature.timer

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json

/**
 * The timer's own persistent state: one JSON value under the feature-private key
 * "timer.snapshot" of the settings DataStore, so every change is a single atomic write.
 */
class TimerStore(private val store: DataStore<Preferences>) {

    val snapshot: Flow<TimerSnapshot> = store.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { decode(it[KEY]) }
        .distinctUntilChanged()

    /** Atomically replaces the snapshot with [transform] of the stored one; returns the new value. */
    suspend fun update(transform: (TimerSnapshot) -> TimerSnapshot): TimerSnapshot {
        var result = TimerSnapshot()
        store.edit { prefs ->
            result = transform(decode(prefs[KEY]))
            prefs[KEY] = json.encodeToString(TimerSnapshot.serializer(), result)
        }
        return result
    }

    companion object {
        val KEY = stringPreferencesKey("timer.snapshot")

        private val json = Json { ignoreUnknownKeys = true; encodeDefaults = false }

        /** Unreadable or missing data is an idle timer, never a crash. */
        fun decode(text: String?): TimerSnapshot {
            if (text.isNullOrBlank()) return TimerSnapshot()
            return runCatching { json.decodeFromString(TimerSnapshot.serializer(), text) }.getOrDefault(TimerSnapshot())
        }
    }
}
