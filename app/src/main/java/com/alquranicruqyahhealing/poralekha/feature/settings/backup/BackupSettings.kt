package com.alquranicruqyahhealing.poralekha.feature.settings.backup

import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository.Keys
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.doubleOrNull
import kotlinx.serialization.json.floatOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.longOrNull
import kotlinx.serialization.json.put

/**
 * The settings part of a backup: the whole preferences file (core settings and the features'
 * private "<feature>.<name>" keys) minus what only makes sense on the device it came from.
 *
 * DataStore reads a key with the exact type it was written with, and a wrong type crashes the
 * reader, so every value travels with its type and the core keys are checked against the types
 * and ranges SettingsRepository expects before anything is written.
 */
object BackupSettings {
    /** Private key of this feature: when the last backup was made on this device. */
    val LAST_BACKUP_AT = longPreferencesKey("settings.last_backup_at")

    private const val MAX_NAME_LENGTH = 100
    private const val MAX_TEXT_LENGTH = 4000

    /** Keys that describe this device or install, not the student: never exported or restored. */
    private val DEVICE_ONLY: Set<String> = setOf(
        Keys.ONBOARDING_DONE.name,
        Keys.LAST_CATALOG_REFRESH_AT.name,
        LAST_BACKUP_AT.name,
        // A running timer, its unwritten time and a permission question belong to this phone; so do
        // the reminder's bookkeeping and a deck id, which means another deck elsewhere.
        "timer.snapshot",
        "timer.permission_asked",
        "planner.reminder_time",
        "planner.reminder_day",
        "notes.last_deck",
    )

    /** Key prefixes of features whose stored state belongs to files that are not in the backup. */
    private val DEVICE_ONLY_PREFIXES = listOf("offline.")

    fun isDeviceOnly(name: String): Boolean = name in DEVICE_ONLY || DEVICE_ONLY_PREFIXES.any { name.startsWith(it) }

    /** Type and range of every core key; a value that does not fit is dropped (null). */
    private val CORE: Map<String, (SettingValue) -> SettingValue?> = mapOf(
        Keys.THEME_MODE.name to { v ->
            (v as? SettingValue.Text)?.takeIf { text -> ThemeMode.entries.any { it.name == text.value } }
        },
        Keys.READER_TEXT_ZOOM.name to int(SettingsRepository.MIN_TEXT_ZOOM..SettingsRepository.MAX_TEXT_ZOOM),
        Keys.KEEP_SCREEN_ON.name to ::flag,
        Keys.DAILY_GOAL_MINUTES.name to int(5..24 * 60),
        Keys.REMINDER_ENABLED.name to ::flag,
        Keys.REMINDER_HOUR.name to int(0..23),
        Keys.REMINDER_MINUTE.name to int(0..59),
        Keys.USER_NAME.name to ::shortText,
        Keys.EXAM_NAME.name to ::shortText,
        Keys.EXAM_DATE.name to { v -> (v as? SettingValue.LongNumber)?.takeIf { it.value in -100_000L..1_000_000L } },
        Keys.WIFI_ONLY_DOWNLOADS.name to ::flag,
        Keys.TIMER_FOCUS_MINUTES.name to int(1..180),
        Keys.TIMER_BREAK_MINUTES.name to int(1..60),
        Keys.TIMER_LONG_BREAK_MINUTES.name to int(1..120),
    )

    private fun int(range: IntRange): (SettingValue) -> SettingValue? =
        { v -> (v as? SettingValue.IntNumber)?.let { SettingValue.IntNumber(it.value.coerceIn(range)) } }

    private fun flag(v: SettingValue): SettingValue? = v as? SettingValue.Flag

    private fun shortText(v: SettingValue): SettingValue? =
        (v as? SettingValue.Text)?.let { SettingValue.Text(it.value.trim().take(MAX_NAME_LENGTH)) }

    /** What goes into a backup from the stored preferences. */
    fun export(preferences: Preferences): Map<String, SettingValue> = buildMap {
        for ((key, value) in preferences.asMap()) {
            if (isDeviceOnly(key.name)) continue
            typed(value)?.let { put(key.name, it) }
        }
    }

