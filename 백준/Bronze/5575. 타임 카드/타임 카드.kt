fun main() {
    repeat(3) {
        val list = readln().split(" ").map { it.toInt() }
        val start = list[0] * 60 * 60 + list[1] * 60 + list[2]
        val end = list[3] * 60 * 60 + list[4] * 60 + list[5]
        val diff = end - start
    
        println("${diff / 3600} ${diff % 3600 / 60} ${diff % 60}")
    }
}