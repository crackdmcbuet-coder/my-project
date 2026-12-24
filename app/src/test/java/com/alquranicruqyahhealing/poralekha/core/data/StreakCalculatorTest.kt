package com.alquranicruqyahhealing.poralekha.core.data

import org.junit.Assert.assertEquals
import org.junit.Test

class StreakCalculatorTest {
    private val today = 20_000L

    private fun streak(vararg offsets: Int) = StreakCalculator.calculate(offsets.map { today + it }.toSet(), today)

    @Test
    fun `no study means no streak`() {
        assertEquals(Streak(0, 0), StreakCalculator.calculate(emptySet(), today))
    }

    @Test
    fun `only today`() {
        assertEquals(Streak(1, 1), streak(0))
    }

    @Test
    fun `consecutive days ending today`() {
        assertEquals(Streak(4, 4), streak(-3, -2, -1, 0))
    }

    @Test
    fun `a streak ending yesterday is still alive`() {
        assertEquals(Streak(3, 3), streak(-3, -2, -1))
    }

    @Test
    fun `a streak that ended two days ago is broken`() {
        assertEquals(Streak(0, 3), streak(-4, -3, -2))
    }

    @Test
    fun `longest run can be older than the current one`() {
        assertEquals(Streak(2, 5), streak(-20, -19, -18, -17, -16, -5, -1, 0))
    }

    @Test
    fun `gaps reset the run`() {
        assertEquals(Streak(1, 2), streak(-10, -9, -7, -5, -4, -2, 0))
    }

    @Test
    fun `future days are ignored`() {
        assertEquals(Streak(1, 1), streak(0, 1, 2, 3))
        assertEquals(Streak(0, 0), streak(2, 3))
    }
}
