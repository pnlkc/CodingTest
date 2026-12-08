fun main() {
    val char = readln()[0]

    println(
        when (char) {
            'M' -> "MatKor"
            'W' -> "WiCys"
            'C' -> "CyKor"
            'A' -> "AlKor"
            else -> "\$clear"
        }
    )
}