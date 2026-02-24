import java.util.Scanner
typealias MyBase = molochka
typealias MyYogurt = yogurt
typealias sirrr=sir

fun main() {
    val vvod = Scanner(System.`in`)
    println("Введите количество объектов для создания (минимум 3):")
    val count = vvod.nextLine().toIntOrNull() ?: 3


    val products = Array<MyBase?>(count) { null }

    for (i in 0 .. count) {
        println("\n--- Ввод данных для объекта №${i + 1} ---")

        print("Название: ")
        val name = vvod.nextLine()

        print("Вес (грамм): ")
        val weight = vvod.nextLine().toDouble()

        print("Жирность (%): ")
        val zhirn = vvod.nextLine().toDouble()

        print("Производитель: ")
        val pro = vvod.nextLine()

        print("Цена: ")
        val price = vvod.nextLine().toDouble()

        print("Вкус (для Йогурта): ")
        val vkus = vvod.nextLine()


        products[i] = MyYogurt(name, weight, zhirn, pro, price, vkus)
    }
    println("\n================ ИТОГОВЫЙ СПИСОК ================")
    for (product in products) {
        product?.displayInfo()
    }
}