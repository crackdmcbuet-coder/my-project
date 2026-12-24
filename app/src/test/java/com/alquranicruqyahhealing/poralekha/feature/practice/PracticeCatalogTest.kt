package com.alquranicruqyahhealing.poralekha.feature.practice

import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogCodec
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.ContentClassifier
import java.io.File
import java.text.Normalizer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Grouping and subject detection, checked against the catalog bundled with the app. */
class PracticeCatalogTest {
    @Test
    fun `a result is shown under the catalog name, the stored title or a readable file name`() {
        val url = "https://poralekha.alquranicruqyahhealing.com/medical-model-test/full-02.html"
        val page = catalog.pageByUrl(url)!!
        assertEquals(page.name, PracticeCatalog.displayTitle(url, "পুরনো নাম", page))
        assertEquals(page.name, PracticeCatalog.displayTitle(url, url, page))
        assertEquals("নিজের দেওয়া নাম", PracticeCatalog.displayTitle(url, "  নিজের দেওয়া নাম ", null))
        // A hub sub-page that is not in the catalog and was stored with its URL as the title.
        val hub = "https://poralekha.alquranicruqyahhealing.com/retinaqb/bio-ch01_test.html?x=1#top"
        assertEquals("bio ch01 test", PracticeCatalog.displayTitle(hub, hub, null))
        assertEquals("bio ch01 test", PracticeCatalog.displayTitle(hub, "", null))
        assertEquals("নাম ছাড়া টেস্ট", PracticeCatalog.displayTitle("", "", null))
    }

    private val catalog: Catalog = CatalogCodec.decode(File("src/main/assets/catalog.json").readText(Charsets.UTF_8))

    private fun page(href: String): CatalogPage = requireNotNull(catalog.pageByHref(href)) { "missing $href" }

    private fun custom(kind: String, href: String, name: String, section: String = "") = CatalogPage(
        href = href,
        url = SiteUrls.resolve(href),
        name = name,
        kind = kind,
        desc = "",
        sizeLabel = "",
        sectionId = href.substringBefore('/'),
        sectionTitle = section,
        type = ContentClassifier.classify(kind, href, name),
    )

    @Test
    fun `every practice page of the bundled catalog lands on exactly one shelf`() {
        val groups = catalog.pages.mapNotNull { PracticeCatalog.groupOf(it) }.groupingBy { it }.eachCount()

        assertEquals(catalog.pages.count { it.isPractice }, groups.values.sum())
        assertEquals(
            mapOf(
                PracticeGroup.FULL_MODEL to 28, // 22 medical + 6 class 8
                PracticeGroup.SUBJECT_TEST to 15, // 12 class 8 + 2 chart tests + the GK model test
                PracticeGroup.PAST_QUESTIONS to 53, // 12 PYQ model tests + 38 medical + 3 dental papers
                PracticeGroup.FINALS to 68, // 53 paper finals + 9 subject finals + 6 retina paper finals
                PracticeGroup.OTHER_TESTS to 3,
                PracticeGroup.DRILL to 29,
                PracticeGroup.FLASHCARD to 2,
            ),
            groups,
        )
    }

    @Test
    fun `pages that are not for practising have no shelf`() {
        assertNull(PracticeCatalog.groupOf(page("biology/Biology-OneLine.html")))
        assertNull(PracticeCatalog.groupOf(page("class8-admission/index.html")))
        assertNull(PracticeCatalog.groupOf(page("gk/Medical-GK-Master.pdf")))
    }

