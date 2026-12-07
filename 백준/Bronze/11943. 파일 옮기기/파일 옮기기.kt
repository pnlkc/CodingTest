fun main() {
    val (A, B) = readln().split(" ").map { it.toInt() }
    val (C, D) = readln().split(" ").map { it.toInt() }
    
    println(minOf(A + D, B + C))
}