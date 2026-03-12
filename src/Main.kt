import kotlin.random.Random

fun main() {
    val variants = listOf("камінь", "ножиці", "папір")
    val computerChoice = variants[Random.nextInt(variants.size)]

    println("Гра «Камінь-ножиці-папір»")
    println("Оберіть один з варіантів: камінь, ножиці, папір")

    var userChoice: String

    while (true) {
        print("Ваш вибір: ")

        try {
            userChoice = readln().trim().lowercase()

            if (userChoice !in variants) {
                throw IllegalArgumentException("Неправильний варіант!")
            }

            break
        } catch (e: Exception) {
            println("Помилка: введіть тільки 'камінь', 'ножиці' або 'папір'.")
        }
    }

    println("Вибір комп'ютера: $computerChoice")
    println("Ваш вибір: $userChoice")

    val result = when {
        userChoice == computerChoice -> "Нічия!"
        userChoice == "камінь" && computerChoice == "ножиці" -> "Ви перемогли!"
        userChoice == "ножиці" && computerChoice == "папір" -> "Ви перемогли!"
        userChoice == "папір" && computerChoice == "камінь" -> "Ви перемогли!"
        else -> "Комп'ютер переміг!"
    }

    println("Результат: $result")
}