import kotlin.math.*

open class Tovar(
    open var name: String = "",
    open var price: Double = 0.0,
    open var quantity: Int = 0
) : abs(), inform {

    constructor(name: String) : this(name, 0.0, 0)

    override fun calculateQ(): Double {
        return if (quantity != 0) price / quantity else 0.0
    }

    override fun printInfo() {
        println("Товар: $name, Цена: $price, Вес: $quantity, Количество: ${"%.2f".format(calculateQ())}")
    }

    override fun getPriceValue(): Double = price

    override fun getDescription(): String = "Складской товар: $name"
}
