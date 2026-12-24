package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogSearch
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

/**
 * The student's last searches, newest first, kept under the library's own key
 * ("library.recent_searches", a JSON array) in the app's preferences store.
 */
class RecentSearchStore(private val store: DataStore<Preferences>, private val limit: Int = DEFAULT_LIMIT) {

    val recent: Flow<List<String>> = store.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { decode(it[KEY]) }
        .distinctUntilChanged()

    /** Puts [query] at the top; blank queries are ignored. */
    suspend fun add(query: String) {
        if (query.isBlank()) return
        store.edit { it[KEY] = encode(merge(decode(it[KEY]), query, limit)) }
    }

    suspend fun remove(query: String) {
        store.edit { prefs ->
            val key = CatalogSearch.normalise(query)
            prefs[KEY] = encode(decode(prefs[KEY]).filterNot { CatalogSearch.normalise(it) == key })
        }
    }

    suspend fun clear() {
        store.edit { it.remove(KEY) }
    }

    companion object {
        const val DEFAULT_LIMIT = 10
        const val MAX_QUERY_LENGTH = 80
        val KEY = stringPreferencesKey("library.recent_searches")
        private val serializer = ListSerializer(String.serializer())

        /**
         * [query] first, then the earlier searches without the ones that mean the same (case,
         * digits and spacing are ignored, as in the search itself), cut to [limit].
         */
        fun merge(existing: List<String>, query: String, limit: Int = DEFAULT_LIMIT): List<String> {
            val clean = query.trim().replace(Regex("\\s+"), " ").take(MAX_QUERY_LENGTH)
            if (clean.isEmpty()) return existing.take(limit)
            val key = CatalogSearch.normalise(clean)
            return (listOf(clean) + existing.filterNot { CatalogSearch.normalise(it) == key }).take(limit.coerceAtLeast(0))
        }

        fun encode(queries: List<String>): String = Json.encodeToString(serializer, queries)

        fun decode(raw: String?): List<String> =
            if (raw.isNullOrBlank()) emptyList()
            else runCatching { Json.decodeFromString(serializer, raw) }.getOrDefault(emptyList())
    }
}
