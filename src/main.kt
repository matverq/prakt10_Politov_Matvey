import java.time.Year
fun main() {
    val tovar = Tovar()
    val electronics = Electronics()
    val food = Food()
    println("=== ВВОД ДАННЫХ ===")
    // --- Ввод товара на складе (базовый класс) ---
    println("\n--- ТОВАР НА СКЛАДЕ  ---")
    print("  Наименование: ")
    tovar.name = readln()
    print("  Цена: ")
    tovar.price = readln().toDoubleOrNull() ?: 0.0
    print("  Количество: ")
    tovar.quantity = readln().toIntOrNull() ?: 0
    // --- Ввод электроники (первый наследник) ---
    println("\n--- ЭЛЕКТРОНИКА  ---")
    print("  Наименование: ")
    electronics.name = readln()
    print("  Цена: ")
    electronics.price = readln().toDoubleOrNull() ?: 0.0
    print("  Количество: ")
    electronics.quantity = readln().toIntOrNull() ?: 0
    print("  Год выпуска: ")
    electronics.year = readln().toIntOrNull() ?: 2020
    // --- Ввод продукта питания (второй наследник) ---
    println("\n--- ПРОДУКТ ПИТАНИЯ  ---")
    print("  Наименование: ")
    food.name = readln()
    print("  Цена: ")
    food.price = readln().toDoubleOrNull() ?: 0.0
    print("  Количество: ")
    food.quantity = readln().toIntOrNull() ?: 0
    print("  Срок годности (дней): ")
    food.expirationDays = readln().toIntOrNull() ?: 0
    println()
    println("=== ВЫВОД ИНФОРМАЦИИ ===")
    // --- Вывод товара на складе ---
    println("\n--- ТОВАР НА СКЛАДЕ  ---")
    tovar.printInfo()
    println("Цена: ${tovar.getPriceValue()}")
    println("Описание: ${tovar.getDescription()}")
    // --- Вывод электроники ---
    println("\n--- ЭЛЕКТРОНИКА  ---")
    electronics.printInfo()
    electronics.printYear()
    electronics.calculateAge()
    electronics.getDeviceType()
    // --- Вывод продукта ---
    println("\n--- ПРОДУКТ ПИТАНИЯ  ---")
    food.printInfo()
    food.printExpiration()
    food.calculateFreshness()
    food.getFoodType()
    val allItems: List<abs> = listOf(tovar, electronics, food)
    println("\nКачество всех объектов:")
    for ((index, item) in allItems.withIndex()) {
        println("${index + 1}. ${item::class.simpleName}: ${"%.2f".format(item.calculateQ())}")
    }
}