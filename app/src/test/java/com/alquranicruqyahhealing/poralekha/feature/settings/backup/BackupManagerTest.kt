package com.alquranicruqyahhealing.poralekha.feature.settings.backup

import android.content.Context
import android.database.sqlite.SQLiteConstraintException
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository.Keys
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySessionEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupSamples.BIO
import com.alquranicruqyahhealing.poralekha.feature.settings.backup.BackupSamples.SITE
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** Export and restore against a real (in-memory) Room database and a real DataStore. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
class BackupManagerTest {
    @get:Rule
    val tmp = TemporaryFolder()

    private val scope = TestScope(UnconfinedTestDispatcher())
    private val context = ApplicationProvider.getApplicationContext<Context>()
    private val clock = TestClock()
    private val sample = BackupSamples.full
    private val databases = ArrayList<AppDatabase>()

    /** One "phone": its own database and settings file. */
    private inner class Device(name: String) {
        val db: AppDatabase = AppDatabase.inMemory(context).also { databases += it }
        val store: DataStore<Preferences> =
            PreferenceDataStoreFactory.create(scope = scope.backgroundScope) { tmp.root.resolve("$name.preferences_pb") }
        val settings = SettingsRepository(store)
        val manager = BackupManager(db, store, clock, appVersion = "1.0.0")

        suspend fun fill(backup: Backup) {
            db.bookmarkDao().upsertAll(backup.bookmarks)
            db.pageStateDao().upsertAll(backup.pageStates)
            db.studySessionDao().upsertAll(backup.studySessions)
            db.examAttemptDao().upsertAll(backup.examAttempts)
            db.noteDao().upsertAll(backup.notes)
            db.flashcardDao().upsertAllDecks(backup.decks)
            db.flashcardDao().upsertAllCards(backup.cards)
            db.plannerDao().upsertAll(backup.plannerTasks)
        }

        /** The data rows as a backup with everything else blanked, for comparing devices. */
        suspend fun rows(): Backup = manager.snapshot().copy(createdAt = 0, appVersion = "", settings = emptyMap()).sorted()
    }

    private fun Backup.sorted() = copy(
        bookmarks = bookmarks.sortedBy { it.url },
        pageStates = pageStates.sortedBy { it.url },
        studySessions = studySessions.sortedBy { it.id },
        examAttempts = examAttempts.sortedBy { it.id },
        notes = notes.sortedBy { it.id },
        decks = decks.sortedBy { it.id },
        cards = cards.sortedBy { it.id },
        plannerTasks = plannerTasks.sortedBy { it.id },
    )

    private val sampleRows = sample.copy(createdAt = 0, appVersion = "", settings = emptyMap()).sorted()

    private lateinit var old: Device
    private lateinit var new: Device

    @Before
    fun setUp() {
        old = Device("old")
        new = Device("new")
    }

    @After
    fun tearDown() = databases.forEach { it.close() }

    private suspend fun Device.exportBytes(): ByteArray = ByteArrayOutputStream().also { manager.export(it) }.toByteArray()

    private suspend fun Device.read(bytes: ByteArray): Backup =
        (manager.read(ByteArrayInputStream(bytes)) as BackupReadResult.Ok).also { assertEquals(0, it.skippedRows) }.backup

    @Test
    fun `everything exported from one phone arrives on another`() = scope.runTest {
        old.fill(sample)
        old.settings.setThemeMode(ThemeMode.DARK)
        old.settings.setUserName("সাবিত")
        old.settings.setExamName("মেডিকেল ভর্তি পরীক্ষা")
        old.settings.setExamDate(20_900L)
        old.settings.setDailyGoalMinutes(90)
        old.settings.setReminderEnabled(true)
        old.settings.setReminderTime(6, 30)
        old.settings.setTimerFocusMinutes(50)
        old.settings.setOnboardingDone(true)
        old.settings.setLastCatalogRefreshAt(777L)
        old.settings.set(intPreferencesKey("flashcards.new_per_day"), 15)
        // Downloaded pages are not part of a backup.
        old.db.downloadDao().upsert(DownloadEntity(url = BIO, title = "জীব", status = DownloadStatus.DONE, bytes = 9, createdAt = 1, updatedAt = 1))

        val bytes = old.exportBytes()
        val backup = new.read(bytes)
        assertEquals(clock.now(), backup.createdAt)
        assertEquals("1.0.0", backup.appVersion)
        assertEquals(sample.counts.copy(settings = backup.settings.size), backup.counts)

        val report = new.manager.restore(backup, RestoreMode.REPLACE)

        assertEquals(sampleRows, new.rows())
        assertEquals(old.rows(), new.rows())
        assertEquals(RestoreMode.REPLACE, report.mode)
        assertEquals(17, report.added.rows)
        assertTrue(new.db.downloadDao().getAll().isEmpty())

        val restored = new.settings.current()
        assertEquals(
            AppSettings(
                themeMode = ThemeMode.DARK,
                userName = "সাবিত",
                examName = "মেডিকেল ভর্তি পরীক্ষা",
                examDate = 20_900L,
                dailyGoalMinutes = 90,
                reminderEnabled = true,
                reminderHour = 6,
                reminderMinute = 30,
                timerFocusMinutes = 50,
                // Device-only: the new phone has not been through onboarding or a catalog refresh.
                onboardingDone = false,
                lastCatalogRefreshAt = 0L,
            ),
            restored,
        )
        assertEquals(15, new.settings.value(intPreferencesKey("flashcards.new_per_day"), 0).first())
        assertEquals(report.settingsApplied, backup.settings.size)
        assertEquals(clock.now(), old.settings.valueOrNull(BackupSettings.LAST_BACKUP_AT).first())
        assertNull(new.settings.valueOrNull(BackupSettings.LAST_BACKUP_AT).first())
    }

