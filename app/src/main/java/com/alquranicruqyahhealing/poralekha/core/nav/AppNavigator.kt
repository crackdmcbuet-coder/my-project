package com.alquranicruqyahhealing.poralekha.core.nav

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.model.CatalogPage
import kotlin.random.Random

/**
 * The only way screens move around the app. Get it with `LocalAppNavigator.current`.
 * Previews and tests can provide [NoOpAppNavigator] (or a subclass that records calls).
 */
interface AppNavigator {
    /**
     * Switches to a bottom-navigation tab, keeping each tab's own back stack. For the tab the
     * student is already in, goes back to its first screen.
     */
    fun openTab(tab: TopLevelTab)

    /**
     * Shows the first screen of [tab], whatever was open there before. For buttons that promise
     * that screen ("পড়ার তালিকায় যাও"), as opposed to the bottom bar.
     */
    fun openTabRoot(tab: TopLevelTab) = openTab(tab)

    /** Opens a site page in the in-app reader. PDF URLs are sent to the PDF viewer. */
    fun openReader(url: String, title: String = "")

    /**
     * Opens a site URL that arrived from outside the app. Unlike [openReader] it is always a new
     * wish: a reader already on screen goes to [url] even if that is where it once started.
     */
    fun openLink(url: String) = openReader(url)

    fun openPdf(url: String, title: String = "")

    /** Opens a catalog page in the right viewer for its type. */
    fun openPage(page: CatalogPage) = openReader(page.url, page.name)

    fun openSection(sectionId: String)
    fun openSearch(query: String? = null)
    fun openBookmarks()
    fun openHistory()
    fun openDownloads()
    fun openNotes()

    /** [noteId] null creates a new note, optionally attached to a page. */
    fun openNoteEditor(noteId: Long? = null, pageUrl: String? = null, pageTitle: String? = null)

    fun openDecks()
    fun openDeck(deckId: Long)

    /** [deckId] null reviews the due cards of every deck. */
    fun openReview(deckId: Long? = null)

    fun openTimer()
    fun openPlanner()
    fun openExamHistory()
    fun openSettings()
    fun openAbout()
    fun openBackup()

    /** Goes back one screen. @return false when there was nothing to go back to. */
    fun back(): Boolean
}

/** Does nothing; for previews and tests. */
open class NoOpAppNavigator : AppNavigator {
    override fun openTab(tab: TopLevelTab) {}
    override fun openReader(url: String, title: String) {}
    override fun openPdf(url: String, title: String) {}
    override fun openSection(sectionId: String) {}
    override fun openSearch(query: String?) {}
    override fun openBookmarks() {}
    override fun openHistory() {}
    override fun openDownloads() {}
    override fun openNotes() {}
    override fun openNoteEditor(noteId: Long?, pageUrl: String?, pageTitle: String?) {}
    override fun openDecks() {}
    override fun openDeck(deckId: Long) {}
    override fun openReview(deckId: Long?) {}
    override fun openTimer() {}
    override fun openPlanner() {}
    override fun openExamHistory() {}
    override fun openSettings() {}
    override fun openAbout() {}
    override fun openBackup() {}
    override fun back(): Boolean = false
}

/** The real navigator, on top of the app's NavController. */
class NavControllerAppNavigator(private val nav: NavHostController) : AppNavigator {

    override fun openTab(tab: TopLevelTab) {
        // Saving and restoring the stack of the tab we are in would change nothing on screen.
        if (tab == currentTab()) nav.popBackStack(tab.route, inclusive = false) else switchTo(tab, restore = true)
    }

    override fun openTabRoot(tab: TopLevelTab) {
        if (tab == currentTab()) {
            nav.popBackStack(tab.route, inclusive = false)
        } else {
            nav.clearBackStack(tab.route)
            switchTo(tab, restore = false)
        }
    }

    private fun switchTo(tab: TopLevelTab, restore: Boolean) {
        nav.navigate(tab.route) {
            popUpTo(nav.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = restore
        }
    }

    /** Home is the start destination and so always at the bottom; at most one other tab sits on it. */
    private fun currentTab(): TopLevelTab =
        TopLevelTab.entries.firstOrNull { it != TopLevelTab.HOME && isOnStack(it) } ?: TopLevelTab.HOME

    private fun isOnStack(tab: TopLevelTab): Boolean = try {
        nav.getBackStackEntry(tab.route)
        true
    } catch (_: IllegalArgumentException) {
        false
    }

    override fun openLink(url: String) {
        // Random, so it also differs from a number restored after the process was killed.
        if (SiteUrls.isPdf(url)) openPdf(url) else go(Routes.Reader(url = url, request = Random.nextLong()))
    }

    override fun openReader(url: String, title: String) {
        if (SiteUrls.isPdf(url)) openPdf(url, title) else go(Routes.Reader(url = url, title = title))
    }

    override fun openPdf(url: String, title: String) = go(Routes.Pdf(url = url, title = title))

    override fun openSection(sectionId: String) = go(Routes.Section(sectionId))
    override fun openSearch(query: String?) = go(Routes.Search(query.orEmpty()))
    override fun openBookmarks() = go(Routes.Bookmarks)
    override fun openHistory() = go(Routes.History)
    override fun openDownloads() = go(Routes.Downloads)
    override fun openNotes() = go(Routes.Notes)

    override fun openNoteEditor(noteId: Long?, pageUrl: String?, pageTitle: String?) =
        go(Routes.NoteEditor(noteId ?: Routes.NO_ID, pageUrl.orEmpty(), pageTitle.orEmpty()))

    override fun openDecks() = go(Routes.Decks)
    override fun openDeck(deckId: Long) = go(Routes.Deck(deckId))
    override fun openReview(deckId: Long?) = go(Routes.Review(deckId ?: Routes.NO_ID))
    override fun openTimer() = go(Routes.Timer)
    override fun openPlanner() = go(Routes.Planner)
    override fun openExamHistory() = go(Routes.ExamHistory)
    override fun openSettings() = go(Routes.Settings)
    override fun openAbout() = go(Routes.About)
    override fun openBackup() = go(Routes.Backup)

    /** Never pops the start destination, so the graph cannot end up empty. */
    override fun back(): Boolean = nav.previousBackStackEntry != null && nav.popBackStack()

    private fun go(route: Any) {
        nav.navigate(route) { launchSingleTop = true }
    }
}

val LocalAppNavigator = staticCompositionLocalOf<AppNavigator> {
    error("LocalAppNavigator is not provided: wrap the content in the app shell or provide NoOpAppNavigator")
}
