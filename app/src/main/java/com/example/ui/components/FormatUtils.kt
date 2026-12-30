package com.example.ui.components

import java.util.Locale

fun formatDuration(totalSeconds: Int): String {
    val safe = totalSeconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return if (mins >= 60) {
        val hrs = mins / 60
        String.format(Locale.US, "%d:%02d:%02d", hrs, mins % 60, secs)
    } else {
        String.format(Locale.US, "%02d:%02d", mins, secs)
    }
}
