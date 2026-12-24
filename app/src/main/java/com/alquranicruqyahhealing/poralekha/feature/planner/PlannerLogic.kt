package com.alquranicruqyahhealing.poralekha.feature.planner

import com.alquranicruqyahhealing.poralekha.core.data.db.PlannerTaskEntity
import com.alquranicruqyahhealing.poralekha.core.util.Bn
import java.util.Calendar
import java.util.GregorianCalendar
import java.util.TimeZone

/** When the daily reminder fires next. */
object ReminderTime {
    /**
     * The next moment strictly after [now] at which the wall clock in [zone] shows
     * [hour]:[minute] — later today, or tomorrow when that time has already passed.
     */
    fun nextTrigger(now: Long, zone: TimeZone, hour: Int, minute: Int): Long {
        val calendar = GregorianCalendar(zone)
        calendar.timeInMillis = now
        calendar.set(Calendar.HOUR_OF_DAY, hour.coerceIn(0, 23))
        calendar.set(Calendar.MINUTE, minute.coerceIn(0, 59))
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        if (calendar.timeInMillis <= now) calendar.add(Calendar.DAY_OF_MONTH, 1)
        return calendar.timeInMillis
    }

    /** The latest moment at or before [now] at which the clock showed that time: today or yesterday. */
    fun lastTrigger(now: Long, zone: TimeZone, hour: Int, minute: Int): Long {
        val calendar = GregorianCalendar(zone)
        calendar.timeInMillis = nextTrigger(now, zone, hour, minute)
        calendar.add(Calendar.DAY_OF_MONTH, -1)
        return calendar.timeInMillis
    }
}

/** The words of the daily reminder. */
object ReminderMessages {
    fun title(userName: String): String =
        if (userName.isBlank()) "পড়তে বসার সময় হয়েছে" else "${userName.trim()}, পড়তে বসার সময় হয়েছে"

    fun text(todaySeconds: Long, goalMinutes: Int, pendingTasks: Int): String {
        val goalSeconds = goalMinutes.coerceAtLeast(1) * 60L
        val goalMet = todaySeconds >= goalSeconds
        val progress = when {
            goalMet -> "আজকের ${Bn.num(goalMinutes)} মিনিটের লক্ষ্য পূরণ হয়েছে!"
            todaySeconds <= 0L -> "আজ এখনো পড়া শুরু হয়নি — লক্ষ্য ${Bn.num(goalMinutes)} মিনিট।"
            else -> {
                val left = (goalSeconds - todaySeconds + 59L) / 60L
                "আজ ${Bn.duration(todaySeconds)} পড়েছ, লক্ষ্যে পৌঁছাতে আর ${Bn.num(left)} মিনিট।"
            }
        }
        val tasks = when {
            pendingTasks > 0 -> " প্ল্যানে ${Bn.num(pendingTasks)}টি কাজ বাকি।"
            goalMet -> " চাইলে আরেকটু এগিয়ে রাখো।"
            else -> ""
        }
        return progress + tasks
    }
}

/** One day of an automatic plan. */
data class PlanDay<T>(val day: Long, val items: List<T>)

object AutoPlan {
    /**
     * Spreads [items], in order, evenly over the days [startDay]..[endDay] (epoch days, inclusive).
     * No day gets more than one item above any other; with fewer items than days they are spaced
     * out from the first day on, leaving the slack at the end. Days without items are left out.
     * An [endDay] before [startDay] puts everything on [startDay].
     */
    fun <T> distribute(items: List<T>, startDay: Long, endDay: Long): List<PlanDay<T>> {
        if (items.isEmpty()) return emptyList()
        val days = (endDay - startDay + 1).coerceAtLeast(1)
        val count = items.size.toLong()
        return items.withIndex()
            .groupBy({ (index, _) -> startDay + index * days / count }, { it.value })
            .map { (day, dayItems) -> PlanDay(day, dayItems) }
    }

    /** The pages still worth planning: not finished and not already waiting in the plan. */
    fun <T> remaining(pages: List<T>, url: (T) -> String, doneUrls: Set<String>, plannedUrls: Set<String>): List<T> =
        pages.filter { page -> url(page).let { it !in doneUrls && it !in plannedUrls } }
}

/** Ordering, carry-over and reordering of tasks. `createdAt` doubles as the position within a day. */
object PlannerLogic {
    private val displayOrder = compareBy<PlannerTaskEntity>({ it.done }, { it.createdAt }, { it.id })

    fun sorted(tasks: List<PlannerTaskEntity>): List<PlannerTaskEntity> = tasks.sortedWith(displayOrder)

    /** Unfinished tasks of days before [todayKey], oldest first. */
    fun overdue(tasks: List<PlannerTaskEntity>, todayKey: String): List<PlannerTaskEntity> =
        tasks.filter { !it.done && it.date < todayKey }.sortedWith(compareBy({ it.date }, { it.createdAt }, { it.id }))

    /**
     * Brings every unfinished task of an earlier day to today. Returns only the changed tasks:
     * dated [todayKey] and placed, oldest first, after the tasks today already has. Finished
     * tasks stay on their day as a record of what was done.
     */
    fun carryOver(tasks: List<PlannerTaskEntity>, todayKey: String, now: Long): List<PlannerTaskEntity> {
        val late = overdue(tasks, todayKey)
        if (late.isEmpty()) return emptyList()
        val base = appendPosition(tasks.filter { it.date == todayKey }, now)
        return late.mapIndexed { index, task -> task.copy(date = todayKey, createdAt = base + index) }
    }

    /** The position value for a task appended to a day that already holds [dayTasks]. */
    fun appendPosition(dayTasks: List<PlannerTaskEntity>, now: Long): Long {
        val last = dayTasks.maxOfOrNull { it.createdAt } ?: return now
        return maxOf(now, last + 1)
    }

    /**
     * Moves task [id] by [delta] places (-1 = up) among the tasks of its day that share its done
     * state. Returns the tasks whose position changed, ready to be written back; empty when the
     * move is not possible.
     */
    fun reorder(dayTasks: List<PlannerTaskEntity>, id: Long, delta: Int): List<PlannerTaskEntity> {
        val target = dayTasks.firstOrNull { it.id == id } ?: return emptyList()
        val group = sorted(dayTasks.filter { it.done == target.done })
        val from = group.indexOfFirst { it.id == id }
        val to = (from + delta).coerceIn(0, group.lastIndex)
        if (from == to) return emptyList()
        val reordered = group.toMutableList().apply { add(to, removeAt(from)) }
        // Reuse the group's own position values, made strictly increasing so ties cannot undo the move.
        val positions = LongArray(group.size)
        for (i in group.indices) {
            positions[i] = if (i == 0) group[i].createdAt else maxOf(group[i].createdAt, positions[i - 1] + 1)
        }
        return reordered.mapIndexedNotNull { index, task ->
            if (task.createdAt == positions[index]) null else task.copy(createdAt = positions[index])
        }
    }
}
