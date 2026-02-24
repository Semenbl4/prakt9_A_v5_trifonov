class sir(
    name: String,
    weight: Double,
    zhir: Double,
    proizvod: String,
    price: Double,
    val agingDays: Int
): molochka(name, weight, zhir, proizvod, price) {


    fun getHardness(): String = if (agingDays > 180) "Твердый" else "Мягкий/Полутвердый"


    fun infoAging() = println("Срок созревания данного сыра: $agingDays дней")


    fun isPremium(): Boolean = price > 1000
}

