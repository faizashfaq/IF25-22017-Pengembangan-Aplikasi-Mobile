// Hands-on 1: Generic Class — Box<T>
// Tugas: Lengkapi class generik Box<T> yang menyimpan satu nilai bertipe T,
// lalu tambahkan fungsi map<R> yang mengubah isi Box menjadi Box<R> baru
// menggunakan fungsi transformasi, tanpa mengubah Box aslinya.

class Box<T>(val value: T) {
    // map membuat Box baru bertipe R; Box asal tetap tidak berubah (immutable).
    fun <R> map(transform: (T) -> R): Box<R> {
        return Box(transform(value))
    }
}

fun main() {
    val intBox = Box(23)
    println("intBox.value = ${intBox.value}")

    val cupBox = Box("cup") // Tipe parameter bisa di-infer
    println("cupBox.value = ${cupBox.value}")

    // Box<Int> -> Box<String>
    val stringBox = intBox.map { "Angka: $it" }
    println("stringBox.value = ${stringBox.value}")

    // Box<String> -> Box<Int>
    val lengthBox = cupBox.map { it.length }
    println("lengthBox.value = ${lengthBox.value}")
}