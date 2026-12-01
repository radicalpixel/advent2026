package com.pixelized.advent.core.day1

class IdScanner {

    class Output(
        val firstMost: Value = Value(value = 0, amount = 0),
        val secondMost: Value = Value(value = 0, amount = 0),
        val tertiaryMost: Value = Value(value = 0, amount = 0),
        val firstLeast: Value = Value(value = 0, amount = 0),
        val secondLeast: Value = Value(value = 0, amount = 0),
        val tertiaryLeast: Value = Value(value = 0, amount = 0),
    ) {
        data class Value(
            var value: Int,
            var amount: Int,
        )
    }

    suspend fun findExtremeIds(
        input: List<Int>,
        callback: (suspend (Output) -> Unit)? = null,
    ): List<Int> {
        val amountByValue = hashMapOf<Int, Int>()
        val valueByAmount = hashMapOf<Int, MutableList<Int>>()
        val output = Output()

        input.forEach { value ->
            val amount = amountByValue.getOrDefault(value, 0) + 1
            amountByValue[value] = amount

            if (amount > 1) {
                valueByAmount[amount - 1]?.apply { remove(value) }
            }
            valueByAmount[amount] = valueByAmount
                .getOrDefault(amount, mutableListOf())
                .apply { add(value) }

            callback?.let { callback ->
                val sortedInputByUsage = valueByAmount.flatMap { entry -> entry.value }

                sortedInputByUsage.getOrNull(sortedInputByUsage.lastIndex - 0).let {
                    output.firstMost.value = it ?: 0
                    output.firstMost.amount = amountByValue[it] ?: 0
                }
                sortedInputByUsage.getOrNull(sortedInputByUsage.lastIndex - 1).let {
                    output.secondMost.value = it ?: 0
                    output.secondMost.amount = amountByValue[it] ?: 0
                }
                sortedInputByUsage.getOrNull(sortedInputByUsage.lastIndex - 2).let {
                    output.tertiaryMost.value = it ?: 0
                    output.tertiaryMost.amount = amountByValue[it] ?: 0
                }
                sortedInputByUsage.getOrNull(2).let {
                    output.firstLeast.value = it ?: 0
                    output.firstLeast.amount = amountByValue[it] ?: 0
                }
                sortedInputByUsage.getOrNull(1).let {
                    output.secondLeast.value = it ?: 0
                    output.secondLeast.amount = amountByValue[it] ?: 0
                }
                sortedInputByUsage.getOrNull(0).let {
                    output.tertiaryLeast.value = it ?: 0
                    output.tertiaryLeast.amount = amountByValue[it] ?: 0
                }

                callback(output)
            }
        }

        val sortedInputByUsage = valueByAmount.flatMap { entry -> entry.value }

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