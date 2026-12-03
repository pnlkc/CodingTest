fun main() {
    val T = readln().toInt()

    for (tc in 1..T) {
        println("Case $tc: ${readln().split(" ").map { it.toInt() }.sum()}")
    }
}