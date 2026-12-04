// Hands-on 2: Bounded Type Parameter
// Tugas: Buat fungsi generik findMax yang mencari nilai terbesar dari sebuah
// List<T>, dengan syarat T harus bisa dibandingkan (Comparable<T>).
// Ini mirip alasan quickSort butuh constraint T : Comparable<T> di slide.

// Bounded type parameter: T wajib turunan Comparable<T> agar bisa dibandingkan.
fun <T : Comparable<T>> findMax(items: List<T>): T {
    require(items.isNotEmpty()) { "List tidak boleh kosong" }

    var terbesar = items.first()
    for (item in items) {
        if (item.compareTo(terbesar) > 0) {
            terbesar = item
        }
    }
    return terbesar
}

fun main() {
    println(findMax(listOf(3, 7, 2, 9, 4)))             // 9
    println(findMax(listOf(1.5, 2.8, 0.3)))             // 2.8
    println(findMax(listOf("apel", "jeruk", "duku")))   // jeruk (alfabetis)
}