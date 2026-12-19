fun main() {
    val arrA = IntArray(4) { readln().toInt() }
    val arrB = IntArray(2) { readln().toInt() }

    arrA.sort()
    arrB.sort()

    println(arrA.drop(1).sum() + arrB[1])
}