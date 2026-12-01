package com.pixelized.advent.app.ui.screens.main

import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pixelized.advent.app.R
import com.pixelized.advent.app.ui.navigation.destination.navigateToDay1Screen
import com.pixelized.advent.app.ui.navigation.main.LocalMainNavigator
import com.pixelized.advent.app.ui.theme.AdventOfCodeTheme
import com.pixelized.advent.app.ui.theme.advent

private enum class DailyUio(
    @StringRes
    val resource: Int,
) {
    DAY1(R.string.day1_title)
}

@Composable
private fun rememberDailies(): List<DailyUio> {
    return remember {
        listOf(
            DailyUio.DAY1,
        )
    }
}

@Composable
fun MainScreen() {
    val navigator = LocalMainNavigator.current

    MainContent(
        dailies = rememberDailies(),
        onDaily = {
            when (it) {
                DailyUio.DAY1 -> navigator.navigateToDay1Screen()
            }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainContent(
    modifier: Modifier = Modifier,
    dailies: List<DailyUio>,
    onDaily: (DailyUio) -> Unit,
) {
    Scaffold(
        modifier = modifier,
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues = innerPadding),
        ) {
            item {
                Text(
                    modifier = Modifier.padding(all = 16.dp),
                    style = MaterialTheme.typography.headlineLarge,
                    text = stringResource(R.string.app_name),
                )
            }
            items(
                items = dailies,
            ) { item ->
                Row(
                    modifier = Modifier
                        .clickable { onDaily(item) }
                        .minimumInteractiveComponentSize()
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(space = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        style = MaterialTheme.advent.typography.bodyMedium,
                        maxLines = 1,
                        text = stringResource(id = item.resource),
                    )
                }
            }
        }
    }
}

@Composable
@Preview
private fun MainPreview() {
    AdventOfCodeTheme {
        MainContent(
            dailies = rememberDailies(),
            onDaily = { },
        )
    }
}

