package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.CatalogSection
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.model.KindCount
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class SectionFilters(
    val type: ContentType? = null,
    val kind: String? = null,
    val sort: SectionSort = SectionSort.DEFAULT,
)

data class SectionUiState(
    val loading: Boolean = true,
    /** Null after loading means the section is not in the catalog (any more). */
    val section: CatalogSection? = null,
    val filters: SectionFilters = SectionFilters(),
    /** Kinds of the pages that pass the type filter, for the chips. */
    val kinds: List<KindCount> = emptyList(),
    val pages: List<CatalogPage> = emptyList(),
    val marks: PageMarks = PageMarks.NONE,
    val total: Int = 0,
    val doneCount: Int = 0,
) {
    val isFiltered: Boolean get() = filters.type != null || filters.kind != null
}

/** One section's pages with kind filter, sorting and per-page marks. [rawArg] is the route argument. */
class SectionViewModel(
    rawArg: String,
    catalogRepository: CatalogRepository,
    study: StudyRepository,
    offline: OfflineManager,
    actions: PageActions,
    computation: CoroutineDispatcher = Dispatchers.Default,
) : PageActionViewModel(actions) {
    private val sectionId = SectionArgs.sectionId(rawArg)
    private val filters = MutableStateFlow(SectionFilters(type = SectionArgs.type(rawArg)))

    val state: StateFlow<SectionUiState> = combine(
        catalogRepository.catalog,
        catalogRepository.loaded,
        observePageMarks(study, offline),
        filters,
    ) { catalog, loaded, marks, wanted -> build(catalog.section(sectionId), loaded, marks, wanted) }
        .flowOn(computation)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SectionUiState())

    fun selectKind(kind: String?) = filters.update { it.copy(kind = if (kind == it.kind) null else kind) }

    fun clearType() = filters.update { it.copy(type = null) }

    fun clearFilters() = filters.update { it.copy(type = null, kind = null) }

    fun setSort(sort: SectionSort) = filters.update { it.copy(sort = sort) }

    companion object {
        /** Pure state builder; filters that match nothing in this section are dropped. */
        fun build(section: CatalogSection?, loaded: Boolean, marks: PageMarks, wanted: SectionFilters): SectionUiState {
            if (section == null) return SectionUiState(loading = !loaded, filters = wanted, marks = marks)
            val type = wanted.type?.takeIf { t -> section.pages.any { it.type == t } }
            val ofType = if (type == null) section.pages else section.pages.filter { it.type == type }
            val kinds = LibraryLogic.kindCounts(ofType)
            val kind = wanted.kind?.takeIf { k -> kinds.any { it.kind == k } }
            val filters = wanted.copy(type = type, kind = kind)
            return SectionUiState(
                loading = false,
                section = section,
                filters = filters,
                kinds = kinds,
                pages = LibraryLogic.sectionPages(section.pages, type, kind, filters.sort, marks.done),
                marks = marks,
                total = section.pages.size,
                doneCount = section.pages.count { marks.isDone(it) },
            )
        }
    }
}
