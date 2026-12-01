import java.time.LocalDate
import java.time.ZoneOffset

fun main() {
    val date = LocalDate.now(ZoneOffset.UTC)

    println(date.year)
    println(date.monthValue)
    println(date.dayOfMonth)
}