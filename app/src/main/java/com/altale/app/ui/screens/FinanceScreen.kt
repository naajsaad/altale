package com.altale.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.altale.app.ui.components.ScreenHeader
import com.altale.app.ui.components.ScreenHorizontalPadding
import com.altale.app.ui.components.SectionLabel
import com.altale.app.ui.components.ValueRow
import com.altale.app.ui.theme.DeltaNegative
import com.altale.app.ui.theme.DeltaPositive
import com.altale.app.ui.theme.TextMuted
import com.altale.app.ui.theme.TextPrimary

@Composable
fun FinanceScreen(modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ScreenHeader(title = "Finance", subtitle = "Cycle ends 31 Dec · 16 days left")

        // Single unified pool.
        Column(Modifier.padding(horizontal = ScreenHorizontalPadding)) {
            Text(
                text = "Available",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )
            Text(
                text = "Rp 1.842.500",
                style = MaterialTheme.typography.displaySmall,
                color = TextPrimary
            )
            Text(
                text = "Allowance today: Rp 75.000 · Spent: Rp 38.000",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        SectionLabel("Budgets")
        ValueRow("Food", "Rp 420.000 / 900.000")
        ValueRow("Campus / Printing", "Rp 85.000 / 200.000")
        ValueRow("Transport", "Rp 130.000 / 250.000")

        SectionLabel("Fixed costs")
        ValueRow("Rent / Kos", "Rp 600.000", meta = "Deducted at cycle start")
        ValueRow("Subscriptions", "Rp 54.000", meta = "Deducted at cycle start")

        SectionLabel("Recent")
        ValueRow("Warung Bu Tini", "- Rp 18.000", meta = "Today", valueColor = DeltaNegative)
        ValueRow("Kopi Kenangan", "- Rp 20.000", meta = "Today", valueColor = DeltaNegative)
        ValueRow("Allowance top-up", "+ Rp 500.000", meta = "Yesterday", valueColor = DeltaPositive)
        ValueRow("Gojek", "- Rp 14.000", meta = "Yesterday", valueColor = DeltaNegative)
    }
}
