package com.pixelized.advent.core.day1

class IdScanner {

    class Output(
        val accumulator: HashMap<Int, Int> = hashMapOf<Int, Int>(),
        val firstMost: Value = Value(value = 0, amount = 0),
        val secondMost: Value = Value(value = 0, amount = 0),
        val thirdMost: Value = Value(value = 0, amount = 0),
        val firstLeast: Value = Value(value = 0, amount = Int.MAX_VALUE),
        val secondLeast: Value = Value(value = 0, amount = Int.MAX_VALUE),
        val thirdLeast: Value = Value(value = 0, amount = Int.MAX_VALUE),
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
        val output = Output()

        input.forEach { value ->
            val amount = output.accumulator.getOrDefault(value, 0) + 1
            output.accumulator[value] = amount

            when {
                output.firstMost.amount < amount -> {
                    if (output.firstMost.value != value && output.secondMost.value != value) {
                        output.thirdMost.value = output.secondMost.value
                        output.thirdMost.amount = output.secondMost.amount
                    }
                    if (output.firstMost.value != value) {
                        output.secondMost.value = output.firstMost.value
                        output.secondMost.amount = output.firstMost.amount
                    }
                    output.firstMost.value = value
                    output.firstMost.amount = amount
                }

                output.secondMost.amount < amount -> {
                    if (output.secondMost.value != value) {
                        output.thirdMost.value = output.secondMost.value
                        output.thirdMost.amount = output.secondMost.amount
                    }
                    output.secondMost.value = value
                    output.secondMost.amount = amount
                }

                output.thirdMost.amount < amount -> {
                    output.thirdMost.value = value
                    output.thirdMost.amount = amount
                }
            }
            callback?.let { callback ->
                callback(output)
            }
        }

        output.accumulator.forEach { (value, amount) ->
            when {
                output.firstLeast.amount > amount -> {
                    if (output.firstLeast.value != value && output.secondLeast.value != value) {
                        output.thirdLeast.value = output.secondLeast.value
                        output.thirdLeast.amount = output.secondLeast.amount
                    }
                    if (output.firstLeast.value != value) {
                        output.secondLeast.value = output.firstLeast.value
                        output.secondLeast.amount = output.firstLeast.amount
                    }
                    output.firstLeast.value = value
                    output.firstLeast.amount = amount
                }

                output.secondLeast.amount > amount -> {
                    if (output.secondLeast.value != value) {
                        output.thirdLeast.value = output.secondLeast.value
                        output.thirdLeast.amount = output.secondLeast.amount
                    }
                    output.secondLeast.value = value
                    output.secondLeast.amount = amount
                }

                output.thirdLeast.amount > amount -> {
                    output.thirdLeast.value = value
                    output.thirdLeast.amount = amount
                }
            }
            callback?.let { callback ->
                callback(output)
            }
        }

        return listOf(
            output.firstMost.value,
            output.secondMost.value,
            output.thirdMost.value,
            output.thirdLeast.value,
            output.secondLeast.value,
            output.firstLeast.value,
        )
    }
}