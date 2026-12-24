package com.alquranicruqyahhealing.poralekha.feature.practice

import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogCodec
import com.alquranicruqyahhealing.poralekha.core.catalog.RawCatalog
import com.alquranicruqyahhealing.poralekha.core.catalog.RawPage
import com.alquranicruqyahhealing.poralekha.core.catalog.RawSection
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PracticePlannerTest {
    /** Three sections: class 8 (2 tests), medical (3 tests), a biology chapter (a reading page + a drill). */
    private val catalog: Catalog = CatalogCodec.build(
        RawCatalog(
            source = SiteUrls.SITE_URL,
            sections = listOf(
                RawSection(
                    "🏫", "অষ্টম শ্রেণি", "",
                    listOf(
                        RawPage("class8-admission/bangla-01.html", "বিষয়ভিত্তিক টেস্ট", "বাংলা · মডেল টেস্ট ১", "৫৪ প্রশ্ন"),
                        RawPage("class8-admission/full-01.html", "পূর্ণাঙ্গ মডেল টেস্ট", "পূর্ণাঙ্গ মডেল টেস্ট ১", "১০০ প্রশ্ন"),
                    ),
                ),
                RawSection(
                    "🩺", "মেডিকেল মডেল টেস্ট", "",
                    listOf(
                        RawPage("medical-model-test/full-01.html", "ফুল মডেল টেস্ট", "ফুল মডেল টেস্ট ১", "১০০ প্রশ্ন, ৬০ মিনিট"),
                        RawPage("medical-model-test/full-02.html", "ফুল মডেল টেস্ট", "ফুল মডেল টেস্ট ২", "১০০ প্রশ্ন, ৬০ মিনিট"),
                        RawPage("medical-model-test/pyq-01.html", "বিগত প্রশ্নের মডেল টেস্ট", "বিগত প্রশ্নের মডেল টেস্ট ১"),
                    ),
                ),
                RawSection(
                    "🧬", "অধ্যায় ৯", "",
                    listOf(
                        RawPage("bio-ch9-deep/part1-reference.html", "রেফারেন্স", "Part 1 — রেফারেন্স"),
                        RawPage("bio-ch9-deep/part1-drill.html", "ড্রিল", "Part 1 — প্রস্বেদন প্রবাহ"),
                    ),
                ),
            ),
        ),
    )

    private fun key(href: String) = SiteUrls.normalise(SiteUrls.resolve(href))

    private fun state(href: String, seconds: Long = 0, opened: Boolean = false, done: Boolean = false) =
        PageStateEntity(
            url = key(href),
            title = href,
            lastOpenedAt = if (opened) 1_000L else 0L,
            openCount = if (opened) 1 else 0,
            totalSeconds = seconds,
            done = done,
        )

    private var nextId = 1L

    private fun attempt(href: String, score: Double, takenAt: Long, total: Double = 100.0, title: String = href) =
        ExamAttemptEntity(id = nextId++, url = key(href), title = title, takenAt = takenAt, score = score, total = total)

    private fun items(states: List<PageStateEntity> = emptyList(), attempts: List<ExamAttemptEntity> = emptyList()) =
        PracticePlanner.buildItems(catalog, states.associateBy { it.url }, attempts.groupBy { it.url })

    @Test
    fun `items are the practice pages in catalog order with shelf and subject`() {
        val items = items()
        assertEquals(
            listOf(
                "class8-admission/bangla-01.html",
                "class8-admission/full-01.html",
                "medical-model-test/full-01.html",
                "medical-model-test/full-02.html",
                "medical-model-test/pyq-01.html",
                "bio-ch9-deep/part1-drill.html",
            ),
            items.map { it.page.href },
        )
        assertEquals(PracticeGroup.SUBJECT_TEST, items[0].group)
        assertEquals(PracticeSubject.BANGLA, items[0].subject)
        assertEquals(PracticeGroup.DRILL, items[5].group)
        assertEquals(PracticeSubject.BIOLOGY, items[5].subject)
        assertEquals(key("class8-admission/bangla-01.html"), items[0].url)
        assertEquals(setOf(TestStatus.NOT_STARTED), items.map { it.status }.toSet())
    }

    @Test
    fun `status is opened once touched and done with a result or a done mark`() {
        val items = items(
            states = listOf(
                state("class8-admission/bangla-01.html", opened = true),
                state("class8-admission/full-01.html", done = true),
                state("medical-model-test/full-02.html", seconds = 40),
            ),
            attempts = listOf(
                attempt("medical-model-test/full-01.html", 60.0, takenAt = 100),
                attempt("medical-model-test/full-01.html", 85.0, takenAt = 200),
                attempt("medical-model-test/full-01.html", 72.0, takenAt = 300),
            ),
        ).associateBy { it.page.href }

        assertEquals(TestStatus.OPENED, items.getValue("class8-admission/bangla-01.html").status)
        assertEquals(TestStatus.DONE, items.getValue("class8-admission/full-01.html").status)
        assertNull(items.getValue("class8-admission/full-01.html").lastPercent)
        assertEquals(TestStatus.OPENED, items.getValue("medical-model-test/full-02.html").status)
        assertEquals(TestStatus.NOT_STARTED, items.getValue("medical-model-test/pyq-01.html").status)

        val scored = items.getValue("medical-model-test/full-01.html")
        assertEquals(TestStatus.DONE, scored.status)
        assertEquals(3, scored.attemptCount)
        assertEquals(85.0, scored.bestPercent!!, 1e-9)
        assertEquals(72.0, scored.lastPercent!!, 1e-9)
        assertEquals(300L, scored.lastAttemptAt)

        // A state row that only exists because the page was bookmarked/marked earlier and cleared again.
        assertEquals(TestStatus.NOT_STARTED, PracticePlanner.statusOf(state("x/y.html"), hasAttempts = false))
        assertEquals(TestStatus.NOT_STARTED, PracticePlanner.statusOf(null, hasAttempts = false))
    }

    @Test
    fun `study time is summed per section, including hub pages outside the catalog`() {
        val seconds = PracticePlanner.secondsBySection(
            catalog,
            listOf(
                state("medical-model-test/full-02.html", seconds = 300),
                state("medical-model-test/full-01.html", seconds = 1_200),
                state("bio-ch9-deep/part1-reference.html", seconds = 900),
                state("bio-ch9-deep/not-in-catalog.html", seconds = 100),
                state("retinaqb/ch01.html", seconds = 50),
                state("class8-admission/full-01.html", seconds = 0),
                PageStateEntity(url = "https://example.com/elsewhere.html", title = "x", totalSeconds = 999),
            ),
        )
        assertEquals(mapOf("medical-model-test" to 1_500L, "bio-ch9-deep" to 1_000L, "retinaqb" to 50L), seconds)
    }

    @Test
    fun `with nothing studied the suggestion is the first test of the catalog`() {
        val suggestion = PracticePlanner.suggest(items(), emptyMap())!!
        assertEquals("class8-admission/bangla-01.html", suggestion.item.page.href)
        assertEquals(SuggestionReason.START_HERE, suggestion.reason)
    }

    @Test
    fun `the exam named in settings decides where a new student starts`() {
        val suggestion = PracticePlanner.suggest(items(), emptyMap(), examTrackSections = listOf("retina-exam", "medical-model-test"))!!
        assertEquals("medical-model-test/full-01.html", suggestion.item.page.href)
        assertEquals(SuggestionReason.EXAM_TRACK, suggestion.reason)
    }

    @Test
    fun `the suggestion is the next unfinished test of the most studied section`() {
        val states = listOf(
            state("medical-model-test/full-01.html", seconds = 2_000, opened = true),
            state("bio-ch9-deep/part1-reference.html", seconds = 500),
        )
        val attempts = listOf(attempt("medical-model-test/full-01.html", 70.0, takenAt = 10))
        val seconds = PracticePlanner.secondsBySection(catalog, states)

        val suggestion = PracticePlanner.suggest(items(states, attempts), seconds, examTrackSections = listOf("class8-admission"))!!
        assertEquals("medical-model-test/full-02.html", suggestion.item.page.href)
        assertEquals(SuggestionReason.MOST_STUDIED, suggestion.reason)
    }

    @Test
    fun `a finished section hands over to the next most studied one`() {
        val states = listOf(
            state("medical-model-test/full-01.html", seconds = 2_000, done = true),
            state("bio-ch9-deep/part1-reference.html", seconds = 500),
            state("medical-model-test/full-02.html", done = true),
            state("medical-model-test/pyq-01.html", done = true),
        )
        val suggestion = PracticePlanner.suggest(items(states), PracticePlanner.secondsBySection(catalog, states))!!
        assertEquals("bio-ch9-deep/part1-drill.html", suggestion.item.page.href)
        assertEquals(SuggestionReason.MOST_STUDIED, suggestion.reason)
    }

    @Test
    fun `equally studied sections fall back to catalog order and the pick never changes between calls`() {
        val seconds = mapOf("bio-ch9-deep" to 600L, "medical-model-test" to 600L)
        val first = PracticePlanner.suggest(items(), seconds)!!
        assertEquals("medical-model-test/full-01.html", first.item.page.href)
        repeat(20) { assertEquals(first, PracticePlanner.suggest(items(), seconds)) }
    }

    @Test
    fun `when everything is finished the weakest latest result is suggested for a retry`() {
        val hrefs = items().map { it.page.href }
        val attempts = hrefs.mapIndexed { i, href -> attempt(href, score = 90.0 - i, takenAt = 100L + i) } +
            attempt("medical-model-test/full-02.html", 35.0, takenAt = 999) // latest result of this test is the lowest
        val suggestion = PracticePlanner.suggest(items(attempts = attempts), emptyMap())!!
        assertEquals("medical-model-test/full-02.html", suggestion.item.page.href)
        assertEquals(SuggestionReason.RETRY_WEAKEST, suggestion.reason)
    }

    @Test
    fun `there is nothing to suggest without practice pages or once all are marked done without scores`() {
        assertNull(PracticePlanner.suggest(emptyList(), emptyMap()))
        val allDone = items().map { state(it.page.href, done = true) }
        assertNull(PracticePlanner.suggest(items(allDone), emptyMap()))
    }

    @Test
    fun `weak spots are tests whose latest result is under sixty percent, weakest first`() {
        val attempts = listOf(
            attempt("medical-model-test/full-01.html", 30.0, takenAt = 100, title = "ফুল মডেল টেস্ট ১"),
            attempt("medical-model-test/full-01.html", 45.0, takenAt = 300, title = "ফুল মডেল টেস্ট ১"),
            attempt("medical-model-test/full-02.html", 40.0, takenAt = 100),
            attempt("medical-model-test/full-02.html", 75.0, takenAt = 200), // improved: no longer weak
            attempt("class8-admission/bangla-01.html", 21.0, takenAt = 150, total = 54.0), // 38.9%
            attempt("retinaqb/ch01-test.html", 59.9, takenAt = 400, title = "হাবের ভেতরের টেস্ট"), // not in the catalog
            attempt("medical-model-test/pyq-01.html", 60.0, takenAt = 500), // exactly 60 is fine
        )
        val weak = PracticePlanner.weakSpots(attempts)

        assertEquals(
            listOf(key("class8-admission/bangla-01.html"), key("medical-model-test/full-01.html"), key("retinaqb/ch01-test.html")),
            weak.map { it.url },
        )
        val full01 = weak[1]
        assertEquals("ফুল মডেল টেস্ট ১", full01.title)
        assertEquals(45.0, full01.lastPercent, 1e-9)
        assertEquals(45.0, full01.bestPercent, 1e-9)
        assertEquals(2, full01.attemptCount)
        assertEquals(300L, full01.lastAttemptAt)
        assertEquals("হাবের ভেতরের টেস্ট", weak[2].title)

        assertEquals(1, PracticePlanner.weakSpots(attempts, limit = 1).size)
        assertEquals(emptyList<WeakSpot>(), PracticePlanner.weakSpots(emptyList()))
    }
}
