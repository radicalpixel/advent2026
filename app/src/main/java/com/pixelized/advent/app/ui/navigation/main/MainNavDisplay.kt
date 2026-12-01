package com.pixelized.advent.app.ui.navigation.main

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.pixelized.advent.app.ui.navigation.destination.day1ScreenDestinationEntry
import com.pixelized.advent.app.ui.navigation.destination.mainScreenDestinationEntry

val LocalMainNavigator = staticCompositionLocalOf<MainNavigator> {
    error("MainNavigator no yet ready")
}

@Composable
fun MainNavDisplay(
    modifier: Modifier = Modifier,
    mainNavigator: MainNavigator,
) {
    CompositionLocalProvider(
        LocalMainNavigator provides mainNavigator,
    ) {
        DefaultNavDisplay(
            modifier = modifier,
            mainNavigator = mainNavigator,
        ) {
            mainScreenDestinationEntry()
            day1ScreenDestinationEntry()
        }
    }
}

@Composable
private fun DefaultNavDisplay(
    modifier: Modifier,
    mainNavigator: MainNavigator,
    builder: EntryProviderScope<Any>.() -> Unit,
) {
    NavDisplay(
        modifier = modifier,
        backStack = mainNavigator.backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        onBack = {
            mainNavigator.popBackstack()
        },
        entryProvider = entryProvider(
            builder = builder
        ),
        transitionSpec = {
            val enter = slideInHorizontally(initialOffsetX = { it })
            val exit = fadeOut()
            enter togetherWith exit
        },
        popTransitionSpec = {
            val enter = fadeIn()
            val exit = slideOutHorizontally(targetOffsetX = { it })
            enter togetherWith exit
        },
        predictivePopTransitionSpec = {
            val enter = fadeIn()
            val exit = slideOutHorizontally(targetOffsetX = { it })
            enter togetherWith exit
        },
    )
}