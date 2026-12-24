package com.alquranicruqyahhealing.poralekha.core.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.Construction
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

/**
 * Type-safe navigation routes (Navigation Compose + kotlinx.serialization). String arguments
 * such as URLs are encoded by the navigation library. Screens never navigate with these
 * directly: they call [AppNavigator].
 */
object Routes {
    /** "No id" marker for optional Long arguments. */
    const val NO_ID = -1L

    @Serializable data object Home
    @Serializable data object Library
    @Serializable data object Practice
    @Serializable data object Tools
    @Serializable data object Progress

    /** [request] tells two wishes for the same [url] apart; see [AppNavigator.openLink]. */
    @Serializable data class Reader(val url: String, val title: String = "", val request: Long = 0L)
    @Serializable data class Pdf(val url: String, val title: String = "")
    @Serializable data class Section(val sectionId: String)
    @Serializable data class Search(val query: String = "")
    @Serializable data object Bookmarks
    @Serializable data object History
    @Serializable data object Downloads
    @Serializable data object Notes
    @Serializable data class NoteEditor(val noteId: Long = NO_ID, val pageUrl: String = "", val pageTitle: String = "")
    @Serializable data object Decks
    @Serializable data class Deck(val deckId: Long)
    @Serializable data class Review(val deckId: Long = NO_ID)
    @Serializable data object Timer
    @Serializable data object Planner
    @Serializable data object ExamHistory
    @Serializable data object Settings
    @Serializable data object About
    @Serializable data object Backup
}

/** The five bottom-navigation tabs, in display order. */
enum class TopLevelTab(
    val route: Any,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
) {
    HOME(Routes.Home, "হোম", Icons.Outlined.Home, Icons.Filled.Home),
    LIBRARY(Routes.Library, "পড়ো", Icons.AutoMirrored.Outlined.MenuBook, Icons.AutoMirrored.Filled.MenuBook),
    PRACTICE(Routes.Practice, "অনুশীলন", Icons.Outlined.Quiz, Icons.Filled.Quiz),
    TOOLS(Routes.Tools, "টুলস", Icons.Outlined.Construction, Icons.Filled.Construction),
    PROGRESS(Routes.Progress, "প্রগ্রেস", Icons.Outlined.Insights, Icons.Filled.Insights),
}
