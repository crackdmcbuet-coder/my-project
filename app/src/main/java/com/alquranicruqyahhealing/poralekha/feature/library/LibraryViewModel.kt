package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class LibraryUiState(
    val loading: Boolean = true,
    val typeFilter: ContentType? = null,
    val typeCounts: List<TypeCount> = emptyList(),
    val sections: List<SectionSummary> = emptyList(),
    val sectionCount: Int = 0,
    val pageCount: Int = 0,
    val doneCount: Int = 0,
    val grid: Boolean = false,
    val refreshing: Boolean = false,
) {
    val isEmpty: Boolean get() = !loading && pageCount == 0
}

class LibraryViewModel(
    catalogRepository: CatalogRepository,
    study: StudyRepository,
    private val settings: SettingsRepository,
    private val updater: CatalogUpdater,
    computation: CoroutineDispatcher = Dispatchers.Default,
) : ViewModel() {
    private val typeFilter = MutableStateFlow<ContentType?>(null)
    private val _refreshResults = Channel<RefreshOutcome>(Channel.BUFFERED)

    /** What each finished refresh found, for a snackbar. */
    val refreshResults: Flow<RefreshOutcome> = _refreshResults.receiveAsFlow()

    private val doneUrls: Flow<Set<String>> = study.allPageStates()
        .map { states -> states.filter { it.done }.map { it.url }.toSet() }
        .distinctUntilChanged()

    private val content: Flow<LibraryUiState> =
        combine(catalogRepository.catalog, catalogRepository.loaded, doneUrls, typeFilter) { catalog, loaded, done, type ->
            // A type that disappeared after a refresh must not leave an empty, unfilterable list.
            val activeType = type?.takeIf { wanted -> catalog.pages.any { it.type == wanted } }
            LibraryUiState(
                loading = !loaded,
                typeFilter = activeType,
                typeCounts = LibraryLogic.typeCounts(catalog.pages),
                sections = LibraryLogic.summaries(catalog, activeType, done),
                sectionCount = catalog.sections.size,
                pageCount = catalog.pageCount,
                doneCount = catalog.pages.count { it.key in done },
            )
        }.flowOn(computation)

    val state: StateFlow<LibraryUiState> =
        combine(content, settings.value(GRID, false), updater.refreshing) { base, grid, refreshing ->
            base.copy(grid = grid, refreshing = refreshing)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), LibraryUiState())

    /** Selecting the active type again clears the filter. */
    fun selectType(type: ContentType?) {
        typeFilter.value = if (type == typeFilter.value) null else type
    }

    fun setGrid(grid: Boolean) {
        viewModelScope.launch { settings.set(GRID, grid) }
    }

    fun refresh() {
        if (updater.refreshing.value) return
        viewModelScope.launch { _refreshResults.send(updater.refresh()) }
    }

    companion object {
        val GRID = booleanPreferencesKey("library.grid")
    }
}
