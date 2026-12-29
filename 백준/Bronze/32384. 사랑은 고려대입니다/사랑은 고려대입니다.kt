fun main() {
    val sb = StringBuilder()
    
    for (i in 0 until readln().toInt()) {
        if (i != 0) sb.append(" ")
        sb.append("LoveisKoreaUniversity")
    }
    
    println(sb)
}