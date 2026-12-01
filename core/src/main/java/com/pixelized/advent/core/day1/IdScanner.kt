package com.pixelized.advent.core.day1

class IdScanner {

    fun findExtremeIds(
        input: List<Int>
    ): List<Int> {
        val amountByValue = hashMapOf<Int, Int>()
        val valueByAmount = hashMapOf<Int, MutableList<Int>>()

        input.forEach { value ->
            val amount = amountByValue.getOrDefault(value, 0) + 1
            amountByValue[value] = amount

            if (amount > 1) {
                valueByAmount[amount - 1]?.apply { remove(value) }
            }
            valueByAmount[amount] = valueByAmount.getOrDefault(amount, mutableListOf())
                .apply { add(value) }
        }

        val sortedInputByUsage = valueByAmount.flatMap { entry ->
            entry.value
        }

        return listOf(
            sortedInputByUsage[sortedInputByUsage.lastIndex - 0],
            sortedInputByUsage[sortedInputByUsage.lastIndex - 1],
            sortedInputByUsage[sortedInputByUsage.lastIndex - 2],
            sortedInputByUsage[0],
            sortedInputByUsage[1],
            sortedInputByUsage[2],
        )
    }
}