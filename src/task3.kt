fun main(args: Array<String>) {
    val sorted = args.sorted()
    val uniq = sorted.distinct()
    for (arg in uniq) {
        println(arg)
    }
}
