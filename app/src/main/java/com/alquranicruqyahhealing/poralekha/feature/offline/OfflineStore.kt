package com.alquranicruqyahhealing.poralekha.feature.offline

import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadResourceEntity
import com.alquranicruqyahhealing.poralekha.feature.offline.data.DownloadDao
import java.io.File
import java.util.concurrent.ConcurrentHashMap
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/** One stored file. */
internal data class StoredEntry(
    val key: String,
    /** Page key of the download whose directory holds the file. */
    val owner: String,
    val file: File,
    val mimeType: String,
    /** "utf-8" for text, null for binary. */
    val charset: String?,
    val bytes: Long,
)

/** What the server said about a saved page, for cheap "has it changed?" checks. */
internal data class Validators(val etag: String?, val lastModified: String?) {
    val isEmpty: Boolean get() = etag.isNullOrBlank() && lastModified.isNullOrBlank()
}

/** `manifest.json` of a page directory: everything the page needs, including files it shares. */
@Serializable
internal data class PageManifest(
    val page: String,
    val etag: String? = null,
    val lastModified: String? = null,
    val resources: List<String> = emptyList(),
    /** The HTML was replaced by a newer version whose new files may not all be stored yet. */
    val incomplete: Boolean = false,
)

/**
 * The files of the offline feature and the in-memory index over them.
 *
 * Layout: `root/<hash of page key>/<hash of resource key>.<ext>` plus `manifest.json`.
 * `download_resources` has one row per stored file (its `pageUrl` is the owning page).
 *
 * A file needed by several pages (the fonts, `study-sync.js`) is stored once. Every page lists
 * all the files it needs in its manifest; when the owning page is deleted, a shared file moves
 * to one of the pages that still need it instead of being deleted ([release]).
 *
 * Reads ([lookup]) are lock-free and never touch the database. Everything that changes the
 * index, the reference lists, the rows or the files runs under one mutex.
 */
internal class OfflineStore(val root: File, private val dao: DownloadDao) {
    private val index = ConcurrentHashMap<String, StoredEntry>()
    private val validators = ConcurrentHashMap<String, Validators>()

    /** Document keys of refreshed pages that may still miss files; see [PageManifest.incomplete]. */
    private val incomplete: MutableSet<String> = ConcurrentHashMap.newKeySet()

    /** Page key → keys of everything the page needs. Guarded by [mutex]. */
    private val references = HashMap<String, MutableSet<String>>()
    private val mutex = Mutex()
    private val json = Json { ignoreUnknownKeys = true }

    val isEmpty: Boolean get() = index.isEmpty()

    /** The stored copy of [key]; null when there is none (or its file has vanished). */
    fun lookup(key: String): StoredEntry? {
        val entry = index[key] ?: return null
        if (entry.file.isFile) return entry
        index.remove(key, entry)
        return null
    }

    fun validators(documentKey: String): Validators? = validators[documentKey]

    fun isIncomplete(documentKey: String): Boolean = documentKey in incomplete

    /** Everything the page needs is stored. Written to disk by the next [saveManifest]. */
    fun markComplete(pageKey: String) {
        OfflineUrls.key(pageKey)?.let { incomplete.remove(it) }
    }

    fun pageDir(pageKey: String): File = File(root, OfflineUrls.dirName(pageKey))

    /** Bytes on disk; shared files count once. */
    fun totalBytes(): Long = index.values.sumOf { it.bytes }

    /**
     * Builds the index from the database and the manifests of [pages]. Rows whose file is gone are
     * dropped, as are leftovers of interrupted downloads.
     * @return owners of stored files that are not in [pages] (downloads deleted behind our back)
     */
    suspend fun load(pages: Collection<String>): Set<String> = mutex.withLock {
        val gone = ArrayList<String>()
        for (row in dao.getAllResources()) {
            val file = File(root, row.localPath)
            if (file.isFile) index[row.resourceUrl] = row.toEntry(file) else gone += row.resourceUrl
        }
        gone.chunked(500).forEach { dao.deleteResources(it) }
        for (page in pages) {
            val dir = pageDir(page)
            dir.listFiles { file -> file.name.endsWith(PART_SUFFIX) }?.forEach { it.delete() }
            val manifest = readManifest(dir) ?: continue
            references[page] = manifest.resources.toHashSet()
            val found = Validators(manifest.etag, manifest.lastModified)
            if (!found.isEmpty) OfflineUrls.key(page)?.let { validators[it] = found }
            if (manifest.incomplete) OfflineUrls.key(page)?.let { incomplete += it }
        }
        index.values.mapTo(HashSet()) { it.owner } - pages.toSet()
    }

    /** Deletes page directories that belong to none of [pages]. Call after orphans were released. */
    suspend fun sweep(pages: Collection<String>) = mutex.withLock {
        val live = pages.mapTo(HashSet()) { OfflineUrls.dirName(it) }
        root.listFiles()?.filter { it.name !in live }?.forEach { it.deleteRecursively() }
    }

    /** Marks [key] as needed by [pageKey] and returns its stored copy, or null when it is not stored. */
    suspend fun reference(pageKey: String, key: String): StoredEntry? = mutex.withLock {
        lookup(key)?.also { references.getOrPut(pageKey) { HashSet() }.add(key) }
    }

