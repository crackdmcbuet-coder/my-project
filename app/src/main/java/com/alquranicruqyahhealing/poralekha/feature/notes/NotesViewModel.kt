package com.alquranicruqyahhealing.poralekha.feature.notes

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.feature.notes.data.NoteDao
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NotesUiState(
    val loading: Boolean = true,
    val error: String? = null,
    /** How many notes exist, whatever the filters. */
    val total: Int = 0,
    /** The notes that pass [query]; pinned first, then most recently edited. */
    val notes: List<NoteEntity> = emptyList(),
    val tags: List<String> = emptyList(),
    val hasLinkedNotes: Boolean = false,
    val query: NoteQuery = NoteQuery(),
    val grid: Boolean = false,
    val selected: Set<Long> = emptySet(),
    val now: Long = 0L,
) {
    val selecting: Boolean get() = selected.isNotEmpty()

    /** True when every selected note is pinned (the pin action then unpins). */
    val selectionPinned: Boolean get() = selecting && notes.filter { it.id in selected }.all { it.pinned }
}

class NotesViewModel(
    private val dao: NoteDao,
    private val settings: SettingsRepository,
    private val clock: Clock,
) : ViewModel() {
    private val query = MutableStateFlow(NoteQuery())
    private val selected = MutableStateFlow<Set<Long>>(emptySet())

    val state: StateFlow<NotesUiState> =
        combine(dao.observeAll(), query, selected, settings.value(GRID, false)) { all, q, picked, grid ->
            val tags = all.map { it.tag }.filter { it.isNotEmpty() }.distinct().sorted()
            // A tag filter whose last note was retagged or deleted no longer narrows anything.
            val effective = if (q.tag != null && q.tag !in tags) q.copy(tag = null) else q
            val visible = NoteFilter.apply(all, effective)
            val ids = visible.mapTo(HashSet()) { it.id }
            NotesUiState(
                loading = false,
                total = all.size,
                notes = visible,
                tags = tags,
                hasLinkedNotes = all.any { !it.pageUrl.isNullOrBlank() },
                query = effective,
                grid = grid,
                selected = picked.filterTo(HashSet()) { it in ids },
                now = clock.now(),
            )
        }
            .catch { emit(NotesUiState(loading = false, error = "নোটগুলো আনা গেল না।")) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), NotesUiState())

    fun setSearch(text: String) = query.update { it.copy(text = text) }

    /** Null shows every tag. */
    fun setTag(tag: String?) = query.update { it.copy(tag = tag) }

    fun setLinkedOnly(linkedOnly: Boolean) = query.update { it.copy(linkedOnly = linkedOnly) }

    fun clearFilters() {
        query.value = NoteQuery()
    }

    fun toggleGrid(): Job = viewModelScope.launch { settings.set(GRID, !state.value.grid) }

    fun toggleSelected(id: Long) = selected.update { if (id in it) it - id else it + id }

    fun selectAllVisible() {
        selected.value = state.value.notes.mapTo(HashSet()) { it.id }
    }

    fun clearSelection() {
        selected.value = emptySet()
    }

    /** Pins the selected notes, or unpins them when all are pinned already. */
    fun togglePinSelected(): Job {
        val current = state.value
        val ids = current.selected.toList()
        val pin = !current.selectionPinned
        clearSelection()
        return viewModelScope.launch { ids.chunked(CHUNK).forEach { dao.setPinned(it, pin) } }
    }

    /** Deletes the selected notes and hands them to [onDeleted] so the screen can offer undo. */
    fun deleteSelected(onDeleted: (List<NoteEntity>) -> Unit = {}): Job {
        val current = state.value
        val doomed = current.notes.filter { it.id in current.selected }
        clearSelection()
        return viewModelScope.launch {
            if (doomed.isEmpty()) return@launch
            doomed.map { it.id }.chunked(CHUNK).forEach { dao.deleteMany(it) }
            onDeleted(doomed)
        }
    }

    /** Puts deleted notes back with their ids (undo). */
    fun restore(notes: List<NoteEntity>): Job = viewModelScope.launch { dao.upsertAll(notes) }

    companion object {
        val GRID = booleanPreferencesKey("notes.grid")

        /** SQLite accepts at most 999 variables in one statement. */
        private const val CHUNK = 500
    }
}
