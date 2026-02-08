fun main(args: Array<String>) {
    val words: List<String> =
        if (args.isNotEmpty()) {
            args.toList()
        } else {
            readLine()?.split("\\s+".toRegex()) ?: emptyList()
        }

    val map = mutableMapOf<String, Int>()

    for (e in args) {
        map[e] = (map[e] ?: 0) + 1
    }

    map.entries
        .sortedWith(
            compareByDescending<Map.Entry<String, Int>> { it.value }
                .thenBy { it.key }
        )
        .forEach { (k, v) ->
            println("$k $v")
        }
}
