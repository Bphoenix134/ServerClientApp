package utils

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun formatTime(ts: Long): String {
    val formatter = DateTimeFormatter.ofPattern("dd.MM HH:mm")

    return Instant.ofEpochMilli(ts)
        .atZone(ZoneId.systemDefault())
        .format(formatter)
}