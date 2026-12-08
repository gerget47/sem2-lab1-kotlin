fun main(args: Array<String>) {
    val text = if (args.isEmpty()) System.`in`.bufferedReader().readText() else args.joinToString(" ")
    text.split(Regex("(?U)\\s+"))
        .filter { it.isNotEmpty() }
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenBy { it.key })
        .forEach { (word, count) -> println("$word $count") }
}
