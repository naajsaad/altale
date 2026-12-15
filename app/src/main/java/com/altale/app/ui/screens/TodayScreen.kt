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
import com.altale.app.ui.components.ValueRow
import com.altale.app.ui.theme.DeltaPositive

// Phase 0: static dummy data only. Replaced by ViewModel/Repository data from Phase 1+.
@Composable
fun TodayScreen(modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ScreenHeader(title = "Today", subtitle = "Tuesday, 15 December")

        SectionLabel("Schedule")
        AgendaRow("07:30", "Pemrograman C", "Lab 3 · 2 h")
        AgendaRow("10:00", "Pancasila", "Room 204 · 1 h 40 m")
        AgendaRow("13:00", "Focus: C assignment", "Time block · 1 h 30 m")
        AgendaRow("16:00", "E2C Newscasting meet", "Cafetaria · 1 h")

        SectionLabel("Due soon")
        AgendaRow("Today", "Submit C angle-conversion program", "Academic")
        AgendaRow("Tomorrow", "Draft Pancasila group report", "Academic")
        AgendaRow("Fri", "Prepare E2C division intro", "Organization / E2C")

        SectionLabel("Spending today")
        ValueRow(label = "Spent", value = "Rp 38.000", meta = "of Rp 75.000 allowance")
        ValueRow(label = "Left today", value = "Rp 37.000", valueColor = DeltaPositive)
    }
}
