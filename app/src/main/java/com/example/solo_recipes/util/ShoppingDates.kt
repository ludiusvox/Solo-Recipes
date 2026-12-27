package com.example.solo_recipes.util

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Date-key handling for the shopping list's date tabs.
 *
 * Keys are stored as "MMM dd" strings (e.g. "Dec 11") with no year, so they
 * must not be ordered as plain strings: "Nov 30" sorts after "Dec 01"
 * lexicographically even though it is the older date. Every key is therefore
 * resolved to an actual calendar date before ordering: the most recent
 * occurrence of its month/day on or before today. A key can never describe a
 * future date, so a month/day that is still ahead this year belongs to last
 * year.
 */
object ShoppingDates {
    private const val KEY_PATTERN = "MMM dd"

    /**
     * How many dated shopping lists are retained. When a new list is saved,
     * the oldest dates fall out of the persisted map so the history never
     * grows past this many entries.
     */
    const val MAX_SAVED_DATES = 4

    /** The date-tab key for [now], e.g. "Dec 11". */
    fun todayKey(now: Date = Date(), locale: Locale = Locale.getDefault()): String =
        SimpleDateFormat(KEY_PATTERN, locale).format(now)

    /**
     * Resolves a "MMM dd" key to the most recent calendar date at or before
     * [today] that matches its month/day, or null if the key cannot be parsed.
     */
    fun resolve(key: String, today: Date, locale: Locale = Locale.getDefault()): Date? {
        val format = SimpleDateFormat(KEY_PATTERN, locale)
        format.isLenient = false
        return try {
            val parsed = format.parse(key) ?: return null
            val todayCal = Calendar.getInstance(locale).apply { time = today }
            val candidate = Calendar.getInstance(locale).apply {
                time = parsed
                set(Calendar.YEAR, todayCal.get(Calendar.YEAR))
            }
            if (candidate.timeInMillis > todayCal.timeInMillis) {
                candidate.add(Calendar.YEAR, -1)
            }
            candidate.time
        } catch (e: ParseException) {
            null
        }
    }

    /**
     * Orders date-tab keys newest first. Keys that cannot be parsed are pushed
     * to the end (ordered lexicographically among themselves) so that a locale
     * change or a corrupted save file cannot scramble the whole list.
     */
    fun sortedKeysNewestFirst(
        keys: Collection<String>,
        today: Date = Date(),
        locale: Locale = Locale.getDefault()
    ): List<String> = keys.sortedWith { a, b ->
        val dateA = resolve(a, today, locale)
        val dateB = resolve(b, today, locale)
        when {
            dateA != null && dateB != null -> dateB.compareTo(dateA)
            dateA != null -> -1
            dateB != null -> 1
            else -> b.compareTo(a)
        }
    }

    /**
     * The [max] newest keys from [keys], newest first. When there are more
     * than [max] keys the oldest are dropped, so callers never persist more
     * than the retained history. Keys that cannot be resolved to a date sort
     * last and are dropped once [max] parseable keys exist.
     */
    fun trimToNewest(
        keys: Collection<String>,
        max: Int = MAX_SAVED_DATES,
        today: Date = Date(),
        locale: Locale = Locale.getDefault()
    ): List<String> = sortedKeysNewestFirst(keys, today, locale).take(max)
}
