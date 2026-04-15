package com.sorv2k.utilsdk.datetime

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit

/**
 * Utility object for date and time formatting and comparison operations.
 *
 * All methods accept Unix timestamps in milliseconds (as returned by
 * [System.currentTimeMillis] or [java.util.Date.getTime]).
 *
 * Uses [SimpleDateFormat] and [Calendar] for broad compatibility with Min SDK 24
 * without requiring core library desugaring.
 */
object DateTimeUtils {

    /**
     * Formats a Unix timestamp as a human-readable date string using the given [pattern].
     *
     * The pattern follows [SimpleDateFormat] conventions (e.g. `"dd MMM yyyy"`, `"hh:mm a"`).
     * Output is locale-sensitive (uses [Locale.getDefault]).
     *
     * @param timestamp Unix timestamp in milliseconds.
     * @param pattern   A [SimpleDateFormat]-compatible date pattern.
     * @return Formatted date string.
     */
    fun formatDate(timestamp: Long, pattern: String = "dd MMM yyyy"): String {
        val sdf = SimpleDateFormat(pattern, Locale.getDefault())
        return sdf.format(timestamp)
    }

    /**
     * Returns a human-readable relative time string for the given [timestamp],
     * such as `"just now"`, `"5m ago"`, `"2h ago"`, `"3d ago"`, `"1w ago"`,
     * `"2mo ago"`, or `"1y ago"`.
     *
     * @param timestamp Unix timestamp in milliseconds representing a past point in time.
     * @return A relative time description string.
     */
    fun getRelativeTime(timestamp: Long): String {
        val diff = System.currentTimeMillis() - timestamp
        return when {
            diff < TimeUnit.MINUTES.toMillis(1)  -> "just now"
            diff < TimeUnit.HOURS.toMillis(1)    -> "${TimeUnit.MILLISECONDS.toMinutes(diff)}m ago"
            diff < TimeUnit.DAYS.toMillis(1)     -> "${TimeUnit.MILLISECONDS.toHours(diff)}h ago"
            diff < TimeUnit.DAYS.toMillis(7)     -> "${TimeUnit.MILLISECONDS.toDays(diff)}d ago"
            diff < TimeUnit.DAYS.toMillis(30)    -> "${TimeUnit.MILLISECONDS.toDays(diff) / 7}w ago"
            diff < TimeUnit.DAYS.toMillis(365)   -> "${TimeUnit.MILLISECONDS.toDays(diff) / 30}mo ago"
            else                                 -> "${TimeUnit.MILLISECONDS.toDays(diff) / 365}y ago"
        }
    }

    /**
     * Returns `true` if the given [timestamp] falls on today's calendar date
     * (in the device's local timezone).
     *
     * @param timestamp Unix timestamp in milliseconds.
     */
    fun isToday(timestamp: Long): Boolean {
        val today = Calendar.getInstance()
        val target = Calendar.getInstance().apply { timeInMillis = timestamp }
        return today.get(Calendar.YEAR) == target.get(Calendar.YEAR) &&
                today.get(Calendar.DAY_OF_YEAR) == target.get(Calendar.DAY_OF_YEAR)
    }

    /**
     * Returns `true` if [t1] and [t2] fall on the same calendar date
     * (in the device's local timezone). Useful for grouping items by day.
     *
     * @param t1 First Unix timestamp in milliseconds.
     * @param t2 Second Unix timestamp in milliseconds.
     */
    fun isSameDay(t1: Long, t2: Long): Boolean {
        val cal1 = Calendar.getInstance().apply { timeInMillis = t1 }
        val cal2 = Calendar.getInstance().apply { timeInMillis = t2 }
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)
    }
}
