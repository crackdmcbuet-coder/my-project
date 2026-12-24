package com.alquranicruqyahhealing.poralekha.feature.settings.backup

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.room.withTransaction
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

/**
 * Takes snapshots of the app data and puts them back. The data rows of a restore go in inside one
 * Room transaction, so a failure leaves the database exactly as it was; the settings follow in a
 * single DataStore edit after the transaction has committed.
 */
class BackupManager(
    private val database: AppDatabase,
    private val store: DataStore<Preferences>,
    private val clock: Clock,
    private val appVersion: String,
) {
    /** Everything that belongs in a backup, read in one transaction. */
    suspend fun snapshot(): Backup {
        val settings = BackupSettings.export(store.data.first())
        return database.withTransaction {
            Backup(
                createdAt = clock.now(),
                appVersion = appVersion,
                settings = settings,
                bookmarks = database.bookmarkDao().getAll(),
                pageStates = database.pageStateDao().getAll(),
                studySessions = database.studySessionDao().getAll(),
                examAttempts = database.examAttemptDao().getAll(),
                notes = database.noteDao().getAll(),
                decks = database.flashcardDao().getAllDecks(),
                cards = database.flashcardDao().getAllCards(),
                plannerTasks = database.plannerDao().getAll(),
            )
        }
    }

    /** Writes a fresh backup to [out] (the caller closes it) and remembers when it was made. */
    suspend fun export(out: OutputStream): Backup = write(out).also { remember(it) }

    /** Writes a fresh backup to [out]; call [remember] once it has safely reached its place. */
    suspend fun write(out: OutputStream): Backup {
        val backup = snapshot()
        withContext(Dispatchers.IO) {
            BackupCodec.encode(backup, out)
            out.flush()
        }
        return backup
    }

    /** Notes when [backup] was made. The file is already good, so failing here is no failure of it. */
    suspend fun remember(backup: Backup) {
        try {
            store.edit { it[BackupSettings.LAST_BACKUP_AT] = backup.createdAt }
        } catch (_: IOException) {
            // Only the "last backup" line stays as it was.
        }
    }

    /** Reads and validates a backup file; never throws. The caller closes [input]. */
    suspend fun read(input: InputStream): BackupReadResult = withContext(Dispatchers.IO) { BackupCodec.decode(input) }

    /** What is on the device right now, in backup terms. */
    suspend fun localCounts(): BackupCounts = snapshot().counts

    suspend fun restore(backup: Backup, mode: RestoreMode): RestoreReport {
        val report = database.withTransaction {
            when (mode) {
                RestoreMode.REPLACE -> replace(backup)
                RestoreMode.MERGE -> merge(backup)
            }
        }
        var applied = 0
        store.edit { applied = BackupSettings.apply(it, backup.settings, mode) }
        return report.copy(settingsApplied = applied)
    }

    private suspend fun replace(backup: Backup): RestoreReport {
        database.bookmarkDao().deleteAll()
        database.pageStateDao().deleteAll()
        database.studySessionDao().deleteAll()
        database.examAttemptDao().deleteAll()
        database.noteDao().deleteAll()
        database.flashcardDao().deleteAll() // the cards go with their decks
        database.plannerDao().deleteAll()

        database.bookmarkDao().upsertAll(backup.bookmarks)
        database.pageStateDao().upsertAll(backup.pageStates)
        database.studySessionDao().upsertAll(backup.studySessions)
        database.examAttemptDao().upsertAll(backup.examAttempts)
        database.noteDao().upsertAll(backup.notes)
        database.flashcardDao().upsertAllDecks(backup.decks)
        database.flashcardDao().upsertAllCards(backup.cards)
        database.plannerDao().upsertAll(backup.plannerTasks)
        return RestoreReport(RestoreMode.REPLACE, added = backup.counts.copy(settings = 0))
    }

    /**
     * Adds the backup to what is already there. Rows are matched by what they are, not by their
     * database id (ids differ between devices), so importing the same file twice changes nothing.
     */
    private suspend fun merge(backup: Backup): RestoreReport {
        var updated = 0

        val bookmarkDao = database.bookmarkDao()
        val bookmarked = bookmarkDao.getAll().mapTo(HashSet()) { it.url }
        val newBookmarks = backup.bookmarks.filter { bookmarked.add(it.url) }
        bookmarkDao.upsertAll(newBookmarks)

        val pageDao = database.pageStateDao()
        val localPages = pageDao.getAll().associateBy { it.url }
        val changedPages = ArrayList<PageStateEntity>()
        var newPages = 0
        for (incoming in backup.pageStates) {
            val local = localPages[incoming.url]
            if (local == null) {
                changedPages += incoming
                newPages++
            } else {
                val merged = mergePageState(local, incoming)
                if (merged != local) {
                    changedPages += merged
                    updated++
                }
            }
        }
        pageDao.upsertAll(changedPages)

        val sessionDao = database.studySessionDao()
        val knownSessions = sessionDao.getAll().mapTo(HashSet()) { listOf(it.startedAt, it.seconds, it.source, it.url) }
        val newSessions = backup.studySessions
            .filter { knownSessions.add(listOf(it.startedAt, it.seconds, it.source, it.url)) }
            .map { it.copy(id = 0L) }
        sessionDao.upsertAll(newSessions)

        val examDao = database.examAttemptDao()
        val knownExams = examDao.getAll().mapTo(HashSet()) { listOf(it.url, it.takenAt, it.score, it.total) }
        val newExams = backup.examAttempts
            .filter { knownExams.add(listOf(it.url, it.takenAt, it.score, it.total)) }
            .map { it.copy(id = 0L) }
        examDao.upsertAll(newExams)

        val noteDao = database.noteDao()
        val localNotes = noteDao.getAll().associateByTo(HashMap()) { it.createdAt to it.pageUrl }
        var newNotes = 0
        for (incoming in backup.notes) {
            val key = incoming.createdAt to incoming.pageUrl
            val local = localNotes[key]
            if (local == null) {
                val id = noteDao.insert(incoming.copy(id = 0L))
                localNotes[key] = incoming.copy(id = id)
                newNotes++
            } else if (incoming.updatedAt > local.updatedAt) {
                noteDao.update(incoming.copy(id = local.id))
                localNotes[key] = incoming.copy(id = local.id)
                updated++
            }
        }

        // Decks first: cards are re-pointed from the backup's deck ids to the ids on this device.
        // Decks are only ever inserted here, never replaced: replacing a deck row would cascade
        // and delete its cards.
        val cardDao = database.flashcardDao()
        val localDecks = cardDao.getAllDecks().associateTo(HashMap()) { (it.name to it.createdAt) to it.id }
        val deckIdOnDevice = HashMap<Long, Long>()
        var newDecks = 0
        for (deck in backup.decks) {
            val key = deck.name to deck.createdAt
            val localId = localDecks[key] ?: cardDao.insertDeck(deck.copy(id = 0L)).also {
                localDecks[key] = it
                newDecks++
            }
            deckIdOnDevice[deck.id] = localId
        }
        val localCards = cardDao.getAllCards().associateByTo(HashMap()) { cardKey(it) }
        val newCards = ArrayList<CardEntity>()
        for (card in backup.cards) {
            val deckId = deckIdOnDevice[card.deckId] ?: continue
            val incoming = card.copy(deckId = deckId)
            val local = localCards[cardKey(incoming)]
            if (local == null) {
                val fresh = incoming.copy(id = 0L)
                newCards += fresh
                localCards[cardKey(fresh)] = fresh
            } else if ((incoming.lastReviewedAt ?: 0L) > (local.lastReviewedAt ?: 0L) && local.id != 0L) {
                cardDao.updateCard(incoming.copy(id = local.id))
                localCards[cardKey(incoming)] = incoming.copy(id = local.id)
                updated++
            }
        }
        cardDao.insertCards(newCards)

        val plannerDao = database.plannerDao()
        val taskMatches = matchTasks(plannerDao.getAll(), backup.plannerTasks)
        var newTasks = 0
        for ((incoming, local) in backup.plannerTasks.zip(taskMatches)) {
            if (local == null) {
                plannerDao.insert(incoming.copy(id = 0L))
                newTasks++
            } else if (incoming.done && !local.done) {
                plannerDao.setDone(local.id, true, incoming.doneAt)
                updated++
            }
        }

        return RestoreReport(
            mode = RestoreMode.MERGE,
            added = BackupCounts(
                bookmarks = newBookmarks.size,
                pages = newPages,
                sessions = newSessions.size,
                exams = newExams.size,
                notes = newNotes,
                decks = newDecks,
                cards = newCards.size,
                tasks = newTasks,
            ),
            updated = updated,
        )
    }

    private fun cardKey(card: CardEntity) = Triple(card.deckId, card.createdAt, card.front)

    companion object {
        /**
         * For each task of a backup the task on this device that is the same one, or null. A task
         * has no fixed identity: `createdAt` doubles as its position and changes when it is moved
         * or reordered, the title when it is renamed. So the surest signs are tried first, over
         * all tasks, and every local task is used at most once.
         */
        internal fun matchTasks(local: List<PlannerTaskEntity>, incoming: List<PlannerTaskEntity>): List<PlannerTaskEntity?> {
            val signs = listOf<(PlannerTaskEntity, PlannerTaskEntity) -> Boolean>(
                { mine, theirs -> mine.createdAt == theirs.createdAt && mine.title == theirs.title },
                { mine, theirs -> mine.createdAt == theirs.createdAt && mine.id == theirs.id }, // renamed
                { mine, theirs -> mine.id == theirs.id && sameTask(mine, theirs) }, // moved or reordered
                { mine, theirs -> mine.date >= theirs.date && sameTask(mine, theirs) }, // the same after an earlier restore
            )
            val free = local.toMutableList()
            val matches = arrayOfNulls<PlannerTaskEntity>(incoming.size)
            for (isSame in signs) {
                for ((index, theirs) in incoming.withIndex()) {
                    if (matches[index] != null) continue
                    val at = free.indexOfFirst { isSame(it, theirs) }
                    if (at >= 0) matches[index] = free.removeAt(at)
                }
            }
            return matches.toList()
        }

        /**
         * Same content, on the same day or on another one the task may have been moved to. A task
         * finished in the backup is not the open one of another day: "গণিত" done yesterday must not
         * tick off today's.
         */
        private fun sameTask(mine: PlannerTaskEntity, theirs: PlannerTaskEntity): Boolean =
            mine.title == theirs.title && mine.pageUrl == theirs.pageUrl &&
                (mine.date == theirs.date || !theirs.done || mine.done)

        /**
         * One page read on two devices: history and position follow whichever opened it last,
         * time and open count take the larger value (adding them would double on a re-import),
         * and a page finished on either device stays finished.
         */
        fun mergePageState(local: PageStateEntity, incoming: PageStateEntity): PageStateEntity {
            val (newer, older) = if (incoming.lastOpenedAt > local.lastOpenedAt) incoming to local else local to incoming
            val done = local.done || incoming.done
            return local.copy(
                title = newer.title.ifBlank { older.title },
                sectionTitle = newer.sectionTitle.ifBlank { older.sectionTitle },
                kind = newer.kind.ifBlank { older.kind },
                lastOpenedAt = newer.lastOpenedAt,
                openCount = maxOf(local.openCount, incoming.openCount),
                scrollPercent = newer.scrollPercent,
                totalSeconds = maxOf(local.totalSeconds, incoming.totalSeconds),
                done = done,
                doneAt = if (done) listOfNotNull(local.doneAt, incoming.doneAt).minOrNull() else null,
            )
        }
    }
}
