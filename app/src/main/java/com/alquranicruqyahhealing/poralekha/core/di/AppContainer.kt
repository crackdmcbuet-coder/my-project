package com.alquranicruqyahhealing.poralekha.core.di

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.alquranicruqyahhealing.poralekha.PoralekhaApp
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogParser
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRefresher
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepositoryImpl
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.net.WebViewIdentity
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import com.alquranicruqyahhealing.poralekha.core.util.DeviceClock
import com.alquranicruqyahhealing.poralekha.feature.library.CatalogRefresherImpl
import com.alquranicruqyahhealing.poralekha.feature.offline.OfflineManagerImpl
import com.alquranicruqyahhealing.poralekha.feature.planner.ReminderScheduler
import java.io.File
import java.util.UUID
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import okhttp3.OkHttpClient

/**
 * Manual dependency injection: one instance per process, owned by [PoralekhaApp]. Everything is
 * a lazy singleton. Screens read it with `LocalAppContainer.current` (or build their ViewModel
 * with [appViewModel]); receivers and workers use `context.appContainer`.
 *
 * @param testMode for Robolectric tests: an in-memory database and a throw-away settings file,
 * so several containers can live in one test process
 */
class AppContainer(context: Context, private val testMode: Boolean = false) {
    val appContext: Context = context.applicationContext

    /** Lives as long as the process; for work that must outlive a screen. */
    val appScope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    val clock: Clock = DeviceClock

    val database: AppDatabase by lazy {
        if (testMode) AppDatabase.inMemory(appContext) else AppDatabase.create(appContext)
    }

    val settingsStore: DataStore<Preferences> by lazy {
        PreferenceDataStoreFactory.create(
            // An unreadable file (disk full or power lost mid-write) would otherwise fail every
            // later read and write for good: start again from the defaults.
            corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
            scope = CoroutineScope(SupervisorJob() + Dispatchers.IO),
            produceFile = {
                if (testMode) File(appContext.cacheDir, "settings-${UUID.randomUUID()}.preferences_pb")
                else appContext.preferencesDataStoreFile(SettingsRepository.FILE_NAME)
            },
        )
    }

    val settings: SettingsRepository by lazy { SettingsRepository(settingsStore) }

    val httpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(45, TimeUnit.SECONDS)
            .callTimeout(5, TimeUnit.MINUTES)
            .build()
    }

    /** Use this for every native fetch of a site URL (cookies, user agent, checkpoint detection). */
    val siteHttp: SiteHttp by lazy { SiteHttp(httpClient, WebViewIdentity(appContext)) }

    val catalogParser: CatalogParser by lazy { CatalogParser() }

    val catalogRepository: CatalogRepository by lazy {
        CatalogRepository(
            bundled = { appContext.assets.open(CatalogRepository.BUNDLED_ASSET) },
            refreshedFile = File(appContext.filesDir, CatalogRepository.REFRESHED_FILE),
            bundledTimestamp = runCatching {
                appContext.packageManager.getPackageInfo(appContext.packageName, 0).lastUpdateTime
            }.getOrDefault(0L),
            scope = appScope,
            clock = clock,
        )
    }

    val catalogRefresher: CatalogRefresher by lazy {
        CatalogRefresherImpl(appContext, catalogParser, catalogRepository, siteHttp, settings, clock)
    }

    val studyRepository: StudyRepository by lazy {
        StudyRepositoryImpl(database, clock, pageInfo = { url -> catalogRepository.pageByUrl(url) })
    }

    val offlineManager: OfflineManager by lazy {
        OfflineManagerImpl(appContext, database, httpClient, siteHttp, settings, appScope, clock)
    }

    val reminderScheduler: ReminderScheduler by lazy { ReminderScheduler(appContext, settings, clock) }
}

val LocalAppContainer = staticCompositionLocalOf<AppContainer> {
    error("LocalAppContainer is not provided")
}

/** The process-wide container, for receivers, workers and other non-Compose code. */
val Context.appContainer: AppContainer
    get() = (applicationContext as PoralekhaApp).container

/**
 * Builds (or returns the existing) ViewModel of the current navigation entry from the container:
 *
 * `val vm = appViewModel { c -> NotesViewModel(c.database.noteDao(), c.clock) }`
 *
 * Pass a [key] when one screen needs different ViewModels for different arguments.
 */
@Composable
inline fun <reified VM : ViewModel> appViewModel(
    key: String? = null,
    crossinline create: (AppContainer) -> VM,
): VM {
    val container = LocalAppContainer.current
    return viewModel(key = key, factory = viewModelFactory { initializer { create(container) } })
}
