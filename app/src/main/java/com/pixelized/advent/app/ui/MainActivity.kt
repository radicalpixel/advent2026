package com.pixelized.advent.app.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.pixelized.advent.app.ui.navigation.main.MainNavDisplay
import com.pixelized.advent.app.ui.navigation.main.MainNavigator
import com.pixelized.advent.app.ui.theme.AdventOfCodeTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var mainNavigator: MainNavigator

    override fun onCreate(
        savedInstanceState: Bundle?,
    ) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            AdventOfCodeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    MainNavDisplay(
                        mainNavigator = mainNavigator,
                    )
                }
            }
        }
    }
}