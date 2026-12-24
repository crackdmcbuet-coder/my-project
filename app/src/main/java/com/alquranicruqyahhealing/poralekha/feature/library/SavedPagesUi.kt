package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

/** Wraps a list row so that swiping it sideways removes it (a red bin shows underneath). */
@Composable
fun SwipeToRemove(onRemove: () -> Unit, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val state = rememberSwipeToDismissBoxState()
    SwipeToDismissBox(
        state = state,
        modifier = modifier,
        onDismiss = { onRemove() },
        backgroundContent = {
            val towardsEnd = state.dismissDirection == SwipeToDismissBoxValue.StartToEnd
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.errorContainer)
                    .padding(horizontal = 24.dp),
                contentAlignment = if (towardsEnd) Alignment.CenterStart else Alignment.CenterEnd,
            ) {
                Icon(Icons.Outlined.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.onErrorContainer)
            }
        },
    ) {
        // An opaque row, so the bin only shows where the row has moved away.
        Surface(color = MaterialTheme.colorScheme.background) { content() }
    }
}

/** Announces each removed item with an undo action. */
@Composable
fun UndoRemovals(
    removed: Flow<SavedPage>,
    host: SnackbarHostState,
    message: String,
    onUndo: (SavedPage) -> Unit,
) {
    LaunchedEffect(removed, host) {
        removed.collect { item ->
            host.currentSnackbarData?.dismiss()
            launch {
                val result = host.showSnackbar(message = message, actionLabel = "ফিরিয়ে আনো")
                if (result == SnackbarResult.ActionPerformed) onUndo(item)
            }
        }
    }
}
