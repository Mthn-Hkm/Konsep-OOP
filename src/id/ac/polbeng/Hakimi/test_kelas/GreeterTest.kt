package id.ac.polbeng.Hakimi.test_kelas

fun main() {
    val greeter = Greeter()
    greeter.greet()
    greeter.text = "Hi"
    greeter.greet("Kimi")
    greeter.greet("Moza")
    greeter.text = "Hello programmer"
    println(greeter.with_ret_val("Dono"))
}