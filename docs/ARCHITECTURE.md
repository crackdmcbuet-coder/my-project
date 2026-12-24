# পড়ালেখা — architecture and contracts

Native Android app (Kotlin, Compose Material 3) for https://poralekha.alquranicruqyahhealing.com/.
Every page of the site opens inside the app; native study tools sit around it.
Single activity, five bottom tabs: হোম, পড়ো, অনুশীলন, টুলস, প্রগ্রেস.

Root package: `com.alquranicruqyahhealing.poralekha` (below written as `…`).
Sources: `app/src/main/java/com/alquranicruqyahhealing/poralekha/`, tests mirror it under `app/src/test/java/`.

## 1. Ownership rules

1. **`core/` is frozen.** So are `MainActivity`, `PoralekhaApp`, `AndroidManifest.xml`, all Gradle
   files and the shared `res/values*` files. A feature never edits them to become reachable:
   every route, container member, receiver, permission and channel it needs already exists.
2. **You own your feature package** `…/feature/<name>/` and its tests in
   `app/src/test/java/…/feature/<name>/`. Replace your stubs in place; add any files you like there.
3. **Entry-point names and signatures are the contract** (section 9). Do not rename or re-sign
   them, and keep the constructor parameter lists of `OfflineManagerImpl`, `CatalogRefresherImpl`
   and `ReminderScheduler` (AppContainer calls them).
4. **Feature-owned DAO files** (`feature/<name>/data/*Dao.kt`) may get new queries. Never rename,
   remove or change an existing query: other features call them. Entities and the database
   version (1) do not change.
5. **Resources:** write Bengali UI text inline in Kotlin (single-locale app); do not touch
   `strings.xml`. New resource files (drawables, xml) must be prefixed with the feature name,
   e.g. `res/drawable/timer_ring.xml`.
6. **Reach other features only through** `AppNavigator`, `AppContainer` and the core interfaces.
   Never import another feature's classes (the feature-owned DAOs via `container.database` are
   the one exception).
7. No new permissions, dependencies, analytics or secrets. Build only with `gbuild`.

## 2. Package map

| Package | Contents |
|---|---|
| `core/model` | `Catalog`, `CatalogSection`, `CatalogPage`, `ContentType`, `ContentClassifier`, `KindCount` |
| `core/catalog` | `SiteUrls`, `CatalogParser`, `CatalogCodec`, `CatalogSearch`, `CatalogRepository`, `CatalogRefresher` |
| `core/data` | `SettingsRepository` (+ `AppSettings`, `ThemeMode`), `StudyRepository` (+ `Impl`), `StreakCalculator`, `Streak` |
| `core/data/db` | `AppDatabase`, all entities (`Entities.kt`), core DAOs (`CoreDaos.kt`) |
| `core/net` | `SiteHttp` (native fetches of the site), `SiteBlockedException`, `SiteHttpException`, `SiteIdentity` |
| `core/offline` | `OfflineManager`, `OfflineResource`, `DownloadInfo` |
| `core/nav` | `Routes`, `TopLevelTab`, `AppNavigator`, `LocalAppNavigator`, `AppNavHost`, `AppShell` |
| `core/di` | `AppContainer`, `LocalAppContainer`, `Context.appContainer`, `appViewModel { }` |
| `core/notify` | `NotificationChannels`, `NotificationIds` |
| `core/ui/theme` | `PoralekhaTheme`, `BrandColors`, `ThemeMode.isDark()` |
| `core/ui/components` | `GradientTopBar`, `GradientHeader`, `SectionHeader`, `PageRow`, `PageCard`, `PageBadges`, `KindChip`, `SectionCard`, `StatTile`, `EmptyState`, `ErrorState`, `LoadingState`, `ScreenPlaceholder` |
| `core/util` | `Bn` (Bengali formatting), `Days` / `Clock` / `DeviceClock` (dates and time) |
| `feature/*` | one package per feature, see section 9 |

## 3. Things that will surprise you

