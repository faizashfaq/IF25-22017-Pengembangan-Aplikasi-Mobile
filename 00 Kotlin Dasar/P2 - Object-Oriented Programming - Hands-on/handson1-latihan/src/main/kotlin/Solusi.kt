// Hands-on 1: Class & Inheritance
// Tugas: Buat hierarki class kendaraan menggunakan open class, primary constructor,
// dan override fungsi. Vehicle adalah base class, Car dan Motorcycle adalah turunannya.

// `open` membuka class agar boleh diwariskan (default-nya final).
open class Vehicle(val name: String, val maxSpeed: Int) {

    // Fungsi juga harus `open` supaya subclass boleh meng-override.
    open fun describe(): String {
        return "$name dapat melaju hingga $maxSpeed km/h"
    }
}

// Car meneruskan name ke Vehicle dengan maxSpeed tetap 180.
class Car(name: String, val numberOfDoors: Int) : Vehicle(name, maxSpeed = 180) {
    override fun describe(): String {
        return "${super.describe()} dan punya $numberOfDoors pintu"
    }
}

// Motorcycle meneruskan name ke Vehicle dengan maxSpeed tetap 220.
class Motorcycle(name: String, val hasSidecar: Boolean) : Vehicle(name, maxSpeed = 220) {
    override fun describe(): String {
        val infoSidecar = if (hasSidecar) "dengan sidecar" else "tanpa sidecar"
        return "${super.describe()} ($infoSidecar)"
    }
}

fun main() {
    val vehicles = listOf<Vehicle>(
        Car("Toyota", numberOfDoors = 4),
        Motorcycle("Ninja", hasSidecar = false)
    )

    // Polymorphism: setiap elemen dipanggil lewat tipe Vehicle,
    // tapi describe() yang jalan adalah versi milik subclass masing-masing.
    vehicles.forEach { println(it.describe()) }
}
