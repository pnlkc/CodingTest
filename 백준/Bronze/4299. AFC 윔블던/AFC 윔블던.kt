fun main() {
    val (a, b) = readln().split(" ").map { it.toInt() }
    
    for (i in 0..a) {
        val diff = a - i
        val max = maxOf(i, diff)
        val min = minOf(i, diff)
        
        if (max - min == b) {
            println("$max $min")
            return
        }
    }
    
    println(-1)
}