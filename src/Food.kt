import kotlin.math.*

class Food : Tovar {
    var expirationDays: Int = 0
    constructor() : super()
    constructor(name: String, price: Double, quantity: Int, expirationDays: Int) :
            super(name, price, quantity) {
        this.expirationDays = expirationDays
    }
    override fun calculateQ(): Double {
        val baseQ = super.calculateQ()
        return baseQ * (expirationDays / 30.0)
    }

    override fun printInfo() {
        println("Продукт: $name, Цена: $price, Количество: $quantity, Срок годности: $expirationDays дн., Качество: ${"%.2f".format(calculateQ())}")
    }

    fun printExpiration() {
        println("Срок годности: $expirationDays дней")
    }

    fun calculateFreshness() {
        val freshness = if (expirationDays > 0) 1.0 / expirationDays else 0.0
        println("Свежесть: ${"%.3f".format(freshness)}")
    }

    fun getFoodType() {
        println("Тип продукта: Питание")
    }
}
