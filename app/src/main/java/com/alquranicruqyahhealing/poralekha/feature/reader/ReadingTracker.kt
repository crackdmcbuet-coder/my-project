package com.alquranicruqyahhealing.poralekha.feature.reader

import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.data.StudyRepository
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import com.alquranicruqyahhealing.poralekha.core.model.ContentClassifier
import kotlin.math.roundToInt

/**
 * Counts foreground reading time. Pure: the caller passes a monotonic clock reading (millis).
 * Time only accrues between [start] and [stop], and stops accruing [idleLimitMs] after the last
 * sign of life from the student ([activity]), so a phone left open on the desk does not turn
 * into hours of "study".
 */
class ReadingTimer(private val idleLimitMs: Long = DEFAULT_IDLE_LIMIT_MS) {
    private var runningSince: Long? = null
    private var lastActivity = 0L
    private var pendingMs = 0L

    val isRunning: Boolean get() = runningSince != null

    fun start(now: Long) {
        if (runningSince != null) return
        runningSince = now
        lastActivity = now
    }

    /** A touch or scroll: the student is still here. Ignored while stopped. */
    fun activity(now: Long) {
        if (runningSince == null) return
        settle(now)
        lastActivity = now
    }

    fun stop(now: Long) {
        settle(now)
        runningSince = null
    }

    /** Whole seconds counted since the last call; the sub-second rest is carried over. */
    fun takeSeconds(now: Long): Int {
        settle(now)
        val seconds = (pendingMs / 1000).coerceAtMost(Int.MAX_VALUE.toLong()).toInt()
        pendingMs -= seconds * 1000L
        return seconds
    }

    /** Throws away what was counted but not taken yet (the page turned out not to be a page). */
    fun discard(now: Long) {
        settle(now)
        pendingMs = 0
    }

    private fun settle(now: Long) {
        val since = runningSince ?: return
        val end = minOf(now, lastActivity + idleLimitMs)
        if (end > since) pendingMs += end - since
        runningSince = maxOf(now, since)
    }

    companion object {
        const val DEFAULT_IDLE_LIMIT_MS = 5 * 60_000L
    }
}

/** Scroll position of a page as a percentage, and back. */
object ScrollMath {
    /**
     * Percent (0..100) scrolled of a document [contentHeight] px tall in a [viewportHeight] px
     * viewport; null when the document does not scroll (nothing meaningful to store).
     */
    fun percent(scrollY: Int, contentHeight: Int, viewportHeight: Int): Int? {
        val range = contentHeight - viewportHeight
        if (viewportHeight <= 0 || range <= 0) return null
        return (scrollY.coerceIn(0, range) * 100.0 / range).roundToInt()
    }

    /** Scroll offset in px for a stored percentage. */
    fun offsetFor(percent: Int, contentHeight: Int, viewportHeight: Int): Int {
        val range = (contentHeight - viewportHeight).coerceAtLeast(0)
        return (range * (percent.coerceIn(0, 100) / 100.0)).roundToInt()
    }

    /** Reopening jumps back only when the student was somewhere in the middle of the page. */
    fun shouldRestore(savedPercent: Int): Boolean = savedPercent in 3..97

    /** Page (0-based) of a [pageCount]-page document for a stored percentage, and back. */
    fun pageFor(percent: Int, pageCount: Int): Int =
        if (pageCount <= 1) 0 else ((pageCount - 1) * (percent.coerceIn(0, 100) / 100.0)).roundToInt()

    fun percentForPage(page: Int, pageCount: Int): Int? =
        if (pageCount <= 1) null else (page.coerceIn(0, pageCount - 1) * 100.0 / (pageCount - 1)).roundToInt()
}

/**
 * Decides when the reader's toolbar gets out of the way: hidden after scrolling down a little,
 * back after scrolling up a little or reaching the top. Pure; [onScroll] returns the new
 * visibility. The short cool-down swallows the scroll events caused by the toolbar's own resize.
 */
class ChromeCollapse(private val thresholdPx: Int, private val cooldownMs: Long = 350L) {
    var visible: Boolean = true
        private set
    private var travel = 0
    private var lastToggleAt = Long.MIN_VALUE / 2