- **No `java.time`.** minSdk is 24 and there is no desugaring. Dates are local *epoch days*
  (`Long`) or their `"yyyy-MM-dd"` key; use `Days` (`of`, `ymd`, `toKey`, `fromKey`, `dayOfWeek`
  0 = Sunday, `startMillis`) and `clock.today()` / `clock.todayKey()`. Timestamps are epoch
  millis from `clock.now()`. Never call `System.currentTimeMillis()` directly: take the `Clock`
  from the container so the code is testable. (`java.time` is fine inside unit tests.)
- **Status bar icons are always light.** Every screen must draw the brand gradient behind the
  status bar: use `GradientTopBar` (or `GradientHeader`) as the Scaffold `topBar`. The reader's
  fullscreen modes must keep a dark scrim there too.
- **The shell owns the bottom bar; each screen owns its Scaffold.** The bar shows only on the five
  tab routes. Screens receive the whole window minus the bar and handle the remaining insets
  themselves (a plain `Scaffold(topBar = { GradientTopBar(…) })` does it).
- **Vercel checkpoint.** The site sometimes answers any path with HTTP 403/429 and an
  interstitial titled "Vercel Security Checkpoint" that solves itself in a real WebView.
  - Reader: a main-frame 403 is not an error page. Let it run and show a small "যাচাই চলছে…" hint.
  - Native fetches: go through `container.siteHttp` only. It sends the WebView cookies and user
    agent and throws `SiteBlockedException` instead of returning the interstitial. Never store
    such a response. The fixture `fixtures/vercel-checkpoint.html` is the real interstitial.
  - At most 2 requests to the live site per agent, ever. Use the saved samples and MockWebServer.
- **No cloud sync in v1.** `/assets/study-sync.js` adds a "☁ লগইন" pill (`#ss-pill`, `#ss-box`) that
  signs in with Google, which Google blocks in a WebView. The reader hides it with injected CSS and
  the settings/about screens say honestly that sync is not available in the app.
- **The reader loads site URLs only.** `ReaderScreen` can be handed any URL (links inside pages,
  notes, planner tasks). Keep the WebView on `SiteUrls.isSiteUrl` URLs and send everything else to
  the system browser; JavaScript bridges must never be exposed to off-site content.
- **No exact alarms and no foreground services** (their permissions are not declared). Use
  `AlarmManager.setAndAllowWhileIdle` / `setWindow` or WorkManager.
- **`POST_NOTIFICATIONS`** is declared but must be requested at runtime (Android 13+) by the
  screen that turns a notification feature on.
- **App links are not verified** (the site has no `assetlinks.json`), so the https intent filter
  only makes the app an optional handler. Do not rely on it.
- **Bundled catalog sizes:** `span.size.heavy` marks pages of several MB; `CatalogPage.approxBytes`
  gives the number. Warn before downloading those on mobile data.
- **Tab switching restores a tab's own stack** (`openTab` saves/restores state); tapping the tab that
  is already open returns to its root, and so does `openTabRoot(tab)` from anywhere.

## 4. Catalog

```kotlin
enum class ContentType(val label: String) { READING, TEST, FLASHCARD, MINDMAP, DRILL, HUB, PDF, OTHER
    val isPractice: Boolean }                       // TEST, DRILL, FLASHCARD
data class CatalogPage(href, url, name, kind, desc, sizeLabel, sectionId, sectionTitle, type) {
    val id: String /* = href */; val isPractice: Boolean; val approxBytes: Long? }
data class CatalogSection(id, emoji, title, note, pages)
data class Catalog(source, sections, savedAt = 0) {
    val pages: List<CatalogPage>; val pageCount: Int; val isEmpty: Boolean
    val kinds: List<KindCount>                      // distinct kinds, most frequent first
    fun section(id): CatalogSection?; fun pageByHref(href): CatalogPage?; fun pageByUrl(url): CatalogPage? }
```

