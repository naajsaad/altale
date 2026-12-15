package com.altale.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.altale.app.ui.components.AgendaRow
import com.altale.app.ui.components.ScreenHeader
import com.altale.app.ui.components.SectionLabel

private data class ClassEntry(
    val time: String,
    val title: String,
    val meta: String,
    val cancelled: Boolean = false
)

private data class DayAgenda(val day: String, val entries: List<ClassEntry>)

// Includes one cancellation and one room swap to preview recurring-class exception overrides.
private val dummyWeek = listOf(
    DayAgenda(
        "Monday", listOf(
            ClassEntry("08:00", "Basis Data", "Lab 1"),
            ClassEntry("13:00", "Matematika Diskrit", "Room 301")
        )
    ),
    DayAgenda(
        "Tuesday", listOf(
            ClassEntry("07:30", "Pemrograman C", "Lab 3"),
            ClassEntry("10:00", "Pancasila", "Room 204")
        )
    ),
    DayAgenda(
        "Wednesday", listOf(
            ClassEntry("09:00", "Bahasa Inggris", "Room 112", cancelled = true),
            ClassEntry("13:00", "Algoritma", "Moved to Lab 5 (was Lab 2)")
        )
    ),
    DayAgenda(
        "Thursday", listOf(
            ClassEntry("08:00", "Pemrograman C", "Lab 3"),
            ClassEntry("15:00", "E2C Division Meet", "Cafetaria")
        )
    ),
    DayAgenda(
        "Friday", listOf(
            ClassEntry("10:00", "Basis Data", "Lab 1")
        )
    )
)

@Composable
fun ScheduleScreen(modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ScreenHeader(title = "Schedule", subtitle = "This week")

        dummyWeek.forEach { day ->
            SectionLabel(day.day)
            day.entries.forEach { entry ->
                AgendaRow(
                    time = entry.time,
                    title = entry.title,
                    meta = if (entry.cancelled) "Cancelled" else entry.meta,
                    struck = entry.cancelled
                )
            }
        }
    }
}
