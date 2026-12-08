// Task 7.7.1: statistics functions
fun median(data: List<Float>): Float {
    // otherwise out of bounds
    require(data.size > 0) { "Cant compute median of empty list" }
    // needs to be sorted for median
    val sorted = data.sorted()
    val middle = sorted.size / 2
    return if (sorted.size % 2 == 0) {
        (sorted[middle - 1] + sorted[middle]) / 2
    } else {
        sorted[middle]
    }
}

fun displayStats(data: List<Float>) {
    println("Minimum = ${data.min()}")
    println("Maximum = ${data.max()}")
    println("Mean = ${data.average()}")
    println("Median = ${median(data)}")
}