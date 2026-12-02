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
}