- `href` is relative to the site root and is the page id; `url` is absolute.
- A section's `id` is the top-level directory of its first page (`class8-admission`, `gk`, …).
- Bundled catalog: 32 sections, 560 pages → READING 347, TEST 167, DRILL 29, HUB 10, MINDMAP 4,
  FLASHCARD 2, PDF 1 (`gk/Medical-GK-Master.pdf`). Hubs link to sub-pages that are *not* in the
  catalog (941 pages exist in total); those open in the reader like any other site URL.
- `ContentClassifier.classify(kind, href, name)`: pure; kind first, then href, then name.

`CatalogRepository` (`container.catalogRepository`):

```kotlin
val catalog: StateFlow<Catalog>        // Catalog.EMPTY until loaded
val loaded: StateFlow<Boolean>         // false only during the initial load → show LoadingState
suspend fun awaitLoaded(): Catalog
suspend fun save(catalog: Catalog)     // persists a refreshed copy to filesDir and makes it current
fun pageByUrl(url): CatalogPage?; fun pageByHref(href): CatalogPage?; fun section(id): CatalogSection?
fun kinds(): List<KindCount>
fun search(query, kinds: Set<String> = ∅, types: Set<ContentType> = ∅, sectionId: String? = null, limit = MAX): List<CatalogPage>
```

Search: every word must match name/desc/kind/section title; name matches come first; Unicode
NFKC, case-insensitive, Bengali/ASCII digits interchangeable. A blank query returns everything
that passes the filters. On start the repository loads `assets/catalog.json`, or the refreshed
copy in `filesDir/catalog-refreshed.json` when it is newer than the installed app.

`CatalogParser().parse(html, source)` turns the site home page into a `Catalog`; it throws
`CatalogParseException` for anything that is not the catalog (e.g. the checkpoint page).

`interface CatalogRefresher { suspend fun refresh(): Result<Catalog> }` — never throws.
Implemented by `feature/library/CatalogRefresherImpl` (stub): fetch `SiteUrls.SITE_URL` with
`siteHttp.getText`, parse, `repository.save`, `settings.setLastCatalogRefreshAt`.

`SiteUrls`: `SITE_URL`, `HOST`, `resolve(href)`, `isSiteUrl(url)`, `toHref(url)` (no query or
fragment; `""` for the home page; null off-site), `isPdf(url)`, `isHome(url)`, `normalise(url)`
(fragment stripped, https, lower-case host — **the key under which pages are stored**).

## 5. Data

### Room — `AppDatabase` v1 (`container.database`, schema in `app/schemas`)

All entities are `@Serializable`. Times are epoch millis, `date` columns are `"yyyy-MM-dd"`.

| Entity (table) | Fields |
|---|---|
| `BookmarkEntity` (bookmarks) | `url` PK, title, sectionTitle, kind, createdAt |
| `PageStateEntity` (page_states) | `url` PK, title, sectionTitle, kind, lastOpenedAt (0 = never opened), openCount, scrollPercent 0..100, totalSeconds, done, doneAt? |
| `StudySessionEntity` (study_sessions) | id, date, startedAt, seconds, source `StudySource{READING,PRACTICE,TIMER,FLASHCARD}`, url?, title? |
| `ExamAttemptEntity` (exam_attempts) | id, url, title, takenAt, score: Double, total: Double, correct?, wrong?, skipped?, durationSeconds, note |
| `NoteEntity` (notes) | id, title, body, pageUrl?, pageTitle?, tag, pinned, createdAt, updatedAt |
| `DeckEntity` (decks) | id, name, description, createdAt |
| `CardEntity` (cards) | id, deckId (FK → decks, cascade), front, back, createdAt, dueAt, intervalDays, easeFactor = 2.5, repetitions, lapses, lastReviewedAt? |
| `DownloadEntity` (downloads) | `url` PK, title, status `DownloadStatus{QUEUED,RUNNING,DONE,FAILED}`, bytes, fileCount, createdAt, updatedAt, error? |
| `DownloadResourceEntity` (download_resources) | `resourceUrl` PK, pageUrl (indexed), localPath, mimeType, bytes |
| `PlannerTaskEntity` (planner_tasks) | id, title, date, done, pageUrl?, pageTitle?, createdAt, doneAt? |

