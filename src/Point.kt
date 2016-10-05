import java.awt.Color
import java.awt.image.BufferedImage

data class Face(val points: List<Point>)

data class Point(val x: Double, val y: Double, val z: Double) {

    val u = (x / z).toInt()
    val v = (y / z).toInt()

    operator fun plus(v: Vector): Point {
        return addVector(v)
    }

    operator fun minus(v: Vector): Point {
        return subtractVector(v)
    }

    operator fun minus(p: Point): Vector{
        return subtractPoint(p)
    }

    fun addVector(v: Vector): Point {
        return Point(x + v.x, y + v.y, z + v.z)
    }

    fun subtractVector(v: Vector): Point {
        return Point(x - v.x, y - v.y, z - v.z)
    }

    fun subtractPoint(p: Point): Vector {
        return Vector(x - p.x, y - p.y, z - p.z)
    }

    fun draw(img: BufferedImage) {
        img.setRGB((x / z).toInt(), (y / z).toInt(), Color.BLACK.rgb)
    }

    override fun toString(): String {
        return "[$x, $y, $z]"
    }
}

data class Vector(val x: Double, val y: Double, val z: Double) {

    operator fun plus(v: Vector): Vector {
        return addVector(v)
    }

    operator fun minus(v: Vector): Vector {
        return subtractVector(v)
    }

    fun addVector(v: Vector): Vector {
        return Vector(x + v.x, y + v.y, z + v.z)
    }

    fun subtractVector(v: Vector): Vector {
        return Vector(x - v.x, y - v.y, z - v.z)
    }
}