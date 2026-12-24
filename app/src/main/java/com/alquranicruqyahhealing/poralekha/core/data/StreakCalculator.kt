package com.alquranicruqyahhealing.poralekha.core.data

data class Streak(val current: Int = 0, val longest: Int = 0)

/** Pure streak maths over the set of days (epoch days) that have study time. */
object StreakCalculator {
    /**
     * [Streak.current] counts consecutive study days ending today — or ending yesterday when
     * nothing was studied yet today, so a streak is not shown as broken before the day is over.
     * [Streak.longest] is the longest run ever. Days after [today] are ignored.
     */
    fun calculate(studyDays: Set<Long>, today: Long): Streak {
        val days = studyDays.filter { it <= today }.toSortedSet()
        if (days.isEmpty()) return Streak()

        var longest = 0
        var run = 0
        var previous: Long? = null
        for (day in days) {
            run = if (previous != null && day == previous + 1) run + 1 else 1
            if (run > longest) longest = run
            previous = day
        }

        var cursor = if (today in days) today else today - 1
        var current = 0
        while (cursor in days) {
            current++
            cursor--
        }
        return Streak(current = current, longest = longest)
    }
}
