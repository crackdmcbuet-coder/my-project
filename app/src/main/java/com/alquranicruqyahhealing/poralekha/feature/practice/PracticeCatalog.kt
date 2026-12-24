package com.alquranicruqyahhealing.poralekha.feature.practice

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import java.text.Normalizer

// Pure classification of the catalog's practice pages: which shelf of the practice hub a page
// belongs to, and which school subject it is about. Everything is derived from the kind, name and
// href the site gives, so a refreshed catalog keeps working without an app update.

/** The shelves of the practice hub, in the order they are shown. */
enum class PracticeGroup(val title: String, val hint: String) {
    FULL_MODEL("পূর্ণাঙ্গ মডেল টেস্ট", "পুরো সিলেবাস মিশিয়ে, আসল পরীক্ষার মতো"),
    SUBJECT_TEST("বিষয়ভিত্তিক টেস্ট", "একটা একটা বিষয় ধরে"),
    PAST_QUESTIONS("বিগত প্রশ্ন", "আগের বছরের ভর্তি পরীক্ষার প্রশ্ন"),
    FINALS("পেপার ও সাবজেক্ট ফাইনাল", "একটা পত্র বা পুরো বিষয়ের ফাইনাল"),
    OTHER_TESTS("অন্যান্য পরীক্ষা", "স্নাইপার, SRS আর বিশেষ পরীক্ষা"),
    DRILL("ড্রিল", "বারবার মনে করার অনুশীলন"),
    FLASHCARD("ফ্ল্যাশকার্ড", "উল্টে দেখার কার্ড"),
}

/** The subject filter of the practice hub and the results screen. */
enum class PracticeSubject(val label: String) {
    BIOLOGY("জীববিজ্ঞান"),
    CHEMISTRY("রসায়ন"),
    PHYSICS("পদার্থবিজ্ঞান"),
    ENGLISH("ইংরেজি"),
    GK("সাধারণ জ্ঞান"),
    BANGLA("বাংলা"),
    MATH("গণিত"),
    SCIENCE("বিজ্ঞান"),

    /** Tests that mix every subject (full model tests, whole past papers). */
    MIXED("সব বিষয় মিলিয়ে"),
}

object PracticeCatalog {
    /**
     * Canonical text for keyword matching: NFC (the Bengali "য়" has two encodings), lower case.
     */
    internal fun canon(text: String): String = Normalizer.normalize(text, Normalizer.Form.NFC).lowercase()

    private fun words(vararg values: String): List<String> = values.map(::canon)

    private val PAST = words("বিগত")
    private val FINAL = words("ফাইনাল", "paper final")
    private val FULL = words("ফুল মডেল", "পূর্ণাঙ্গ")
    private val BY_SUBJECT = words("বিষয়ভিত্তিক", "চার্ট")
    private val MODEL_TEST = canon("মডেল টেস্ট")

    /** The shelf a page belongs to; null when the page is not something to practise with. */
    fun groupOf(page: CatalogPage): PracticeGroup? = when (page.type) {
        ContentType.DRILL -> PracticeGroup.DRILL
        ContentType.FLASHCARD -> PracticeGroup.FLASHCARD
        ContentType.TEST -> testGroup(page)
        else -> null
    }

    private fun testGroup(page: CatalogPage): PracticeGroup {
        val kind = canon(page.kind)
        val name = canon(page.name)
        val file = page.href.substringBefore('#').substringBefore('?').substringAfterLast('/').lowercase()
        fun has(keys: List<String>) = keys.any { it in kind || it in name }
        return when {
            has(PAST) || file.startsWith("pyq-") -> PracticeGroup.PAST_QUESTIONS
            has(FINAL) || file.startsWith("pf-") || file.startsWith("final-") -> PracticeGroup.FINALS
            has(FULL) || file.startsWith("full-") -> PracticeGroup.FULL_MODEL
            has(BY_SUBJECT) -> PracticeGroup.SUBJECT_TEST
            MODEL_TEST in name && subjectOf(page) != PracticeSubject.MIXED -> PracticeGroup.SUBJECT_TEST
            else -> PracticeGroup.OTHER_TESTS
        }
    }

    private val BANGLA_WORD = Regex(canon("বাংলা") + "(?!" + canon("দেশ") + ")")

    /** Subject keywords in text, most specific first ("বিজ্ঞান" alone must come last). */
    private val TEXT_RULES: List<Pair<PracticeSubject, (String) -> Boolean>> = listOf(
        PracticeSubject.BIOLOGY to containsAny("জীববিজ্ঞান", "উদ্ভিদবিজ্ঞান", "প্রাণিবিজ্ঞান", "বায়োলজি", "biology", "botany", "zoology"),
        PracticeSubject.CHEMISTRY to containsAny("রসায়ন", "কেমিস্ট্রি", "chemistry"),
        PracticeSubject.PHYSICS to containsAny("পদার্থ", "ফিজিক্স", "physics"),
        PracticeSubject.ENGLISH to containsAny("ইংরেজি", "english"),
        PracticeSubject.GK to containsAny("সাধারণ জ্ঞান"),
        PracticeSubject.BANGLA to { text -> BANGLA_WORD.containsMatchIn(text) },
        PracticeSubject.MATH to containsAny("গণিত", "math"),
        PracticeSubject.SCIENCE to containsAny("বিজ্ঞান", "science"),
    )

