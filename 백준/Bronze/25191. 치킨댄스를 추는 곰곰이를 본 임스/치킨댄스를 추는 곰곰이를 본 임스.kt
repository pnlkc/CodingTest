fun main() {
    val N = readln().toInt()
    val (A, B) = readln().split(" ").map { it.toInt() }
        val num = A / 2 + B
    
    println(minOf(N, num))
}