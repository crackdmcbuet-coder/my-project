package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.model.KindCount
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SearchUiState(
    val loading: Boolean = true,
    /** The query [results] belong to (the text field can be a few keystrokes ahead). */
    val query: String = "",
    val types: Set<ContentType> = emptySet(),
    val kinds: Set<String> = emptySet(),
    val typeOptions: List<TypeCount> = emptyList(),
    val kindOptions: List<KindCount> = emptyList(),
    val results: List<CatalogPage> = emptyList(),
    /** Folded query words for highlighting. */
    val words: List<String> = emptyList(),
    val recent: List<String> = emptyList(),
    /** Things worth searching for, taken from the catalog itself. */
    val suggestions: List<String> = emptyList(),
    val marks: PageMarks = PageMarks.NONE,
) {
    val hasFilters: Boolean get() = types.isNotEmpty() || kinds.isNotEmpty()

    /** Nothing asked yet: show recent searches and suggestions instead of results. */
    val isIdle: Boolean get() = query.isBlank() && !hasFilters
}

/** Instant, debounced search over the whole catalog with type/kind filters and recent searches. */
@OptIn(FlowPreview::class)
class SearchViewModel(
    initialQuery: String,
    private val catalogRepository: CatalogRepository,
    study: StudyRepository,
    offline: OfflineManager,
    private val recentSearches: RecentSearchStore,
    actions: PageActions,
    computation: CoroutineDispatcher = Dispatchers.Default,
    private val debounceMs: Long = DEBOUNCE_MS,
) : PageActionViewModel(actions) {

    /** The text field's value; kept as Compose state so typing never lags behind a flow. */
    var query by mutableStateOf(initialQuery.take(RecentSearchStore.MAX_QUERY_LENGTH))
        private set

    private val queryFlow = MutableStateFlow(query)
    private val types = MutableStateFlow(emptySet<ContentType>())
    private val kinds = MutableStateFlow(emptySet<String>())

    /** Set by [submit] and friends so that query is searched without waiting for the debounce. */
    @Volatile
    private var immediate: String? = query

    private val settledQuery = queryFlow
        .debounce { text -> if (text.isBlank() || text == immediate) 0L else debounceMs }
        .distinctUntilChanged()

    private val searched = combine(
        settledQuery,
        types,
        kinds,
        catalogRepository.catalog,
        catalogRepository.loaded,
    ) { text, typeSet, kindSet, catalog, loaded ->
        val idle = text.isBlank() && typeSet.isEmpty() && kindSet.isEmpty()
        SearchUiState(
            loading = !loaded,
            query = text,
            types = typeSet,
            kinds = kindSet,
            typeOptions = LibraryLogic.typeCounts(catalog.pages),
            kindOptions = catalog.kinds,
            results = if (idle) emptyList() else catalogRepository.search(text, kinds = kindSet, types = typeSet),
            words = SearchHighlighter.words(text),
            suggestions = suggestionsFor(catalog),
        )
    }.flowOn(computation)

    val state: StateFlow<SearchUiState> =
        combine(searched, recentSearches.recent, observePageMarks(study, offline)) { base, recent, marks ->
            base.copy(recent = recent, marks = marks)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SearchUiState(query = query))

    fun onQueryChange(text: String) {
        query = text.take(RecentSearchStore.MAX_QUERY_LENGTH)
        queryFlow.value = query
    }

    /** Runs [text] right away (a recent search or a suggestion was tapped). */
    fun search(text: String) {
        immediate = text
        onQueryChange(text)
    }

    /** The keyboard's search key: search now and remember the query. */
    fun submit() {
        immediate = query
        queryFlow.value = query
        remember(query)
    }

    /** Call when a result is opened: a query that led somewhere is worth remembering. */
    fun onResultOpened() = remember(query)

    fun toggleType(type: ContentType) = types.update { if (type in it) it - type else it + type }

    fun toggleKind(kind: String) = kinds.update { if (kind in it) it - kind else it + kind }

    fun clearFilters() {
        types.value = emptySet()
        kinds.value = emptySet()
    }

    fun removeRecent(text: String) {
        viewModelScope.launch { recentSearches.remove(text) }
    }

    fun clearRecent() {
        viewModelScope.launch { recentSearches.clear() }
    }

    private fun remember(text: String) {
        if (text.isBlank()) return
        viewModelScope.launch { recentSearches.add(text) }
    }

    companion object {
        const val DEBOUNCE_MS = 250L
        private val ALWAYS_WORTH_SUGGESTING = listOf("ফ্ল্যাশকার্ড", "মাইন্ডম্যাপ", "ওয়ান-লাইন", "ফুল মডেল টেস্ট")

        /** The most common kinds plus a few favourites, as long as the catalog really has them. */
        fun suggestionsFor(catalog: Catalog): List<String> {
            val kinds = catalog.kinds.map { it.kind }
            return (kinds.take(6) + ALWAYS_WORTH_SUGGESTING.filter { it in kinds }).distinct().take(9)
        }
    }
}
