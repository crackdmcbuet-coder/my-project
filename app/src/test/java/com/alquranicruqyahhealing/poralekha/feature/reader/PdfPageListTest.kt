package com.alquranicruqyahhealing.poralekha.feature.reader

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.doubleClick
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.pinch
import androidx.compose.ui.test.swipeUp
import androidx.compose.ui.unit.dp
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import com.alquranicruqyahhealing.poralekha.core.ui.theme.PoralekhaTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** The touch handling of the PDF pages, with plain boxes in place of rendered pages. */
@RunWith(RobolectricTestRunner::class)
class PdfPageListTest {
    @get:Rule
    val compose = createComposeRule()

    private var firstVisible = -1
    private var activity = 0

    @Before
    fun setUp() {
        compose.setContent {
            PoralekhaTheme(ThemeMode.LIGHT) {
                PdfPageList(
                    pageCount = 20,
                    startPage = 0,
                    sharpZoomAllowed = true,
                    onPageVisible = { firstVisible = it },
                    onUserActivity = { activity++ },
                ) { index, _ -> Box(Modifier.fillMaxWidth().height(400.dp)) { Text("page $index") } }
            }
        }
        compose.waitForIdle()
    }

    private fun pages() = compose.onNodeWithTag(PDF_PAGES_TAG)
    private fun left() = compose.onNodeWithText("page $firstVisible").getUnclippedBoundsInRoot().left.value

    @Test
    fun `one finger scrolls through the pages`() {
        compose.onNodeWithText("page 0").assertIsDisplayed()
        repeat(3) {
            pages().performTouchInput { swipeUp() }
            compose.waitForIdle()
        }
        assertTrue("still on page $firstVisible", firstVisible >= 2)
        assertTrue(activity > 0)
    }

    @Test
    fun `a double tap zooms in and out again and the zoomed page still scrolls`() {
        val before = left()
        pages().performTouchInput { doubleClick(center) }
        compose.waitForIdle()
        assertTrue("the page is wider than the screen now", left() < before - 1f)

        repeat(8) {
            pages().performTouchInput { swipeUp(startY = centerY, endY = top + 10f) }
            compose.waitForIdle()
        }
        assertTrue(firstVisible >= 1)

        compose.mainClock.advanceTimeBy(1_000)
        pages().performTouchInput { doubleClick(center) }
        compose.waitForIdle()
        assertEquals(before, left(), 1f)
    }

    @Test
    fun `two fingers zoom`() {
        val before = left()
        pages().performTouchInput {
            pinch(center - Offset(20f, 0f), center - Offset(120f, 0f), center + Offset(20f, 0f), center + Offset(120f, 0f))
        }
        compose.waitForIdle()
        assertTrue(left() < before - 1f)
    }
}
