// Hands-on 1: Inline Function & Reified Generics
//
// Jawaban diskusi: `fun <T> isType(value: Any) = value is T` tidak bisa
// dikompilasi karena TYPE ERASURE — saat menjadi bytecode JVM, informasi tipe
// generik T dihapus (dianggap Object), sehingga pada runtime tidak ada info
// tipe konkret untuk dicek dengan `is`. `inline` menyalin body fungsi ke setiap
// call site, dan `reified` menjaga info tipe T yang konkret di titik itu,
// sehingga `value is T` baru bisa valid.

inline fun <reified T> isType(value: Any): Boolean {
    return value is T
}

fun main() {
    println(isType<String>("Hello"))   // harus mencetak: true
    println(isType<Int>("Hello"))      // harus mencetak: false
    println(isType<String>(123))       // harus mencetak: false
}