    @Test
    fun `shelves follow kind first, then file name, then name`() {
        assertEquals(PracticeGroup.FULL_MODEL, PracticeCatalog.groupOf(page("medical-model-test/full-01.html")))
        assertEquals(PracticeGroup.FULL_MODEL, PracticeCatalog.groupOf(page("class8-admission/full-01.html")))
        // "বিগত প্রশ্নের মডেল টেস্ট" is a past-question test even though it says "model test".
        assertEquals(PracticeGroup.PAST_QUESTIONS, PracticeCatalog.groupOf(page("medical-model-test/pyq-01.html")))
        assertEquals(PracticeGroup.PAST_QUESTIONS, PracticeCatalog.groupOf(page("mcq-byakhya/pyq-d2425.html")))
        assertEquals(PracticeGroup.FINALS, PracticeCatalog.groupOf(page("medical-model-test/final-bio-01.html")))
        assertEquals(PracticeGroup.FINALS, PracticeCatalog.groupOf(page("medical-model-test/chem-p1-set01.html")))
        // Retina mock exams carry a subject as their kind; the name says "Paper Final".
        assertEquals(PracticeGroup.FINALS, PracticeCatalog.groupOf(page("retina-exam/pf-botany.html")))
        assertEquals(PracticeGroup.SUBJECT_TEST, PracticeCatalog.groupOf(page("class8-admission/bangla-01.html")))
        assertEquals(PracticeGroup.SUBJECT_TEST, PracticeCatalog.groupOf(page("medical-model-test/chart-phy-01.html")))
        assertEquals(PracticeGroup.SUBJECT_TEST, PracticeCatalog.groupOf(page("gk/GK-ModelTest.html")))
        assertEquals(PracticeGroup.OTHER_TESTS, PracticeCatalog.groupOf(page("biology/Biology-Sniper-Exam.html")))
        assertEquals(PracticeGroup.OTHER_TESTS, PracticeCatalog.groupOf(page("brain/chem-c01-exam.html")))
        assertEquals(PracticeGroup.DRILL, PracticeCatalog.groupOf(page("bio-ch9-deep/part1-drill.html")))
        assertEquals(PracticeGroup.FLASHCARD, PracticeCatalog.groupOf(page("physics/Physics-Flashcards.html")))
    }

    @Test
    fun `a page added to the site later is still shelved by its kind`() {
        assertEquals(
            PracticeGroup.FULL_MODEL,
            PracticeCatalog.groupOf(custom("পূর্ণাঙ্গ মডেল টেস্ট", "varsity/a-unit-07.html", "ক ইউনিট টেস্ট ৭")),
        )
        assertEquals(
            PracticeGroup.OTHER_TESTS,
            PracticeCatalog.groupOf(custom("কুইজ", "varsity/quick.html", "ঝটপট কুইজ")),
        )
    }

    @Test
    fun `subjects come from the name, then the kind, then the path`() {
        fun subject(href: String) = PracticeCatalog.subjectOf(page(href))
        assertEquals(PracticeSubject.MIXED, subject("medical-model-test/full-01.html"))
        assertEquals(PracticeSubject.MIXED, subject("mcq-byakhya/pyq-m8889.html"))
        assertEquals(PracticeSubject.BIOLOGY, subject("medical-model-test/bio-p1-set01.html")) // উদ্ভিদবিজ্ঞান
        assertEquals(PracticeSubject.BIOLOGY, subject("retina-exam/pf-zoology-jamuna.html")) // প্রাণিবিজ্ঞান
        assertEquals(PracticeSubject.BIOLOGY, subject("bio-ch9-deep/part1-drill.html")) // only the path says so
        assertEquals(PracticeSubject.BIOLOGY, subject("biology/Biology-Sniper-Exam.html")) // বায়োলজি
        assertEquals(PracticeSubject.CHEMISTRY, subject("medical-model-test/chem-p1-set01.html"))
        assertEquals(PracticeSubject.CHEMISTRY, subject("brain/chem-c01-exam.html"))
        assertEquals(PracticeSubject.PHYSICS, subject("medical-model-test/phy-p2-set01.html"))
        assertEquals(PracticeSubject.PHYSICS, subject("medical-model-test/chart-phy-01.html"))
        assertEquals(PracticeSubject.PHYSICS, subject("physics/Physics-Flashcards.html"))
        assertEquals(PracticeSubject.ENGLISH, subject("class8-admission/english-01.html"))
        assertEquals(PracticeSubject.ENGLISH, subject("retina-exam/pf-english-teesta.html"))
        assertEquals(PracticeSubject.GK, subject("retina-exam/pf-gk-teesta.html"))
        assertEquals(PracticeSubject.GK, subject("gk/GK-ModelTest.html"))
        assertEquals(PracticeSubject.BANGLA, subject("class8-admission/bangla-01.html"))
        assertEquals(PracticeSubject.MATH, subject("class8-admission/math-01.html"))
        // Plain "বিজ্ঞান" must not be mistaken for জীববিজ্ঞান or পদার্থবিজ্ঞান, and the other way round.
        assertEquals(PracticeSubject.SCIENCE, subject("class8-admission/science-01.html"))
    }

