fun main() {
    val limitMastercard = 75000
    var monthlyAmount = 0
    var dailyAmount = 0

    fun transferLimit(limit: String) = when (limit) {
        "dailyLimit" -> 150_000
        "monthLimit" -> 600_000
        else -> 0
    }

    while (true) {
        println("Какая сумма перевода?")
        val sum = readLine()!!.toInt()
        println("Какой тип карты у вас?\n1. Mastercard\n2. Visa\n3. Mir")
        val type = readLine()!!.toInt()

        if (dailyAmount + sum > transferLimit("dailyLimit")) {
            println("Превышен суточный лимит!")
            return
        }

        if (monthlyAmount + sum > transferLimit("monthLimit")) {
            println("Превышен месячный лимит!")
            return
        }

        var totalAfterTransfer = monthlyAmount + sum

        when {
            type == 1 -> {
                if (totalAfterTransfer > limitMastercard) {
                    val difference = sum - limitMastercard
                    val commission = difference * 0.006 + 20
                    val amount = sum - commission
                    println("Сумма перевода " + amount + " Комиссия " + commission)
                } else {
                    println("Комиссии нет. Сумма перевода " + sum)
                }
            }

            type == 2 -> {
                val maxCommission = 0.0075
                val minCommission = 35.00
                val commission = sum * maxCommission
                val amount = sum - commission
                if (commission < minCommission) {
                    val result = sum - minCommission
                    println("Cумма перевода " + result + " Коммисия " + minCommission)
                } else {
                    println("Сумма перевода " + amount + " Коммисия " + commission)
                }
            }

            type == 3 -> {
                println("По данной карте комиссии нет. Сумма перевода " + sum)
            }

            else -> {
                println("Неверная команда")
            }
        }

        dailyAmount = dailyAmount + sum
        monthlyAmount = monthlyAmount + sum
    }
}


