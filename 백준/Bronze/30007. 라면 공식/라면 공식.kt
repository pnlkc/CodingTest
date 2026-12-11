fun main() {
    val N = readln().toInt()
    val sb = StringBuilder()
    
    for (tc in 1..N) {
        val (A, B, X) = readln().split(" ").map { it.toInt() }
        
        sb.appendLine(A * (X - 1) + B)
    }
    
    print(sb)
}