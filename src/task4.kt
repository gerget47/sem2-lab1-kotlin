fun main(args: Array<String>) {
    val text = args.joinToString(" ")
    text.split(Regex("(?U)\\s+"))
        .filter { it.isNotEmpty() }
        .groupingBy { it }
        .eachCount()
        .toSortedMap()
        .forEach { (word, count) -> println("$word $count") }
}
