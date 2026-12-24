package com.alquranicruqyahhealing.poralekha.feature.reader

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ReadingTrackerTest {
    private val minute = 60_000L

    @Test
    fun `time counts only between start and stop`() {
        val timer = ReadingTimer()
        assertEquals(0, timer.takeSeconds(10_000))
        timer.start(10_000)
        assertTrue(timer.isRunning)
        assertEquals(30, timer.takeSeconds(40_000))
        timer.stop(50_000)
        assertFalse(timer.isRunning)
        assertEquals(10, timer.takeSeconds(500_000))
        assertEquals(0, timer.takeSeconds(900_000))
    }

    @Test
    fun `fractions of a second are carried over, not lost`() {
        val timer = ReadingTimer()
        timer.start(0)
        assertEquals(1, timer.takeSeconds(1_600))
        assertEquals(1, timer.takeSeconds(2_500)) // 0.6 s left over + 0.9 s
        assertEquals(0, timer.takeSeconds(2_900))
        assertEquals(1, timer.takeSeconds(3_000))
    }

    @Test
    fun `an untouched phone stops counting after the idle limit`() {
        val timer = ReadingTimer(idleLimitMs = 5 * minute)
        timer.start(0)
        assertEquals(5 * 60, timer.takeSeconds(40 * minute))
        // Still idle: nothing more.
        assertEquals(0, timer.takeSeconds(50 * minute))
        // A touch brings it back; the gap in between stays uncounted.
        timer.activity(60 * minute)
        assertEquals(60, timer.takeSeconds(61 * minute))
    }

    @Test
    fun `activity keeps a long reading session alive`() {
        val timer = ReadingTimer(idleLimitMs = 5 * minute)
        timer.start(0)
        for (m in 1..30) timer.activity(m * minute)
        assertEquals(30 * 60, timer.takeSeconds(30 * minute))
    }

    @Test
    fun `restarting and repeated starts do not double count`() {
        val timer = ReadingTimer()
        timer.start(0)
        timer.start(5_000)
        timer.stop(10_000)
        timer.stop(20_000)
        timer.activity(25_000) // ignored while stopped
        timer.start(30_000)
        assertEquals(15, timer.takeSeconds(35_000))
    }

    @Test
    fun `discard drops what was counted`() {
        val timer = ReadingTimer()
        timer.start(0)
        timer.discard(20_000)
        assertEquals(5, timer.takeSeconds(25_000))
    }

    @Test
    fun `a clock that goes backwards never produces negative time`() {
        val timer = ReadingTimer()
        timer.start(10_000)
        assertEquals(0, timer.takeSeconds(4_000))
        assertEquals(2, timer.takeSeconds(12_000))
    }

    @Test
    fun `scroll percent of a document`() {
        assertEquals(0, ScrollMath.percent(0, 5000, 1000))
        assertEquals(50, ScrollMath.percent(2000, 5000, 1000))
        assertEquals(100, ScrollMath.percent(4000, 5000, 1000))
        assertEquals(100, ScrollMath.percent(9999, 5000, 1000)) // overscroll
        assertEquals(0, ScrollMath.percent(-40, 5000, 1000))
        assertEquals(33, ScrollMath.percent(1000, 4000, 1000))
    }

    @Test
    fun `a document that does not scroll has no percentage`() {
        assertNull(ScrollMath.percent(0, 800, 1000))
        assertNull(ScrollMath.percent(0, 1000, 1000))
        assertNull(ScrollMath.percent(0, 5000, 0))
    }

    @Test
    fun `stored percent maps back to an offset`() {
        assertEquals(2000, ScrollMath.offsetFor(50, 5000, 1000))
        assertEquals(4000, ScrollMath.offsetFor(140, 5000, 1000))
        assertEquals(0, ScrollMath.offsetFor(50, 800, 1000))
        for (percent in 0..100) {
            assertEquals(percent, ScrollMath.percent(ScrollMath.offsetFor(percent, 81_000, 1_000), 81_000, 1_000))
        }
    }

    @Test
    fun `only a position in the middle of a page is restored`() {
        assertFalse(ScrollMath.shouldRestore(0))
        assertFalse(ScrollMath.shouldRestore(2))
        assertTrue(ScrollMath.shouldRestore(3))
        assertTrue(ScrollMath.shouldRestore(97))
        assertFalse(ScrollMath.shouldRestore(98))
        assertFalse(ScrollMath.shouldRestore(100))
    }

    @Test
    fun `pdf pages and percentages convert both ways`() {
        assertEquals(0, ScrollMath.pageFor(0, 45))
        assertEquals(22, ScrollMath.pageFor(50, 45))
        assertEquals(44, ScrollMath.pageFor(100, 45))
        assertEquals(0, ScrollMath.pageFor(70, 1))
        assertNull(ScrollMath.percentForPage(0, 1))
        assertEquals(0, ScrollMath.percentForPage(0, 45))
        assertEquals(100, ScrollMath.percentForPage(44, 45))
        assertEquals(100, ScrollMath.percentForPage(99, 45))
        for (page in 0 until 45) assertEquals(page, ScrollMath.pageFor(ScrollMath.percentForPage(page, 45)!!, 45))
    }

    @Test
    fun `toolbar hides when scrolling down and returns when scrolling up`() {
        val chrome = ChromeCollapse(thresholdPx = 50, cooldownMs = 300)
        var now = 1_000L
        fun scroll(y: Int, dy: Int): Boolean {
            now += 400
            return chrome.onScroll(y, dy, now)
        }
        assertTrue(scroll(200, 30))   // not far enough yet
        assertFalse(scroll(240, 40))  // 70 px down in total
        assertFalse(scroll(400, 160))
        assertFalse(scroll(380, -20)) // a small wobble up
        assertTrue(scroll(320, -60))
        assertTrue(scroll(300, -20))
    }

    @Test
    fun `toolbar is always there at the top of the page`() {
        val chrome = ChromeCollapse(thresholdPx = 50, cooldownMs = 0)
        assertFalse(chrome.onScroll(500, 500, 10))
        assertTrue(chrome.onScroll(30, -10, 20))
        assertTrue(chrome.onScroll(45, 15, 30))
    }

    @Test
    fun `a change of direction starts the distance over`() {
        val chrome = ChromeCollapse(thresholdPx = 50, cooldownMs = 0)
        assertTrue(chrome.onScroll(300, 40, 1))
        assertTrue(chrome.onScroll(290, -10, 2))
        assertTrue(chrome.onScroll(330, 40, 3)) // only 40 since the turn
        assertFalse(chrome.onScroll(350, 20, 4))
    }

    @Test
    fun `scroll events right after a toggle are ignored`() {
        val chrome = ChromeCollapse(thresholdPx = 50, cooldownMs = 300)
        assertFalse(chrome.onScroll(500, 100, 1_000))
        // The toolbar folding away resizes the page and produces a jump the other way.
        assertFalse(chrome.onScroll(380, -120, 1_100))
        assertTrue(chrome.onScroll(300, -80, 1_400))
        assertTrue(chrome.reset(1_500))
        assertTrue(chrome.onScroll(600, 300, 1_600))
    }
}
