package com.pixelized.advent.app.utils

import com.pixelized.advent.core.utils.Input

object CoreResources {
    fun getInput(input: Input): List<String> =
        CoreResources::class.java.getResourceAsStream("/${input.fileName}")
            ?.bufferedReader()
            ?.use { it.readLines() }
            ?: emptyList()
}