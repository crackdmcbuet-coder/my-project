# পড়ালেখা — অ্যান্ড্রয়েড অ্যাপ

[পড়ালেখা](https://poralekha.alquranicruqyahhealing.com/) সাইটের নিজস্ব অ্যান্ড্রয়েড অ্যাপ। সাইটটি মেডিকেল,
বিশ্ববিদ্যালয় ও অষ্টম শ্রেণির ভর্তি পরীক্ষার রিভিশনের জন্য: এক লাইনের রিভিশন শিট, মাইন্ডম্যাপ, ফ্ল্যাশকার্ড, স্লাইড,
MCQ ব্যাখ্যা আর সময় ধরা মডেল টেস্ট। সব ফ্রি, লগইন লাগে না।

অ্যাপের লক্ষ্য একটাই: **শিক্ষার্থীকে যেন আর কোথাও যেতে না হয়।** সাইটের প্রতিটি পেজ অ্যাপের ভেতরেই খোলে, আর তার
চারপাশে পড়ার দরকারি টুলগুলো থাকে।

*English summary: [see below](#english).*

## যা যা আছে

নিচের পাঁচটি ট্যাবে অ্যাপ সাজানো:

| ট্যাব | কী আছে |
|---|---|
| **হোম** | শুরুর পর্দা: এক নজরে পড়ার অবস্থা, সেখান থেকে পড়া, অনুশীলন ও সেটিংসে যাওয়ার পথ |
| **পড়ো** | সাইটের পুরো ক্যাটালগ (৩২টি বিষয়, ৫৬০টি লিংক), বিষয় ধরে দেখা, সার্চ, বুকমার্ক, সম্প্রতি পড়া |
| **অনুশীলন** | মডেল টেস্ট, ড্রিল ও ফ্ল্যাশকার্ড পেজ এক জায়গায়; দেওয়া পরীক্ষার নম্বরের ইতিহাস |
| **টুলস** | নোট, ফ্ল্যাশকার্ড, ফোকাস টাইমার, প্ল্যানার, ডাউনলোড, বুকমার্ক |
| **প্রগ্রেস** | পড়ার সময়, দৈনিক লক্ষ্য, টানা কত দিন পড়া হচ্ছে; সেটিংস |

- **রিডার:** সাইটের পেজ অ্যাপের ভেতরে খোলে; লেখার আকার বদলানো, স্ক্রিন জাগিয়ে রাখা, লাইট ও ডার্ক থিম। সাইটের PDF-ও
  অ্যাপের ভেতরে।
- **সার্চ:** নাম, বর্ণনা, ধরন বা বিষয় দিয়ে; বাংলা ও ইংরেজি সংখ্যা দুটোই মেলে।
- **অফলাইন:** পেজ নামিয়ে রেখে ইন্টারনেট ছাড়া পড়া; চাইলে শুধু Wi-Fi-তে ডাউনলোড।
- **নোট:** যেকোনো পেজের সাথে জোড়া নিজের নোট।
- **ফ্ল্যাশকার্ড:** নিজের ডেক ও কার্ড; কোন কার্ড কবে আবার দেখতে হবে অ্যাপ হিসাব রাখে।
- **ফোকাস টাইমার:** পড়া ও বিরতির পালা; শেষ হলে নোটিফিকেশন।
- **প্ল্যানার ও রিমাইন্ডার:** দিনের কাজের তালিকা, প্রতিদিন নির্দিষ্ট সময়ে পড়তে বসার রিমাইন্ডার।
- **ব্যাকআপ:** সব ডেটা একটি ফাইলে নিয়ে নতুন ফোনে ফিরিয়ে আনা।
- **গোপনীয়তা:** অ্যাকাউন্ট নেই, বিজ্ঞাপন নেই, অ্যানালিটিক্স নেই; সব ডেটা ফোনেই থাকে।

**যা নেই:** সাইটের "☁ লগইন" (Gmail দিয়ে সব ডিভাইসে প্রগ্রেস সিঙ্ক) অ্যাপের এই সংস্করণে নেই, কারণ Google তার লগইন
পাতা অ্যাপের ভেতরের ব্রাউজারে চলতে দেয় না। পরে যোগ করতে কী লাগবে তা
[`docs/PUBLISHING.md`](docs/PUBLISHING.md)-র শেষ অংশে লেখা আছে।

## বিল্ড করা

যা লাগবে: **JDK 21** এবং Android SDK (platform 36)। ইন্টারনেট লাগবে প্রথমবার Gradle ও লাইব্রেরি নামাতে।

### Android Studio দিয়ে

1. সাম্প্রতিক Android Studio ইনস্টল করুন (Android Gradle Plugin 8.13 সমর্থন করে এমন সংস্করণ; পুরনো হলে Studio নিজেই
   আপডেট করতে বলবে)।
2. **File → Open** দিয়ে এই ফোল্ডারটি (যেখানে `settings.gradle.kts` আছে) খুলুন এবং Gradle sync শেষ হতে দিন।
3. ফোন USB দিয়ে যুক্ত করে (বা এমুলেটর চালিয়ে) উপরের ▶ **Run** বোতাম চাপুন।

### কমান্ড লাইন দিয়ে

```bash
./gradlew assembleDebug          # APK বানায়
./gradlew testDebugUnitTest      # ইউনিট টেস্ট চালায়
./gradlew lintDebug              # lint চালায়
```

Windows-এ `./gradlew`-এর জায়গায় `gradlew.bat` লিখুন। Gradle যদি Android SDK খুঁজে না পায়, `ANDROID_HOME`
environment variable ঠিক করুন অথবা মূল ফোল্ডারে `local.properties` ফাইলে `sdk.dir=/path/to/Android/Sdk` লিখুন (Android
Studio এটা নিজেই বানায়; ফাইলটি গিটে যায় না)।

APK তৈরি হয় এখানে: `app/build/outputs/apk/debug/app-debug.apk`

GitHub-এ প্রতিটি push ও pull request-এ [`.github/workflows/android.yml`](.github/workflows/android.yml) একই তিনটি কাজ
চালায় এবং debug APK, টেস্ট রিপোর্ট ও lint রিপোর্ট artifact হিসেবে রাখে। Actions পাতার যেকোনো সফল রান থেকে APK
নামানো যায়।

## ফোনে APK ইনস্টল করা

**কম্পিউটার থেকে (adb):** ফোনের Settings → About phone-এ "Build number"-এ সাতবার চাপ দিয়ে Developer options চালু করুন,
সেখানে **USB debugging** চালু করুন, ফোন USB দিয়ে যুক্ত করুন, তারপর:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

**সরাসরি ফোনে:** `app-debug.apk` ফাইলটি ফোনে পাঠান (USB, Google Drive বা মেসেঞ্জার দিয়ে), ফাইল ম্যানেজার থেকে খুলুন।
ফোন জিজ্ঞেস করলে ওই অ্যাপটিকে "অজানা উৎস থেকে ইনস্টল" (Install unknown apps) করার অনুমতি দিন, তারপর Install চাপুন।

মনে রাখুন: debug APK কেবল পরীক্ষার জন্য। Play Store-এর সংস্করণ আলাদা কী দিয়ে সাইন করা, তাই একটির উপর অন্যটি
ইনস্টল হয় না; আগে পুরনোটি আনইনস্টল করতে হয় (তাতে অ্যাপের ডেটা মুছে যায়, দরকার হলে আগে ব্যাকআপ নিন)। অ্যাপ
Android 7.0 (API 24) ও তার পরের সব সংস্করণে চলে।

## প্রকল্পের গঠন

```
app/src/main/java/com/alquranicruqyahhealing/poralekha/
├── core/        সবার ব্যবহারের ভিত্তি: ক্যাটালগ, ডেটাবেস, সেটিংস, নেভিগেশন, থিম, বাংলা সংখ্যা-তারিখ
└── feature/     প্রতিটি ফিচারের নিজস্ব প্যাকেজ: reader, library, practice, notes, flashcards, timer,
                 planner, offline, progress, home, tools, settings, onboarding
app/src/main/assets/catalog.json        অ্যাপের সাথে দেওয়া ক্যাটালগ
app/src/main/res/                       আইকন, থিম, অ্যাপের নাম
app/src/test/                           ইউনিট টেস্ট (JUnit4 ও Robolectric)
docs/ARCHITECTURE.md                    স্থাপত্য ও প্যাকেজগুলোর মধ্যকার চুক্তি
docs/PUBLISHING.md                      Play Store-এ প্রকাশের ধাপ
docs/store-listing/                     Play লিস্টিংয়ের লেখা, গ্রাফিক্স ও গোপনীয়তা নীতি
docs/branding/                          আইকনের উৎস-স্ক্রিপ্ট ও রঙ
.github/workflows/android.yml           CI
```

প্রযুক্তি: Kotlin, Jetpack Compose (Material 3), Navigation Compose, Room, DataStore, WorkManager, OkHttp, jsoup,
kotlinx.serialization। একটিই Activity; নির্ভরতা হাতে জোড়া (`AppContainer`), Hilt নেই। minSdk 24, targetSdk 36।

কোডে হাত দেওয়ার আগে **[`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md)** পড়ুন: কোন প্যাকেজ কীসের মালিক, কোন
ইন্টারফেস দিয়ে ফিচারগুলো একে অপরের সাথে কথা বলে, আর যে বিষয়গুলো অপ্রত্যাশিত লাগতে পারে (যেমন `java.time` ব্যবহার
হয় না, সাইটের Vercel নিরাপত্তা-যাচাই কীভাবে সামলানো হয়) সব সেখানে লেখা।

## ক্যাটালগ: কীভাবে অ্যাপে আসে, কীভাবে নতুন হয়

সাইটের হোম পেজই ক্যাটালগ: ৩২টি বিষয়ে ৫৬০টি লিংক (কিছু লিংক "হাব", যাদের ভেতরের পেজ মিলিয়ে সাইটে মোট ৯৪১টি পেজ)।

- **বান্ডল করা কপি:** `app/src/main/assets/catalog.json` অ্যাপের সাথেই থাকে, তাই প্রথমবার খুললে বা ইন্টারনেট না
  থাকলেও পুরো তালিকা দেখা যায়। এটি তৈরি হয় সেভ করা হোম পেজ
  (`app/src/test/resources/fixtures/site-index.html`) থেকে, অ্যাপের নিজের পার্সার (`core/catalog/CatalogParser`)
  দিয়ে। `BundledCatalogTest` প্রতিবার যাচাই করে যে ফাইলে ৩২টি বিষয় ও ৫৬০টি পেজ আছে এবং কোনো নাম বা লিংক ফাঁকা নয়।
- **অ্যাপের ভেতরে রিফ্রেশ:** `CatalogRefresher` সাইটের হোম পেজ এনে একই পার্সার দিয়ে পড়ে এবং ফলাফল ফোনে
  `catalog-refreshed.json` নামে রাখে। পরেরবার অ্যাপ খুললে এই নতুন কপি ব্যবহার হয়, যদি তা ইনস্টল করা অ্যাপের চেয়ে
  নতুন হয়। সাইটে নতুন পেজ যোগ হলে তাই অ্যাপ আপডেট না করেও তা পাওয়া যায়।
- **নিরাপত্তা-যাচাই:** সাইট কখনো কখনো আসল পেজের বদলে "Vercel Security Checkpoint" পাতা পাঠায়। অ্যাপ সেটা চিনে
  ফেলে এবং কখনোই ক্যাটালগ বা পেজ হিসেবে সংরক্ষণ করে না; রিফ্রেশ ব্যর্থ হলে আগের কপিই থাকে।

**নতুন রিলিজের আগে বান্ডল করা কপি হালনাগাদ করতে:**

1. সাইটের হোম পেজের HTML `app/src/test/resources/fixtures/site-index.html`-এ সেভ করুন (ব্রাউজারের "View page source"
   থেকে কপি করা সবচেয়ে নিরাপদ; ফাইলটি যেন checkpoint পাতা না হয়)।
2. এই কমান্ড চালান; এটি `catalog.json` নতুন করে লেখে:

   ```bash
   PORALEKHA_UPDATE_CATALOG=1 ./gradlew cleanTestDebugUnitTest testDebugUnitTest --tests '*BundledCatalogUpdateTest*'
   ```

3. `./gradlew testDebugUnitTest` চালান। পেজ বা বিষয়ের সংখ্যা বদলে থাকলে কয়েকটি টেস্ট নতুন সংখ্যা চাইবে
   (`BundledCatalogTest` এবং `core/catalog`-এর টেস্ট); সংখ্যাগুলো মিলিয়ে সেখানে ও `docs/ARCHITECTURE.md`-তে ঠিক করুন।

## Play Store-এ প্রকাশ

[`docs/PUBLISHING.md`](docs/PUBLISHING.md)-তে ধাপে ধাপে আছে: রিলিজ কী ও সাইনিং, AAB বানানো, Play Console-এর
লিস্টিং, টার্গেট API-র নিয়ম, সাইটের লিংক অ্যাপে খোলার যাচাই, এবং ভবিষ্যতে ক্লাউড সিঙ্ক। লিস্টিংয়ের লেখা ও গোপনীয়তা
নীতি আছে [`docs/store-listing/`](docs/store-listing/)-এ।

## কৃতজ্ঞতা

সাইটের সব কনটেন্ট তৈরি ও সংকলন করেছেন **ফয়সাল আহমেদ সাবিত (Faisal Ahmed Sabit)**।

---

## English

**Poralekha** ("study") is the native Android app of the free Bangladeshi admission-prep site
<https://poralekha.alquranicruqyahhealing.com/> (medical, university and class 8 admission revision: one-line revision
sheets, mind maps, flashcards, slides, MCQ explanations and timed model tests). The goal is that a student never has
to go anywhere else: every page of the site opens inside the app, with native study tools around it. The interface
is in Bengali.

**Features**

- Five tabs: Home, Read (the full site catalog: 32 subjects, 560 links), Practice, Tools, Progress
- In-app reader for the site's pages and its PDF, with text size, keep-screen-on and light/dark theme
- Search across the catalog (Bengali and ASCII digits both match), bookmarks, history, "done" marks
- Offline downloads of pages, optionally on Wi-Fi only
- Notes linked to pages, flashcard decks with scheduled reviews, a focus timer, a planner with a daily reminder
- Study time, daily goal, streak and exam score history; backup and restore to a file
- No account, no ads, no analytics; all data stays on the device
- Not included: the site's Google sign-in / cloud sync (Google blocks its sign-in page in embedded WebViews)

**Build** (JDK 21 and the Android SDK, platform 36):

```bash
./gradlew assembleDebug        # app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest
./gradlew lintDebug
```

or open the folder in a recent Android Studio and press Run. CI
([`.github/workflows/android.yml`](.github/workflows/android.yml)) runs the same tasks on every push and pull request
and uploads the debug APK and the test and lint reports.

**Install on a phone:** `adb install -r app/build/outputs/apk/debug/app-debug.apk`, or copy the APK to the phone, open
it and allow "Install unknown apps". Requires Android 7.0 (API 24) or newer.

**Project structure:** Kotlin, Jetpack Compose (Material 3), single activity, manual dependency injection.
`core/` holds the shared contracts (catalog, database, settings, navigation, theme) and `feature/<name>/` one package
per feature. Read [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md) before changing code.

**Catalog:** `app/src/main/assets/catalog.json` is bundled so the full list works on first start and offline. It is
generated from a saved copy of the site's home page (`app/src/test/resources/fixtures/site-index.html`) with the app's
own `CatalogParser`. At runtime `CatalogRefresher` fetches the home page, parses it and stores a newer copy on the
device; a Vercel bot-check page is detected and never stored. To re-bundle before a release, replace the fixture and
run:

```bash
PORALEKHA_UPDATE_CATALOG=1 ./gradlew cleanTestDebugUnitTest testDebugUnitTest --tests '*BundledCatalogUpdateTest*'
```

**Publishing:** [`docs/PUBLISHING.md`](docs/PUBLISHING.md) (in Bengali) covers the release keystore and signing, building
the AAB, the Play Console listing, the target-API rule, verifying app links with `assetlinks.json`, and what adding
cloud sync would take. Store listing text and the privacy policy are in [`docs/store-listing/`](docs/store-listing/).

Site content created and compiled by **Faisal Ahmed Sabit (ফয়সাল আহমেদ সাবিত)**.
