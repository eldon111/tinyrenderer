import java.awt.Color
import java.awt.image.BufferedImage

class Model(val points: List<Point>, val faces: List<Face>) {

    fun draw(img: BufferedImage) {
        faces.map { it.points }.map {
            for (i in 0..it.size) {

            }
        }

        faces.map {
            it.points.mapIndexed { i, face -> Pair(points[i], face.points[(i + 1) % points.size]) }
                .forEach { line(it.first.u, it.first.v, it.second.u, it.second.v, img) }
        }
    }

    fun line(x0: Int, y0: Int, x1: Int, y1: Int, img: BufferedImage) {
        val xDist = x1 - x0
        val yDist = y1 - y0
        val maxDist = if (xDist > yDist) xDist else yDist

        val step = 1.0 / maxDist
        for (t in 0..maxDist) {
            val tt = t * step
            img.setRGB((x0 + (xDist * tt)).toInt(), (y0 + (yDist * tt)).toInt(), Color.WHITE.rgb)
        }
    }

    override fun toString(): String {
        return faces.map {
            it.points.map(Point::toString).joinToString(" ")
        }.joinToString("\n")
    }
}

fun parseModelDef(def: String): Model {
    val points = def.lines()
        .filter { it.matches(Regex("v( [0-9.]+){3,4}")) }
        .map { it.substring(2) } // strip off the 'v'
        .map { it.split(Regex("\\s")) }
        .map { Point(it[0].toDouble(), it[1].toDouble(), it[2].toDouble()) }

    fun getVertexIndices(faceElem: List<String>): List<Int> {
        return faceElem.map { it.split("/")[0].toInt() }
    }

    fun getVerticesByIndex(faceElem: List<Int>): List<Point> {
        return faceElem.map { points[it - 1] }
    }

    val faces = def.lines()
        .filter { it.matches(Regex("f( [0-9]+(/[0-9]*){0,2}){3}")) }
        .map { it.substring(2) } // strip off the 'f'
        .map { it.split(Regex("[\\s]")) }
        .map(::getVertexIndices)
        .map(::getVerticesByIndex)
        .map { Face(listOf(it[0], it[1], it[2])) }

    return Model(points, faces)
}