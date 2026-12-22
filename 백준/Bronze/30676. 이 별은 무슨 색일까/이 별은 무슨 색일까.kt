fun main() {
    val num = readln().toInt()

    println(
        when {
            num in 620..780 -> "Red"
            num >= 590 -> "Orange"
            num >= 570 -> "Yellow"
            num >= 495 -> "Green"
            num >= 450 -> "Blue"
            num >= 425 -> "Indigo"
            num >= 380 -> "Violet"
            else -> "Error"
        }
    )
}