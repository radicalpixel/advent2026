package com.pixelized.advent.app.ui.navigation.destination

import androidx.navigation3.runtime.EntryProviderScope
import com.pixelized.advent.app.ui.navigation.main.MainDestination
import com.pixelized.advent.app.ui.navigation.main.MainNavigator
import com.pixelized.advent.app.ui.screens.day1.Day1Screen
import com.pixelized.advent.app.ui.screens.main.MainScreen

data object Day1ScreenDestination : MainDestination

fun EntryProviderScope<Any>.day1ScreenDestinationEntry() {
    entry<Day1ScreenDestination> {
        Day1Screen()
    }
}

fun MainNavigator.navigateToDay1Screen() {
    goTo(Day1ScreenDestination)
}