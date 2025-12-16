package com.date

import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

/**
 *
 *
 *
 *
 */


fun main() {
    val day: Int = 8
    val month: Int = 9
    val year: Int = 1823


    // creates a LocalDate for the given year, month, and day,
    // gets its day of the week, and
    // converts it into a readable string in the system’s language.

    val exactDate = LocalDate.of(year, month, day)
    val dayName = exactDate.dayOfWeek
    val result = dayName.getDisplayName(TextStyle.FULL, Locale.getDefault())
    println(result)

}