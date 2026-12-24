package com.alquranicruqyahhealing.poralekha.feature.settings.backup

import com.alquranicruqyahhealing.poralekha.core.data.db.BookmarkEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.CardEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.DeckEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.ExamAttemptEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.NoteEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PageStateEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySessionEntity
import com.alquranicruqyahhealing.poralekha.core.data.db.StudySource

/** A backup with at least one row of every kind, shared by the backup tests. */
object BackupSamples {
    const val SITE = "https://poralekha.alquranicruqyahhealing.com/"
    const val BIO = SITE + "biology/Biology-OneLine.html"
    const val TEST = SITE + "medical-model-test/full-01.html"

    val full = Backup(
        createdAt = 1_798_092_000_000L,
        appVersion = "1.0.0",
        settings = mapOf(
            "theme_mode" to SettingValue.Text("DARK"),
            "daily_goal_minutes" to SettingValue.IntNumber(90),
            "reminder_enabled" to SettingValue.Flag(true),
            "exam_date" to SettingValue.LongNumber(20_900L),
            "user_name" to SettingValue.Text("সাবিত"),
            "flashcards.new_per_day" to SettingValue.IntNumber(15),
            "reader.fonts" to SettingValue.TextSet(setOf("ক", "খ")),
        ),
        bookmarks = listOf(
            BookmarkEntity(url = BIO, title = "জীববিজ্ঞান এক লাইনে", sectionTitle = "জীববিজ্ঞান", kind = "রিভিশন শিট", createdAt = 100),
            BookmarkEntity(url = TEST, title = "ফুল মডেল টেস্ট ১", createdAt = 200),
        ),
        pageStates = listOf(
            PageStateEntity(url = BIO, title = "জীববিজ্ঞান এক লাইনে", lastOpenedAt = 5_000, openCount = 3, scrollPercent = 40, totalSeconds = 600),
            PageStateEntity(url = TEST, title = "ফুল মডেল টেস্ট ১", lastOpenedAt = 9_000, openCount = 1, scrollPercent = 100, totalSeconds = 3_600, done = true, doneAt = 9_500),
        ),
        studySessions = listOf(
            StudySessionEntity(id = 1, date = "2026-12-23", startedAt = 1_000, seconds = 600, source = StudySource.READING, url = BIO, title = "জীববিজ্ঞান এক লাইনে"),
            StudySessionEntity(id = 2, date = "2026-12-24", startedAt = 2_000, seconds = 1_500, source = StudySource.TIMER),
            StudySessionEntity(id = 3, date = "2026-12-24", startedAt = 3_000, seconds = 300, source = StudySource.FLASHCARD),
        ),
        examAttempts = listOf(
            ExamAttemptEntity(id = 1, url = TEST, title = "ফুল মডেল টেস্ট ১", takenAt = 9_400, score = 71.25, total = 100.0, correct = 75, wrong = 15, skipped = 10, durationSeconds = 3_400, note = "রসায়নে ভুল বেশি"),
        ),
        notes = listOf(
            NoteEntity(id = 1, title = "কোষ বিভাজন", body = "মাইটোসিস: ৪ ধাপ\n\"প্রোফেজ\" আগে", pageUrl = BIO, pageTitle = "জীববিজ্ঞান এক লাইনে", tag = "জীব", pinned = true, createdAt = 700, updatedAt = 800),
            NoteEntity(id = 2, title = "সূত্র", body = "F = ma", createdAt = 900, updatedAt = 900),
        ),
        decks = listOf(
            DeckEntity(id = 1, name = "জীববিজ্ঞান", description = "অধ্যায় ১", createdAt = 300),
            DeckEntity(id = 2, name = "রসায়ন", createdAt = 400),
        ),
        cards = listOf(
            CardEntity(id = 1, deckId = 1, front = "কোষের শক্তিঘর?", back = "মাইটোকন্ড্রিয়া", createdAt = 310, dueAt = 50_000, intervalDays = 6, easeFactor = 2.6, repetitions = 2, lapses = 1, lastReviewedAt = 40_000),
            CardEntity(id = 2, deckId = 1, front = "DNA-র পূর্ণরূপ?", back = "ডিঅক্সিরাইবোনিউক্লিক অ্যাসিড", createdAt = 320, dueAt = 320),
            CardEntity(id = 3, deckId = 2, front = "পানির সংকেত?", back = "H₂O", createdAt = 410, dueAt = 410),
        ),
        plannerTasks = listOf(
            PlannerTaskEntity(id = 1, title = "জীববিজ্ঞান অধ্যায় ১ শেষ করা", date = "2026-12-24", pageUrl = BIO, pageTitle = "জীববিজ্ঞান এক লাইনে", createdAt = 500),
            PlannerTaskEntity(id = 2, title = "মডেল টেস্ট দেওয়া", date = "2026-12-25", done = true, createdAt = 600, doneAt = 9_500),
        ),
    )
}
