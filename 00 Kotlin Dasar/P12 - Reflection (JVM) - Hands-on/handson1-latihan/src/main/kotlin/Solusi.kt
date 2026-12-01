import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.primaryConstructor

data class Product(val nama: String, val harga: Int)

fun main() {
    val product = Product("Kopi Susu", 18000)

    val kClass = product::class
    println("Kelas: ${kClass.simpleName}")
    println("Properties:")

    val urutan = kClass.primaryConstructor?.parameters?.map { it.name } ?: emptyList()
    kClass.memberProperties
        .sortedBy { urutan.indexOf(it.name) }
        .forEach { println("- ${it.name}") }
}