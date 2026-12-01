import kotlin.reflect.full.memberProperties

data class Mahasiswa(val nim: String, val nama: String, val ipk: Double)

fun printFields(obj: Any) {
    val kClass = obj::class
    for (property in kClass.memberProperties) {
        val nilai = property.getter.call(obj)
        println("${property.name} = $nilai")
    }
}

fun main() {
    val mhs = Mahasiswa("122140000", "Budi Santoso", 3.75)
    printFields(mhs)
}