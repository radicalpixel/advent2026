package com.pixelized.advent.app.utils

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*

private const val STOP_TIMEOUT_MILLIS = 5000L

context(viewModel: ViewModel)
fun <T> Flow<T>.stateIn(
    started: SharingStarted = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
    initialValue: T,
): StateFlow<T> = this.stateIn(
    scope = viewModel.viewModelScope,
    started = started,
    initialValue = initialValue,
)

context(viewModel: ViewModel)
fun <T> Flow<T>.shareIn(
    started: SharingStarted = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
): SharedFlow<T> = this.shareIn(
    scope = viewModel.viewModelScope,
    started = started,
)