import java.util.concurrent.Callable
import java.util.concurrent.Executors

// Hands-on 2: ExecutorService & Future
// Tugas: Jalankan 4 "task" perhitungan yang lambat (simulasi delay dengan
// Thread.sleep) secara PARALEL menggunakan thread pool, lalu kumpulkan semua
// hasilnya. Sequential ~4 detik; dengan pool 4 worker harusnya ~1 detik.

fun hitungKuadrat(n: Int): Int {
    Thread.sleep(1000) // Simulasi kerja berat
    return n * n
}

fun main() {
    val angka = listOf(1, 2, 3, 4)
    val startTime = System.currentTimeMillis()

    // 4 worker -> 4 task dikerjakan bersamaan, bukan bergantian.
    val executor = Executors.newFixedThreadPool(4)

    // submit() mengembalikan Future; task-nya dieksekusi di salah satu worker.
    val futures = angka.map { n -> executor.submit(Callable { hitungKuadrat(n) }) }

    // get() memblokir sampai hasil task siap, lalu hasil dikumpulkan berurutan.
    val hasil = futures.map { it.get() }
    println("Hasil: $hasil")

    // Wajib: tanpa shutdown, thread pool (non-daemon) menahan JVM tetap hidup.
    executor.shutdown()

    val endTime = System.currentTimeMillis()
    println("Waktu: ${endTime - startTime}ms")
}