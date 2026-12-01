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
import javax.inject.Inject
import kotlin.time.DurationUnit
import kotlin.time.toDuration

@HiltViewModel
class Day1ViewModel @Inject constructor() : ViewModel() {

    private val scanner = IdScanner()
    val daily = MutableStateFlow(empty())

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
                    most = emptyList(),
                    least = emptyList(),
                )
            }

            scan()
        }
    }

    fun scan() {
        val inputs = CoreResources.getInput(input = Input.DAY1).map { it.toInt() }.toMutableList()
        viewModelScope.launch {
            scanner.findExtremeIds(
                input = inputs,
                callback = { output ->
                    delay(50.toDuration(DurationUnit.MILLISECONDS))
                    daily.update { daily ->
                        daily.copy(
                            inputs = daily.inputs.toMutableList().also {
                                it.removeAt(0)
                            },
                            most = listOf(
                                Day1Uio.Amount(
                                    value = "${output.firstMost.value}",
                                    amount = "${output.firstMost.amount}",
                                ),
                                Day1Uio.Amount(
                                    value = "${output.secondMost.value}",
                                    amount = "${output.secondMost.amount}",
                                ),
                                Day1Uio.Amount(
                                    value = "${output.tertiaryMost.value}",
                                    amount = "${output.tertiaryMost.amount}",
                                ),
                            ),
                            least = listOf(
                                Day1Uio.Amount(
                                    value = "${output.firstLeast.value}",
                                    amount = "${output.firstLeast.amount}",
                                ),
                                Day1Uio.Amount(
                                    value = "${output.secondLeast.value}",
                                    amount = "${output.secondLeast.amount}",
                                ),
                                Day1Uio.Amount(
                                    value = "${output.tertiaryLeast.value}",
                                    amount = "${output.tertiaryLeast.amount}",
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
        most = emptyList(),
        least = emptyList(),
    )
}

