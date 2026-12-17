fun main() {
    val (A, B) = readln().split(" ").map { it.toInt() }
    val C = readln().toInt()
    
    println(if (A + B < C * 2) A + B else A + B - C * 2)
}