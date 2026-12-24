package com.alquranicruqyahhealing.poralekha.feature.settings

import android.webkit.WebStorage
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.room.withTransaction
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.di.AppContainer
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext

/**
 * "Reset all data": downloads, every table, what the site pages stored in the WebView, and the
 * settings. Clearing the settings also clears `onboardingDone`, so the app starts over with the
 * welcome screens. The settings go last: once they are gone the activity leaves this screen.
 */
class AppDataReset(
    private val database: AppDatabase,
    private val store: DataStore<Preferences>,
    private val offlineManager: OfflineManager,
    /** Site pages keep answers and progress in localStorage; this wipes it. Runs on the main thread. */
    private val clearWebStorage: () -> Unit = { WebStorage.getInstance().deleteAllData() },
) {
    suspend fun wipe() {
        try {
            offlineManager.removeAll()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            // Keep going: everything else must still be wiped.
        }
        database.withTransaction {
            database.bookmarkDao().deleteAll()
            database.pageStateDao().deleteAll()
            database.studySessionDao().deleteAll()
            database.examAttemptDao().deleteAll()
            database.noteDao().deleteAll()
            database.flashcardDao().deleteAll()
            database.plannerDao().deleteAll()
        }
        // A device without a WebView provider has nothing to clear.
        withContext(Dispatchers.Main) { runCatching(clearWebStorage) }
        store.edit { it.clear() }
    }
}

/**
 * Runs the reset on the application scope, so it finishes even though clearing the settings takes
 * the screen that started it off the display, then cancels the reminder that no longer applies.
 */
suspend fun AppContainer.resetAllData() {
    val reset = AppDataReset(database, settingsStore, offlineManager)
    appScope.async {
        reset.wipe()
        reminderScheduler.schedule()
    }.await()
}
