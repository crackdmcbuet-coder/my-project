package com.alquranicruqyahhealing.poralekha.feature.library

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeLeft
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class SwipeToRemoveTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun `a row brought back by undo is in place and can be removed again`() {
        val rows = mutableStateListOf("ক", "খ", "গ")
        compose.setContent {
            PoralekhaTheme(ThemeMode.LIGHT) {
                LazyColumn {
                    items(rows, key = { it }) { row ->
                        SwipeToRemove(onRemove = { rows -= row }) { Text("সারি $row", Modifier.fillMaxWidth().height(64.dp)) }
                    }
                }
            }
        }
        repeat(2) {
            compose.onNodeWithText("সারি খ").performTouchInput { swipeLeft() }
            compose.waitForIdle()
            assertEquals(listOf("ক", "গ"), rows.toList())

            compose.runOnIdle { rows.add(1, "খ") } // undo
            compose.waitForIdle()
            compose.onNodeWithText("সারি খ").assertIsDisplayed()
        }
    }
}
