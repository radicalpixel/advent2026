package com.pixelized.advent.core.day1

class FarmingRobot {

    fun travelDistance(
        pattern: String = "roygbv",
        program: String,
    ): Int {
        var distance = 0
        var currentWaypoint = pattern.first()
        val distanceTree = buildDistanceTree(pattern)

        program.forEach { waypoint ->
            distance += distanceTree[currentWaypoint]!![waypoint]!!
            currentWaypoint = waypoint
        }

        return distance
    }

    @OptIn(ExperimentalStdlibApi::class)
    private fun buildDistanceTree(pattern: String): Map<Char, Map<Char, Int>> {
        val tree = mutableMapOf<Char, MutableMap<Char, Int>>()

        pattern.indices.forEach { startPosition ->
            val startWaypoint = pattern.waypointAt(startPosition)

            ((startPosition + 1)..<(pattern.length + startPosition + 1)).forEach { endPosition ->
                val endWaypoint = pattern.waypointAt(endPosition)
                val distance = endPosition - startPosition
                tree.getOrPutIfNull(startWaypoint) { mutableMapOf() }[endWaypoint] = distance
            }
        }

        return tree
    }

    private fun String.waypointAt(index: Int): Char {
        return this[index % length]
    }
}


