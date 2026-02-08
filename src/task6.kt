fun main(args: Array<String>) {
    val words: List<String> =
        if (args.isNotEmpty()) {
            args.toList()
        } else {
            readLine()?.split("\\s+".toRegex()) ?: emptyList()
        }

    val map = mutableMapOf<String, Int>()
    for (w in words) {
        map[w] = (map[w] ?: 0) + 1
    }

    if (map.size == words.size) {
        words.sorted().forEach { println(it) }
    } else {
        for ((k, v) in map) {
            println("$k $v")
        }
    }
}
