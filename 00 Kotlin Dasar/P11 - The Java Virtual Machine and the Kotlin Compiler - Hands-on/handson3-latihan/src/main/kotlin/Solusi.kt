// Hands-on 3: companion object & @JvmStatic
// `@JvmStatic` menghasilkan method static tambahan langsung di Greeter.class,
// sehingga terlihat lewat java.lang.Class reflection.

class Greeter {
    companion object {
        @JvmStatic
        fun greet(name: String): String {
            return "Halo, $name!"
        }
    }
}

fun main() {
    println(Greeter.greet("Mahasiswa"))

    // Bukti lewat java.lang.Class reflection (BUKAN kotlin-reflect):
    // Dengan @JvmStatic, "greet" muncul sebagai static method di Greeter.class.
    val staticMethodNames = Greeter::class.java.methods.map { it.name }
    println("Method pada Greeter.class: $staticMethodNames")

    val punyaStaticGreet = staticMethodNames.contains("greet")
    println("Greeter.class punya static method 'greet'? $punyaStaticGreet")

    check(punyaStaticGreet) {
        "greet() belum jadi static method di Greeter.class — tambahkan @JvmStatic!"
    }
}