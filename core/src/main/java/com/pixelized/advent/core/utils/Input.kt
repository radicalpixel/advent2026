package com.pixelized.advent.core.utils

import java.io.File

private const val RESOURCES_DIR = "./src/main/resources/"

enum class Input(val fileName: String) {
    DAY1("day1.input"),
    DAY2("day2.input"),
}

fun loadInputFile(
    input: Input,
): List<String> {
    return File("$RESOURCES_DIR${input.fileName}").readLines()
}
