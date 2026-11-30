package com.pixelized.advent.app.ui.navigation.destination

import androidx.navigation3.runtime.EntryProviderScope
import com.pixelized.advent.app.ui.navigation.main.MainDestination
import com.pixelized.advent.app.ui.navigation.main.MainNavigator
import com.pixelized.advent.app.ui.screens.main.MainScreen

data object MainScreenDestination : MainDestination

fun EntryProviderScope<Any>.mainScreenDestinationEntry() {
    entry<MainScreenDestination> {
        MainScreen()
    }
}

fun MainNavigator.navigateToMainScreen() {
    goTo(MainScreenDestination)
}