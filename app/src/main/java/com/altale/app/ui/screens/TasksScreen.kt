package com.altale.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.altale.app.ui.components.HairlineDivider
import com.altale.app.ui.components.ScreenHeader
import com.altale.app.ui.components.ScreenHorizontalPadding
import com.altale.app.ui.theme.AmoledBlack
import com.altale.app.ui.theme.TextMuted
import com.altale.app.ui.theme.TextPrimary

private data class DummyTask(val id: Int, val title: String, val due: String)

private val dummyLists: List<Pair<String, List<DummyTask>>> = listOf(
    "Academic" to listOf(
        DummyTask(1, "Submit C angle-conversion program", "Due today"),
        DummyTask(2, "Draft Pancasila group report", "Due tomorrow"),
        DummyTask(3, "Read Basis Data chapter 4", "Due Fri")
    ),
    "Organization / E2C" to listOf(
        DummyTask(4, "Prepare division intro", "Due Fri"),
        DummyTask(5, "Review newscasting script", "No due date")
    ),
    "Daily Life" to listOf(
        DummyTask(6, "Laundry", "No due date"),
        DummyTask(7, "Top up printing balance", "Due Sat")
    )
)

@Composable
fun TasksScreen(modifier: Modifier = Modifier) {
    var selectedList by rememberSaveable { mutableIntStateOf(0) }
    val done = remember { mutableStateMapOf<Int, Boolean>() }

    Column(
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ScreenHeader(title = "Tasks")

        // List switcher: text only, selected = white + underline.
        Row(
            Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = ScreenHorizontalPadding),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            dummyLists.forEachIndexed { index, (name, _) ->
                val selected = index == selectedList
                Column(
                    Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { selectedList = index },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = name,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (selected) TextPrimary else TextMuted,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    Box(
                        Modifier
                            .height(2.dp)
                            .fillMaxWidth()
                            .background(if (selected) TextPrimary else AmoledBlack)
                    )
                }
            }
        }
        HairlineDivider()

        dummyLists[selectedList].second.forEach { task ->
            val checked = done[task.id] == true
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = { done[task.id] = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = TextPrimary,
                        uncheckedColor = TextMuted,
                        checkmarkColor = AmoledBlack
                    )
                )
                Column(Modifier.weight(1f)) {
                    Text(
                        text = task.title,
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (checked) TextMuted else TextPrimary,
                        textDecoration = if (checked) TextDecoration.LineThrough else null
                    )
                    Text(
                        text = task.due,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted
                    )
                }
            }
            HairlineDivider()
        }
    }
}
