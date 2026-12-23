fun main() {
    val sb = StringBuilder()
    val N = readln().toInt()
    val map = mutableMapOf(
        "Algorithm" to "204",
        "DataAnalysis" to "207",
        "ArtificialIntelligence" to "302",
        "CyberSecurity" to "B101",
        "Network" to "303",
        "Startup" to "501",
        "TestStrategy" to "105"
    )

    for (i in 1..N) {
        sb.appendLine(map[readln()])
    }

    print(sb)
}