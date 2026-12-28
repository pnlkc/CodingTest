fun main() {
    val (H, I, A, R, C) = readln().split(" ").map { it.toInt() }
    
    println(H * I - A * R * C)
}