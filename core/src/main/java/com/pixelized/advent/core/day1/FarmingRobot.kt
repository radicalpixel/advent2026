package com.pixelized.advent.core.day1

class FarmingRobot {

    companion object {
        private const val PATTERN = "roygbv"
    }

    fun travelDistance(
        pattern: String = PATTERN,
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

    fun optimizedTravelDistance(
        pattern: String = PATTERN,
        program: String,
    ): Int {
        var distance = 0
        var currentWaypoint = pattern.first()

        val distanceTree = buildDistanceTree(pattern)
        val instructions = buildInstructionMap(program = program)

        while (instructions.haveNextInstruction()) {
            val destination = instructions.nextInstruction(
                waypoint = currentWaypoint,
                tree = distanceTree,
            )
            distance += distanceTree[currentWaypoint]!![destination]!!
            currentWaypoint = destination
        }

        return distance
    }

    private fun buildInstructionMap(program: String): MutableMap<Char, Int> {
        val instructions = mutableMapOf<Char, Int>()

        program.forEach { waypoint ->
            instructions[waypoint] = (instructions[waypoint] ?: 0) + 1
        }

        return instructions
    }

    private fun MutableMap<Char, Int>.nextInstruction(
        waypoint: Char,
        tree: Map<Char, Map<Char, Int>>,
    ): Char {
        if ((this[waypoint] ?: 0) > 0) {
            this[waypoint] = this[waypoint]!! - 1
            return waypoint
        } else {
            var nextDestination: Char = waypoint
            var nextDistance = 0
            tree[waypoint]!!.forEach { (destination, distance) ->
                if (nextDistance < distance && destination != waypoint) {
                    nextDestination = destination
                    nextDistance = distance
                }
            }
            return nextInstruction(
                waypoint = nextDestination,
                tree = tree,
            )
        }
    }

    private fun MutableMap<Char, Int>.haveNextInstruction(): Boolean {
        return any { entry -> entry.value > 0 }
    }

    private fun buildDistanceTree(pattern: String): Map<Char, Map<Char, Int>> {
        val tree = mutableMapOf<Char, MutableMap<Char, Int>>()

        pattern.indices.forEach { startPosition ->
            val startWaypoint = pattern.waypointAt(startPosition)

            ((startPosition + 1)..<(pattern.length + startPosition + 1)).forEach { endPosition ->
                val endWaypoint = pattern.waypointAt(endPosition)
                val distance = endPosition - startPosition
                tree.getOrPut(startWaypoint) { mutableMapOf() }[endWaypoint] = distance
            }
        }

        return tree
    }

    private fun String.waypointAt(index: Int): Char {
        return this[index % length]
    }
}


