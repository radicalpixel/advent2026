package com.pixelized.advent.app.ui.screens.day1

import android.content.res.Configuration
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pixelized.advent.app.R
import com.pixelized.advent.app.ui.navigation.main.LocalMainNavigator
import com.pixelized.advent.app.ui.theme.AdventOfCodeTheme

data class Day1Uio(
    val inputs: List<Input>,
    val amount: List<Input>,
    val most: List<Amount>,
    val least: List<Amount>,
) {
    data class Input(
        val id: Int,
        val value: String,
    )

    data class Amount(
        val id: String,
        val value: String,
        val amount: String,
    )
}

@Composable
fun Day1Screen(
    viewModel: Day1ViewModel = hiltViewModel(),
) {
    val navigator = LocalMainNavigator.current
    val uio = viewModel.daily.collectAsStateWithLifecycle()

    Day1Content(
        uio = uio,
        onBack = {
            navigator.popBackstack()
        }
    )
}

@Composable
private fun Day1Content(
    modifier: Modifier = Modifier,
    uio: State<Day1Uio>,
    onBack: () -> Unit,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.outline_arrow_back_ios_new_24),
                            contentDescription = null,
                        )
                    }
                },
                title = {
                    Text(
                        text = stringResource(id = R.string.day1_title)
                    )
                }
            )
        },
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = innerPadding),
        ) {
            Inputs(
                modifier = Modifier.weight(weight = 1f),
                uio = uio,
            )
            Accumulator(
                modifier = Modifier.weight(weight = 1f),
                uio = uio,
            )
        }
    }
}

@Composable
private fun Inputs(
    modifier: Modifier = Modifier,
    uio: State<Day1Uio>,
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(space = 8.dp),
        contentPadding = PaddingValues(all = 16.dp),
        userScrollEnabled = false
    ) {
        items(
            items = uio.value.inputs,
            key = { it.id },
        ) {
            Text(
                modifier = Modifier.animateItem(
                    placementSpec = spring(
                        stiffness = Spring.StiffnessMedium,
                    ),
                ),
                style = MaterialTheme.typography.headlineLarge,
                text = it.value,
            )
        }
        items(
            items = uio.value.amount,
            key = { it.id },
        ) {
            Text(
                modifier = Modifier.animateItem(
                    placementSpec = spring(
                        stiffness = Spring.StiffnessMedium,
                    ),
                ),
                style = MaterialTheme.typography.headlineLarge,
                text = it.value,
            )
        }
    }
}

@Composable
private fun Accumulator(
    modifier: Modifier = Modifier,
    uio: State<Day1Uio>,
) {
    Column(
        modifier = modifier,
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(space = 8.dp),
            contentPadding = PaddingValues(all = 16.dp),
            userScrollEnabled = false
        ) {
            item {
                Text(
                    style = MaterialTheme.typography.headlineLarge,
                    text = stringResource(id = R.string.day1_most)
                )
            }
            items(
                items = uio.value.most,
                key = { item -> item.id },
            ) {
                AccumulatorItem(
                    modifier = Modifier.animateItem(),
                    amount = it,
                )
            }
        }
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(space = 8.dp),
            contentPadding = PaddingValues(all = 16.dp),
            userScrollEnabled = false
        ) {
            item {
                Text(
                    style = MaterialTheme.typography.headlineLarge,
                    text = stringResource(id = R.string.day1_least)
                )
            }
            items(
                items = uio.value.least,
                key = { item -> item.id },
            ) {
                AccumulatorItem(
                    modifier = Modifier.animateItem(),
                    amount = it,
                )
            }
        }
    }
}

@Composable
private fun AccumulatorItem(
    modifier: Modifier = Modifier,
    amount: Day1Uio.Amount
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(space = 8.dp),
    ) {
        Text(
            modifier = Modifier.alignByBaseline(),
            style = MaterialTheme.typography.headlineLarge,
            text = amount.value,
        )
        Text(
            modifier = Modifier.alignByBaseline(),
            style = MaterialTheme.typography.bodyMedium,
            text = stringResource(R.string.day1_amount),
        )
        Text(
            modifier = Modifier.alignByBaseline(),
            style = MaterialTheme.typography.headlineLarge,
            text = amount.amount,
        )
    }
}

@Composable
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun Day1Preview() {
    AdventOfCodeTheme {
        val inputs = remember {
            mutableStateOf(
                Day1Uio(
                    inputs = listOf(
                        Day1Uio.Input(id = 0, value = "57"),
                        Day1Uio.Input(id = 1, value = "57"),
                        Day1Uio.Input(id = 2, value = "55"),
                        Day1Uio.Input(id = 3, value = "57"),
                        Day1Uio.Input(id = 4, value = "76"),
                        Day1Uio.Input(id = 5, value = "78"),
                        Day1Uio.Input(id = 6, value = "57"),
                        Day1Uio.Input(id = 7, value = "45"),
                        Day1Uio.Input(id = 8, value = "43"),
                        Day1Uio.Input(id = 9, value = "78"),
                        Day1Uio.Input(id = 10, value = "43"),
                        Day1Uio.Input(id = 11, value = "76"),
                        Day1Uio.Input(id = 12, value = "43"),
                        Day1Uio.Input(id = 13, value = "78"),
                        Day1Uio.Input(id = 14, value = "57"),
                        Day1Uio.Input(id = 15, value = "45"),
                        Day1Uio.Input(id = 16, value = "57"),
                        Day1Uio.Input(id = 17, value = "76"),
                        Day1Uio.Input(id = 18, value = "43"),
                        Day1Uio.Input(id = 19, value = "43"),
                        Day1Uio.Input(id = 20, value = "76"),
                    ),
                    amount = emptyList(),
                    most = listOf(
                        Day1Uio.Amount(id = "0", value = "57", amount = "6"),
                        Day1Uio.Amount(id = "1", value = "43", amount = "5"),
                        Day1Uio.Amount(id = "2", value = "76", amount = "4"),
                    ),
                    least = listOf(
                        Day1Uio.Amount(id = "0", value = "55", amount = "3"),
                        Day1Uio.Amount(id = "1", value = "45", amount = "2"),
                        Day1Uio.Amount(id = "2", value = "78", amount = "1"),
                    ),
                )
            )
        }
        Day1Content(
            uio = inputs,
            onBack = { },
        )
    }
}