fun main() {
    val (n, m) = readln().split(" ").map { it.toInt() }
    val sb = StringBuilder()

    repeat (n) {
        sb.appendLine(readln().reversed())
    }

    print(sb)
}