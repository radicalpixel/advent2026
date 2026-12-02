package com.pixelized.advent.core.day1

import com.pixelized.advent.core.utils.Input
import com.pixelized.advent.core.utils.loadInputFile
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals

class FarmingRobotTest {
    val robot = FarmingRobot()

    @Test
    fun testPathing1() = runTest {
        val actual = robot.travelDistance(program = "obbvb")
        assertEquals(16, actual)
    }

    @Test
    fun testPathing2() = runTest {
        val actual = robot.travelDistance(program = "roygbv")
        assertEquals(11, actual)
    }

    @Test
    fun testPathing3() = runTest {
        val actual = robot.travelDistance(program = "vbgyor")
        assertEquals(30, actual)
    }

    @Test
    fun testPathing4() = runTest {
        val actual = robot.travelDistance(program = "vvvvvv")
        assertEquals(35, actual)
    }

    @Test
    fun testPart1Result() = runTest {
        val program = loadInputFile(input = Input.DAY2).first()
        val actual = robot.travelDistance(program = program)
        assertEquals(3368, actual)
    }

    @Test
    fun testOptimizedPathing1() = runTest {
        val actual = robot.optimizedTravelDistance(program = "rybryb")
        assertEquals(32, actual)
    }

    @Test
    fun testOptimizedPathing2() = runTest {
        val actual = robot.optimizedTravelDistance(program = "vrvbvg")
        assertEquals(33, actual)
    }

    @Test
    fun testOptimizedPathing3() = runTest {
        val actual = robot.optimizedTravelDistance(program = "groovyyoyo")
        assertEquals(55, actual)
    }

    @Test
    fun testOptimizedPathing4() = runTest {
        val actual = robot.optimizedTravelDistance(program = "roygbvroygbvroygbv")
        assertEquals(103, actual)
    }

    @Test
    fun testPart2Result() = runTest {
        val program = loadInputFile(input = Input.DAY2).first()
        val actual = robot.optimizedTravelDistance(program = program)
        assertEquals(5629, actual)
    }
}