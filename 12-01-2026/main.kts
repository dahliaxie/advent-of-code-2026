import java.io.File

fun main() {
    val content: String = File("input.txt").readText()
    val lines = content.lines()
    val topThree = lines.groupingBy { it }.eachCount().toList().sortedByDescending { (_,count) -> count }.take(3)
    var result = 1
    topThree.forEach { (number, count) ->
        result *= number.toInt()
    }
    println(result)
}

main()
