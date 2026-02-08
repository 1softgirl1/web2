fun main(args: Array<String>) {
    val map = mutableMapOf<String, Int>()
    for (e in args) {
        map[e] = (map[e] ?: 0) + 1
    }
    if (map.size == args.size) {
        val sorted = args.sorted()
        for (arg in sorted) {
            println(arg)
        }
    }
    else {
        for ((k, v) in map) {
            println("$k $v")
        }
    }
}
