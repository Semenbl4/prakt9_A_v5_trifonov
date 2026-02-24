open class molochka(
    val name: String,
    val weight: Double,
    val zhir: Double,
    val proizvod: String,
    val price: Double
){

    open fun displayInfo() {
        println("\nТовар: $name | Производитель: $proizvod | Вес: $weight г | Жирность: $zhir% | Цена: $price руб.")
    }
}

