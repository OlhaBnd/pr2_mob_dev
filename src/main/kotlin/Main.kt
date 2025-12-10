data class FuelEmission(
    val name: String,
    val mass: Double,       // маса палива, т
    val Qr: Double,         // теплота згоряння, МДж/кг
    val Ar: Double,         // масовий вміст золи, %
    val aVin: Double,       // частка леткої золи
    val etaZu: Double       // ефективність золоуловлювача
)

fun calculateEmission(fuel: FuelEmission, k0: Double): Double {
    // Перетворення тонни в кг
    val massKg = fuel.mass * 1000.0
    // Валовий викид у г
    val emissionG = k0 * massKg * (1 - fuel.etaZu)
    // Переводимо в тонни
    return emissionG / 1_000_000
}


fun main() {
    // Дані для варіанту 5
    val coal = FuelEmission("Вугілля", 595061.91, 20.47, 25.2, 1.0, 0.985)
    val mazut = FuelEmission("Мазут", 125029.33, 40.4, 0.15, 1.0, 0.985)
    val gas = FuelEmission("Природний газ", 142828.90, 33.08, 0.0, 0.0, 0.0)

    val kCoal = 150.0  // г/ГДж
    val kMazut = 0.57  // г/ГДж
    val kGas = 0.0     // г/ГДж

    val coalEmission = calculateEmission(coal, kCoal)
    val mazutEmission = calculateEmission(mazut, kMazut)
    val gasEmission = calculateEmission(gas, kGas)

    println("Валовий викид твердих частинок (т):")
    println("Вугілля: %.2f т".format(coalEmission))
    println("Мазут: %.2f т".format(mazutEmission))
    println("Природний газ: %.2f т".format(gasEmission))
    println("Сумарний валовий викид: %.2f т".format(coalEmission + mazutEmission + gasEmission))
}
