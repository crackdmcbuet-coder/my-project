package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkDao
import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateDao
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.ui.components.PageBadges
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.core.util.today
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** A bookmark or history entry, ready to draw. */
data class SavedPage(
    val url: String,
    val title: String,
    val sectionTitle: String,
    val kind: String,
    val type: ContentType,
    /** When it was bookmarked / last opened (epoch millis). */
    val time: Long,
    val badges: PageBadges,
    val openCount: Int = 0,
    val seconds: Long = 0L,
)

data class SavedPagesUiState(
    val loading: Boolean = true,
    val items: List<SavedPage> = emptyList(),
    /** [items] grouped under a day label ("আজ", "গতকাল", …), newest first; used by the history. */
    val groups: List<Pair<String, List<SavedPage>>> = emptyList(),
    val now: Long = 0L,
)

/** Pure mapping from stored rows to list items. */
object SavedPagesLogic {
    fun fromBookmarks(bookmarks: List<BookmarkEntity>, catalog: Catalog, marks: PageMarks): List<SavedPage> =
        bookmarks.map { b ->
            val page = catalog.pageByUrl(b.url)
            SavedPage(
                url = b.url,
                title = b.title.ifBlank { page?.name ?: b.url },
                sectionTitle = b.sectionTitle.ifBlank { page?.sectionTitle.orEmpty() },
                kind = b.kind.ifBlank { page?.kind.orEmpty() },
                type = LibraryLogic.typeOf(catalog, b.url, b.kind, b.title),
                time = b.createdAt,
                // Every row here is a bookmark; the mark would only be noise.
                badges = marks.badges(b.url).copy(bookmarked = false),
            )
        }

    fun fromHistory(states: List<PageStateEntity>, catalog: Catalog, marks: PageMarks): List<SavedPage> =
        states.filter { it.lastOpenedAt > 0 }.map { s ->
            val page = catalog.pageByUrl(s.url)
            SavedPage(
                url = s.url,
                title = s.title.ifBlank { page?.name ?: s.url },
                sectionTitle = s.sectionTitle.ifBlank { page?.sectionTitle.orEmpty() },
                kind = s.kind.ifBlank { page?.kind.orEmpty() },
                type = LibraryLogic.typeOf(catalog, s.url, s.kind, s.title),
                time = s.lastOpenedAt,
                badges = marks.badges(s.url).copy(done = s.done, scrollPercent = s.scrollPercent),
                openCount = s.openCount,
                seconds = s.totalSeconds,
            )
        }

    /** Groups items (already newest first) by the local day of their [SavedPage.time]. */
    fun groupByDay(items: List<SavedPage>, clock: Clock): List<Pair<String, List<SavedPage>>> {
        val today = clock.today()
        val zone = clock.zone()
        return items.groupBy { Days.epochDay(it.time, zone) }
            .toSortedMap(compareByDescending { it })
            .map { (day, pages) -> Bn.relativeDay(day, today) to pages }
    }

    /** "৩ বার খোলা · ১২ মি" for a history row. */
    fun historyMeta(item: SavedPage): String = listOfNotNull(
        item.sectionTitle.takeIf { it.isNotBlank() },
        if (item.openCount > 1) "${Bn.num(item.openCount)} বার খোলা" else null,
        if (item.seconds >= 60) Bn.duration(item.seconds) else null,
    ).joinToString(" · ")
}

/** Bookmarked pages, newest first; removal can be undone. */
class BookmarksViewModel(
    private val study: StudyRepository,
    private val bookmarkDao: BookmarkDao,
    catalogRepository: CatalogRepository,
    offline: OfflineManager,
    private val clock: Clock,
) : ViewModel() {
    private val _removed = Channel<SavedPage>(Channel.BUFFERED)

    /** Each removed bookmark, so the screen can offer to bring it back. */
    val removed: Flow<SavedPage> = _removed.receiveAsFlow()

    val state: StateFlow<SavedPagesUiState> =
        combine(study.bookmarks(), catalogRepository.catalog, observePageMarks(study, offline)) { bookmarks, catalog, marks ->
            SavedPagesUiState(loading = false, items = SavedPagesLogic.fromBookmarks(bookmarks, catalog, marks), now = clock.now())
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SavedPagesUiState())

    fun remove(item: SavedPage): Job = viewModelScope.launch {
        study.removeBookmark(item.url)
        _removed.send(item)
    }

    /** Puts a removed bookmark back where it was (same date, so the order is unchanged). */
    fun restore(item: SavedPage): Job = viewModelScope.launch {
        bookmarkDao.upsert(BookmarkEntity(item.url, item.title, item.sectionTitle, item.kind, item.time))
    }
}

/** Recently opened pages grouped by day; single entries can be removed, or the whole history cleared. */
class HistoryViewModel(
    private val study: StudyRepository,
    private val pageStateDao: PageStateDao,
    catalogRepository: CatalogRepository,
    offline: OfflineManager,
    private val clock: Clock,
) : ViewModel() {
    private val _removed = Channel<SavedPage>(Channel.BUFFERED)
    val removed: Flow<SavedPage> = _removed.receiveAsFlow()

    val state: StateFlow<SavedPagesUiState> =
        combine(study.recentPages(HISTORY_LIMIT), catalogRepository.catalog, observePageMarks(study, offline)) { states, catalog, marks ->
            val items = SavedPagesLogic.fromHistory(states, catalog, marks)
            SavedPagesUiState(loading = false, items = items, groups = SavedPagesLogic.groupByDay(items, clock), now = clock.now())
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SavedPagesUiState())

    /** Takes one page out of the history; its done mark, reading position and time are kept. */
    fun remove(item: SavedPage): Job = viewModelScope.launch {
        val stored = pageStateDao.get(item.url) ?: return@launch
        pageStateDao.upsert(stored.copy(lastOpenedAt = 0L, openCount = 0))
        _removed.send(item)
    }

    fun restore(item: SavedPage): Job = viewModelScope.launch {
        val stored = pageStateDao.get(item.url) ?: return@launch
        // Opened again in the meantime: the newer visit wins.
        if (stored.lastOpenedAt == 0L) pageStateDao.upsert(stored.copy(lastOpenedAt = item.time, openCount = item.openCount))
    }

    fun clearAll(): Job = viewModelScope.launch { study.clearHistory() }

    companion object {
        const val HISTORY_LIMIT = 300
    }
}
