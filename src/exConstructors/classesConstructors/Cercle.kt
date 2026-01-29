package exConstructors.classesConstructors

import kotlin.math.PI
import kotlin.math.pow

class Cercle {

    private var radi: Double = 0.0
    private var color: String = "blanc"

    constructor()

    constructor(radi: Double) {
        this.radi = radi
    }

    constructor(radi: Double, color: String) {
        this.radi = radi
        this.color = color
    }

    fun getRadi(): Double {
        return radi
    }

    fun setRadi(radi: Double) {
        this.radi = radi
    }

    fun getColor(): String {
        return color
    }

    fun setColor(color: String) {
        this.color = color
    }

    fun perimetre(): Double {
        return 2 * PI * radi
    }

    fun area(): Double {
        return PI * radi.pow(2)
    }

    override fun toString(): String {
        return "$radi,$color"
    }
}
