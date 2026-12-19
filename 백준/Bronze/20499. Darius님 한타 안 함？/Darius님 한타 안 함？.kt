fun main() {
    val (K, D, A) = readln().split("/").map { it.toInt() }
    
    println(if (K + A < D || D == 0) "hasu" else "gosu")
}