fun main() {
    val sb = StringBuilder()
    val N = readln().toInt()

    for (i in N downTo 1) {
        sb
            .append(" ".repeat(N - i))
            .append("*".repeat(i))
            .appendLine()
    }
    
    print(sb)
}