    private fun containsAny(vararg keys: String): (String) -> Boolean {
        val canonical = keys.map(::canon)
        return { text -> canonical.any { it in text } }
    }

    private fun subjectInText(text: String): PracticeSubject? {
        if (text.isBlank()) return null
        val t = canon(text)
        return TEXT_RULES.firstOrNull { (_, matches) -> matches(t) }?.first
    }

    /** Subject hinted by the path: "bio-ch9-deep/part1-drill.html", "final-chem-01.html"… */
    private fun subjectInHref(href: String): PracticeSubject? {
        val tokens = href.substringBefore('#').substringBefore('?').lowercase().split(Regex("[^a-z0-9]+"))
        for (token in tokens) {
            val subject = when {
                token.startsWith("bio") || token.startsWith("zoology") || token.startsWith("botany") -> PracticeSubject.BIOLOGY
                token.startsWith("chem") -> PracticeSubject.CHEMISTRY
                token.startsWith("phy") -> PracticeSubject.PHYSICS
                token == "eng" || token.startsWith("english") -> PracticeSubject.ENGLISH
                token == "gk" -> PracticeSubject.GK
                token.startsWith("bangla") -> PracticeSubject.BANGLA
                token.startsWith("math") -> PracticeSubject.MATH
                token == "science" -> PracticeSubject.SCIENCE
                else -> null
            }
            if (subject != null) return subject
        }
        return null
    }

    /**
     * Subject of a test from its name, then its kind, then its path, then its section title.
     * Anything without a subject hint counts as [PracticeSubject.MIXED].
     */
    fun subjectOf(name: String, kind: String = "", href: String = "", sectionTitle: String = ""): PracticeSubject =
        subjectInText(name)
            ?: subjectInText(kind)
            ?: subjectInHref(href)
            ?: subjectInText(sectionTitle)
            ?: PracticeSubject.MIXED

    fun subjectOf(page: CatalogPage): PracticeSubject = subjectOf(page.name, page.kind, page.href, page.sectionTitle)

    /** Subject of a stored attempt: the catalog page when known, else its title and URL. */
    fun subjectOf(url: String, title: String, page: CatalogPage?): PracticeSubject =
        page?.let(::subjectOf) ?: subjectOf(name = title, href = SiteUrls.toHref(url).orEmpty())

    private val QUESTION_COUNT = Regex("""(\d{1,4})\s*(?:টি\s*)?প্রশ্ন""")
    private val MINUTES = Regex("""(\d{1,3})\s*মিনিট""")

    /** "১০০ প্রশ্ন, ৬০ মিনিট · …" → 100; null when the description does not say. */
    fun questionCount(desc: String): Int? =
        QUESTION_COUNT.find(Bn.toAsciiDigits(canon(desc)))?.groupValues?.get(1)?.toIntOrNull()?.takeIf { it > 0 }

    /** "১০০ প্রশ্ন, ৬০ মিনিট · …" → 60; null when the description does not say. */
    fun timeLimitMinutes(desc: String): Int? =
        MINUTES.find(Bn.toAsciiDigits(canon(desc)))?.groupValues?.get(1)?.toIntOrNull()?.takeIf { it > 0 }

    /**
     * The name to show for a result: the catalog name when the page is known, else the title
     * stored with the attempt, else a readable form of the file name (never a bare URL).
     */
    fun displayTitle(url: String, storedTitle: String, page: CatalogPage?): String {
        page?.name?.trim()?.takeIf { it.isNotEmpty() }?.let { return it }
        val stored = storedTitle.trim()
        if (stored.isNotEmpty() && !stored.startsWith("http://") && !stored.startsWith("https://")) return stored
        val file = url.substringBefore('#').substringBefore('?').trimEnd('/').substringAfterLast('/')
            .removeSuffix(".html").removeSuffix(".htm")
            .replace('-', ' ').replace('_', ' ').trim()
        return file.ifEmpty { "নাম ছাড়া টেস্ট" }
    }

    /**
     * Sections to start from for the exam the student is preparing for (free text from
     * onboarding/settings). Empty when the name gives no hint.
     */
    fun examTrackSections(examName: String): List<String> {
        val name = Bn.toAsciiDigits(canon(examName))
        return when {
            listOf("মেডিকেল", "ডেন্টাল", "medical", "dental", "mbbs", "bds").any { canon(it) in name } ->
                listOf("medical-model-test", "retina-exam", "mcq-byakhya")
            listOf("অষ্টম", "৮ম", "8ম", "class 8", "class8", "ক্লাস 8", "শ্রেণি").any { canon(Bn.toAsciiDigits(it)) in name } ->
                listOf("class8-admission")
            else -> emptyList()
        }
    }
}
