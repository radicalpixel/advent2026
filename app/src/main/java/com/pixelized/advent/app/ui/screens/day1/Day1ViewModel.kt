package com.pixelized.advent.app.ui.screens.day1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pixelized.advent.app.utils.CoreResources
import com.pixelized.advent.core.day1.IdScanner
import com.pixelized.advent.core.utils.Input
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject
import kotlin.time.DurationUnit
import kotlin.time.toDuration

@HiltViewModel
class Day1ViewModel @Inject constructor() : ViewModel() {

    private val scanner = IdScanner()
    val daily = MutableStateFlow(empty())

    private val placeholderId = (0..5).map { UUID.randomUUID().toString() }

    init {
        viewModelScope.launch {
            val inputs = CoreResources.getInput(input = Input.DAY1)

            daily.update {
                Day1Uio(
                    inputs = inputs.mapIndexed { index, string ->
                        Day1Uio.Input(
                            id = index,
                            value = string,
                        )
                    },
                    amount = emptyList(),
                    most = emptyList(),
                    least = emptyList(),
                )
            }

            scan()
        }
    }

    fun scan() {
        val inputs = CoreResources.getInput(input = Input.DAY1).map { it.toInt() }.toMutableList()
        val inputInitialSize = inputs.size

        viewModelScope.launch {
            scanner.findExtremeIds(
                input = inputs,
                callback = { output ->
                    delay(50.toDuration(DurationUnit.MILLISECONDS))
                    daily.update { daily ->
                        daily.copy(
                            inputs = daily.inputs.toMutableList()
                                .also { if (it.isNotEmpty()) it.removeAt(0) },
                            amount = when {
                                daily.inputs.isEmpty() && daily.amount.isEmpty() -> {
                                    output.accumulator.map { (value, amount) ->
                                        Day1Uio.Input(
                                            id = inputInitialSize + value,
                                            value = "$value $amount"
                                        )
                                    }.toMutableList().also {
                                        it.removeAt(0)
                                    }
                                }

                                daily.inputs.isEmpty() -> {
                                    daily.amount.toMutableList()
                                        .also { if (it.isNotEmpty()) it.removeAt(0) }
                                }

                                else -> {
                                    emptyList()
                                }
                            },
                            most = listOf(
                                Day1Uio.Amount(
                                    id = output.firstMost.value
                                        .takeIf { it != 0 }?.toString()
                                        ?: placeholderId[0],
                                    value = "${output.firstMost.value}",
                                    amount = "${output.firstMost.amount}",
                                ),
                                Day1Uio.Amount(
                                    id = output.secondMost.value
                                        .takeIf { it != 0 }?.toString()
                                        ?: placeholderId[1],
                                    value = "${output.secondMost.value}",
                                    amount = "${output.secondMost.amount}",
                                ),
                                Day1Uio.Amount(
                                    id = output.thirdMost.value
                                        .takeIf { it != 0 }?.toString()
                                        ?: placeholderId[2],
                                    value = "${output.thirdMost.value}",
                                    amount = "${output.thirdMost.amount}",
                                ),
                            ),
                            least = listOf(
                                Day1Uio.Amount(
                                    id = output.firstLeast.value
                                        .takeIf { it != 0 }?.toString()
                                        ?: placeholderId[3],
                                    value = "${output.firstLeast.value}",
                                    amount = "${output.firstLeast.amount.takeIf { it != Int.MAX_VALUE } ?: 0}",
                                ),
                                Day1Uio.Amount(
                                    id = output.secondLeast.value
                                        .takeIf { it != 0 }?.toString()
                                        ?: placeholderId[4],
                                    value = "${output.secondLeast.value}",
                                    amount = "${output.secondLeast.amount.takeIf { it != Int.MAX_VALUE } ?: 0}",
                                ),
                                Day1Uio.Amount(
                                    id = output.thirdLeast.value
                                        .takeIf { it != 0 }?.toString()
                                        ?: placeholderId[5],
                                    value = "${output.thirdLeast.value}",
                                    amount = "${output.thirdLeast.amount.takeIf { it != Int.MAX_VALUE } ?: 0}",
                                ),
                            ),
                        )
                    }
                }
            )
        }
    }

    fun empty() = Day1Uio(
        inputs = emptyList(),
        amount = emptyList(),
        most = emptyList(),
        least = emptyList(),
    )
}

