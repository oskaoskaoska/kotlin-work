// COMP2850 Portfolio: Week 4
// Triangle class

import kotlin.math.sqrt

class Triangle(val sideA: Double, val sideB: Double, val sideC: Double) {
    // runs during construction so invalid triangles cant exist later
    init {
        require(sideA + sideB > sideC && sideA + sideC > sideB && sideB + sideC > sideA){
            "Invalid triangle side lengths: ($sideA, $sideB, $sideC)"
        }
    }

    val perimeter: Double get() = sideA + sideB + sideC
    val semiPerimeter: Double get() = perimeter / 2.0
    val area: Double get() = sqrt(semiPerimeter * (semiPerimeter - sideA) * (semiPerimeter - sideB) * (semiPerimeter - sideC))

    // replace toString() with readable text
    override fun toString() = "Triangle($sideA, $sideB, $sideC)"
}