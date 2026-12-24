package com.alquranicruqyahhealing.poralekha.core.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.alquranicruqyahhealing.poralekha.feature.flashcards.DeckScreen
import com.alquranicruqyahhealing.poralekha.feature.flashcards.DecksScreen
import com.alquranicruqyahhealing.poralekha.feature.flashcards.ReviewScreen
import com.alquranicruqyahhealing.poralekha.feature.home.HomeScreen
import com.alquranicruqyahhealing.poralekha.feature.library.BookmarksScreen
import com.alquranicruqyahhealing.poralekha.feature.library.HistoryScreen
import com.alquranicruqyahhealing.poralekha.feature.library.LibraryScreen
import com.alquranicruqyahhealing.poralekha.feature.library.SearchScreen
import com.alquranicruqyahhealing.poralekha.feature.library.SectionScreen
import com.alquranicruqyahhealing.poralekha.feature.notes.NoteEditorScreen
import com.alquranicruqyahhealing.poralekha.feature.notes.NotesScreen
import com.alquranicruqyahhealing.poralekha.feature.offline.DownloadsScreen
import com.alquranicruqyahhealing.poralekha.feature.planner.PlannerScreen
import com.alquranicruqyahhealing.poralekha.feature.practice.ExamHistoryScreen
import com.alquranicruqyahhealing.poralekha.feature.practice.PracticeScreen
import com.alquranicruqyahhealing.poralekha.feature.progress.ProgressScreen
import com.alquranicruqyahhealing.poralekha.feature.reader.PdfViewerScreen
import com.alquranicruqyahhealing.poralekha.feature.reader.ReaderScreen
import com.alquranicruqyahhealing.poralekha.feature.settings.AboutScreen
import com.alquranicruqyahhealing.poralekha.feature.settings.BackupScreen
import com.alquranicruqyahhealing.poralekha.feature.settings.SettingsScreen
import com.alquranicruqyahhealing.poralekha.feature.timer.TimerScreen
import com.alquranicruqyahhealing.poralekha.feature.tools.ToolsScreen

/** Every destination of the app. Features are reached only through their entry composables. */
@Composable
fun AppNavHost(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(navController = navController, startDestination = Routes.Home, modifier = modifier) {
        composable<Routes.Home> { HomeScreen() }
        composable<Routes.Library> { LibraryScreen() }
        composable<Routes.Practice> { PracticeScreen() }
        composable<Routes.Tools> { ToolsScreen() }
        composable<Routes.Progress> { ProgressScreen() }

        composable<Routes.Reader> { entry ->
            val route = entry.toRoute<Routes.Reader>()
            ReaderScreen(url = route.url, title = route.title, request = route.request)
        }
        composable<Routes.Pdf> { entry ->
            val route = entry.toRoute<Routes.Pdf>()
            PdfViewerScreen(url = route.url, title = route.title)
        }
        composable<Routes.Section> { entry -> SectionScreen(sectionId = entry.toRoute<Routes.Section>().sectionId) }
        composable<Routes.Search> { entry -> SearchScreen(initialQuery = entry.toRoute<Routes.Search>().query) }
        composable<Routes.Bookmarks> { BookmarksScreen() }
        composable<Routes.History> { HistoryScreen() }
        composable<Routes.Downloads> { DownloadsScreen() }

        composable<Routes.Notes> { NotesScreen() }
        composable<Routes.NoteEditor> { entry ->
            val route = entry.toRoute<Routes.NoteEditor>()
            NoteEditorScreen(
                noteId = route.noteId.takeIf { it != Routes.NO_ID },
                pageUrl = route.pageUrl.ifEmpty { null },
                pageTitle = route.pageTitle.ifEmpty { null },
            )
        }
        composable<Routes.Decks> { DecksScreen() }
        composable<Routes.Deck> { entry -> DeckScreen(deckId = entry.toRoute<Routes.Deck>().deckId) }
        composable<Routes.Review> { entry ->
            ReviewScreen(deckId = entry.toRoute<Routes.Review>().deckId.takeIf { it != Routes.NO_ID })
        }
        composable<Routes.Timer> { TimerScreen() }
        composable<Routes.Planner> { PlannerScreen() }
        composable<Routes.ExamHistory> { ExamHistoryScreen() }

        composable<Routes.Settings> { SettingsScreen() }
        composable<Routes.About> { AboutScreen() }
        composable<Routes.Backup> { BackupScreen() }
    }
}
