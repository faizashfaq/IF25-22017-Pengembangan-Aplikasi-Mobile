// Hands-on 3: Closure — Counter Factory
// Tugas: Implementasikan `makeCounter()` yang mengembalikan sebuah fungsi
// closure. Setiap kali closure tersebut dipanggil, ia harus mengembalikan
// angka berikutnya (1, 2, 3, ...) dengan MENGINGAT state count-nya sendiri
// di luar scope fungsi `makeCounter`.

fun makeCounter(): () -> Int {
    // `count` hidup di scope makeCounter dan ditangkap (captured) oleh lambda.
    var count = 0

    // Tiap pemanggilan makeCounter() membuat `count` baru yang independen.
    // `++count` menambah dulu, lalu mengembalikan nilai barunya.
    return {
        ++count
    }
}

fun main() {
    val counterA = makeCounter()
    val counterB = makeCounter()

    println(counterA()) // 1
    println(counterA()) // 2
    println(counterA()) // 3

    println(counterB()) // 1 (counterB independen dari counterA)
    println(counterB()) // 2
}