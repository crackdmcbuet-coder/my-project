package com.alquranicruqyahhealing.poralekha.feature.library

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.test.core.app.ApplicationProvider
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepositoryImpl
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.AppDatabase
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogCodec
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRefresher
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.catalog.RawCatalog
import com.alquranicruqyahhealing.poralekha.core.catalog.RawPage
import com.alquranicruqyahhealing.poralekha.core.catalog.RawSection
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.db.DownloadStatus
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.offline.DownloadInfo
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineManager
import com.alquranicruqyahhealing.poralekha.core.offline.OfflineResource
import com.alquranicruqyahhealing.poralekha.core.util.Clock
import java.io.File
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

/** Shared fixtures of the library and home tests. */
object TestSupport {
    private val bundledFile = File("src/main/assets/catalog.json")

    /** The catalog shipped in the APK: 32 sections, 560 pages. */
    val bundled: Catalog by lazy { CatalogCodec.decode(bundledFile.readText(Charsets.UTF_8)) }

    fun fixture(name: String): String =
        checkNotNull(TestSupport::class.java.getResource("/fixtures/$name")) { "Missing fixture $name" }.readText(Charsets.UTF_8)

    fun repository(scope: CoroutineScope, dir: File, clock: Clock, io: CoroutineDispatcher): CatalogRepository =
        CatalogRepository(
            bundled = { bundledFile.inputStream() },
            refreshedFile = File(dir, "catalog-refreshed.json"),
            bundledTimestamp = 1_000L,
            scope = scope,
            io = io,
            clock = clock,
        )

    /** A small hand-made catalog: two sections, mixed kinds and types. */
    fun small(extra: List<RawPage> = emptyList()): Catalog = CatalogCodec.build(
        RawCatalog(
            source = SiteUrls.SITE_URL,
            sections = listOf(
                RawSection(
                    "🌍", "সাধারণ জ্ঞান", "৪টি পেজ · ২ MB",
                    listOf(
                        RawPage("gk/GK-OneLine.html", "ওয়ান-লাইন", "সাধারণ জ্ঞান ওয়ান-লাইন", "বাংলাদেশ ও বিশ্ব", "৮০০ KB"),
                        RawPage("gk/gk-model-test-01.html", "ফুল মডেল টেস্ট", "জিকে মডেল টেস্ট ১", "২৫ প্রশ্ন", "৯০ KB"),
                        RawPage("gk/gk-model-test-02.html", "ফুল মডেল টেস্ট", "জিকে মডেল টেস্ট ২", "২৫ প্রশ্ন", "৯১ KB"),
                        RawPage("gk/Medical-GK-Master.pdf", "রেফারেন্স", "মেডিকেল জিকে মাস্টার", "PDF বই", "৫.২ MB"),
                    ) + extra,
                ),
                RawSection(
                    "🧬", "জীববিজ্ঞান", "",
                    listOf(
                        RawPage("biology/Biology-OneLine.html", "ওয়ান-লাইন", "জীববিজ্ঞান ওয়ান-লাইন", "কোষ থেকে বাস্তুতন্ত্র", "১.৩ MB"),
                        RawPage("biology/Biology-Flashcards.html", "ফ্ল্যাশকার্ড", "জীববিজ্ঞান ফ্ল্যাশকার্ড", "", "৩০০ KB"),
                    ),
                ),
            ),
        ),
    )
}

/** An [OfflineManager] whose downloads the test sets directly. */
class FakeOfflineManager : OfflineManager {
    val downloads = MutableStateFlow<List<DownloadInfo>>(emptyList())

    fun put(url: String, status: DownloadStatus) = downloads.update { list ->
        list.filterNot { it.url == url } + DownloadInfo(url, url, status, bytes = 10, fileCount = 1, updatedAt = 1)
    }

    override fun intercept(url: String): OfflineResource? = null
    override fun observe(url: String): Flow<DownloadInfo?> = downloads.map { list -> list.firstOrNull { it.url == url } }
    override fun observeAll(): Flow<List<DownloadInfo>> = downloads
    override suspend fun enqueue(url: String, title: String) = put(url, DownloadStatus.QUEUED)
    override suspend fun remove(url: String) = downloads.update { list -> list.filterNot { it.url == url } }
    override suspend fun removeAll() = downloads.update { emptyList() }
    override suspend fun totalBytes(): Long = downloads.value.sumOf { it.bytes }
}

/** A [CatalogRefresher] that saves whatever the test queued, like the real one does on success. */
class FakeRefresher(private val repository: CatalogRepository) : CatalogRefresher {
    var next: Result<Catalog> = Result.failure(IllegalStateException("nothing queued"))
    var calls = 0

    override suspend fun refresh(): Result<Catalog> {
        calls++
        return next.mapCatching { catalog ->
            repository.save(catalog)
            repository.catalog.value
        }
    }
}

/**
 * Real collaborators for ViewModel tests (Robolectric): an in-memory database behind the real
 * [StudyRepositoryImpl], a throw-away preferences file, the bundled catalog and a movable clock.
 * Everything that would use a background dispatcher runs on the test's scheduler.
 */
class LibraryTestEnv(scope: TestScope, dir: File) {
    val clock = TestClock()
    val dispatcher = StandardTestDispatcher(scope.testScheduler)
    val db: AppDatabase =
        AppDatabase.inMemory(
            ApplicationProvider.getApplicationContext<Context>(),
        )
    val catalogRepository: CatalogRepository = TestSupport.repository(scope.backgroundScope, dir, clock, dispatcher)
    val study: StudyRepository =
        StudyRepositoryImpl(db, clock, pageInfo = { catalogRepository.pageByUrl(it) })
    val offline = FakeOfflineManager()
    val store: DataStore<Preferences> =
        PreferenceDataStoreFactory.create(scope = scope.backgroundScope) {
            File(dir, "settings.preferences_pb")
        }
    val settings = SettingsRepository(store)
    val refresher = FakeRefresher(catalogRepository)
    var online = true
    val updater = CatalogUpdater(refresher, catalogRepository, settings, clock, isOnline = { online })
    val actions = PageActions(study, offline, db.plannerDao(), clock)

    fun page(href: String) = checkNotNull(TestSupport.bundled.pageByHref(href)) { "No page $href" }

    /** The bundled catalog plus one more page in its first section. */
    fun catalogWithExtraPage(href: String = "class8-admission/new-test-99.html", name: String = "নতুন মডেল টেস্ট ৯৯"): Catalog {
        val raw = CatalogCodec.toRaw(TestSupport.bundled)
        val first = raw.sections.first()
        val grown = first.copy(pages = first.pages + RawPage(href, "ফুল মডেল টেস্ট", name, "নতুন যোগ হয়েছে", "৯০ KB"))
        return CatalogCodec.build(raw.copy(sections = listOf(grown) + raw.sections.drop(1)))
    }

    fun close() = db.close()
}
