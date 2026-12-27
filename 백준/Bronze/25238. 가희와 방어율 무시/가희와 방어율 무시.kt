fun main() {
    val (a, b) = readln().split(" ").map { it.toDouble() }
    
    println(if (a / 100 * (100 - b) >= 100) 0 else 1)
}