package org.delcom.helpers

import java.text.SimpleDateFormat
import java.time.Instant
import java.util.*

fun instantToDate(instant: Instant): Date {
    return Date(instant.toEpochMilli())
}

fun parseDate(dateStr: String): Date? {
    return try {
        val format = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
        format.parse(dateStr)
    } catch (e: Exception) {
        null
    }
}
