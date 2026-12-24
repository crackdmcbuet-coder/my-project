package com.alquranicruqyahhealing.poralekha.feature.home

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.AppSettings
import com.alquranicruqyahhealing.poralekha.core.data.Streak
import com.alquranicruqyahhealing.poralekha.core.data.TestClock
import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import com.alquranicruqyahhealing.poralekha.core.util.Days
import com.alquranicruqyahhealing.poralekha.feature.library.PageMarks
import com.alquranicruqyahhealing.poralekha.feature.library.TestSupport
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeLogicTest {
    private val dhaka = TestClock.DHAKA
    private val today = Days.of(2026, 12, 24)
    private fun at(hour: Int, minute: Int = 0) = Days.startMillis(today, dhaka) + hour * 3_600_000L + minute * 60_000L

    @Test
    fun `the hour is the local one, not UTC`() {
        assertEquals(10, HomeLogic.hourOfDay(at(10), dhaka))
        assertEquals(0, HomeLogic.hourOfDay(at(0), dhaka))
        assertEquals(23, HomeLogic.hourOfDay(at(23, 59), dhaka))
        assertEquals(4, HomeLogic.hourOfDay(at(10), TimeZone.getTimeZone("UTC")))
        // Before 1970 in UTC terms the remainder must still be a clock hour.
        assertEquals(18, HomeLogic.hourOfDay(-6 * 3_600_000L, TimeZone.getTimeZone("UTC")))
    }

    @Test
    fun `the greeting follows the time of day and uses the name when there is one`() {
        assertEquals("শুভ সকাল!", HomeLogic.greeting(4, ""))
        assertEquals("শুভ সকাল, সাবিত!", HomeLogic.greeting(11, "  সাবিত "))
        assertEquals("শুভ দুপুর!", HomeLogic.greeting(12, " "))
        assertEquals("শুভ বিকাল, রিমা!", HomeLogic.greeting(16, "রিমা"))
        assertEquals("শুভ সন্ধ্যা!", HomeLogic.greeting(19, ""))
        assertEquals("শুভ রাত্রি!", HomeLogic.greeting(20, ""))
        assertEquals("শুভ রাত্রি!", HomeLogic.greeting(3, ""))
    }

    @Test
    fun `the goal ring fills from zero to one and never beyond`() {
        assertEquals(0f, HomeLogic.goalFraction(0, 60), 0f)
        assertEquals(0.25f, HomeLogic.goalFraction(900, 60), 0.0001f)
        assertEquals(1f, HomeLogic.goalFraction(3600, 60), 0f)
        assertEquals(1f, HomeLogic.goalFraction(9000, 60), 0f)
        assertEquals(0f, HomeLogic.goalFraction(-5, 60), 0f)
        // A broken goal of zero minutes must not divide by zero.
        assertEquals(1f, HomeLogic.goalFraction(60, 0), 0f)
    }

    @Test
    fun `the goal line says what is left`() {
        assertEquals("আজকের লক্ষ্য ১ ঘ — শুরু করে দাও", HomeLogic.goalLine(0, 60))
        assertEquals("আজকের লক্ষ্য ৪৫ মি — শুরু করে দাও", HomeLogic.goalLine(0, 45))
        assertEquals("লক্ষ্য পূরণে আর ৪৫ মি বাকি", HomeLogic.goalLine(900, 60))
        assertEquals("লক্ষ্য পূরণে আর ১ ঘ ৩০ মি বাকি", HomeLogic.goalLine(1800, 120))
        // 20 seconds short is "1 minute left", never "0 minutes left".
        assertEquals("লক্ষ্য পূরণে আর ১ মি বাকি", HomeLogic.goalLine(3580, 60))
        assertEquals("আজকের লক্ষ্য পূরণ হয়েছে — দারুণ!", HomeLogic.goalLine(3600, 60))
        assertEquals("আজকের লক্ষ্য পূরণ হয়েছে — দারুণ!", HomeLogic.goalLine(8000, 60))
    }

    @Test
    fun `the streak line`() {
        assertEquals("আজ পড়লেই ধারা শুরু", HomeLogic.streakLine(Streak()))
        assertEquals("১ দিনের ধারা", HomeLogic.streakLine(Streak(current = 1, longest = 4)))
        assertEquals("টানা ১২ দিনের ধারা", HomeLogic.streakLine(Streak(current = 12, longest = 12)))
    }

    @Test
    fun `the exam countdown appears with a date and leaves a week after the exam`() {
        assertNull(HomeLogic.examLine("মেডিকেল ভর্তি পরীক্ষা", null, today))
        assertEquals("মেডিকেল ভর্তি পরীক্ষা · আর ১২ দিন", HomeLogic.examLine(" মেডিকেল ভর্তি পরীক্ষা ", today + 12, today))
        assertEquals("পরীক্ষা · আর ১ দিন", HomeLogic.examLine("", today + 1, today))
        assertEquals("পরীক্ষা · আজই পরীক্ষা", HomeLogic.examLine("  ", today, today))
        assertEquals("ঢাবি ক ইউনিট · পরীক্ষা শেষ", HomeLogic.examLine("ঢাবি ক ইউনিট", today - 7, today))
        assertNull(HomeLogic.examLine("ঢাবি ক ইউনিট", today - 8, today))
    }

    @Test
    fun `the state is assembled from settings, catalog and study data`() {
        val catalog = TestSupport.small()
        fun url(href: String) = SiteUrls.resolve(href)
        val now = at(17, 30)
        val recent = listOf(
            PageStateEntity(url = url("gk/gk-model-test-01.html"), title = "জিকে মডেল টেস্ট ১", lastOpenedAt = now - 60_000, openCount = 2, scrollPercent = 40),
            PageStateEntity(url = url("biology/Biology-OneLine.html"), title = "জীববিজ্ঞান ওয়ান-লাইন", lastOpenedAt = now - 3_600_000, openCount = 1, done = true),
        )
        val bookmarks = (1..5).map { BookmarkEntity(url = url("gk/b$it.html"), title = "বুকমার্ক ${Bn.num(it)}", createdAt = now - it) } +
            BookmarkEntity(url = url("gk/Medical-GK-Master.pdf"), title = "", createdAt = 1)
        val marks = PageMarks.from(recent, bookmarks, emptyList())
        val tasks = listOf(
            PlannerTaskEntity(id = 1, title = "জীববিজ্ঞান রিভিশন", date = "2026-12-24", createdAt = now),
            PlannerTaskEntity(id = 2, title = "মডেল টেস্ট ১", date = "2026-12-24", done = true, createdAt = now),
        )

        val state = HomeLogic.build(
            settings = AppSettings(userName = "রিমা", examName = "মেডিকেল", examDate = today + 30, dailyGoalMinutes = 90, lastCatalogRefreshAt = 777L),
            catalog = catalog,
            loaded = true,
            marks = marks,
            study = StudyPart(todaySeconds = 1500, streak = Streak(3, 9), recent = recent, bookmarks = bookmarks),
            tools = ToolsPart(dueCards = 14, tasks = tasks),
            newPages = catalog.pages.take(1),
            refreshing = true,
            now = now,
            zone = dhaka,
        )

        assertFalse(state.loading)
        assertEquals("রিমা", state.userName)
        assertEquals(17, state.hour)
        assertEquals(today, state.today)
        assertEquals(now, state.now)
        assertEquals(today + 30, state.examDate)
        assertEquals(1500L, state.todaySeconds)
        assertEquals(90, state.goalMinutes)
        assertEquals(Streak(3, 9), state.streak)
        assertEquals(14, state.dueCards)
        assertEquals(1, state.pendingTasks)
        assertEquals(2, state.sections.size)
        assertEquals(6, state.pageCount)
        assertEquals(mapOf("biology" to 1), state.doneBySection)
        assertEquals(777L, state.lastRefreshAt)
        assertTrue(state.refreshing)
        assertEquals(1, state.newPages.size)

        assertEquals(listOf("জিকে মডেল টেস্ট ১", "জীববিজ্ঞান ওয়ান-লাইন"), state.recent.map { it.title })
        assertEquals(ContentType.TEST, state.recent[0].type)
        assertEquals(40, state.recent[0].badges.scrollPercent)
        assertTrue(state.recent[1].badges.done)
        assertEquals("সাধারণ জ্ঞান", state.recent[0].sectionTitle)

        assertEquals(6, state.bookmarkCount)
        assertEquals(HomeLogic.BOOKMARK_PREVIEW, state.bookmarks.size)
        assertEquals(listOf("বুকমার্ক ১", "বুকমার্ক ২", "বুকমার্ক ৩"), state.bookmarks.map { it.title })
    }

    @Test
    fun `before the catalog is there the state is loading and empty`() {
        val state = HomeLogic.build(
            settings = AppSettings(),
            catalog = Catalog.EMPTY,
            loaded = false,
            marks = PageMarks.NONE,
            study = StudyPart(0, Streak(), emptyList(), emptyList()),
            tools = ToolsPart(0, emptyList()),
            newPages = emptyList(),
            refreshing = false,
            now = at(8),
            zone = dhaka,
        )
        assertTrue(state.loading)
        assertTrue(state.sections.isEmpty())
        assertEquals(0, state.pageCount)
        assertEquals("", state.userName)
        assertNull(state.examDate)
        assertEquals(60, state.goalMinutes)
    }
}
