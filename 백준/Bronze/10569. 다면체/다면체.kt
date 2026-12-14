fun main() {
    val sb = StringBuilder()
    val T = readln().toInt()

    for (tc in 1..T) {
        val (V, E) = readln().split(" ").map { it.toInt() }
        
        sb.appendLine(E + 2 - V)
    }
    
    print(sb)
}