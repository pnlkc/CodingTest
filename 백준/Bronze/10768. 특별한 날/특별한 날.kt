fun main() {
    val m = readln().toInt()
    val d = readln().toInt()
    
    when {
        m == 2 -> {
            when {
                d == 18 -> println("Special")
                d < 18 -> println("Before")
                else -> println("After")
            }
        }
        m < 2 -> println("Before")
        else -> println("After")
    }
}