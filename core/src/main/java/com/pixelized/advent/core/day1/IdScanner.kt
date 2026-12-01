package com.pixelized.advent.core.day1

class IdScanner {
    fun find3MostCommon(
        input: List<Int>
    ): List<Int> {
        val hash = hashMapOf<Int, Int>()

        var firstValue = 0
        var firstAmount = 0
        var secondValue = 0
        var secondAmount = 0
        var thirdValue = 0
        var thirdAmount = 0

        input.forEach { value ->
            val amount = hash.getOrDefault(value, 0) + 1
            hash[value] = amount

            when {
                firstAmount < amount -> {
                    if (secondValue == value) {
                        secondValue = firstValue
                        secondAmount = firstAmount
                    }
                    firstValue = value
                    firstAmount = amount
                }
                secondAmount < amount -> {
                    if (thirdValue == value) {
                        thirdValue = secondValue
                        thirdAmount = secondAmount
                    }
                    secondValue = value
                    secondAmount = amount
                }
                thirdAmount < amount -> {
                    thirdValue = value
                    thirdAmount = amount
                }
            }
        }

        return listOf(firstValue, secondValue, thirdValue)
    }
}