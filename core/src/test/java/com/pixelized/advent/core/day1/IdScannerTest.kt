package com.pixelized.advent.core.day1

import com.pixelized.advent.core.utils.Input
import com.pixelized.advent.core.utils.loadInputFile
import org.junit.Test

class IdScannerTest {
    @Test
    fun test_scanner() {
        val data = listOf(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76)
        val scanner = IdScanner()
        val result = scanner.find3MostCommon(input = data)

        assert(result[0] == 57)
        assert(result[1] == 43)
        assert(result[2] == 76)
        assert(result[0] * result[1] * result[2] == 186276)
    }

    @Test
    fun use_scanner() {
        val data = loadInputFile(Input.DAY1).map { it.toInt() }
        val scanner = IdScanner()
        val result = scanner.find3MostCommon(input = data)
        println("result: ${result[0] * result[1] * result[2]}")

        assert(result[0] == 405)
        assert(result[1] == 320)
        assert(result[2] == 548)
        assert(result[0] * result[1] * result[2] == 71020800)
    }
}