DAOs — every one has `getAll()`, `upsertAll(list)`, `deleteAll()` (the backup/restore contract):

| Accessor | File | Owner |
|---|---|---|
| `bookmarkDao()`, `pageStateDao()`, `studySessionDao()` | `core/data/db/CoreDaos.kt` | core (prefer `StudyRepository`) |
| `examAttemptDao()` | `feature/practice/data/ExamAttemptDao.kt` | practice |
| `noteDao()` | `feature/notes/data/NoteDao.kt` | notes |
| `flashcardDao()` | `feature/flashcards/data/FlashcardDao.kt` (+ `DeckWithCounts`) | flashcards |
| `downloadDao()` | `feature/offline/data/DownloadDao.kt` | offline |
| `plannerDao()` | `feature/planner/data/PlannerDao.kt` | planner |

Read the DAO files for the starter queries (observe/get/insert/update/delete, counts, due cards,
tasks per date, `findResource` for the WebView thread…). Restore decks before cards.

### `StudyRepository` (`container.studyRepository`)

URLs in any form are normalised; blank title/section/kind are filled from the catalog.

```kotlin
suspend fun recordPageOpened(url, title = "", sectionTitle = "", kind = "")      // history: lastOpenedAt, openCount
suspend fun updatePageProgress(url, scrollPercent: Int?, addSeconds: Int = 0)    // per-page only, no study time
suspend fun setDone(url, done, title = "", sectionTitle = "", kind = "")
suspend fun toggleBookmark(url, title = "", sectionTitle = "", kind = ""): Boolean
fun isBookmarked(url): Flow<Boolean>;  fun bookmarks(): Flow<List<BookmarkEntity>>;  suspend fun removeBookmark(url)
fun recentPages(limit = 20): Flow<List<PageStateEntity>>;  fun pageState(url): Flow<PageStateEntity?>
fun allPageStates(): Flow<List<PageStateEntity>>;  suspend fun clearHistory()
suspend fun logSession(source: StudySource, seconds: Int, url: String? = null, title: String? = null, startedAt: Long? = null)
fun todaySeconds(): Flow<Long>
fun secondsByDate(fromDay: Long, toDay: Long): Flow<Map<Long, Long>>             // epoch day → seconds, inclusive
fun totalsBySource(): Flow<Map<StudySource, Long>>;  fun totalSeconds(): Flow<Long>
fun streak(): Flow<Streak>                                                       // Streak(current, longest)
suspend fun recordExamAttempt(url, title, score, total, correct?, wrong?, skipped?, durationSeconds = 0, note = ""): Long
```

Who logs study time (so nothing is counted twice):
- **reader**: `recordPageOpened` on open; periodically `updatePageProgress(url, scroll, seconds)`
  *and* `logSession(PRACTICE if page.isPractice else READING, seconds, url, title)` for the same
  seconds; `recordExamAttempt` when it detects a submitted test (no time is logged by that call).
- **timer**: `logSession(TIMER, …)` for finished focus periods; minutes a page or card session has
  logged as well are taken out of them, so nothing counts twice. **flashcards**: `logSession(FLASHCARD, …)`.

`StreakCalculator.calculate(studyDays: Set<Long>, today: Long): Streak` is pure; a streak that
ended yesterday is still current.

### `SettingsRepository` (`container.settings`, DataStore file `settings`)

`settings: Flow<AppSettings>`, `suspend current()`, one setter per value, and single-value flows
(`themeMode`, `readerTextZoom`, `keepScreenOn`, `dailyGoalMinutes`, `reminderEnabled`,
`onboardingDone`, `userName`, `examName`, `examDate`, `wifiOnlyDownloads`, `lastCatalogRefreshAt`).

