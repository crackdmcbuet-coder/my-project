package com.alquranicruqyahhealing.poralekha.feature.flashcards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.feature.flashcards.data.FlashcardDao
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DeckUiState(
    val loading: Boolean = true,
    val error: String? = null,
    /** Null once loaded means the deck does not exist (any more). */
    val deck: DeckEntity? = null,
    val cards: List<CardEntity> = emptyList(),
    /** [cards] narrowed by [query]. */
    val visibleCards: List<CardEntity> = emptyList(),
    val stats: DeckStats = DeckStats(),
    val query: String = "",
    val now: Long = 0L,
)

class DeckViewModel(
    private val deckId: Long,
    private val dao: FlashcardDao,
    private val clock: Clock,
) : ViewModel() {
    private val query = MutableStateFlow("")

    val state: StateFlow<DeckUiState> =
        combine(dao.observeDeck(deckId), dao.observeCards(deckId), query, clock.ticks()) { deck, cards, q, now ->
            DeckUiState(
                loading = false,
                deck = deck,
                cards = cards,
                visibleCards = filterCards(cards, q),
                stats = DeckStats.of(cards, now),
                query = q,
                now = now,
            )
        }
            .catch { emit(DeckUiState(loading = false, error = "ডেকটা খোলা গেল না।")) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DeckUiState())

    fun setQuery(text: String) {
        query.value = text
    }

    /** New cards are due at once. */
    fun addCard(front: String, back: String): Job = viewModelScope.launch {
        if (front.isBlank() || back.isBlank()) return@launch
        val now = clock.now()
        dao.insertCard(CardEntity(deckId = deckId, front = front.trim(), back = back.trim(), createdAt = now, dueAt = now))
    }

    /** Changes the text only; the review schedule of the card is kept. */
    fun editCard(card: CardEntity, front: String, back: String): Job = viewModelScope.launch {
        if (front.isBlank() || back.isBlank()) return@launch
        val latest = dao.getCard(card.id) ?: return@launch
        dao.updateCard(latest.copy(front = front.trim(), back = back.trim()))
    }

    fun deleteCard(card: CardEntity): Job = viewModelScope.launch { dao.deleteCard(card.id) }

    /** Puts a deleted card back exactly as it was (undo). */
    fun restoreCard(card: CardEntity): Job = viewModelScope.launch {
        if (dao.getDeck(card.deckId) != null) dao.upsertAllCards(listOf(card))
    }

    /** What pasting [text] into this deck would add; repeats of existing questions are skipped. */
    fun previewImport(text: String): BulkParseResult =
        BulkCardParser.parse(text, state.value.cards.map { it.front })

    /** Imports the pasted cards; [onDone] gets how many were added. */
    fun importCards(text: String, onDone: (Int) -> Unit = {}): Job = viewModelScope.launch {
        val parsed = BulkCardParser.parse(text, dao.cardFronts(deckId)).cards
        if (parsed.isEmpty() || dao.getDeck(deckId) == null) {
            onDone(0)
            return@launch
        }
        val now = clock.now()
        // Same createdAt for all: the list orders by (createdAt, id), which keeps the pasted order.
        dao.insertCards(
            parsed.map { card ->
                CardEntity(
                    deckId = deckId,
                    front = card.front.take(MAX_CARD_TEXT),
                    back = card.back.take(MAX_CARD_TEXT),
                    createdAt = now,
                    dueAt = now,
                )
            },
        )
        onDone(parsed.size)
    }

    fun renameDeck(name: String, description: String): Job = viewModelScope.launch {
        if (name.isBlank()) return@launch
        val deck = dao.getDeck(deckId) ?: return@launch
        dao.updateDeck(deck.copy(name = name.trim(), description = description.trim()))
    }

    fun deleteDeck(onDeleted: () -> Unit = {}): Job = viewModelScope.launch {
        dao.deleteDeck(deckId)
        onDeleted()
    }
}
