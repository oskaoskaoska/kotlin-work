// Task 7.7.1: statistics functions
fun median(data: List<Float>): Float {
    // check for empty list
    require(data.size > 0) { "Cant compute median of empty list" }
    // make sorted copy so can take the median
    val sorted = data.sorted()
    val middle = sorted.size / 2
    // if even return average of middle 2, if odd return middle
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