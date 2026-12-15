package com.altale.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.altale.app.ui.theme.HairlineColor
import com.altale.app.ui.theme.TextMuted
import com.altale.app.ui.theme.TextPrimary

val ScreenHorizontalPadding = 20.dp

@Composable
fun HairlineDivider(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(HairlineColor)
    )
}

@Composable
fun ScreenHeader(title: String, subtitle: String? = null) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenHorizontalPadding)
            .padding(top = 24.dp, bottom = 16.dp)
    ) {
        Text(text = title, style = MaterialTheme.typography.displaySmall, color = TextPrimary)
        if (subtitle != null) {
            Text(text = subtitle, style = MaterialTheme.typography.bodyMedium, color = TextMuted)
        }
    }
}

@Composable
fun SectionLabel(text: String) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelMedium,
        color = TextMuted,
        modifier = Modifier
            .padding(horizontal = ScreenHorizontalPadding)
            .padding(top = 28.dp, bottom = 8.dp)
    )
}

/** Left: muted time/label column. Right: title + muted meta. */
@Composable
fun AgendaRow(
    time: String,
    title: String,
    meta: String,
    struck: Boolean = false
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenHorizontalPadding, vertical = 14.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = time,
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted,
            modifier = Modifier.width(84.dp)
        )
        Column(Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = if (struck) TextMuted else TextPrimary,
                textDecoration = if (struck) TextDecoration.LineThrough else null
            )
            Text(text = meta, style = MaterialTheme.typography.bodyMedium, color = TextMuted)
        }
    }
    HairlineDivider()
}

/** Label on the left, value on the right. Value color is overridable for financial deltas. */
@Composable
fun ValueRow(
    label: String,
    value: String,
    meta: String? = null,
    valueColor: Color = TextPrimary
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenHorizontalPadding, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(text = label, style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
            if (meta != null) {
                Text(text = meta, style = MaterialTheme.typography.bodyMedium, color = TextMuted)
            }
        }
        Text(text = value, style = MaterialTheme.typography.bodyLarge, color = valueColor)
    }
    HairlineDivider()
}
