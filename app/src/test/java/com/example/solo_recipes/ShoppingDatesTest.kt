package com.example.solo_recipes

import com.example.solo_recipes.util.ShoppingDates
import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ShoppingDatesTest {
    private val us = Locale.US

    private fun date(pattern: String, value: String): Date =
        SimpleDateFormat(pattern, us).parse(value)!!

    /**
     * The reported bug: when the day rolls over, the shopping list must treat
     * today's date as the newest key even if older keys were saved previously.
     */
    @Test
    fun listRollsOverToTodayWhenTheDayChanges() {
        val today = date("yyyy-MM-dd", "2026-12-11")
        val keys = listOf("Dec 10", "Nov 30")
        assertEquals(
            listOf("Dec 10", "Nov 30"),
            ShoppingDates.sortedKeysNewestFirst(keys, today, us)
        )
        assertEquals("Dec 11", ShoppingDates.todayKey(today, us))
    }

    @Test
    fun keysSortChronologicallyNotAlphabetically() {
        val today = date("yyyy-MM-dd", "2027-01-05")
        // Lexicographic order would rank "Nov 30" above "Dec 01" ("N" > "D").
        val keys = listOf("Nov 30", "Dec 01", "Dec 25", "Jan 04")
        assertEquals(
            listOf("Jan 04", "Dec 25", "Dec 01", "Nov 30"),
            ShoppingDates.sortedKeysNewestFirst(keys, today, us)
        )
    }

    @Test
    fun keyFromPreviousYearResolvesToLastYear() {
        val today = date("yyyy-MM-dd", "2027-01-02")
        assertEquals(
            date("yyyy-MM-dd", "2026-12-11"),
            ShoppingDates.resolve("Dec 11", today, us)
        )
    }

    @Test
    fun unparseableKeysSortLast() {
        val today = date("yyyy-MM-dd", "2026-12-11")
        val keys = listOf("garbage", "Dec 10", "Dec 11")
        assertEquals(
            listOf("Dec 11", "Dec 10", "garbage"),
            ShoppingDates.sortedKeysNewestFirst(keys, today, us)
        )
    }
}