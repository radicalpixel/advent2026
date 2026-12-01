package com.pixelized.advent.core.day1

import com.pixelized.advent.core.utils.Input
import com.pixelized.advent.core.utils.loadInputFile
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.ExperimentalKotlinTestApi
import kotlin.test.assertEquals

class IdScannerTest {
    @Test
    fun test_scanner_most_common() = runTest {
        val data = TEST_DATA
        val scanner = IdScanner()
        val result = scanner.findExtremeIds(input = data)

        assertEquals(57, result[0])
        assertEquals(43, result[1])
        assertEquals(76, result[2])
        assertEquals(186276, result[0] * result[1] * result[2])
    }

    @OptIn(ExperimentalKotlinTestApi::class)
    @Test
    fun test_scanner_least_common() = runTest {
        val data = TEST_DATA
        val scanner = IdScanner()
        val result = scanner.findExtremeIds(input = data)

        assertEquals(55, result[3])
        assertEquals(45, result[4])
        assertEquals(78, result[5])
        assertEquals(193050, result[3] * result[4] * result[5])
    }

    @Test
    fun use_scanner_for_most_common_id() = runTest {
        val data = loadInputFile(Input.DAY1).map { it.toInt() }
        val scanner = IdScanner()
        val result = scanner.findExtremeIds(input = data)

        assertEquals(405, result[0])
        assertEquals(548, result[1])
        assertEquals(320, result[2])
        assertEquals(71020800, result[0] * result[1] * result[2])
    }

    @Test
    fun use_scanner_for_least_common_id() = runTest {
        val data = loadInputFile(Input.DAY1).map { it.toInt() }
        val scanner = IdScanner()
        val result = scanner.findExtremeIds(input = data)

        assertEquals(399, result[3])
        assertEquals(369, result[4])
        assertEquals(214, result[5])
        assertEquals(31507434, result[3] * result[4] * result[5])
    }

    private val TEST_DATA = listOf(
        57, 57, 55, 57, 76, 78, 57,
        45, 43, 78, 43, 76, 43, 78,
        57, 45, 57, 76, 43, 43, 76,
    )
}