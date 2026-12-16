fun main() {
    val list = readln().split("").filter { it != "" }.map { it.toInt() }
    var a = ""
    var b = ""

    for (i in list.indices) {
        if (a == "" || (b == "" && list[i] == 0)) a += list[i] else b += list[i]
    }

    println(a.toInt() + b.toInt())
}