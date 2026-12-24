package com.alquranicruqyahhealing.poralekha.feature.settings.backup

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.mutablePreferencesOf
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository.Keys
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Which settings travel in a backup and how safely they come back. */
class BackupSettingsTest {
    private val timerSound = booleanPreferencesKey("timer.sound")
    private val readerFonts = stringSetPreferencesKey("reader.fonts")

    private fun parse(json: String) = BackupSettings.fromJson(Json.parseToJsonElement(json).jsonObject)

    @Test
    fun `export keeps typed values and leaves device-only keys out`() {
        val stored = mutablePreferencesOf(
            Keys.THEME_MODE to "DARK",
            Keys.DAILY_GOAL_MINUTES to 90,
            Keys.EXAM_DATE to 20_900L,
            Keys.ONBOARDING_DONE to true,
            Keys.LAST_CATALOG_REFRESH_AT to 123L,
            BackupSettings.LAST_BACKUP_AT to 456L,
            stringPreferencesKey("offline.queue") to "a,b",
            timerSound to false,
            readerFonts to setOf("ক", "খ"),
        )
        assertEquals(
            mapOf(
                "theme_mode" to SettingValue.Text("DARK"),
                "daily_goal_minutes" to SettingValue.IntNumber(90),
                "exam_date" to SettingValue.LongNumber(20_900L),
                "timer.sound" to SettingValue.Flag(false),
                "reader.fonts" to SettingValue.TextSet(setOf("ক", "খ")),
            ),
            BackupSettings.export(stored),
        )
    }

    @Test
    fun `values survive the JSON form with their exact types`() {
        val values = mapOf(
            "user_name" to SettingValue.Text("সাবিত \"ডাক্তার\""),
            "reminder_hour" to SettingValue.IntNumber(6),
            "exam_date" to SettingValue.LongNumber(20_900L),
            "keep_screen_on" to SettingValue.Flag(true),
            "reader.line_height" to SettingValue.FloatNumber(1.5f),
            "progress.weight" to SettingValue.DoubleNumber(0.25),
            "reader.fonts" to SettingValue.TextSet(setOf("ক", "খ")),
        )
        assertEquals(values, BackupSettings.fromJson(BackupSettings.toJson(values)))
    }

    @Test
    fun `core settings of the wrong type or value are dropped and numbers are clamped`() {
        val values = parse(
            """
            {
              "theme_mode": {"type": "string", "value": "SEPIA"},
              "keep_screen_on": {"type": "string", "value": "true"},
              "daily_goal_minutes": {"type": "long", "value": 90},
              "reader_text_zoom": {"type": "int", "value": 900},
              "reminder_hour": {"type": "int", "value": -3},
              "timer_focus_minutes": {"type": "int", "value": 50},
              "exam_date": {"type": "long", "value": 99999999999},
              "user_name": {"type": "string", "value": "   ${"ক".repeat(300)}  "}
            }
            """,
        )
        assertEquals(
            mapOf(
                "reader_text_zoom" to SettingValue.IntNumber(200),
                "reminder_hour" to SettingValue.IntNumber(0),
                "timer_focus_minutes" to SettingValue.IntNumber(50),
                "user_name" to SettingValue.Text("ক".repeat(100)),
            ),
            values,
        )
    }

    @Test
    fun `malformed entries and unknown types are ignored`() {
        val values = parse(
            """
            {
              "a.plain": 5,
              "a.no_value": {"type": "int"},
              "a.no_type": {"value": 5},
              "a.blob": {"type": "bytes", "value": "AAEC"},
              "a.fraction": {"type": "int", "value": 2.5},
              "a.quoted": {"type": "int", "value": "5"},
              "a.mixed_set": {"type": "stringSet", "value": ["x", 3]},
              "onboarding_done": {"type": "boolean", "value": false},
              "offline.queue": {"type": "string", "value": "x"},
              "a.good": {"type": "int", "value": 5}
            }
            """,
        )
        assertEquals(mapOf("a.good" to SettingValue.IntNumber(5)), values)
    }

    @Test
    fun `replace swaps the stored settings but leaves device-only keys alone`() {
        val stored = mutablePreferencesOf(
            Keys.THEME_MODE to "LIGHT",
            Keys.KEEP_SCREEN_ON to true,
            Keys.ONBOARDING_DONE to true,
            Keys.LAST_CATALOG_REFRESH_AT to 123L,
            timerSound to true,
        )
        val written = BackupSettings.apply(
            stored,
            mapOf(
                "theme_mode" to SettingValue.Text("DARK"),
                "daily_goal_minutes" to SettingValue.IntNumber(120),
                "onboarding_done" to SettingValue.Flag(false),
            ),
            RestoreMode.REPLACE,
        )
        assertEquals(2, written)
        assertEquals("DARK", stored[Keys.THEME_MODE])
        assertEquals(120, stored[Keys.DAILY_GOAL_MINUTES])
        assertNull("settings missing from the backup go back to their defaults", stored[Keys.KEEP_SCREEN_ON])
        assertNull(stored[timerSound])
        assertEquals(true, stored[Keys.ONBOARDING_DONE])
        assertEquals(123L, stored[Keys.LAST_CATALOG_REFRESH_AT])
    }

    @Test
    fun `merge only fills in what the device does not have`() {
        val stored = mutablePreferencesOf(Keys.THEME_MODE to "LIGHT", Keys.USER_NAME to "রাফি")
        val written = BackupSettings.apply(
            stored,
            mapOf(
                "theme_mode" to SettingValue.Text("DARK"),
                "user_name" to SettingValue.Text("সাবিত"),
                "exam_name" to SettingValue.Text("মেডিকেল ভর্তি পরীক্ষা"),
                "flashcards.new_per_day" to SettingValue.IntNumber(15),
            ),
            RestoreMode.MERGE,
        )
        assertEquals(2, written)
        assertEquals("LIGHT", stored[Keys.THEME_MODE])
        assertEquals("রাফি", stored[Keys.USER_NAME])
        assertEquals("মেডিকেল ভর্তি পরীক্ষা", stored[Keys.EXAM_NAME])
        assertEquals(15, stored[intPreferencesKey("flashcards.new_per_day")])
    }

    @Test
    fun `device-only keys and mistyped core keys are never written`() {
        // A core key of the wrong type would make DataStore throw when SettingsRepository reads it.
        val stored = mutablePreferencesOf(Keys.ONBOARDING_DONE to true, BackupSettings.LAST_BACKUP_AT to 9L)
        val written = BackupSettings.apply(
            stored,
            mapOf(
                "settings.last_backup_at" to SettingValue.Text("yesterday"),
                "onboarding_done" to SettingValue.Text("no"),
                "theme_mode" to SettingValue.IntNumber(2),
            ),
            RestoreMode.REPLACE,
        )
        assertEquals(0, written)
        assertEquals(9L, stored[longPreferencesKey("settings.last_backup_at")])
        assertEquals(true, stored[Keys.ONBOARDING_DONE])
        assertFalse(stored.contains(Keys.THEME_MODE))
        assertTrue(BackupSettings.isDeviceOnly("offline.anything"))
    }

    @Test
    fun `what belongs to one phone is not exported`() {
        val names = listOf("timer.snapshot", "timer.permission_asked", "planner.reminder_time", "planner.reminder_day", "notes.last_deck")
        for (name in names) assertTrue(name, BackupSettings.isDeviceOnly(name))
    }
}
