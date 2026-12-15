package com.altale.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.altale.app.ui.components.HairlineDivider
import com.altale.app.ui.screens.FinanceScreen
import com.altale.app.ui.screens.ScheduleScreen
import com.altale.app.ui.screens.TasksScreen
import com.altale.app.ui.screens.TodayScreen
import com.altale.app.ui.theme.AltaleTheme
import com.altale.app.ui.theme.AmoledBlack
import com.altale.app.ui.theme.TextMuted
import com.altale.app.ui.theme.TextPrimary

enum class AltaleTab(val label: String) {
    Today("Today"),
    Schedule("Schedule"),
    Tasks("Tasks"),
    Finance("Finance")
}

@Composable
fun AltaleApp() {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }
    val tabs = AltaleTab.entries

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = AmoledBlack,
        contentColor = TextPrimary,
        bottomBar = {
            AltaleBottomBar(
                tabs = tabs,
                selectedIndex = selectedIndex,
                onSelect = { selectedIndex = it }
            )
        }
    ) { innerPadding ->
        val screenModifier = Modifier.padding(innerPadding)
        when (tabs[selectedIndex]) {
            AltaleTab.Today -> TodayScreen(screenModifier)
            AltaleTab.Schedule -> ScheduleScreen(screenModifier)
            AltaleTab.Tasks -> TasksScreen(screenModifier)
            AltaleTab.Finance -> FinanceScreen(screenModifier)
        }
    }
}

/** Text-only bottom bar: hairline top border, no icons, no pill indicator, no elevation. */
@Composable
private fun AltaleBottomBar(
    tabs: List<AltaleTab>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(AmoledBlack)
            .navigationBarsPadding()
    ) {
        HairlineDivider()
        Row(
            Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            tabs.forEachIndexed { index, tab ->
                val selected = index == selectedIndex
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            role = Role.Tab,
                            onClick = { onSelect(index) }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (selected) {
                        Box(
                            Modifier
                                .align(Alignment.TopCenter)
                                .width(24.dp)
                                .height(2.dp)
                                .background(TextPrimary)
                        )
                    }
                    Text(
                        text = tab.label,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (selected) TextPrimary else TextMuted
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun AltaleAppPreview() {
    AltaleTheme { AltaleApp() }
}