    fun onScroll(scrollY: Int, dy: Int, now: Long): Boolean {
        if (now - lastToggleAt < cooldownMs) {
            travel = 0
            return visible
        }
        if (dy != 0 && (dy > 0) != (travel > 0)) travel = 0
        travel += dy
        when {
            scrollY <= thresholdPx -> set(true, now)
            visible && travel > thresholdPx -> set(false, now)
            !visible && travel < -thresholdPx -> set(true, now)
        }
        return visible
    }

    /** Shows the toolbar again (new page, error, menu…). */
    fun reset(now: Long): Boolean {
        set(true, now)
        return visible
    }

    private fun set(value: Boolean, now: Long) {
        if (visible != value) {
            visible = value
            lastToggleAt = now
        }
        travel = 0
    }
}

/**
 * Connects the reader to [StudyRepository]: page history, reading time and scroll progress.
 * Each page the student lands on is recorded once; time and scroll position are attributed to
 * the page that was on screen when they happened. Call everything from one thread (main);
 * [drain] is synchronous so the last bit of time can still be saved while the screen goes away.
 */
class StudyTracker(
    private val study: StudyRepository,
    private val pageInfo: (String) -> CatalogPage?,
    private val monotonic: () -> Long,
    private val timer: ReadingTimer = ReadingTimer(),
) {
    data class Page(val url: String, val title: String, val practice: Boolean)

    /** What is waiting to be written for one page. */
    data class Pending(val page: Page, val seconds: Int, val scrollPercent: Int?)

    var page: Page? = null
        private set
    private var scrollPercent: Int? = null
    private var savedScrollPercent: Int? = null
    private var active = false

    /**
     * The student landed on [url]. Saves what is pending for the previous page and adds the new
     * one to the history. Returns false when it is the page already being tracked (a reload or
     * an in-page jump), which is not a new visit.
     */
    suspend fun pageOpened(url: String, title: String): Boolean {
        val key = SiteUrls.normalise(url)
        if (page?.url == key) return false
        val previous = drain()
        val info = pageInfo(key)
        val practice = info?.isPractice
            ?: ContentClassifier.classify("", SiteUrls.toHref(key).orEmpty(), title).isPractice
        page = Page(key, info?.name ?: title, practice)
        scrollPercent = null
        savedScrollPercent = null
        if (active) timer.start(monotonic())
        previous?.let { write(it) }
        // A catalog page keeps its catalog name in the history; other pages use their own title.
        study.recordPageOpened(key, title = if (info != null) "" else title)
        return true
    }

    /** No page is on screen any more (error page, checkpoint, off-site…). */
    suspend fun pageClosed() {
        val previous = drain()
        page = null
        timer.stop(monotonic())
        previous?.let { write(it) }
    }

    /** Whether the page is in front of the student right now (resumed, screen on, not covered). */
    fun setActive(value: Boolean) {
        active = value
        val now = monotonic()
        if (value && page != null) timer.start(now) else timer.stop(now)
    }

    fun userActivity() = timer.activity(monotonic())

    /** Current scroll position; null (page does not scroll) keeps the stored value. */
    fun scrolled(percent: Int?) {
        if (page == null || percent == null) return
        scrollPercent = percent.coerceIn(0, 100)
        timer.activity(monotonic())
    }

    /** The page turned out to be a test (a result was submitted): its time counts as practice. */
    fun markPractice() {
        page = page?.copy(practice = true)
    }

    /** Takes what has to be written for the current page, or null when there is nothing new. */
    fun drain(): Pending? {
        val current = page ?: return null
        val seconds = timer.takeSeconds(monotonic())
        val scroll = scrollPercent
        if (seconds <= 0 && scroll == savedScrollPercent) return null
        savedScrollPercent = scroll
        return Pending(current, seconds, scroll)
    }

    suspend fun write(pending: Pending) {
        study.updatePageProgress(pending.page.url, pending.scrollPercent, pending.seconds)
        if (pending.seconds > 0) {
            val source = if (pending.page.practice) StudySource.PRACTICE else StudySource.READING
            study.logSession(source, pending.seconds, pending.page.url, pending.page.title.ifBlank { null })
        }
    }

    suspend fun flush() {
        drain()?.let { write(it) }
    }
}
