# পড়ালেখা অ্যাপ Google Play-তে প্রকাশ করার নির্দেশিকা

এই নথিতে ধাপে ধাপে লেখা আছে: রিলিজ কী বানানো, অ্যাপ সাইন করা, AAB তৈরি, Play Console-এ লিস্টিং, সাইটের
লিংক অ্যাপে খোলার যাচাই (App Links), আর ভবিষ্যতে ক্লাউড সিঙ্ক যোগ করতে কী লাগবে।

প্যাকেজের নাম: `com.alquranicruqyahhealing.poralekha` · সংস্করণ: `versionName 1.0.0`, `versionCode 1`
(দুটোই `app/build.gradle.kts`-এ)।

> এই রিপোজিটরির Gradle ফাইল ও `AndroidManifest.xml`-এ এখনো সাইনিং বা App Links যাচাইয়ের কনফিগ **বসানো নেই**।
> নিচে যেখানে "নিজে বসান" লেখা, সেই পরিবর্তনগুলো প্রকাশের আগে আপনাকে একবার করে নিতে হবে।

## সূচি

1. [যা যা লাগবে](#১-যা-যা-লাগবে)
2. [রিলিজ কী (keystore) বানানো](#২-রিলিজ-কী-keystore-বানানো)
3. [সাইনিং কনফিগ, গিটের বাইরে](#৩-সাইনিং-কনফিগ-গিটের-বাইরে)
4. [AAB বানানো ও পরীক্ষা করা](#৪-aab-বানানো-ও-পরীক্ষা-করা)
5. [Play Console-এ অ্যাপ ও লিস্টিং](#৫-play-console-এ-অ্যাপ-ও-লিস্টিং)
6. [টার্গেট API-র নিয়ম](#৬-টার্গেট-api-র-নিয়ম)
7. [সাইটের লিংক অ্যাপে খোলা: App Links যাচাই](#৭-সাইটের-লিংক-অ্যাপে-খোলা-app-links-যাচাই)
8. [পরের সংস্করণ ছাড়ার নিয়ম](#৮-পরের-সংস্করণ-ছাড়ার-নিয়ম)
9. [ভবিষ্যতে ক্লাউড সিঙ্ক যোগ করা](#৯-ভবিষ্যতে-ক্লাউড-সিঙ্ক-যোগ-করা)

---

## ১. যা যা লাগবে

- **Google Play ডেভেলপার অ্যাকাউন্ট** (https://play.google.com/console): একবারের নিবন্ধন ফি ২৫ মার্কিন ডলার, সাথে
  পরিচয় যাচাই।
- **নতুন ব্যক্তিগত অ্যাকাউন্টের শর্ত:** ১৩ নভেম্বর ২০২৩-এর পরে খোলা ব্যক্তিগত (personal) অ্যাকাউন্ট থেকে সরাসরি
  প্রোডাকশনে ছাড়া যায় না। আগে একটি *closed test* চালাতে হয়, যাতে অন্তত ১২ জন টেস্টার টানা ১৪ দিন যুক্ত থাকে;
  তারপর প্রোডাকশনের অনুমতির আবেদন করা যায়। সঠিক সংখ্যা ও শর্ত Play Console-এর ড্যাশবোর্ডে দেখে নিন, Google এগুলো
  বদলায়। প্রতিষ্ঠানের (organization) অ্যাকাউন্টে এই শর্ত নেই।
- **JDK 21** ও Android SDK (Android Studio থাকলে দুটোই আছে)।
- **গোপনীয়তা নীতির জন্য একটি পাবলিক URL**: `docs/store-listing/privacy-policy-bn.md` ও `privacy-policy-en.md`-এর লেখা
  সাইটে একটি পেজ হিসেবে রাখুন, যেমন `https://poralekha.alquranicruqyahhealing.com/privacy.html`। Play সব অ্যাপের
  জন্যই এই লিংক চায়।
- **স্ক্রিনশট:** আসল ফোনে চলা অ্যাপ থেকে নেওয়া অন্তত দুটি।

## ২. রিলিজ কী (keystore) বানানো

Play-তে দুই রকম কী থাকে:

- **App signing key**: এটা Google নিজের কাছে রাখে (Play App Signing; নতুন অ্যাপে বাধ্যতামূলক)। ব্যবহারকারীর ফোনে যে
  APK যায় তা এই কী দিয়ে সাইন করা।
- **Upload key**: এটা আপনার। আপনি এই কী দিয়ে AAB সাইন করে আপলোড করেন; Google যাচাই করে নিজের কী দিয়ে আবার সাইন
  করে। এই কী হারালে বা ফাঁস হলে Play Console থেকে নতুন upload key বসানোর আবেদন করা যায়, অ্যাপ হারাতে হয় না।

Upload key বানান (রিপোজিটরির **বাইরে**, নিজের নিরাপদ কোনো ফোল্ডারে):

```bash
keytool -genkeypair -v \
  -keystore poralekha-upload.jks \
  -alias poralekha-upload \
  -keyalg RSA -keysize 2048 -validity 10000
```

কমান্ডটি একটি পাসওয়ার্ড, আপনার নাম ও দেশ জানতে চাইবে। মনে রাখুন:

- `poralekha-upload.jks` ফাইল আর পাসওয়ার্ড **কখনো গিটে তুলবেন না**, কাউকে পাঠাবেন না।
- ফাইল ও পাসওয়ার্ডের একটি কপি আলাদা জায়গায় (পাসওয়ার্ড ম্যানেজার, এনক্রিপ্ট করা ড্রাইভ) রাখুন।
- এই ফরম্যাটে (PKCS12) keystore-এর পাসওয়ার্ড আর কী-এর পাসওয়ার্ড একই হয়।

## ৩. সাইনিং কনফিগ, গিটের বাইরে

পাসওয়ার্ড দুই জায়গা থেকে আসতে পারে: নিজের কম্পিউটারে `keystore.properties` ফাইল, আর CI-তে environment
variable। দুটোর কোনোটাই রিপোজিটরিতে যায় না।

### ৩.১ `keystore.properties` (নিজের কম্পিউটারে)

রিপোজিটরির মূল ফোল্ডারে (যেখানে `settings.gradle.kts`) এই নামে ফাইল বানান:

```properties
storeFile=/home/you/keys/poralekha-upload.jks
storePassword=আপনার-পাসওয়ার্ড
keyAlias=poralekha-upload
keyPassword=আপনার-পাসওয়ার্ড
```

`storeFile`-এ পুরো পাথ দিন, অথবা রিপোজিটরির মূল ফোল্ডার থেকে আপেক্ষিক পাথ। `.gitignore`-এ `keystore.properties`,
`*.jks` ও `*.keystore` আগে থেকেই বাদ দেওয়া আছে; তবু কমিটের আগে `git status` দেখে নিন।

### ৩.২ Gradle-এ যা বসাতে হবে (নিজে বসান)

`app/build.gradle.kts` ফাইলে তিনটি পরিবর্তন। এই স্নিপেট লেখার সময় প্রকল্পের একটি আলাদা কপিতে পরীক্ষা করা
হয়েছে: `./gradlew :app:signingReport` দিয়ে তিনভাবে (properties ফাইল, environment variable, আর কোনোটা ছাড়া) এবং
একটি পরীক্ষামূলক কী দিয়ে `./gradlew bundleRelease` চালিয়ে সাইন করা AAB বানিয়ে। আসল কী দিয়ে প্রথমবার চালানোর
পর নিচের "যাচাই" অংশটি তবু মিলিয়ে নিন।

**(ক)** ফাইলের একদম প্রথম লাইনে, `plugins {`-এর উপরে:

```kotlin
import java.util.Properties
```

**(খ)** `plugins { … }` ব্লকের পরে, `android {`-এর ঠিক উপরে:

```kotlin
// Release signing: values come from keystore.properties (never committed) or from environment variables.
val keystoreProperties = Properties().apply {
    val file = rootProject.file("keystore.properties")
    if (file.isFile) file.inputStream().use { load(it) }
}

fun signingValue(property: String, env: String): String? =
    (keystoreProperties.getProperty(property) ?: System.getenv(env))?.trim()?.takeIf { it.isNotEmpty() }

val releaseStoreFile = signingValue("storeFile", "PORALEKHA_KEYSTORE_FILE")
```

**(গ)** `android { … }`-এর ভেতরে, `buildTypes {`-এর **আগে** `signingConfigs` ব্লক যোগ করুন, আর আগে থেকে থাকা
`release { … }`-এর ভেতরে একটি লাইন (`signingConfig = …`) যোগ করুন। বাকি লাইন যেমন আছে তেমনই থাকবে:

```kotlin
    signingConfigs {
        if (releaseStoreFile != null) {
            create("release") {
                storeFile = rootProject.file(releaseStoreFile)
                storePassword = signingValue("storePassword", "PORALEKHA_KEYSTORE_PASSWORD")
                keyAlias = signingValue("keyAlias", "PORALEKHA_KEY_ALIAS")
                keyPassword = signingValue("keyPassword", "PORALEKHA_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.findByName("release")   // নতুন লাইন
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
```

কী না থাকলে (যেমন অন্য কারও কম্পিউটারে বা CI-র সাধারণ বিল্ডে) `signingConfig` ফাঁকা থাকে: debug বিল্ড আগের মতোই
চলে, আর release বিল্ড সাইন-ছাড়া তৈরি হয়। তাই এই পরিবর্তন কারও বিল্ড ভাঙে না।

> সতর্কতা: `java.util.Properties()` পুরো নাম দিয়ে লিখলে Gradle-এর Kotlin স্ক্রিপ্টে কম্পাইল হয় না (`java` সেখানে
> অন্য কিছু বোঝায়)। তাই `import` লাইনটি বাদ দেবেন না।

যাচাই:

```bash
./gradlew :app:signingReport
```

আউটপুটে `Variant: release`-এর নিচে `Config: release`, আপনার keystore-এর পাথ আর `SHA-256` দেখালে ঠিক আছে।
`Config: null` দেখালে Gradle কী খুঁজে পায়নি।

### ৩.৩ CI-তে (GitHub Actions) সাইন করা, ঐচ্ছিক

`.github/workflows/android.yml` এখন শুধু debug APK বানায় ও টেস্ট চালায়; তাতে কোনো গোপন তথ্য লাগে না। CI থেকে
রিলিজ বানাতে চাইলে:

1. keystore-কে base64 করুন: `base64 -w0 poralekha-upload.jks`
2. GitHub → Settings → Secrets and variables → Actions-এ চারটি secret রাখুন: `KEYSTORE_BASE64`,
   `PORALEKHA_KEYSTORE_PASSWORD`, `PORALEKHA_KEY_ALIAS`, `PORALEKHA_KEY_PASSWORD`।
3. আলাদা একটি workflow-তে (যেটা শুধু হাতে চালানো যায় বা ট্যাগ পড়লে চলে) keystore ফাইলটি ফিরিয়ে এনে বিল্ড করুন:

```yaml
      - name: Build signed bundle
        env:
          KEYSTORE_BASE64: ${{ secrets.KEYSTORE_BASE64 }}
          PORALEKHA_KEYSTORE_PASSWORD: ${{ secrets.PORALEKHA_KEYSTORE_PASSWORD }}
          PORALEKHA_KEY_ALIAS: ${{ secrets.PORALEKHA_KEY_ALIAS }}
          PORALEKHA_KEY_PASSWORD: ${{ secrets.PORALEKHA_KEY_PASSWORD }}
        run: |
          echo "$KEYSTORE_BASE64" | base64 -d > "$RUNNER_TEMP/upload.jks"
          PORALEKHA_KEYSTORE_FILE="$RUNNER_TEMP/upload.jks" ./gradlew bundleRelease
```

Pull request থেকে চলা workflow-তে secret দেবেন না।

## ৪. AAB বানানো ও পরীক্ষা করা

Play নতুন অ্যাপের জন্য APK নয়, **Android App Bundle (`.aab`)** নেয়।

```bash
./gradlew clean testDebugUnitTest lintDebug   # আগে নিশ্চিত হোন সব টেস্ট ও lint পাস করে
./gradlew bundleRelease
```

ফাইল তৈরি হবে এখানে: `app/build/outputs/bundle/release/app-release.aab`

রিলিজ বিল্ডে কোড ছোট করা (R8, `isMinifyEnabled = true`) চালু থাকে, যা debug বিল্ডে থাকে না। তাই **আপলোডের আগে
রিলিজ বিল্ড নিজের ফোনে চালিয়ে দেখা জরুরি**:

```bash
./gradlew assembleRelease
adb install -r app/build/outputs/apk/release/app-release.apk
```

(ফোনে debug সংস্করণ ইনস্টল থাকলে আগে সেটা আনইনস্টল করুন; দুটোর সাইন আলাদা বলে একটার উপর আরেকটা বসে না।)

ফোনে অন্তত এগুলো দেখে নিন: প্রথমবার খোলার পরিচিতি-পর্ব, পাঁচটি ট্যাব, একটি পড়ার পেজ ও একটি মডেল টেস্ট খোলা,
সার্চ, একটি পেজ ডাউনলোড করে এয়ারপ্লেন মোডে খোলা, নোট ও ফ্ল্যাশকার্ড তৈরি, টাইমার শেষের নোটিফিকেশন, রিমাইন্ডার,
ব্যাকআপ বানানো ও ফিরিয়ে আনা, লাইট ও ডার্ক থিম। রিলিজ বিল্ডে কিছু ক্র্যাশ করলে সাধারণত `app/proguard-rules.pro`-তে
একটি keep নিয়ম লাগে।

## ৫. Play Console-এ অ্যাপ ও লিস্টিং

### ৫.১ অ্যাপ তৈরি

Play Console → **Create app**:

- App name: `docs/store-listing/bn-BD/title.txt`
- Default language: **Bengali – bn-BD**
- App or game: App · Free or paid: **Free** (ফ্রি অ্যাপকে পরে পেইড করা যায় না; এই অ্যাপের জন্য সেটাই ঠিক)

### ৫.২ Store listing

**Grow users → Store presence → Main store listing**-এ `docs/store-listing/` থেকে কপি করুন:

| ঘর | উৎস |
|---|---|
| App name (সর্বোচ্চ ৩০ অক্ষর) | `bn-BD/title.txt` |
| Short description (সর্বোচ্চ ৮০ অক্ষর) | `bn-BD/short-description.txt` |
| Full description (সর্বোচ্চ ৪০০০ অক্ষর) | `bn-BD/full-description.txt` |
| App icon (512 × 512 PNG) | `graphics/icon-512.png` |
| Feature graphic (1024 × 500) | `graphics/feature-graphic-1024x500.png` |
| Phone screenshots (অন্তত ২টি) | নিজে তুলুন, নিচে দেখুন |

তারপর **Manage translations** থেকে English (en-US) যোগ করে `en-US/` ফোল্ডারের তিনটি লেখা বসান।

**স্ক্রিনশট:** আসল ফোনে অ্যাপ চালিয়ে ২ থেকে ৮টি স্ক্রিনশট নিন (PNG বা JPEG, লম্বা-চওড়ার অনুপাত ৯:১৬, প্রতিটি
বাহু ৩২০ থেকে ৩৮৪০ পিক্সেলের মধ্যে)। ভালো বাছাই: হোম, পড়ো-র ক্যাটালগ, খোলা একটি পড়ার পেজ, চলমান একটি মডেল টেস্ট,
টুলস, প্রগ্রেস। স্ক্রিনশটে শুধু সেটাই দেখান যা অ্যাপে সত্যিই আছে।

বিভাগ: **Store settings → App category** = Education। যোগাযোগের ইমেইল এখানেই দিতে হয়; এটা Play-তে সবাই দেখতে পায়,
আর গোপনীয়তা নীতিতে "যোগাযোগ" হিসেবে এই ইমেইলের কথাই বলা আছে।

### ৫.৩ App content (Policy)

**Policy and programs → App content**-এর প্রতিটি ঘোষণা সত্যি অনুযায়ী পূরণ করুন। এই অ্যাপের বর্তমান অবস্থা:

| ঘোষণা | এই অ্যাপের জন্য |
|---|---|
| Privacy policy | ধাপ ১-এ বানানো পাবলিক URL |
| Ads | **No**, অ্যাপে বিজ্ঞাপন নেই |
| App access | সব ফিচার লগইন ছাড়াই খোলা ("All functionality is available without special access") |
| Content rating | প্রশ্নমালা পূরণ করুন; শিক্ষামূলক কনটেন্ট, সহিংসতা বা জুয়া জাতীয় কিছু নেই |
| Target audience | নিচের নোট দেখুন |
| Data safety | নিচের নোট দেখুন |
| Government / Financial / Health apps | কোনোটাই নয় |

**Target audience:** অষ্টম শ্রেণির ভর্তি পরীক্ষার্থীদের বয়স সাধারণত ১২ থেকে ১৪। লক্ষ্য-বয়সে ১৩ বছরের কম কোনো ধাপ
বাছলে Play-এর *Families Policy* প্রযোজ্য হয়। অ্যাপে বিজ্ঞাপন, অ্যানালিটিক্স বা অ্যাকাউন্ট না থাকায় সেই নীতির মূল
শর্তগুলো এমনিতেই পূরণ হয়, তবে বয়সের ধাপ বাছার আগে নীতিটা একবার পড়ে নিন এবং যা সত্যি তা-ই বাছুন।

**Data safety:** Play-এর সংজ্ঞায় "collected" মানে তথ্য ফোনের বাইরে যাওয়া।

- অ্যাপ নিজে কোনো ব্যবহারকারীর তথ্য কোথাও পাঠায় না: অ্যাকাউন্ট নেই, অ্যানালিটিক্স নেই, ক্র্যাশ রিপোর্টিং নেই; নোট,
  প্রগ্রেস, সেটিংস সব ফোনে।
- তবে Play-এর নিয়মে অ্যাপের ভেতরের WebView-তে দেখানো **নিজের সাইট** যা সংগ্রহ করে সেটাও অ্যাপের সংগ্রহ হিসেবে
  গণ্য। সাইটটি স্ট্যাটিক এবং অ্যাপের ভেতরে Gmail লগইন বন্ধ, তাই এখন ঘোষণা হবে **"No data collected"** ও
  **"No data shared"**।
- সাইটে কখনো অ্যানালিটিক্স (যেমন Vercel Analytics বা Google Analytics) যোগ করলে, অথবা অ্যাপে ক্লাউড সিঙ্ক যোগ
  করলে (ধাপ ৯) এই ফর্ম ও গোপনীয়তা নীতি দুটোই **আগে** হালনাগাদ করতে হবে।

### ৫.৪ টেস্ট ও প্রকাশ

1. **Testing → Internal testing**-এ নতুন রিলিজ খুলে `app-release.aab` আপলোড করুন। প্রথম আপলোডে Play App Signing চালু
   করতে বলবে; ডিফল্ট ("Google-generated key") রাখুন।
2. নিজের ও দু-একজনের ইমেইল টেস্টার হিসেবে যোগ করে Play থেকে ইনস্টল করে দেখুন।
3. নতুন ব্যক্তিগত অ্যাকাউন্ট হলে **Closed testing** চালান (ধাপ ১-এর শর্ত), তারপর প্রোডাকশনের অনুমতির আবেদন করুন।
4. **Production**-এ রিলিজ তৈরি করুন, দেশ হিসেবে অন্তত বাংলাদেশ বাছুন, রিভিউয়ে পাঠান। প্রথম রিভিউয়ে কয়েক দিন
   লাগতে পারে।

## ৬. টার্গেট API-র নিয়ম

- অ্যাপের `targetSdk` ও `compileSdk` এখন **36** (Android 16), `minSdk` **24** (Android 7.0)।
- Play-এর নিয়ম: নতুন অ্যাপ ও প্রতিটি আপডেটকে সাম্প্রতিক Android সংস্করণের API লেভেল টার্গেট করতে হয়, এবং প্রতি
  বছর (সাধারণত ৩১ আগস্ট) এই ন্যূনতম সীমা এক ধাপ বাড়ে। ৩১ আগস্ট ২০২৫ থেকে সীমা ছিল API 35। সীমার নিচে থাকলে
  আপডেট আপলোড করা যায় না, আর অনেক পুরনো টার্গেটের অ্যাপ নতুন ফোনে Play-তে দেখানো বন্ধ হয়।
- বর্তমান সীমা ও তারিখ: https://support.google.com/googleplay/android-developer/answer/11926878
- অর্থাৎ বছরে অন্তত একবার `app/build.gradle.kts`-এ `targetSdk`/`compileSdk` (এবং দরকারে `gradle/libs.versions.toml`-এ
  Android Gradle Plugin) বাড়িয়ে, নতুন Android সংস্করণের আচরণগত পরিবর্তনগুলো মিলিয়ে, একটি আপডেট ছাড়তে হবে।
- **১৬ KB মেমরি পেজ:** Android 15 বা তার উপরে টার্গেট করা অ্যাপের নেটিভ লাইব্রেরিকে ১৬ KB পেজ সাইজ সমর্থন করতে হয়।
  এই অ্যাপের নিজের নেটিভ কোড নেই; AndroidX-এর দুটি ছোট লাইব্রেরি আছে। আপলোডের পর Play Console →
  **App bundle explorer**-এ "Memory page size" ঘরে সমর্থন দেখাচ্ছে কি না মিলিয়ে নিন।

## ৭. সাইটের লিংক অ্যাপে খোলা: App Links যাচাই

এখন অ্যাপ `https://poralekha.alquranicruqyahhealing.com/…` লিংকের একটি *ঐচ্ছিক* হ্যান্ডলার মাত্র: ব্যবহারকারী নিজে
সেটিংস থেকে চালু না করলে লিংক ব্রাউজারেই খোলে। লিংকে চাপ দিলেই সরাসরি অ্যাপ খুলতে চাইলে সাইটকে ঘোষণা করতে হবে
যে এই অ্যাপ তারই। তিনটি কাজ।

### ৭.১ SHA-256 ফিঙ্গারপ্রিন্ট সংগ্রহ

Play Console-এর **App signing** পাতা খুলুন (বাঁ দিকের মেনুতে *Test and release*-এর ভেতরে, *App integrity* বা *Setup*-এর
নিচে; Google মেনুর নাম মাঝে মাঝে বদলায়, না পেলে উপরের সার্চ-ঘরে "App signing" লিখুন)। সেখানে দুটো সার্টিফিকেটের
ফিঙ্গারপ্রিন্ট আছে:

- **App signing key certificate → SHA-256**: এটা অবশ্যই লাগবে (Play থেকে ইনস্টল হওয়া অ্যাপ এই কী দিয়ে সাইন করা)।
- **Upload key certificate → SHA-256**: ঐচ্ছিক; দিলে নিজের কম্পিউটারে বানানো রিলিজ APK-তেও লিংক যাচাই কাজ করবে।

একই পাতায় "Digital Asset Links JSON" নামে তৈরি JSON-ও দেওয়া থাকে; সেটা নিচের টেমপ্লেটের সাথে মিলিয়ে নিতে পারেন।

### ৭.২ সাইটে `assetlinks.json` রাখা

এই ফাইলটি ঠিক এই ঠিকানায় পাওয়া যেতে হবে:

```
https://poralekha.alquranicruqyahhealing.com/.well-known/assetlinks.json
```

ফাইলের বিষয়বস্তু (শুধু ফিঙ্গারপ্রিন্টের জায়গায় নিজের মান বসান; `AA:BB:…` ধরনের ৩২ জোড়া বড় হাতের হেক্স):

```json
[
  {
    "relation": ["delegate_permission/common.handle_all_urls"],
    "target": {
      "namespace": "android_app",
      "package_name": "com.alquranicruqyahhealing.poralekha",
      "sha256_cert_fingerprints": [
        "PLAY_APP_SIGNING_KEY_SHA256_এখানে",
        "UPLOAD_KEY_SHA256_এখানে_ঐচ্ছিক"
      ]
    }
  }
]
```

Upload key না দিতে চাইলে দ্বিতীয় লাইন ও তার আগের কমা মুছে দিন। ফাইলটি সাইটের রিপোজিটরিতে
`.well-known/assetlinks.json` নামে, সাইটের মূল ফোল্ডারে রাখুন (Vercel যে ফোল্ডার প্রকাশ করে)। শর্ত:

- HTTPS-এ, **রিডাইরেক্ট ছাড়া**, HTTP 200 দিয়ে আসতে হবে; `Content-Type: application/json` (Vercel `.json` ফাইলে
  নিজেই দেয়)।
- লগইন বা কোনো যাচাই-পাতার পেছনে থাকা চলবে না। **Vercel-এর বট সুরক্ষা** (যে "Vercel Security Checkpoint" পাতা
  কখনো কখনো HTTP 403 দিয়ে আসে) Google-এর যাচাইকারীকে আটকে দিলে যাচাই ব্যর্থ হবে। তাই Vercel-এর Firewall-এ
  `/.well-known/` পাথের জন্য চ্যালেঞ্জ বাদ দেওয়ার (bypass) একটি নিয়ম যোগ করুন।
- সাইট তৈরির স্ক্রিপ্ট ডট দিয়ে শুরু হওয়া ফোল্ডার বাদ দেয় কি না দেখে নিন।

পরীক্ষা (ব্রাউজার বা টার্মিনাল থেকে):

```bash
curl -i https://poralekha.alquranicruqyahhealing.com/.well-known/assetlinks.json
curl "https://digitalassetlinks.googleapis.com/v1/statements:list?source.web.site=https://poralekha.alquranicruqyahhealing.com&relation=delegate_permission/common.handle_all_urls"
```

প্রথমটিতে `200` ও আপনার JSON, দ্বিতীয়টিতে আপনার প্যাকেজের নাম ও ফিঙ্গারপ্রিন্টসহ `statements` আসা উচিত।

### ৭.৩ ম্যানিফেস্টে `autoVerify` (নিজে বসান)

`app/src/main/AndroidManifest.xml`-এ `MainActivity`-র দ্বিতীয় `<intent-filter>` (যেটায় `android.intent.action.VIEW`
আছে) এখন `autoVerify` ছাড়া লেখা। সেখানে একটি অ্যাট্রিবিউট যোগ করুন:

```xml
<intent-filter android:autoVerify="true">
    <action android:name="android.intent.action.VIEW" />
    <category android:name="android.intent.category.DEFAULT" />
    <category android:name="android.intent.category.BROWSABLE" />
    <data android:scheme="https" />
    <data android:host="poralekha.alquranicruqyahhealing.com" />
</intent-filter>
```

ক্রম জরুরি: **আগে** সাইটে `assetlinks.json` চালু করুন, **তারপর** `autoVerify` সহ অ্যাপের সংস্করণ ছাড়ুন। উল্টো হলে
ইনস্টলের সময় যাচাই ব্যর্থ হয়ে থাকে।

### ৭.৪ ফোনে যাচাই

Play থেকে (বা upload key-র ফিঙ্গারপ্রিন্ট দিয়ে থাকলে নিজের রিলিজ APK থেকে) ইনস্টল করার পর:

```bash
adb shell pm verify-app-links --re-verify com.alquranicruqyahhealing.poralekha
adb shell pm get-app-links com.alquranicruqyahhealing.poralekha
```

দ্বিতীয় কমান্ডে ডোমেইনের পাশে `verified` দেখালে সফল (এই কমান্ড দুটো Android 12 ও তার উপরে চলে)। তারপর:

```bash
adb shell am start -a android.intent.action.VIEW \
  -d "https://poralekha.alquranicruqyahhealing.com/class8-admission/index.html"
```

কোনো বাছাই-পর্দা ছাড়া সরাসরি অ্যাপের রিডারে পেজটি খুললে সব ঠিক আছে। Play Console → **Grow users → Deep links**
পাতাতেও যাচাইয়ের অবস্থা দেখা যায়।

## ৮. পরের সংস্করণ ছাড়ার নিয়ম

1. `app/build.gradle.kts`-এ `versionCode` এক বাড়ান (প্রতিটি আপলোডে আলাদা ও আগের চেয়ে বড় হতে হবে) এবং
   `versionName` বদলান (যেমন `1.0.1`)।
2. সাইটে নতুন পেজ এসে থাকলে বান্ডল করা ক্যাটালগ হালনাগাদ করুন (README-র "ক্যাটালগ" অংশ)। না করলেও চলে: অ্যাপ
   নিজেই সাইট থেকে নতুন ক্যাটালগ আনতে পারে।
3. `./gradlew clean testDebugUnitTest lintDebug bundleRelease`
4. রিলিজ APK ফোনে চালিয়ে দেখুন (ধাপ ৪)।
5. Play Console-এ নতুন রিলিজে AAB আপলোড করুন, "What's new" বাংলায় ও ইংরেজিতে লিখুন।
6. লিস্টিংয়ের বিবরণ, গোপনীয়তা নীতি ও Data safety নতুন সংস্করণের সাথে মিলছে কি না দেখুন।

## ৯. ভবিষ্যতে ক্লাউড সিঙ্ক যোগ করা

### এখন কী অবস্থা

সাইটের প্রতিটি পেজ নিজের উত্তর ও প্রগ্রেস ব্রাউজারের `localStorage`-এ রাখে। সাইটের `/assets/study-sync.js` একটি
"☁ লগইন" বোতাম দেখায়, Firebase দিয়ে Google লগইন করায় (পপআপ বা রিডাইরেক্ট), তারপর `localStorage`-এর প্রতিটি
key Firestore-এ তোলে ও নামায়:

- `study_sync/{uid}` ডকুমেন্টের `m` ফিল্ড: কোন key কখন বদলেছে তার তালিকা (key → সময়, মিলিসেকেন্ডে)
- `study_sync/{uid}/k/{key}` ডকুমেন্ট: `{ k, v, t }` অর্থাৎ key, মান, সময়
- যেদিকে নতুন, সেটা জেতে; `theme` দিয়ে শেষ হওয়া ও `__ss_`/`firebase:` দিয়ে শুরু হওয়া key সিঙ্ক হয় না

Google তার লগইন পাতা অ্যাপের ভেতরের WebView-তে চলতে দেয় না। তাই অ্যাপ ওই বোতামটি লুকিয়ে রাখে এবং সেটিংসে
পরিষ্কার বলা আছে যে অ্যাপে ক্লাউড সিঙ্ক নেই। ফোন বদলানোর উপায় এখন অ্যাপের ব্যাকআপ ফাইল।

### যোগ করতে হলে যা যা করতে হবে

**Firebase-এ (একবার):**

1. Firebase Console-এ বিদ্যমান প্রজেক্টে (সাইট যেটা ব্যবহার করে, `al-quranic-ruqyah`) **Add app → Android** দিয়ে
   প্যাকেজ `com.alquranicruqyahhealing.poralekha` নিবন্ধন করুন।
2. সেই অ্যাপের সেটিংসে SHA-1 ও SHA-256 ফিঙ্গারপ্রিন্ট যোগ করুন: debug কী, upload কী এবং Play-এর app signing কী,
   তিনটিরই (ধাপ ৭.১-এর পাতা থেকে)। একটিও বাদ পড়লে সেই বিল্ডে লগইন ব্যর্থ হয়।
3. `google-services.json` নামিয়ে `app/` ফোল্ডারে রাখুন। এতে পাসওয়ার্ড জাতীয় গোপন কিছু নেই (যা আছে তা প্রজেক্টের
   পরিচয়, সাইটের স্ক্রিপ্টেও একই তথ্য প্রকাশ্যে আছে), তবে Google Cloud Console-এ API key-টিকে এই প্যাকেজ ও
   ফিঙ্গারপ্রিন্টে সীমাবদ্ধ করে রাখুন।
4. Firestore-এর security rules দেখে নিন: `study_sync/{uid}` ও তার `k` সাব-কালেকশন যেন শুধু
   `request.auth.uid == uid` হলেই পড়া-লেখা যায়।

**অ্যাপে (ডেভেলপারের কাজ):**

5. নির্ভরতা যোগ: Google services Gradle প্লাগইন, Firebase Auth, AndroidX Credential Manager ও Google ID লাইব্রেরি
   (এবং পথ খ বাছলে Firebase Firestore)। এগুলো এখন `gradle/libs.versions.toml`-এ নেই।
6. নেটিভ Google লগইন: Credential Manager দিয়ে Google ID টোকেন নেওয়া, সেটিংস পর্দায় লগইন/লগআউট ও সিঙ্কের অবস্থা
   দেখানো।
7. সিঙ্কের মূল কাজ। দুটি পথ আছে:

   **পথ ক (কম কাজ, সাইটেও সামান্য বদল লাগে):** নেটিভ লগইনে পাওয়া Google ID টোকেন রিডারের WebView-কে দেওয়া, আর
   `study-sync.js`-এ একটি ছোট সংযোজন যাতে পপআপের বদলে ওই টোকেন দিয়ে
   `firebase.auth().signInWithCredential(firebase.auth.GoogleAuthProvider.credential(idToken))` চলে। এরপর সাইটের
   বিদ্যমান সিঙ্ক-কোডই বাকি কাজ করে, ডেটার ফরম্যাট নিয়ে দুই জায়গায় দুই রকম হওয়ার ঝুঁকি থাকে না। শর্ত: টোকেন
   নেওয়ার সময় প্রজেক্টের **web client ID** ব্যবহার করতে হবে, এবং টোকেন কেবল সাইটের নিজের পেজকেই দিতে হবে, অন্য
   কোনো ঠিকানাকে নয়।

   **পথ খ (বেশি কাজ):** অ্যাপ নিজেই Firestore SDK দিয়ে `study_sync/{uid}` পড়ে ও লেখে, আর WebView-এর
   `localStorage`-এর সাথে মেলায়। এতে `study-sync.js`-এর মিলানোর নিয়মগুলো (কোনটা নতুন, প্রথমবারের বিশেষ নিয়ম, বাদ
   দেওয়া key, প্রতি key ৯ লাখ অক্ষরের সীমা) Kotlin-এ হুবহু আবার লিখতে হয় এবং সাইটের স্ক্রিপ্ট বদলালে অ্যাপও
   বদলাতে হয়।

8. অ্যাপের নিজস্ব ডেটা (নোট, ফ্ল্যাশকার্ড, প্ল্যানার, বুকমার্ক, পড়ার সময়) সাইটের সিঙ্কে **নেই**। এগুলোও সব ডিভাইসে
   চাইলে আলাদা Firestore কাঠামো, দ্বন্দ্ব মেটানোর নিয়ম ও security rules নতুন করে নকশা করতে হবে; এটা উপরের
   কাজের চেয়ে বড়।
9. গোপনীয়তা নীতি, Play-এর Data safety ফর্ম (ইমেইল ঠিকানা ও পড়াশোনার তথ্য "collected" হবে) এবং অ্যাকাউন্ট ও ডেটা
   মুছে ফেলার ব্যবস্থা: Play-এর নিয়মে অ্যাকাউন্ট বানানো যায় এমন অ্যাপে অ্যাকাউন্ট মোছার উপায় ও একটি ওয়েব লিংক
   থাকতে হয়।

### সৎ হিসাব

- পথ ক: একজন অভিজ্ঞ অ্যান্ড্রয়েড ডেভেলপারের আনুমানিক এক থেকে দুই সপ্তাহ, সাথে সাইটের স্ক্রিপ্টে পরিবর্তন ও
  কয়েকটি আসল ফোনে পরীক্ষা। পথ খ বা অ্যাপের নিজস্ব ডেটার সিঙ্ক এর কয়েক গুণ।
- এটা এমুলেটরে বা ইউনিট টেস্টে পুরো যাচাই করা যায় না: আসল Google অ্যাকাউন্ট, সঠিক ফিঙ্গারপ্রিন্টে সাইন করা বিল্ড ও
  আসল ডিভাইস লাগে।
- ভুল হলে শিক্ষার্থীর জমানো উত্তর ও প্রগ্রেস মুছে যাওয়া বা পুরনো ডেটায় ঢেকে যাওয়ার ঝুঁকি থাকে। তাই আগে closed
  test-এ অল্প কয়েকজনকে দিয়ে চালিয়ে দেখা উচিত।
- ততদিন অ্যাপের ব্যাকআপ ফাইলই ফোন বদলানোর নির্ভরযোগ্য উপায়, আর লিস্টিং ও গোপনীয়তা নীতিতে "সিঙ্ক নেই" কথাটা
  থাকা উচিত।
