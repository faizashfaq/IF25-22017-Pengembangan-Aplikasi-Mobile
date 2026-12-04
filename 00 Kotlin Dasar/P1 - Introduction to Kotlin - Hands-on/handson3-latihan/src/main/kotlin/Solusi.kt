// Hands-on 3: Loops, Ranges & Null Safety
// Tugas: Lengkapi ScoreBoard agar bisa menyaring skor yang valid (bukan null)
// dan berada dalam batas kelulusan, lalu tampilkan bilangan ganjil dengan loop.
//
// CATATAN: File ini belum bisa dijalankan (belum bisa di-compile) sampai kamu
// melengkapi semua TODO di bawah — itu normal untuk latihan ini!

class ScoreBoard(private val skorMentah: List<Int?>) {
    // Buang semua null, sisakan skor yang benar-benar ada.
    val skorValid: List<Int> = skorMentah.filterNotNull()

    fun skorKelulusan(batasLulus: Int): List<Int> {
        // Saring skor yang lulus, lalu urutkan dari terbesar ke terkecil.
        return skorValid.filter { it >= batasLulus }.sortedDescending()
    }
}

fun cetakRentangGanjil(sampai: Int) {
    // `step 2` mulai dari 1 menghasilkan 1, 3, 5, ... (hanya bilangan ganjil).
    val ganjil = mutableListOf<Int>()
    for (i in 1..sampai step 2) {
        ganjil.add(i)
    }
    println(ganjil.joinToString(" "))
}

fun main() {
    val papan = ScoreBoard(listOf(85, null, 72, 90, null, 55, 100))
    println("Skor lulus (>= 70): ${papan.skorKelulusan(70)}")

    cetakRentangGanjil(10)
}

// Output yang diharapkan:
// Skor lulus (>= 70): [100, 90, 85, 72]
// 1 3 5 7 9