| `AppSettings` field | Default | Stored key | Setter |
|---|---|---|---|
| themeMode: `ThemeMode{AUTO,LIGHT,DARK}` | AUTO | `theme_mode` | `setThemeMode` |
| readerTextZoom (percent, 80..200) | 100 | `reader_text_zoom` | `setReaderTextZoom` |
| keepScreenOn | false | `keep_screen_on` | `setKeepScreenOn` |
| dailyGoalMinutes | 60 | `daily_goal_minutes` | `setDailyGoalMinutes` |
| reminderEnabled | false | `reminder_enabled` | `setReminderEnabled` |
| reminderHour / reminderMinute | 20 / 0 | `reminder_hour` / `reminder_minute` | `setReminderTime(hour, minute)` |
| onboardingDone | false | `onboarding_done` | `setOnboardingDone` (the activity calls it) |
| userName / examName | "" | `user_name` / `exam_name` | `setUserName` / `setExamName` |
| examDate: epoch day? | null | `exam_date` | `setExamDate(Long?)` |
| wifiOnlyDownloads | true | `wifi_only_downloads` | `setWifiOnlyDownloads` |
| lastCatalogRefreshAt (millis) | 0 | `last_catalog_refresh_at` | `setLastCatalogRefreshAt` |
| timerFocus / Break / LongBreakMinutes | 25 / 5 / 15 | `timer_focus_minutes` … | `setTimerFocusMinutes` … |

Feature-private values: `settings.value(key, default)`, `valueOrNull(key)`, `set(key, v)`,
`remove(key)` with your own `Preferences.Key` named `"<feature>.<name>"`. The raw store is
`settings.store` (backup). After changing a reminder setting call
`container.reminderScheduler.schedule()`.

## 6. Offline — `OfflineManager` (`container.offlineManager`)

```kotlin
fun intercept(url: String): OfflineResource?   // WebView IO thread, every request: cheap, thread-safe, never throws
fun observe(url: String): Flow<DownloadInfo?>  // null = never queued
fun observeAll(): Flow<List<DownloadInfo>>     // newest first
suspend fun enqueue(url: String, title: String)
suspend fun remove(url: String);  suspend fun removeAll();  suspend fun totalBytes(): Long
class OfflineResource(val mimeType: String, val encoding: String?, val open: () -> InputStream)
data class DownloadInfo(url, title, status: DownloadStatus, bytes, fileCount, updatedAt, error?) { val isDone }
```

The reader calls `intercept` from `shouldInterceptRequest` and serves what it returns. Any screen
may show `observe(url)` as a badge and call `enqueue` / `remove`. The stub in
`feature/offline/OfflineManagerImpl` downloads and serves nothing.

## 7. Navigation, container, UI kit

### `AppNavigator` — `LocalAppNavigator.current`

```kotlin
fun openTab(tab: TopLevelTab)                    // HOME, LIBRARY, PRACTICE, TOOLS, PROGRESS
fun openTabRoot(tab: TopLevelTab)                // the tab's first screen, whatever was open there
fun openLink(url: String)                        // a link from outside the app: always loads
fun openReader(url: String, title: String = "")  // PDF URLs are sent to the PDF viewer
fun openPdf(url: String, title: String = "")
fun openPage(page: CatalogPage)                  // = openReader(page.url, page.name)
fun openSection(sectionId: String);  fun openSearch(query: String? = null)
fun openBookmarks();  fun openHistory();  fun openDownloads()
fun openNotes();  fun openNoteEditor(noteId: Long? = null, pageUrl: String? = null, pageTitle: String? = null)
fun openDecks();  fun openDeck(deckId: Long);  fun openReview(deckId: Long? = null)
fun openTimer();  fun openPlanner();  fun openExamHistory()
fun openSettings();  fun openAbout();  fun openBackup()
fun back(): Boolean                              // false when there is nothing to go back to
```

`NoOpAppNavigator` (open class) is for previews and tests. Routes are type-safe
(`core/nav/Routes.kt`); arguments, including full URLs and Bengali text, are encoded by the
navigation library. `AppNavHost` registers every route. Settings is reachable with
`openSettings()` from the home and progress screens.

### `AppContainer` — `LocalAppContainer.current` / `context.appContainer`

