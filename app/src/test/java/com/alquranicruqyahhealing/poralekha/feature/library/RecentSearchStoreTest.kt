package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class RecentSearchStoreTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private val scope = TestScope(UnconfinedTestDispatcher())

    private fun dataStore(storeScope: CoroutineScope): DataStore<Preferences> =
        PreferenceDataStoreFactory.create(scope = storeScope) { tmp.root.resolve("settings.preferences_pb") }

    @Test
    fun `starts empty and keeps the newest search first`() = scope.runTest {
        val store = RecentSearchStore(dataStore(backgroundScope))
        assertTrue(store.recent.first().isEmpty())

        store.add("জীববিজ্ঞান")
        store.add("মডেল টেস্ট")
        store.add("  ফ্ল্যাশকার্ড  ")
        assertEquals(listOf("ফ্ল্যাশকার্ড", "মডেল টেস্ট", "জীববিজ্ঞান"), store.recent.first())
    }

    @Test
    fun `searching the same thing again moves it to the top without a duplicate`() = scope.runTest {
        val store = RecentSearchStore(dataStore(backgroundScope))
        store.add("Model Test 5")
        store.add("রসায়ন")
        store.add("model   test ৫")
        assertEquals(listOf("model test ৫", "রসায়ন"), store.recent.first())
    }

    @Test
    fun `blank searches are ignored and the list is capped`() = scope.runTest {
        val store = RecentSearchStore(dataStore(backgroundScope), limit = 3)
        store.add("   ")
        store.add("")
        assertTrue(store.recent.first().isEmpty())

        listOf("এক", "দুই", "তিন", "চার").forEach { store.add(it) }
        assertEquals(listOf("চার", "তিন", "দুই"), store.recent.first())
    }

    @Test
    fun `single entries can be removed and the list cleared`() = scope.runTest {
        val store = RecentSearchStore(dataStore(backgroundScope))
        listOf("এক", "দুই", "তিন").forEach { store.add(it) }

        store.remove("দুই")
        assertEquals(listOf("তিন", "এক"), store.recent.first())
        store.remove("নেই")
        assertEquals(listOf("তিন", "এক"), store.recent.first())

        store.clear()
        assertTrue(store.recent.first().isEmpty())
    }

    @Test
    fun `searches survive in the store under the library's own key`() = scope.runTest {
        val data = dataStore(backgroundScope)
        RecentSearchStore(data).add("সাধারণ জ্ঞান \"২০২৫\"")
        assertEquals("library.recent_searches", RecentSearchStore.KEY.name)
        assertEquals(listOf("সাধারণ জ্ঞান \"২০২৫\""), RecentSearchStore.decode(data.data.first()[RecentSearchStore.KEY]))
        assertEquals(listOf("সাধারণ জ্ঞান \"২০২৫\""), RecentSearchStore(data).recent.first())
    }

    @Test
    fun `a damaged value reads as no searches and is repaired by the next search`() = scope.runTest {
        val data = dataStore(backgroundScope)
        data.edit { it[RecentSearchStore.KEY] = "not json [" }
        val store = RecentSearchStore(data)
        assertTrue(store.recent.first().isEmpty())
        store.add("পদার্থবিজ্ঞান")
        assertEquals(listOf("পদার্থবিজ্ঞান"), store.recent.first())
    }

    @Test
    fun `merge is pure and trims long queries`() {
        assertEquals(listOf("খ", "ক"), RecentSearchStore.merge(listOf("ক"), "খ"))
        assertEquals(listOf("ক"), RecentSearchStore.merge(listOf("ক"), "  "))
        assertEquals(listOf("ক", "খ"), RecentSearchStore.merge(listOf("খ", "ক"), "ক"))
        val long = "ক".repeat(200)
        assertEquals(RecentSearchStore.MAX_QUERY_LENGTH, RecentSearchStore.merge(emptyList(), long).single().length)
        assertTrue(RecentSearchStore.decode(null).isEmpty())
        assertEquals(listOf("ক", "খ"), RecentSearchStore.decode(RecentSearchStore.encode(listOf("ক", "খ"))))
    }
}
