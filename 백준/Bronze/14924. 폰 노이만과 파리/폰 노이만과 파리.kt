fun main() {
    val (S, T, D) = readln().split(" ").map { it.toInt() }

    println(D / (S * 2) * T)
}