    @Test
    fun `flashcard scheduling and exam marks keep their exact values`() = scope.runTest {
        old.fill(sample)
        new.manager.restore(new.read(old.exportBytes()), RestoreMode.REPLACE)

        val card = new.db.flashcardDao().getCard(1)!!
        assertEquals(sample.cards[0], card)
        assertEquals(2.6, card.easeFactor, 0.0)
        assertEquals(71.25, new.db.examAttemptDao().get(1)!!.score, 0.0)
        assertEquals("মাইটোসিস: ৪ ধাপ\n\"প্রোফেজ\" আগে", new.db.noteDao().get(1)!!.body)
        // New rows continue after the restored ids instead of colliding with them.
        val next = new.db.noteDao().insert(NoteEntity(title = "নতুন", body = "", createdAt = 1, updatedAt = 1))
        assertEquals(3L, next)
    }

    @Test
    fun `replace removes what was on the device`() = scope.runTest {
        new.db.bookmarkDao().upsert(BookmarkEntity(url = SITE + "gk/GK-OneLine.html", title = "সাধারণ জ্ঞান", createdAt = 1))
        val deck = new.db.flashcardDao().insertDeck(DeckEntity(name = "পুরোনো ডেক", createdAt = 1))
        new.db.flashcardDao().insertCard(CardEntity(deckId = deck, front = "ক", back = "খ", createdAt = 1, dueAt = 1))
        new.db.plannerDao().insert(PlannerTaskEntity(title = "পুরোনো কাজ", date = "2026-01-01", createdAt = 1))
        new.settings.setKeepScreenOn(true)
        new.settings.setOnboardingDone(true)

        new.manager.restore(sample, RestoreMode.REPLACE)

        assertEquals(sampleRows, new.rows())
        val settings = new.settings.current()
        assertEquals(false, settings.keepScreenOn)
        assertEquals(true, settings.onboardingDone)
        assertEquals(ThemeMode.DARK, settings.themeMode)
    }

    @Test
    fun `merge keeps the device data and adds the backup with fresh ids`() = scope.runTest {
        // The new phone already has rows whose ids collide with the backup's.
        val localDeck = new.db.flashcardDao().insertDeck(DeckEntity(name = "পদার্থবিজ্ঞান", createdAt = 5_000))
        new.db.flashcardDao().insertCard(CardEntity(deckId = localDeck, front = "বলের একক?", back = "নিউটন", createdAt = 5_001, dueAt = 5_001))
        new.db.noteDao().insert(NoteEntity(title = "এই ফোনের নোট", body = "থাকবে", createdAt = 6_000, updatedAt = 6_000))
        new.db.studySessionDao().insert(StudySessionEntity(date = "2026-12-20", startedAt = 7_000, seconds = 120, source = StudySource.PRACTICE))
        new.db.bookmarkDao().upsert(BookmarkEntity(url = BIO, title = "এই ফোনে রাখা নাম", createdAt = 8_000))
        new.settings.setUserName("রাফি")

        val report = new.manager.restore(sample, RestoreMode.MERGE)

        assertEquals(
            BackupCounts(bookmarks = 1, pages = 2, sessions = 3, exams = 1, notes = 2, decks = 2, cards = 3, tasks = 2),
            report.added,
        )
        assertEquals(0, report.updated)

        assertEquals(listOf("এই ফোনে রাখা নাম", "ফুল মডেল টেস্ট ১"), new.db.bookmarkDao().getAll().sortedBy { it.url }.map { it.title })
        assertEquals(setOf("এই ফোনের নোট", "কোষ বিভাজন", "সূত্র"), new.db.noteDao().getAll().map { it.title }.toSet())
        assertEquals(4, new.db.studySessionDao().getAll().size)
        assertEquals(2_400L + 120, new.db.studySessionDao().getAll().sumOf { it.seconds.toLong() })

        // Cards followed their decks to the ids the decks got on this phone.
        val decks = new.db.flashcardDao().getAllDecks().associateBy { it.name }
        assertEquals(setOf("পদার্থবিজ্ঞান", "জীববিজ্ঞান", "রসায়ন"), decks.keys)
        val cardsByDeck = new.db.flashcardDao().getAllCards().groupBy { it.deckId }
        assertEquals(listOf("বলের একক?"), cardsByDeck.getValue(decks.getValue("পদার্থবিজ্ঞান").id).map { it.front })
        assertEquals(
            setOf("কোষের শক্তিঘর?", "DNA-র পূর্ণরূপ?"),
            cardsByDeck.getValue(decks.getValue("জীববিজ্ঞান").id).map { it.front }.toSet(),
        )
        assertEquals(listOf("পানির সংকেত?"), cardsByDeck.getValue(decks.getValue("রসায়ন").id).map { it.front })

        // Settings: the device's own stay, missing ones are filled in.
        assertEquals("রাফি", new.settings.current().userName)
        assertEquals(ThemeMode.DARK, new.settings.current().themeMode)
        assertEquals(90, new.settings.current().dailyGoalMinutes)
    }