    @Test
    fun `subject keywords match either encoding of the Bengali letter YYA`() {
        val composed = "রসা\u09DFন · পেপার ফাইনাল"
        val decomposed = "রসা\u09AF\u09BCন · পেপার ফাইনাল"
        assertTrue(composed != decomposed)
        assertEquals(Normalizer.normalize(composed, Normalizer.Form.NFC), Normalizer.normalize(decomposed, Normalizer.Form.NFC))
        assertEquals(PracticeSubject.CHEMISTRY, PracticeCatalog.subjectOf(composed))
        assertEquals(PracticeSubject.CHEMISTRY, PracticeCatalog.subjectOf(decomposed))
        assertEquals(
            PracticeGroup.SUBJECT_TEST,
            PracticeCatalog.groupOf(custom("বিষ\u09DFভিত্তিক টেস্ট", "x/t1.html", "টেস্ট ১")),
        )
        assertEquals(
            PracticeGroup.SUBJECT_TEST,
            PracticeCatalog.groupOf(custom("বিষ\u09AF\u09BCভিত্তিক টেস্ট", "x/t1.html", "টেস্ট ১")),
        )
    }

    @Test
    fun `Bangladesh in a name is not the subject Bangla`() {
        assertEquals(PracticeSubject.MIXED, PracticeCatalog.subjectOf("বাংলাদেশ বিষয়াবলি টেস্ট"))
        assertEquals(PracticeSubject.BANGLA, PracticeCatalog.subjectOf("বাংলা ব্যাকরণ টেস্ট"))
    }

    @Test
    fun `an attempt on a page outside the catalog gets its subject from title and URL`() {
        val hubPage = SiteUrls.resolve("retinaqb/chem-ch03-test.html")
        assertEquals(PracticeSubject.CHEMISTRY, PracticeCatalog.subjectOf(hubPage, "অধ্যায় ৩ টেস্ট", page = null))
        assertEquals(PracticeSubject.ENGLISH, PracticeCatalog.subjectOf(hubPage, "English Grammar টেস্ট", page = null))
        assertEquals(PracticeSubject.MIXED, PracticeCatalog.subjectOf("https://example.com/a.html", "কোচিং পরীক্ষা", page = null))
        // A known page wins over whatever title the attempt was stored with.
        val known = page("class8-admission/math-01.html")
        assertEquals(PracticeSubject.MATH, PracticeCatalog.subjectOf(known.url, "পুরোনো নাম", known))
    }

    @Test
    fun `question count and time limit are read from the site description`() {
        val full = page("medical-model-test/full-01.html")
        assertEquals(100, PracticeCatalog.questionCount(full.desc))
        assertEquals(60, PracticeCatalog.timeLimitMinutes(full.desc))
        assertEquals(54, PracticeCatalog.questionCount(page("class8-admission/bangla-01.html").desc))
        assertEquals(635, PracticeCatalog.questionCount(page("gk/GK-ModelTest.html").desc)) // "৬৩৫ প্রশ্নের মডেল টেস্ট"
        assertEquals(100, PracticeCatalog.questionCount("১০০টি প্রশ্ন"))
        assertNull(PracticeCatalog.questionCount("উল্টে দেখার কার্ড"))
        assertNull(PracticeCatalog.timeLimitMinutes("৫৪ প্রশ্ন; সাবমিটের পর ব্যাখ্যা"))
    }

    @Test
    fun `the exam name from settings picks the sections to start from`() {
        assertEquals("medical-model-test", PracticeCatalog.examTrackSections("মেডিকেল ভর্তি পরীক্ষা ২০২৭").first())
        assertEquals("medical-model-test", PracticeCatalog.examTrackSections("MBBS Admission").first())
        assertEquals(listOf("class8-admission"), PracticeCatalog.examTrackSections("অষ্টম শ্রেণি ভর্তি"))
        assertEquals(listOf("class8-admission"), PracticeCatalog.examTrackSections("Class 8 admission"))
        assertEquals(listOf("class8-admission"), PracticeCatalog.examTrackSections("৮ম শ্রেণির ভর্তি"))
        assertEquals(emptyList<String>(), PracticeCatalog.examTrackSections(""))
        assertEquals(emptyList<String>(), PracticeCatalog.examTrackSections("বিশ্ববিদ্যালয় ভর্তি"))
        // Every suggested section really exists and has something to practise.
        for (id in PracticeCatalog.examTrackSections("মেডিকেল") + PracticeCatalog.examTrackSections("অষ্টম")) {
            assertTrue(id, catalog.section(id)!!.pages.any { it.isPractice })
        }
    }
}
