package com.alquranicruqyahhealing.poralekha.feature.practice

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.createComposeRule
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.feature.flashcards.BulkTextSaver
import com.alquranicruqyahhealing.poralekha.feature.flashcards.MAX_SAVED_BULK_TEXT
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** What a rotation or process death must not lose: the open score sheet and pasted cards. */
@RunWith(RobolectricTestRunner::class)
class ScoreSheetRequestTest {
    @get:Rule
    val compose = createComposeRule()

    private val attempt = ExamAttemptEntity(
        id = 7, url = "https://poralekha.alquranicruqyahhealing.com/a.html", title = "টেস্ট", takenAt = 5, score = 61.25, total = 100.0, note = "নোট",
    )

    @Test
    fun `the open sheet and the pasted text come back`() {
        val tester = StateRestorationTester(compose)
        lateinit var sheet: MutableState<ScoreSheetRequest?>
        lateinit var text: MutableState<String>
        tester.setContent {
            sheet = rememberSaveable(stateSaver = ScoreSheetRequest.Saver) { mutableStateOf<ScoreSheetRequest?>(null) }
            text = rememberSaveable(stateSaver = BulkTextSaver) { mutableStateOf("") }
        }
        tester.emulateSavedInstanceStateRestore()
        assertNull(sheet.value)

        for (request in listOf(ScoreSheetRequest(null, ""), ScoreSheetRequest(attempt.url, "ক", attempt, 100))) {
            compose.runOnIdle {
                sheet.value = request
                text.value = "প্রশ্ন | উত্তর"
            }
            tester.emulateSavedInstanceStateRestore()
            assertEquals(request, sheet.value)
            assertEquals("প্রশ্ন | উত্তর", text.value)
        }

        // Too much for a saved state: dropped instead of crashing the app.
        compose.runOnIdle { text.value = "ক".repeat(MAX_SAVED_BULK_TEXT + 1) }
        tester.emulateSavedInstanceStateRestore()
        assertEquals("", text.value)
    }
}
