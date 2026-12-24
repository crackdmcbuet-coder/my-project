package com.alquranicruqyahhealing.poralekha.core.catalog

import com.alquranicruqyahhealing.poralekha.core.model.ContentClassifier
import com.alquranicruqyahhealing.poralekha.core.model.ContentType
import com.alquranicruqyahhealing.poralekha.core.model.ContentType.DRILL
import com.alquranicruqyahhealing.poralekha.core.model.ContentType.FLASHCARD
import com.alquranicruqyahhealing.poralekha.core.model.ContentType.HUB
import com.alquranicruqyahhealing.poralekha.core.model.ContentType.MINDMAP
import com.alquranicruqyahhealing.poralekha.core.model.ContentType.OTHER
import com.alquranicruqyahhealing.poralekha.core.model.ContentType.PDF
import com.alquranicruqyahhealing.poralekha.core.model.ContentType.READING
import com.alquranicruqyahhealing.poralekha.core.model.ContentType.TEST
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ContentClassifierTest {
    private fun type(kind: String, href: String, name: String = "") = ContentClassifier.classify(kind, href, name)

    @Test
    fun `test kinds`() {
        assertEquals(TEST, type("বিষয়ভিত্তিক টেস্ট", "class8-admission/bangla-01.html"))
        assertEquals(TEST, type("পূর্ণাঙ্গ মডেল টেস্ট", "class8-admission/full-01.html"))
        assertEquals(TEST, type("পরীক্ষা", "biology/Biology-Sniper-Exam.html"))
        assertEquals(TEST, type("পেপার ফাইনাল", "medical-model-test/bio-p1-set01.html"))
        assertEquals(TEST, type("সাবজেক্ট ফাইনাল", "medical-model-test/final-bio-01.html"))
        assertEquals(TEST, type("মেডিকেল বিগত প্রশ্ন", "mcq-byakhya/pyq-m8889.html"))
        assertEquals(TEST, type("ডেন্টাল বিগত প্রশ্ন", "mcq-byakhya/pyq-d9596.html"))
        assertEquals(TEST, type("বিগত প্রশ্নের মডেল টেস্ট", "medical-model-test/pyq-01.html"))
        assertEquals(TEST, type("চার্ট মডেল টেস্ট", "medical-model-test/chart-phy-01.html"))
    }

    @Test
    fun `tests recognised from href or name when the kind is a subject`() {
        assertEquals(TEST, type("রসায়ন ১ম পত্র", "retina-exam/pf-chemistry-1st-brahmaputra.html", "Paper Final রসায়ন ১ম পত্র"))
        assertEquals(TEST, type("ইংরেজি", "retina-exam/pf-english-teesta.html", "Paper Final English — Teesta Set-A"))
        assertEquals(TEST, type("", "somewhere/page.html", "সাধারণ জ্ঞান মডেল টেস্ট"))
    }

    @Test
    fun `hubs win over test words in the name`() {
        assertEquals(HUB, type("রুটিন", "class8-admission/index.html", "রুটিন ও সব টেস্ট (শুরু এখান থেকে)"))
        assertEquals(HUB, type("হাব", "retinaqb/hub.html", "মেমরি ইঞ্জিন — বায়োলজি"))
        assertEquals(HUB, type("", "english-mqb/hub.html"))
    }

    @Test
    fun `other study types`() {
        assertEquals(FLASHCARD, type("ফ্ল্যাশকার্ড", "biology/zoology-flashcards.html"))
        assertEquals(FLASHCARD, type("", "physics/Physics-Flashcards.html"))
        assertEquals(MINDMAP, type("মাইন্ডম্যাপ", "physics/Physics-1st-Mindmap.html"))
        assertEquals(MINDMAP, type("রঙিন মাইন্ড-ম্যাপ", "smce/unmesh-index.html"))
        assertEquals(DRILL, type("ড্রিল", "bio-ch9-deep/part1-drill.html"))
        assertEquals(DRILL, type("", "bio-ch9-deep/part1-drill.html"))
        assertEquals(PDF, type("PDF", "gk/Medical-GK-Master.pdf"))
        assertEquals(PDF, type("বই", "gk/Book.PDF#page=3"))
        assertEquals(OTHER, type("", "files/archive.zip"))
    }

    @Test
    fun `reading is the default`() {
        assertEquals(READING, type("ওয়ান-লাইন", "biology/Biology-OneLine.html"))
        assertEquals(READING, type("রেফারেন্স", "bio-ch9-deep/part1-reference.html"))
        assertEquals(READING, type("জীববিজ্ঞান ১ম পত্র", "allinone/bio1-ch01.html", "জীববিজ্ঞান ১ম পত্র · অধ্যায় ১"))
        assertEquals(READING, type("চার্ট", "chem-chart/index.html", "রসায়ন: ক্রম, বিকারক ও শনাক্তকারী পরীক্ষা"))
        assertEquals(READING, type("সাধারণ জ্ঞান", "mcq-byakhya/gk-bnp.html"))
        assertEquals(READING, type("", ""))
    }

    @Test
    fun `practice types`() {
        assertTrue(TEST.isPractice)
        assertTrue(DRILL.isPractice)
        assertTrue(FLASHCARD.isPractice)
        assertEquals(setOf(TEST, DRILL, FLASHCARD), ContentType.entries.filter { it.isPractice }.toSet())
        assertFalse(READING.isPractice)
        assertFalse(HUB.isPractice)
    }
}
