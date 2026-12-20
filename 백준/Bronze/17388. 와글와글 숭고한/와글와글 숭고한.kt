fun main() {
    val (S, K, H) = readln().split(" ").map { it.toInt() }

    println(
        when {
            S + K + H >= 100 -> "OK"
            S < K && S < H -> "Soongsil"
            K < S && K < H -> "Korea"
            else -> "Hanyang"
        }
    )
}