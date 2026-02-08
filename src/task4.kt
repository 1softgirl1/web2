fun main(args: Array<String>) {
    val map = mutableMapOf<String, Int>()
    for (e in args) {
        map[e] = (map[e] ?: 0) + 1
    }
    for ((k, v) in map) {
        println("$k $v")
    }

}
