fun main() {
    val sb = StringBuilder()
    
    for (i in 1..readln().toInt()) {
        sb.appendLine("Hello World, Judge $i!")
    }
    
    print(sb)
}