fun main() {
    val n = readln().toInt() - 1
    
    println(
        when (n % 8) {
            0 -> 1
            1 -> 2
            2 -> 3
            3 -> 4
            4 -> 5
            5 -> 4
            6 -> 3
            else -> 2
        }
    )
}