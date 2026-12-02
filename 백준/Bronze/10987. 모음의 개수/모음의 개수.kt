fun main() {
    val str = readln()
    val arr = charArrayOf('a', 'e', 'i', 'o', 'u')
    
    println(str.count { arr.contains(it) })
}