package com.alquranicruqyahhealing.poralekha.core.catalog

import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.model.KindCount
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.DeviceClock
import java.io.File
import java.io.InputStream
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * The site catalog, held in memory.
 *
 * Starts as [Catalog.EMPTY] and loads right away on [scope]: the copy bundled in the APK, or the
 * refreshed copy in [refreshedFile] when that one is newer than the installed app. Until
 * [loaded] turns true the catalog is still loading (it takes a fraction of a second).
 */
class CatalogRepository(
    private val bundled: () -> InputStream,
    private val refreshedFile: File,
    /** When the bundled copy was installed (app lastUpdateTime); older refreshed copies are ignored. */
    private val bundledTimestamp: Long,
    scope: CoroutineScope,
    private val io: CoroutineDispatcher = Dispatchers.IO,
    private val clock: Clock = DeviceClock,
) {
    private val _catalog = MutableStateFlow(Catalog.EMPTY)
    val catalog: StateFlow<Catalog> = _catalog.asStateFlow()

    private val _loaded = MutableStateFlow(false)

    /** False only during the initial load at app start. */
    val loaded: StateFlow<Boolean> = _loaded.asStateFlow()

    @Volatile
    private var searchIndex: Pair<Catalog, CatalogSearch>? = null

    private val loadJob: Job = scope.launch(io) {
        val loaded = loadInitial()
        _catalog.compareAndSet(Catalog.EMPTY, loaded)
        _loaded.value = true
    }

    /** Suspends until the initial load finished, then returns the current catalog. */
    suspend fun awaitLoaded(): Catalog {
        loadJob.join()
        return _catalog.value
    }

    /** Persists a freshly downloaded catalog and makes it current. Empty catalogs are rejected. */
    suspend fun save(catalog: Catalog) {
        require(!catalog.isEmpty && catalog.pageCount > 0) { "Refusing to save an empty catalog" }
        loadJob.join()
        val stamped = catalog.copy(savedAt = clock.now())
        withContext(io) {
            refreshedFile.parentFile?.mkdirs()
            val tmp = File(refreshedFile.parentFile, refreshedFile.name + ".tmp")
            tmp.writeText(CatalogCodec.encode(stamped), Charsets.UTF_8)
            if (!tmp.renameTo(refreshedFile)) {
                tmp.copyTo(refreshedFile, overwrite = true)
                tmp.delete()
            }
        }
        _catalog.value = stamped
    }

    fun pageByUrl(url: String): CatalogPage? = _catalog.value.pageByUrl(url)

    fun pageByHref(href: String): CatalogPage? = _catalog.value.pageByHref(href)

    fun section(id: String): CatalogSection? = _catalog.value.section(id)

    /** Distinct kinds of the current catalog, most frequent first. */
    fun kinds(): List<KindCount> = _catalog.value.kinds

    /** See [CatalogSearch.search]. Cheap enough to call on every keystroke (off the main thread for safety). */
    fun search(
        query: String,
        kinds: Set<String> = emptySet(),
        types: Set<ContentType> = emptySet(),
        sectionId: String? = null,
        limit: Int = Int.MAX_VALUE,
    ): List<CatalogPage> = indexFor(_catalog.value).search(query, kinds, types, sectionId, limit)

    private fun indexFor(catalog: Catalog): CatalogSearch {
        searchIndex?.let { (cached, index) -> if (cached === catalog) return index }
        return CatalogSearch(catalog).also { searchIndex = catalog to it }
    }

    private fun loadInitial(): Catalog {
        val refreshed = runCatching {
            if (refreshedFile.isFile) CatalogCodec.decode(refreshedFile.readText(Charsets.UTF_8)) else null
        }.getOrNull()
        if (refreshed != null && !refreshed.isEmpty && refreshed.savedAt > bundledTimestamp) return refreshed
        val fromApk = runCatching {
            bundled().use { CatalogCodec.decode(it.readBytes().toString(Charsets.UTF_8)) }
        }.getOrNull()
        return fromApk?.takeUnless { it.isEmpty } ?: refreshed ?: Catalog.EMPTY
    }

    companion object {
        const val BUNDLED_ASSET = "catalog.json"
        const val REFRESHED_FILE = "catalog-refreshed.json"
    }
}