    @Test
    fun `merging the same backup again changes nothing`() = scope.runTest {
        new.manager.restore(sample, RestoreMode.MERGE)
        val once = new.rows()

        val report = new.manager.restore(sample, RestoreMode.MERGE)

        assertEquals(once, new.rows())
        assertTrue(report.added.isEmpty)
        assertEquals(0, report.updated)
        assertEquals(0, report.settingsApplied)
        // And a round trip through its own export is just as stable.
        val again = new.manager.restore(new.read(new.exportBytes()), RestoreMode.MERGE)
        assertTrue(again.added.isEmpty)
        assertEquals(once, new.rows())
    }

    @Test
    fun `merge brings rows up to date without losing progress`() = scope.runTest {
        new.fill(
            Backup(
                pageStates = listOf(
                    // Opened here later and further, but finished on the old phone.
                    PageStateEntity(url = BackupSamples.TEST, title = "ফুল মডেল টেস্ট ১", lastOpenedAt = 20_000, openCount = 4, scrollPercent = 30, totalSeconds = 900),
                ),
                notes = listOf(sample.notes[0].copy(id = 7, body = "পুরোনো লেখা", updatedAt = 750)),
                decks = listOf(sample.decks[0].copy(id = 4)),
                cards = listOf(sample.cards[0].copy(id = 8, deckId = 4, repetitions = 0, lastReviewedAt = null, dueAt = 310)),
                plannerTasks = listOf(sample.plannerTasks[1].copy(id = 5, done = false, doneAt = null)),
            ),
        )

        val report = new.manager.restore(sample, RestoreMode.MERGE)

        assertEquals(4, report.updated)
        assertEquals("only রসায়ন is new", 1, report.added.decks)
        val page = new.db.pageStateDao().get(BackupSamples.TEST)!!
        assertEquals(20_000L, page.lastOpenedAt)
        assertEquals(30, page.scrollPercent)
        assertEquals(4, page.openCount)
        assertEquals(3_600L, page.totalSeconds)
        assertEquals(true, page.done)
        assertEquals(9_500L, page.doneAt)

        val note = new.db.noteDao().get(7)!!
        assertEquals(sample.notes[0].copy(id = 7), note)
        val card = new.db.flashcardDao().getCard(8)!!
        assertEquals(sample.cards[0].copy(id = 8, deckId = 4), card)
        val task = new.db.plannerDao().get(5)!!
        assertEquals(true, task.done)
        assertEquals(9_500L, task.doneAt)
    }

    @Test
    fun `an older backup does not overwrite newer work`() = scope.runTest {
        val newerNote = sample.notes[0].copy(id = 1, body = "আজকের সংশোধন", updatedAt = 99_000)
        val newerCard = sample.cards[0].copy(repetitions = 9, lastReviewedAt = 99_000, dueAt = 999_000)
        new.fill(Backup(notes = listOf(newerNote), decks = sample.decks, cards = listOf(newerCard)))

        val report = new.manager.restore(sample, RestoreMode.MERGE)

        assertEquals(0, report.updated)
        assertEquals(newerNote, new.db.noteDao().get(1))
        assertEquals(newerCard, new.db.flashcardDao().getCard(1))
    }

