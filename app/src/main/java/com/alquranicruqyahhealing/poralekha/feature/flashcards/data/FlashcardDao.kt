package com.alquranicruqyahhealing.poralekha.feature.flashcards.data

import androidx.room.Dao
import androidx.room.Embedded
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import kotlinx.coroutines.flow.Flow

data class DeckWithCounts(
    @Embedded val deck: DeckEntity,
    val cardCount: Int,
    val dueCount: Int,
)

/** Owned by the flashcards feature: add queries freely, but keep the existing ones (others use them). */
@Dao
interface FlashcardDao {
    @Query("SELECT * FROM decks ORDER BY createdAt DESC")
    fun observeDecks(): Flow<List<DeckEntity>>

    /** Decks with their card totals and how many cards are due at [now] (epoch millis). */
    @Query(
        "SELECT d.*, " +
            "(SELECT COUNT(*) FROM cards c WHERE c.deckId = d.id) AS cardCount, " +
            "(SELECT COUNT(*) FROM cards c WHERE c.deckId = d.id AND c.dueAt <= :now) AS dueCount " +
            "FROM decks d ORDER BY d.createdAt DESC",
    )
    fun observeDecksWithCounts(now: Long): Flow<List<DeckWithCounts>>

    @Query("SELECT * FROM decks WHERE id = :id")
    fun observeDeck(id: Long): Flow<DeckEntity?>

    @Query("SELECT * FROM decks WHERE id = :id")
    suspend fun getDeck(id: Long): DeckEntity?

    @Insert
    suspend fun insertDeck(deck: DeckEntity): Long

    @Update
    suspend fun updateDeck(deck: DeckEntity): Int

    /** Deletes the deck and, by cascade, its cards. */
    @Query("DELETE FROM decks WHERE id = :id")
    suspend fun deleteDeck(id: Long): Int

    @Query("SELECT * FROM cards WHERE deckId = :deckId ORDER BY createdAt, id")
    fun observeCards(deckId: Long): Flow<List<CardEntity>>

    /** Number of cards due at [now] across all decks. */
    @Query("SELECT COUNT(*) FROM cards WHERE dueAt <= :now")
    fun observeDueCount(now: Long): Flow<Int>

    @Query("SELECT COUNT(*) FROM cards WHERE dueAt <= :now")
    suspend fun dueCount(now: Long): Int

    @Query("SELECT * FROM cards WHERE dueAt <= :now ORDER BY dueAt LIMIT :limit")
    suspend fun dueCards(now: Long, limit: Int): List<CardEntity>

    @Query("SELECT * FROM cards WHERE deckId = :deckId AND dueAt <= :now ORDER BY dueAt LIMIT :limit")
    suspend fun dueCardsForDeck(deckId: Long, now: Long, limit: Int): List<CardEntity>

    @Query("SELECT * FROM cards WHERE id = :id")
    suspend fun getCard(id: Long): CardEntity?

    @Insert
    suspend fun insertCard(card: CardEntity): Long

    @Insert
    suspend fun insertCards(cards: List<CardEntity>): List<Long>

    @Update
    suspend fun updateCard(card: CardEntity): Int

    @Query("DELETE FROM cards WHERE id = :id")
    suspend fun deleteCard(id: Long): Int

    @Query("SELECT * FROM decks")
    suspend fun getAllDecks(): List<DeckEntity>

    @Query("SELECT * FROM cards")
    suspend fun getAllCards(): List<CardEntity>

    /** Restore decks before cards (foreign key). */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllDecks(items: List<DeckEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllCards(items: List<CardEntity>)

    /** Removes every deck and, by cascade, every card. */
    @Query("DELETE FROM decks")
    suspend fun deleteAll()

    // ---- added by the flashcards feature ----

    /** Number of cards of one deck that are due at [now]. */
    @Query("SELECT COUNT(*) FROM cards WHERE deckId = :deckId AND dueAt <= :now")
    fun observeDueCountForDeck(deckId: Long, now: Long): Flow<Int>

    @Query("SELECT COUNT(*) FROM cards WHERE deckId = :deckId AND dueAt <= :now")
    suspend fun dueCountForDeck(deckId: Long, now: Long): Int

    /** All cards in every deck. */
    @Query("SELECT COUNT(*) FROM cards")
    fun observeCardCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM cards WHERE deckId = :deckId")
    suspend fun cardCount(deckId: Long): Int

    /** When the next card that is not yet due at [now] becomes due; null when there is none. */
    @Query("SELECT MIN(dueAt) FROM cards WHERE dueAt > :now")
    suspend fun nextDueAt(now: Long): Long?

    @Query("SELECT MIN(dueAt) FROM cards WHERE deckId = :deckId AND dueAt > :now")
    suspend fun nextDueAtForDeck(deckId: Long, now: Long): Long?

    /** The questions already in a deck (bulk import skips repeats). */
    @Query("SELECT front FROM cards WHERE deckId = :deckId")
    suspend fun cardFronts(deckId: Long): List<String>

    @Query("SELECT * FROM decks WHERE name = :name COLLATE NOCASE ORDER BY createdAt LIMIT 1")
    suspend fun findDeckByName(name: String): DeckEntity?

    @Query("DELETE FROM cards WHERE id IN (:ids)")
    suspend fun deleteCards(ids: List<Long>): Int
}
