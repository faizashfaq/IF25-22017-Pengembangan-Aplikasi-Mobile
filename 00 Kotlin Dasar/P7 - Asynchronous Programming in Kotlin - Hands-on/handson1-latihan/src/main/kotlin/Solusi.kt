import kotlinx.coroutines.*

// Hands-on 1: Suspend Function Dasar
// Tugas: Buat suspend function checkOrderStatus() yang mensimulasikan
// panggilan ke server untuk mengecek status pesanan (delay 2 detik),
// lalu panggil dari dalam coroutine sehingga main thread TIDAK ter-blok
// selama menunggu.
//
// Ingat: suspend fun hanya boleh dipanggil dari coroutine (launch/runBlocking/async)
// atau dari suspend fun lain.

suspend fun checkOrderStatus(orderId: String): String {
    // delay() = suspend, bukan Thread.sleep(): thread tidak ditahan saat menunggu.
    delay(2000)
    return "Order $orderId: SHIPPED"
}

fun main() = runBlocking {
    println("Menunggu status pesanan...")

    // runBlocking adalah CoroutineScope, jadi suspend fun bisa dipanggil langsung.
    val status = checkOrderStatus("A100")
    println(status)
}