    /**
     * Puts [values] into [preferences].
     * - [RestoreMode.REPLACE]: the stored settings are removed first (device-only keys stay).
     * - [RestoreMode.MERGE]: only keys the device does not have yet are filled in.
     * @return how many values were written
     */
    fun apply(preferences: MutablePreferences, values: Map<String, SettingValue>, mode: RestoreMode): Int {
        if (mode == RestoreMode.REPLACE) {
            for (key in preferences.asMap().keys.toList()) {
                if (!isDeviceOnly(key.name)) preferences.remove(key)
            }
        }
        // What is still stored now is either kept on purpose (merge) or device-only (replace).
        val stored = preferences.asMap().keys.mapTo(HashSet()) { it.name }
        var written = 0
        for ((name, raw) in values) {
            val value = accept(name, raw) ?: continue
            if (name in stored) continue
            when (value) {
                is SettingValue.Text -> preferences[stringPreferencesKey(name)] = value.value
                is SettingValue.IntNumber -> preferences[intPreferencesKey(name)] = value.value
                is SettingValue.LongNumber -> preferences[longPreferencesKey(name)] = value.value
                is SettingValue.Flag -> preferences[booleanPreferencesKey(name)] = value.value
                is SettingValue.FloatNumber -> preferences[floatPreferencesKey(name)] = value.value
                is SettingValue.DoubleNumber -> preferences[doublePreferencesKey(name)] = value.value
                is SettingValue.TextSet -> preferences[stringSetPreferencesKey(name)] = value.value
            }
            written++
        }
        return written
    }

    fun toJson(values: Map<String, SettingValue>): JsonObject = buildJsonObject {
        for ((name, value) in values) {
            put(
                name,
                buildJsonObject {
                    when (value) {
                        is SettingValue.Text -> { put("type", "string"); put("value", value.value) }
                        is SettingValue.IntNumber -> { put("type", "int"); put("value", value.value) }
                        is SettingValue.LongNumber -> { put("type", "long"); put("value", value.value) }
                        is SettingValue.Flag -> { put("type", "boolean"); put("value", value.value) }
                        is SettingValue.FloatNumber -> { put("type", "float"); put("value", value.value) }
                        is SettingValue.DoubleNumber -> { put("type", "double"); put("value", value.value) }
                        is SettingValue.TextSet -> {
                            put("type", "stringSet")
                            put("value", JsonArray(value.value.sorted().map(::JsonPrimitive)))
                        }
                    }
                },
            )
        }
    }

    /** Lenient: entries that are malformed, of an unknown type or not acceptable are left out. */
    fun fromJson(json: JsonObject): Map<String, SettingValue> = buildMap {
        for ((name, entry) in json) {
            val value = (entry as? JsonObject)?.let(::parse) ?: continue
            accept(name, value)?.let { put(name, it) }
        }
    }

    /** The value as it may be stored under [name], or null when it must not be restored. */
    private fun accept(name: String, value: SettingValue): SettingValue? {
        if (name.isBlank() || name.length > MAX_NAME_LENGTH || isDeviceOnly(name)) return null
        CORE[name]?.let { check -> return check(value) }
        return when (value) {
            is SettingValue.Text -> value.takeIf { it.value.length <= MAX_TEXT_LENGTH }
            is SettingValue.TextSet -> value.takeIf { set -> set.value.sumOf { it.length } <= MAX_TEXT_LENGTH }
            else -> value
        }
    }

    private fun parse(entry: JsonObject): SettingValue? {
        val type = (entry["type"] as? JsonPrimitive)?.takeIf { it.isString }?.content ?: return null
        val value: JsonElement = entry["value"] ?: return null
        val primitive = value as? JsonPrimitive
        return when (type) {
            "string" -> primitive?.takeIf { it.isString }?.let { SettingValue.Text(it.content) }
            "int" -> primitive?.takeUnless { it.isString }?.intOrNull?.let(SettingValue::IntNumber)
            "long" -> primitive?.takeUnless { it.isString }?.longOrNull?.let(SettingValue::LongNumber)
            "boolean" -> primitive?.takeUnless { it.isString }?.booleanOrNull?.let(SettingValue::Flag)
            "float" -> primitive?.takeUnless { it.isString }?.floatOrNull?.let(SettingValue::FloatNumber)
            "double" -> primitive?.takeUnless { it.isString }?.doubleOrNull?.let(SettingValue::DoubleNumber)
            "stringSet" -> (value as? JsonArray)?.let { array ->
                val items = array.map { item -> (item as? JsonPrimitive)?.takeIf { it.isString }?.content ?: return null }
                SettingValue.TextSet(items.toSet())
            }
            else -> null
        }
    }

    private fun typed(value: Any): SettingValue? = when (value) {
        is String -> SettingValue.Text(value)
        is Int -> SettingValue.IntNumber(value)
        is Long -> SettingValue.LongNumber(value)
        is Boolean -> SettingValue.Flag(value)
        is Float -> SettingValue.FloatNumber(value)
        is Double -> SettingValue.DoubleNumber(value)
        is Set<*> -> SettingValue.TextSet(value.filterIsInstance<String>().toSet())
        else -> null // byte arrays: nothing in the app stores them
    }
}
