/* Generated Code Do Not Modify */
package org.allbinary.graphics

import _root_.org.allbinary.platform.graphics.PlatformBitmapBase

/**  *  * @author User  */
class OpenGLBitmap(param_bitmap : Object) extends PlatformBitmapBase {
    import _root_.org.allbinary.graphics.OpenGLBitmap.*

    var bitmap : Object = scala.compiletime.uninitialized

    //Constructor
    {
        val bitmap : Object = param_bitmap
        this.bitmap = bitmap
    }

    def getPixels(pixels : Array[Int], offset : Int, stride : Int, x : Int, y : Int, width : Int, height : Int) : Unit = {
    }

    def setPixels(pixels : Array[Int], offset : Int, stride : Int, x : Int, y : Int, width : Int, height : Int) : Unit = {
    }

    def recycle() : Unit = {
    }

}

object OpenGLBitmap {
    export PlatformBitmapBase.{*}
}


