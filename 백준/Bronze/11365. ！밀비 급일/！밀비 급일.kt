fun main() {
    val sb = StringBuilder()
    
    while (true) {
        val str = readln()
        
        if (str == "END") break
        
        sb.appendLine(str.reversed())
    }
    
    print(sb)
}