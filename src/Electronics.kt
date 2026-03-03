import kotlin.math.*
import java.time.Year
class Electronics : Tovar {
    var year: Int = 2020
    constructor() : super()
    constructor(name: String, price: Double, quantity: Int, year: Int) :
            super(name, price, quantity) {
        this.year=year
    }

    override fun calculateQ(): Double {
        val baseQ = super.calculateQ()
        val currentYear=Year.now().value
        return baseQ+0.5*(currentYear-year)
    }

    override fun printInfo() {
        val currentYear = Year.now().value
        println("Электроника: $name, Цена: $price, Количество: $quantity, Год выпуска: $year, Качество: ${"%.2f".format(calculateQ())}")
        println("  (Q = ${"%.2f".format(if (quantity != 0) price/quantity else 0.0)} + 0.5*($currentYear - $year))")
    }

    fun printYear() {
        println("Год выпуска: $year")
    }

    fun calculateAge() {
        val currentYear = Year.now().value
        println("Возраст товара: ${currentYear - year} лет")
    }

    fun getDeviceType() {
        println("Тип: Электроника")
    }
}
