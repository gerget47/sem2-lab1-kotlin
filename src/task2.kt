fun main(args: Array<String>) {
    val text = args.joinToString(" ")
    text.split(Regex("(?U)\\s+"))
        .filter { it.isNotEmpty() }
        .sorted()
        .forEach(::println)
}