`appContext`, `appScope` (process lifetime), `clock`, `database`, `settingsStore`, `settings`,
`httpClient` (OkHttp), `siteHttp`, `catalogParser`, `catalogRepository`, `catalogRefresher`,
`studyRepository`, `offlineManager`, `reminderScheduler`. All lazy singletons.

ViewModels (ViewModel + StateFlow per screen, `collectAsStateWithLifecycle`):

```kotlin
val vm = appViewModel { c -> NotesViewModel(c.database.noteDao(), c.clock) }   // optional key = "…"
```

### `SiteHttp` (`container.siteHttp`)

```kotlin
suspend fun getText(url): String   // throws SiteBlockedException (checkpoint), SiteHttpException (other non-2xx), IOException
fun open(url): okhttp3.Response    // blocking, off the main thread, caller closes; same exceptions for bad statuses
fun request(url): okhttp3.Request  // with cookies + user agent
SiteHttp.isCheckpoint(code, body?), isCheckpointBody(body), isBlockedStatus(code)
```

### Theme and components

`PoralekhaTheme(themeMode)` is applied by the activity. Use `MaterialTheme.colorScheme` /
`typography`; brand extras via `PoralekhaTheme.brand` (`gradient`, `onGradient`, `success`,
`warning`). Cards use `surfaceContainerLow` (white / #1c2120) on `background` (#f7faf7 / #141815).

- `GradientTopBar(title, subtitle?, onBack?, actions)` — the top bar of every screen.
- `GradientHeader(title, subtitle?, actions) { content }` — tall hero for a tab.
- `SectionHeader(title, actionLabel?, onAction?)`
- `PageRow(page, onClick, badges = PageBadges(bookmarked, done, downloaded, scrollPercent), showSection, trailing)` and `PageCard(…)`
- `KindChip(kind, type)`, `SectionCard(section, onClick, doneCount?)`, `StatTile(label, value, icon?, onClick?)`
- `LoadingState(message?)`, `EmptyState(title, message?, icon, actionLabel?, onAction?)`, `ErrorState(message, title, onRetry?)`

`Bn` — all numbers shown to the user: `num`, `digits`, `toAsciiDigits`, `count(12, "পেজ")` → "১২টি পেজ",
`percent`, `fraction`, `duration(sec)` → "২ ঘ ১৫ মি", `durationLong`, `clock(sec)` → "০৫:০০",
`timeOfDay(h, m)` → "সকাল ৭:৩০", `date(epochDay)` → "২৪ ডিসেম্বর ২০২৬", `dateShort`, `weekday`,
`dateWithWeekday`, `dateFromKey`, `relativeDay(day, today)` → আজ/গতকাল/আগামীকাল/"৩ দিন আগে",
`relativeTime(millis, now)`, `daysLeft(examDay, today)`, `bytes(n)`.

UI text is Bengali in the informal তুমি voice ("খুঁজো", "শুরু করো"). Icon buttons need content
descriptions; touch targets are at least 48dp.

## 8. Notifications and manifest

Channels (created at app start by `NotificationChannels.ensure`): `REMINDER` = `study_reminder`,
`TIMER` = `timer`, `DOWNLOADS` = `downloads`, `FLASHCARDS` = `flashcards_due`. Small icon:
`NotificationChannels.SMALL_ICON`. Ids: `NotificationIds.REMINDER` 1001, `TIMER` 2001,
`DOWNLOADS` 3001, `FLASHCARDS` 4001.

Manifest (complete, do not edit): permissions INTERNET, ACCESS_NETWORK_STATE, POST_NOTIFICATIONS,
RECEIVE_BOOT_COMPLETED, VIBRATE, WAKE_LOCK; `usesCleartextTraffic=false`; `MainActivity`
(singleTop, handles its own config changes, VIEW/BROWSABLE https filter for the site host → the
reader); receivers `feature.planner.ReminderReceiver`, `feature.planner.BootReceiver`
(BOOT_COMPLETED, TIME_SET, TIMEZONE_CHANGED), `feature.timer.TimerAlarmReceiver` (none exported);
`FileProvider` with authority `${applicationId}.files` sharing `cacheDir/shared/` and
`filesDir/exports/`. Auto Backup leaves out saved pages (`filesDir/offline`) and the refreshed
catalog: `res/xml/backup_rules.xml` (up to Android 11) and `res/xml/data_extraction_rules.xml`.

## 9. Feature stubs (entry points = contract)

All in `…/feature/<package>/<Name>.kt`. Composables take no navigator or container parameters:
read `LocalAppNavigator` / `LocalAppContainer` inside.

| Feature | Entry points |
|---|---|
| reader | `ReaderScreen(url: String, title: String, request: Long = 0L)`, `PdfViewerScreen(url: String, title: String)` — title may be blank |
| offline | `class OfflineManagerImpl(context, database: AppDatabase, httpClient: OkHttpClient, siteHttp: SiteHttp, settings: SettingsRepository, appScope: CoroutineScope, clock: Clock) : OfflineManager`, `DownloadsScreen()`, `data/DownloadDao` |
| home | `HomeScreen()` |
| library | `LibraryScreen()`, `SectionScreen(sectionId: String)`, `SearchScreen(initialQuery: String)`, `BookmarksScreen()`, `HistoryScreen()`, `class CatalogRefresherImpl(context, parser: CatalogParser, repository: CatalogRepository, siteHttp: SiteHttp, settings: SettingsRepository, clock: Clock) : CatalogRefresher` |
| practice | `PracticeScreen()`, `ExamHistoryScreen()`, `data/ExamAttemptDao` |
| progress | `ProgressScreen()` |
| notes | `NotesScreen()`, `NoteEditorScreen(noteId: Long?, pageUrl: String?, pageTitle: String?)`, `data/NoteDao` |
| flashcards | `DecksScreen()`, `DeckScreen(deckId: Long)`, `ReviewScreen(deckId: Long?)`, `data/FlashcardDao` |
| timer | `TimerScreen()`, `class TimerAlarmReceiver : BroadcastReceiver` |
| planner | `PlannerScreen()`, `class ReminderReceiver`, `class BootReceiver`, `class ReminderScheduler(context, settings: SettingsRepository, clock: Clock) { suspend fun schedule(); fun cancel() }`, `data/PlannerDao` |
| tools | `ToolsScreen()` |
| settings | `SettingsScreen()`, `AboutScreen()`, `BackupScreen()` |
| onboarding | `OnboardingScreen(onDone: () -> Unit)` |

Notes on behaviour:
- `OnboardingScreen` is shown while `onboardingDone` is false. Save what the student enters, then
  call `onDone()`; the activity sets the flag.
- `ReminderScheduler.schedule()` is idempotent: it reads the settings and arms or cancels the
  alarm. It runs at every app start; `BootReceiver` calls it after a reboot and after a change of
  the clock or the time zone. A reminder missed by less than two hours is still brought, once a day.
- About must keep the site author credit: "ফয়সাল আহমেদ সাবিত (Faisal Ahmed Sabit)". Everything
  on the site is free and needs no login.
- Site pages keep their own answers/progress in WebView `localStorage` (model tests use keys
  like `c8.<id>` / `mts.<id>`; theme key `poralekha_theme` = auto|light|dark on `<html data-theme>`).

## 10. Testing

JVM unit tests only (JUnit4; Robolectric pinned to sdk 34 by `robolectric.properties`).

- `AppDatabase.inMemory(context)` — in-memory Room for DAO and repository tests.
- `AppContainer(context, testMode = true)` — in-memory database and a throw-away settings file.
- `core/data/TestClock` (test sources) — a movable clock, Asia/Dhaka.
- Fixtures on the test classpath: `/fixtures/site-index.html` (the real home page),
  `/fixtures/vercel-checkpoint.html` (the real interstitial).
- Build: `gbuild :app:compileDebugKotlin` while iterating, `gbuild assembleDebug testDebugUnitTest`
  before committing. Never run Gradle directly.
