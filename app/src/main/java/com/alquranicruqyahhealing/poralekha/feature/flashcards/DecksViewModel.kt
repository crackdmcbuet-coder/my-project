package com.alquranicruqyahhealing.poralekha.feature.flashcards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.DeckWithCounts
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.FlashcardDao
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DecksUiState(
    val loading: Boolean = true,
    val error: String? = null,
    val decks: List<DeckWithCounts> = emptyList(),
) {
    val totalDue: Int get() = decks.sumOf { it.dueCount }
    val totalCards: Int get() = decks.sumOf { it.cardCount }
}

class DecksViewModel(private val dao: FlashcardDao, private val clock: Clock) : ViewModel() {
    private val retry = MutableStateFlow(0)

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<DecksUiState> = retry
        .flatMapLatest {
            clock.ticks()
                .flatMapLatest { now -> dao.observeDecksWithCounts(now) }
                .map { DecksUiState(loading = false, decks = it) }
                .catch { emit(DecksUiState(loading = false, error = "ডেকগুলো আনা গেল না।")) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DecksUiState())

    fun retry() {
        retry.value++
    }

    /** Creates a deck and hands its id to [onCreated] (on the main thread). */
    fun createDeck(name: String, description: String, onCreated: (Long) -> Unit = {}): Job = viewModelScope.launch {
        if (name.isBlank()) return@launch
        val id = dao.insertDeck(DeckEntity(name = name.trim(), description = description.trim(), createdAt = clock.now()))
        onCreated(id)
    }

    fun renameDeck(deck: DeckEntity, name: String, description: String): Job = viewModelScope.launch {
        if (name.isBlank()) return@launch
        dao.updateDeck(deck.copy(name = name.trim(), description = description.trim()))
    }

    fun deleteDeck(deckId: Long): Job = viewModelScope.launch { dao.deleteDeck(deckId) }
}
