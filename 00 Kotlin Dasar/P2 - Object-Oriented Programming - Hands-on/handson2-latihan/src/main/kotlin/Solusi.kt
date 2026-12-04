// Hands-on 2: Interface & Data Class
// Tugas: Buat interface Payable dengan fungsi calculateSalary(), lalu implementasikan
// lewat data class Employee. Manfaatkan fitur bawaan data class: toString(), equals(),
// dan copy().

interface Payable {
    // Interface hanya mendeklarasikan kontrak, tanpa state/implementasi.
    fun calculateSalary(): Double
}

// `data class` otomatis memberi equals(), hashCode(), toString(), dan copy().
data class Employee(
    val name: String,
    val baseSalary: Double,
    val bonus: Double
) : Payable {

    override fun calculateSalary(): Double {
        return baseSalary + bonus
    }
}

fun main() {
    val alice = Employee("Alice", baseSalary = 5_000_000.0, bonus = 500_000.0)

    // copy() membuat instance baru; field yang tidak disebut tetap sama seperti alice.
    val bob = alice.copy(name = "Bob")

    println("Gaji ${alice.name}: ${alice.calculateSalary()}")
    println("Gaji ${bob.name}: ${bob.calculateSalary()}")

    // Objek terpisah dengan isi sama tetap dianggap sama oleh equals() data class.
    val aliceDuplicate = Employee("Alice", baseSalary = 5_000_000.0, bonus = 500_000.0)
    println("alice == aliceDuplicate? ${alice == aliceDuplicate}")

    // toString() bawaan data class akan mencetak semua property secara otomatis.
    println(alice)
}
