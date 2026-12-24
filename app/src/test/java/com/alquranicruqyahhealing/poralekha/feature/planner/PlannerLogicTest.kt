package com.alquranicruqyahhealing.poralekha.feature.planner

import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.util.Days
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PlannerLogicTest {
    private val dhaka = TimeZone.getTimeZone("Asia/Dhaka")

    private fun millis(zone: TimeZone, y: Int, mo: Int, d: Int, h: Int, mi: Int, s: Int = 0): Long =
        LocalDateTime.of(y, mo, d, h, mi, s).atZone(ZoneId.of(zone.id)).toInstant().toEpochMilli()

    // ---- reminder time ---------------------------------------------------------------------------

    @Test
    fun `the reminder fires later today when its time is still ahead`() {
        val now = millis(dhaka, 2026, 12, 24, 10, 0)
        assertEquals(millis(dhaka, 2026, 12, 24, 20, 0), ReminderTime.nextTrigger(now, dhaka, 20, 0))
        assertEquals(millis(dhaka, 2026, 12, 24, 10, 1), ReminderTime.nextTrigger(now, dhaka, 10, 1))
    }

    @Test
    fun `the reminder moves to tomorrow once its time has passed or is right now`() {
        val evening = millis(dhaka, 2026, 12, 24, 21, 30)
        assertEquals(millis(dhaka, 2026, 12, 25, 20, 0), ReminderTime.nextTrigger(evening, dhaka, 20, 0))
        // Exactly at the reminder time (the alarm just fired): the next one is a full day away.
        val exactly = millis(dhaka, 2026, 12, 24, 20, 0)
        assertEquals(millis(dhaka, 2026, 12, 25, 20, 0), ReminderTime.nextTrigger(exactly, dhaka, 20, 0))
        // A second before it: still today.
        assertEquals(exactly, ReminderTime.nextTrigger(exactly - 1000, dhaka, 20, 0))
    }

    @Test
    fun `the reminder crosses midnight, the month and the year`() {
        val beforeMidnight = millis(dhaka, 2026, 12, 31, 23, 59, 30)
        assertEquals(millis(dhaka, 2027, 1, 1, 0, 0), ReminderTime.nextTrigger(beforeMidnight, dhaka, 0, 0))
        assertEquals(millis(dhaka, 2027, 1, 1, 6, 30), ReminderTime.nextTrigger(beforeMidnight, dhaka, 6, 30))
        assertEquals(millis(dhaka, 2027, 1, 1, 23, 59), ReminderTime.nextTrigger(beforeMidnight, dhaka, 23, 59))

        val justAfterMidnight = millis(dhaka, 2028, 2, 29, 0, 0, 5)
        assertEquals(millis(dhaka, 2028, 3, 1, 0, 0), ReminderTime.nextTrigger(justAfterMidnight, dhaka, 0, 0))
        assertEquals(millis(dhaka, 2028, 2, 29, 5, 0), ReminderTime.nextTrigger(justAfterMidnight, dhaka, 5, 0))
    }

    @Test
    fun `the reminder is always in the future and at most a day away, in any zone`() {
        for (zoneId in listOf("Asia/Dhaka", "UTC", "America/New_York", "Australia/Lord_Howe", "Pacific/Kiritimati")) {
            val zone = TimeZone.getTimeZone(zoneId)
            var now = millis(zone, 2026, 3, 6, 0, 0)
            repeat(24 * 6) { // every 97 minutes across the US daylight-saving change
                for ((hour, minute) in listOf(0 to 0, 2 to 30, 7 to 15, 20 to 0, 23 to 59)) {
                    val next = ReminderTime.nextTrigger(now, zone, hour, minute)
                    assertTrue("$zoneId $hour:$minute", next > now)
                    assertTrue("$zoneId $hour:$minute", next - now <= 25 * 3_600_000L)
                }
                now += 97 * 60_000L
            }
        }
    }

    @Test
    fun `the wall clock time is kept across a daylight-saving change`() {
        val newYork = TimeZone.getTimeZone("America/New_York")
        val saturdayNight = millis(newYork, 2026, 3, 7, 21, 0) // clocks go forward on 8 March 2026
        val next = ReminderTime.nextTrigger(saturdayNight, newYork, 20, 0)
        assertEquals(millis(newYork, 2026, 3, 8, 20, 0), next)
        assertEquals(23 * 3_600_000L, next - millis(newYork, 2026, 3, 7, 20, 0))
    }

    @Test
    fun `out-of-range reminder times are clamped`() {
        val now = millis(dhaka, 2026, 12, 24, 10, 0)
        assertEquals(millis(dhaka, 2026, 12, 24, 23, 59), ReminderTime.nextTrigger(now, dhaka, 99, 99))
        assertEquals(millis(dhaka, 2026, 12, 25, 0, 0), ReminderTime.nextTrigger(now, dhaka, -1, -1))
    }

    // ---- reminder text ---------------------------------------------------------------------------

    @Test
    fun `the reminder text reports progress towards the goal and the tasks left`() {
        assertEquals("পড়তে বসার সময় হয়েছে", ReminderMessages.title(""))
        assertEquals("সাবিত, পড়তে বসার সময় হয়েছে", ReminderMessages.title(" সাবিত "))

        assertEquals("আজ এখনো পড়া শুরু হয়নি — লক্ষ্য ৬০ মিনিট।", ReminderMessages.text(0, 60, 0))
        assertEquals(
            "আজ ২০ মি পড়েছ, লক্ষ্যে পৌঁছাতে আর ৪০ মিনিট। প্ল্যানে ৩টি কাজ বাকি।",
            ReminderMessages.text(20 * 60, 60, 3),
        )
        // 59 min 30 s studied: half a minute is still "1 minute to go", never zero.
        assertEquals("আজ ৫৯ মি পড়েছ, লক্ষ্যে পৌঁছাতে আর ১ মিনিট।", ReminderMessages.text(59 * 60 + 30, 60, 0))
        assertEquals("আজকের ৬০ মিনিটের লক্ষ্য পূরণ হয়েছে! চাইলে আরেকটু এগিয়ে রাখো।", ReminderMessages.text(3600, 60, 0))
        assertEquals("আজকের ৬০ মিনিটের লক্ষ্য পূরণ হয়েছে! প্ল্যানে ১টি কাজ বাকি।", ReminderMessages.text(5000, 60, 1))
    }

    // ---- auto plan -------------------------------------------------------------------------------

    private val start = Days.of(2026, 12, 24)

    private fun counts(plan: List<PlanDay<Int>>) = plan.associate { (it.day - start).toInt() to it.items.size }

    @Test
    fun `pages divide evenly when they fit exactly`() {
        val plan = AutoPlan.distribute((1..12).toList(), start, start + 3)
        assertEquals(mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 3), counts(plan))
        assertEquals((1..12).toList(), plan.flatMap { it.items })
        assertEquals(listOf(1, 2, 3), plan.first().items)
    }

    @Test
    fun `a remainder is spread out instead of piling up on one day`() {
        assertEquals(mapOf(0 to 3, 1 to 2, 2 to 3, 3 to 2), counts(AutoPlan.distribute((1..10).toList(), start, start + 3)))
        assertEquals(mapOf(0 to 2, 1 to 2, 2 to 1, 3 to 2, 4 to 1, 5 to 2, 6 to 1), counts(AutoPlan.distribute((1..11).toList(), start, start + 6)))
    }

    @Test
    fun `fewer pages than days are spaced out from the first day and empty days are left out`() {
        val plan = AutoPlan.distribute(listOf(1, 2, 3), start, start + 6)
        assertEquals(listOf(start, start + 2, start + 4), plan.map { it.day })
        assertTrue(plan.all { it.items.size == 1 })

        assertEquals(listOf(start), AutoPlan.distribute(listOf(7), start, start + 29).map { it.day })
    }

    @Test
    fun `one day, a past end date and nothing to plan`() {
        assertEquals(listOf(PlanDay(start, listOf(1, 2, 3))), AutoPlan.distribute(listOf(1, 2, 3), start, start))
        assertEquals(listOf(PlanDay(start, listOf(1, 2, 3))), AutoPlan.distribute(listOf(1, 2, 3), start, start - 5))
        assertTrue(AutoPlan.distribute(emptyList<Int>(), start, start + 5).isEmpty())
    }

    @Test
    fun `every distribution keeps all pages in order, inside the range and balanced`() {
        for (pages in 1..40) {
            for (days in 1..45) {
                val plan = AutoPlan.distribute((1..pages).toList(), start, start + days - 1)
                assertEquals("$pages/$days", (1..pages).toList(), plan.flatMap { it.items })
                assertEquals("$pages/$days", plan.map { it.day }.sorted(), plan.map { it.day })
                assertTrue("$pages/$days", plan.all { it.day in start until start + days && it.items.isNotEmpty() })
                assertEquals("$pages/$days", start, plan.first().day)
                val sizes = plan.map { it.items.size }
                if (pages >= days) {
                    assertEquals("$pages/$days", days, plan.size)
                    assertTrue("$pages/$days", sizes.max() - sizes.min() <= 1)
                } else {
                    assertEquals("$pages/$days", pages, plan.size)
                }
            }
        }
    }

    @Test
    fun `finished and already planned pages are not planned again`() {
        val pages = listOf("a", "b", "c", "d", "e")
        assertEquals(listOf("a", "d"), AutoPlan.remaining(pages, { it }, doneUrls = setOf("b", "e"), plannedUrls = setOf("c")))
        assertEquals(pages, AutoPlan.remaining(pages, { it }, emptySet(), emptySet()))
    }

    // ---- carry-over and order --------------------------------------------------------------------

    private fun task(id: Long, date: String, createdAt: Long, done: Boolean = false, title: String = "কাজ $id") =
        PlannerTaskEntity(id = id, title = title, date = date, done = done, createdAt = createdAt)

    @Test
    fun `tasks are shown unfinished first, then by position`() {
        val tasks = listOf(task(1, "2026-12-24", 30, done = true), task(2, "2026-12-24", 20), task(3, "2026-12-24", 10), task(4, "2026-12-24", 10))
        assertEquals(listOf(3L, 4L, 2L, 1L), PlannerLogic.sorted(tasks).map { it.id })
    }

    @Test
    fun `only unfinished tasks of earlier days are overdue`() {
        val tasks = listOf(
            task(1, "2026-12-22", 5),
            task(2, "2026-12-23", 1),
            task(3, "2026-12-23", 9, done = true),
            task(4, "2026-12-24", 2),
            task(5, "2026-12-25", 3),
            task(6, "2025-12-30", 99),
        )
        assertEquals(listOf(6L, 1L, 2L), PlannerLogic.overdue(tasks, "2026-12-24").map { it.id })
    }

    @Test
    fun `carry-over moves overdue tasks to today after today's own tasks, oldest first`() {
        val now = 1_000_000L
        val tasks = listOf(
            task(1, "2026-12-22", 500),
            task(2, "2026-12-23", 100),
            task(3, "2026-12-23", 900, done = true),
            task(4, "2026-12-24", now + 50), // today's task, positioned in the future by a reorder
            task(5, "2026-12-25", 3),
        )
        val moved = PlannerLogic.carryOver(tasks, "2026-12-24", now)

        assertEquals(listOf(1L, 2L), moved.map { it.id })
        assertTrue(moved.all { it.date == "2026-12-24" && !it.done })
        assertEquals(listOf(now + 51, now + 52), moved.map { it.createdAt })
        assertEquals(listOf("কাজ 1", "কাজ 2"), moved.map { it.title })

        // The day as it will be stored: today's task first, then the carried ones in date order.
        val today = PlannerLogic.sorted(listOf(tasks[3]) + moved)
        assertEquals(listOf(4L, 1L, 2L), today.map { it.id })
    }

    @Test
    fun `carry-over with nothing overdue changes nothing and running it twice is harmless`() {
        val tasks = listOf(task(1, "2026-12-24", 1), task(2, "2026-12-23", 1, done = true), task(3, "2026-12-26", 1))
        assertTrue(PlannerLogic.carryOver(tasks, "2026-12-24", 10).isEmpty())

        val late = listOf(task(1, "2026-12-20", 1))
        val once = PlannerLogic.carryOver(late, "2026-12-24", 10)
        assertEquals(1, once.size)
        assertTrue(PlannerLogic.carryOver(once, "2026-12-24", 20).isEmpty())
    }

    @Test
    fun `a new task goes after the last one of its day`() {
        assertEquals(100L, PlannerLogic.appendPosition(emptyList(), 100))
        assertEquals(100L, PlannerLogic.appendPosition(listOf(task(1, "d", 40)), 100))
        assertEquals(151L, PlannerLogic.appendPosition(listOf(task(1, "d", 150), task(2, "d", 90)), 100))
    }

    private fun applied(day: List<PlannerTaskEntity>, changed: List<PlannerTaskEntity>): List<Long> {
        val byId = changed.associateBy { it.id }
        return PlannerLogic.sorted(day.map { byId[it.id] ?: it }).map { it.id }
    }

    @Test
    fun `moving a task up or down swaps it with its neighbour`() {
        val day = listOf(task(1, "d", 10), task(2, "d", 20), task(3, "d", 30), task(9, "d", 5, done = true))
        val up = PlannerLogic.reorder(day, id = 3, delta = -1)
        assertEquals(listOf(1L, 3L, 2L, 9L), applied(day, up))
        assertEquals(setOf(2L, 3L), up.map { it.id }.toSet())

        val down = PlannerLogic.reorder(day, id = 1, delta = 1)
        assertEquals(listOf(2L, 1L, 3L, 9L), applied(day, down))
    }

    @Test
    fun `moves past either end, of unknown tasks, or across the finished line do nothing`() {
        val day = listOf(task(1, "d", 10), task(2, "d", 20), task(9, "d", 5, done = true))
        assertTrue(PlannerLogic.reorder(day, id = 1, delta = -1).isEmpty())
        assertTrue(PlannerLogic.reorder(day, id = 2, delta = 1).isEmpty())
        assertTrue(PlannerLogic.reorder(day, id = 9, delta = -1).isEmpty())
        assertTrue(PlannerLogic.reorder(day, id = 77, delta = 1).isEmpty())
    }

    @Test
    fun `tasks sharing one position value can still be reordered`() {
        // An auto plan or a restore can leave several tasks with the same createdAt.
        val day = listOf(task(1, "d", 10), task(2, "d", 10), task(3, "d", 10))
        val changed = PlannerLogic.reorder(day, id = 3, delta = -1)
        assertEquals(listOf(1L, 3L, 2L), applied(day, changed))
        val again = day.map { t -> changed.firstOrNull { it.id == t.id } ?: t }
        assertEquals(listOf(3L, 1L, 2L), applied(again, PlannerLogic.reorder(again, id = 3, delta = -1)))
    }

    @Test
    fun `date keys order like dates`() {
        val today = LocalDate.of(2026, 12, 24)
        assertEquals(today.toString(), Days.toKey(Days.of(2026, 12, 24)))
        assertTrue(Days.toKey(Days.of(2026, 9, 30)) < Days.toKey(Days.of(2026, 10, 1)))
    }
}