    @Test
    fun `a failed restore leaves the database untouched`() = scope.runTest {
        new.db.bookmarkDao().upsert(BookmarkEntity(url = BIO, title = "আগের বুকমার্ক", createdAt = 1))
        new.db.noteDao().insert(NoteEntity(title = "আগের নোট", body = "", createdAt = 1, updatedAt = 1))
        new.settings.setUserName("রাফি")
        val before = new.rows()
        // Not something the reader lets through: a card whose deck does not exist breaks the foreign key.
        val broken = sample.copy(cards = sample.cards + CardEntity(id = 50, deckId = 404, front = "?", back = "!", createdAt = 1, dueAt = 1))

        try {
            new.manager.restore(broken, RestoreMode.REPLACE)
            fail("the restore should have failed")
        } catch (e: SQLiteConstraintException) {
            // expected
        }

        assertEquals(before, new.rows())
        assertEquals("the settings are only touched after the data is in", "রাফি", new.settings.current().userName)
        assertEquals(ThemeMode.AUTO, new.settings.current().themeMode)
    }

    @Test
    fun `local counts describe the device`() = scope.runTest {
        assertTrue(new.manager.localCounts().isEmpty)
        new.fill(sample)
        new.store.edit { it[Keys.KEEP_SCREEN_ON] = true; it[booleanPreferencesKey("timer.sound")] = false }
        assertEquals(sample.counts.copy(settings = 2), new.manager.localCounts())
    }

    @Test
    fun `page states merge towards the most progress`() {
        val local = PageStateEntity(url = BIO, title = "", lastOpenedAt = 100, openCount = 5, scrollPercent = 80, totalSeconds = 50, done = true, doneAt = 400)
        val incoming = PageStateEntity(url = BIO, title = "জীব", sectionTitle = "জীববিজ্ঞান", lastOpenedAt = 300, openCount = 2, scrollPercent = 20, totalSeconds = 70, done = true, doneAt = 350)
        val merged = BackupManager.mergePageState(local, incoming)
        assertEquals(
            PageStateEntity(url = BIO, title = "জীব", sectionTitle = "জীববিজ্ঞান", lastOpenedAt = 300, openCount = 5, scrollPercent = 20, totalSeconds = 70, done = true, doneAt = 350),
            merged,
        )
        assertEquals("merging is stable", merged, BackupManager.mergePageState(merged, incoming))
        // A page never opened anywhere keeps a blank history but stays done.
        val untouched = PageStateEntity(url = BIO, title = "জীব")
        assertEquals(untouched.copy(done = true, doneAt = 9), BackupManager.mergePageState(untouched, untouched.copy(done = true, doneAt = 9)))
    }

    private fun task(id: Long, title: String, date: String, createdAt: Long, done: Boolean = false) =
        PlannerTaskEntity(id = id, title = title, date = date, createdAt = createdAt, done = done, doneAt = if (done) createdAt else null)

    @Test
    fun `tasks renamed, moved or reordered since the backup are recognised`() {
        val backup = listOf(task(1, "ক", "2026-12-20", 10), task(2, "খ", "2026-12-20", 20), task(3, "গ", "2026-12-20", 30), task(4, "ঘ", "2026-12-20", 40))
        val local = listOf(
            task(1, "ক", "2026-12-20", 20), // swapped with the next one
            task(2, "খ", "2026-12-20", 10),
            task(3, "গ", "2026-12-24", 99), // carried over
            task(4, "ঘ (নতুন)", "2026-12-20", 40), // renamed
        )
        assertEquals(listOf(1L, 2L, 3L, 4L), BackupManager.matchTasks(local, backup).map { it?.id })
    }

    @Test
    fun `a repeated task is not mistaken for the one of another day`() {
        val local = listOf(task(9, "গণিত", "2026-12-24", 90))
        val finished = task(1, "গণিত", "2026-12-23", 10, done = true)
        assertEquals(listOf(null), BackupManager.matchTasks(local, listOf(finished)))
        val twice = listOf(task(1, "গণিত", "2026-12-24", 10), task(2, "গণিত", "2026-12-24", 20))
        assertEquals("each task here matches once", 1, BackupManager.matchTasks(local, twice).count { it != null })
    }

    @Test
    fun `merging after a task was moved adds no second copy`() = scope.runTest {
        old.db.plannerDao().upsertAll(listOf(task(1, "ক", "2026-12-20", 10)))
        val backup = old.read(old.exportBytes())
        old.db.plannerDao().upsertAll(listOf(task(1, "ক", "2026-12-24", 99)))
        old.manager.restore(backup, RestoreMode.MERGE)
        assertEquals(listOf("2026-12-24"), old.db.plannerDao().getAll().map { it.date })
    }
}
