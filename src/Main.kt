import java.awt.Color
import java.awt.Graphics2D
import java.awt.image.BufferedImage
import java.io.File
import javax.swing.JFrame

fun main(args: Array<String>) {
    val obj = File("model.obj").readText()
    val model = parseModelDef(obj)
    println(model)


    val w = 800
    val h = 600
    val img = BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB)

    val g: Graphics2D = img.createGraphics()
    g.color = Color.WHITE
    g.fillRect(0, 0, w, h)
    g.color = Color.BLACK

    model.draw(img)


    val frame = JFrame("Tiny Renderer")
    frame.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
    frame.setSize(w, h)
    frame.isVisible = true

    val g2 = frame.contentPane.graphics
    g2.drawImage(img, 0, 0, null)


//    val point1 = Point(1.0, 2.0, 1.0)
//    val point2 = Point(0.0, 4.0, 4.0)
//    val vector1 = Vector(2.0, 0.0, 0.0)
//
//    point1.draw(img) //should display (1,2,1)
//    point2.draw(img) //should display (0,4,4)
//
//    val vector2 = point1 - point2
//
//    val vector3 = vector1 + vector2
//
//    (point1 + vector3).draw(img) //should display (4,0,-2)
//
//    (point2 - vector2).draw(img) //should display (-1,6,7)
}