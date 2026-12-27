fun main() {
    val (N, A, B) = readln().split(" ").map { it.toInt() }

    println(
        when {
            A < maxOf(N, B) -> "Bus"
            A > maxOf(N, B) -> "Subway"
            else -> "Anything"
        }
    )
}