    /**
     * Makes the finished download [temp] the stored copy of [key], owned by [pageKey]. When another
     * page stored the same file in the meantime, that copy wins and [temp] is deleted.
     */
    suspend fun commit(pageKey: String, key: String, temp: File, mimeType: String, charset: String?): StoredEntry =
        mutex.withLock {
            val existing = lookup(key)
            val entry = if (existing != null) {
                temp.delete()
                existing
            } else {
                val file = File(pageDir(pageKey), OfflineUrls.fileName(key, mimeType))
                move(temp, file)
                StoredEntry(key, pageKey, file, mimeType, charset, file.length()).also {
                    dao.upsertResources(listOf(it.toRow()))
                    index[key] = it
                }
            }
            references.getOrPut(pageKey) { HashSet() }.add(key)
            entry
        }

    /**
     * Swaps the content of the stored file [key] for [temp] (a refreshed page). Returns null and
     * leaves [temp] alone when [key] is not stored. The page counts as incomplete, on disk too,
     * until [markComplete]: the validators are the new ones from here on, so the server will
     * answer "not modified" although the files of the new version still have to be fetched.
     */
    suspend fun replace(key: String, temp: File, found: Validators): StoredEntry? = mutex.withLock {
        val old = lookup(key) ?: return@withLock null
        move(temp, old.file)
        setValidators(key, found)
        old.copy(bytes = old.file.length()).also {
            dao.upsertResources(listOf(it.toRow()))
            index[key] = it
            incomplete += key
            writeManifest(old.owner)
        }
    }

    /** Remembers the validators of a freshly fetched page document. */
    fun setValidators(documentKey: String, found: Validators) {
        if (found.isEmpty) validators.remove(documentKey) else validators[documentKey] = found
    }

    /** Writes the manifest of [pageKey] from what is currently known about it. */
    suspend fun saveManifest(pageKey: String) = mutex.withLock { writeManifest(pageKey) }

    /** Call with [mutex] held. */
    private fun writeManifest(pageKey: String) {
        val dir = pageDir(pageKey)
        if (!dir.isDirectory) return
        val document = OfflineUrls.key(pageKey)
        val found = document?.let { validators[it] }
        val manifest = PageManifest(
            page = pageKey,
            etag = found?.etag,
            lastModified = found?.lastModified,
            resources = references[pageKey].orEmpty().sorted(),
            incomplete = document != null && document in incomplete,
        )
        val temp = File(dir, "$MANIFEST.tmp")
        temp.writeText(json.encodeToString(PageManifest.serializer(), manifest), Charsets.UTF_8)
        move(temp, File(dir, MANIFEST))
    }

    /** Size and number of the stored files [pageKey] needs (shared files included). */
    suspend fun footprint(pageKey: String): Pair<Long, Int> = mutex.withLock {
        var bytes = 0L
        var count = 0
        for (key in references[pageKey].orEmpty()) {
            val entry = index[key] ?: continue
            bytes += entry.bytes
            count++
        }
        bytes to count
    }

    /**
     * Forgets [pageKey]: its directory is deleted, except that files other pages still need are
     * handed over to one of those pages first.
     */
    suspend fun release(pageKey: String) = mutex.withLock {
        references.remove(pageKey)
        OfflineUrls.key(pageKey)?.let {
            validators.remove(it)
            incomplete.remove(it)
        }
        for (entry in index.values.filter { it.owner == pageKey }) {
            val heir = references.entries.firstOrNull { entry.key in it.value }?.key
            if (heir == null) {
                index.remove(entry.key)
                entry.file.delete()
                continue
            }
            val target = File(pageDir(heir).apply { mkdirs() }, entry.file.name)
            move(entry.file, target)
            val moved = entry.copy(owner = heir, file = target)
            dao.upsertResources(listOf(moved.toRow()))
            index[entry.key] = moved
        }
        dao.deleteResourcesForPage(pageKey)
        pageDir(pageKey).deleteRecursively()
    }

    /** Deletes every stored file. */
    suspend fun clear() = mutex.withLock {
        index.clear()
        validators.clear()
        incomplete.clear()
        references.clear()
        dao.deleteAllResources()
        root.deleteRecursively()
    }

    private fun readManifest(dir: File): PageManifest? = runCatching {
        File(dir, MANIFEST).takeIf { it.isFile }?.let { json.decodeFromString(PageManifest.serializer(), it.readText(Charsets.UTF_8)) }
    }.getOrNull()

    private fun move(from: File, to: File) {
        to.parentFile?.mkdirs()
        if (!from.renameTo(to)) {
            from.copyTo(to, overwrite = true)
            from.delete()
        }
    }

    private fun StoredEntry.toRow() = DownloadResourceEntity(
        resourceUrl = key,
        pageUrl = owner,
        localPath = file.relativeTo(root).invariantSeparatorsPath,
        mimeType = if (charset == null) mimeType else "$mimeType;charset=$charset",
        bytes = bytes,
    )

    private fun DownloadResourceEntity.toEntry(file: File) = StoredEntry(
        key = resourceUrl,
        owner = pageUrl,
        file = file,
        mimeType = MimeTypes.bare(mimeType) ?: MimeTypes.BINARY,
        charset = MimeTypes.charsetOf(mimeType),
        bytes = bytes,
    )

    companion object {
        const val MANIFEST = "manifest.json"
        const val PART_SUFFIX = ".part"
    }
}
