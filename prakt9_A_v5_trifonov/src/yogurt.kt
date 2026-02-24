class yogurt(
    name: String, weight: Double, zhir: Double, proizvod: String, price: Double,
    val vkus: String
) : molochka(name, weight, zhir, proizvod, price) {


    constructor(name: String, flavor: String) : this(name, 125.0, 2.5, "Неизвестен", 50.0, flavor)


    fun isDietary() = zhir < 2.0
    fun getPromoName() = "Акция на $vkus $name!"
    fun calculateVat() = price * 0.20 // НДС 20%

    override fun displayInfo() {
        super.displayInfo()
        println("Дополнительно: Вкус - $vkus, Диетический: ${if(isDietary()) "Да" else "Нет"}")
    }
}