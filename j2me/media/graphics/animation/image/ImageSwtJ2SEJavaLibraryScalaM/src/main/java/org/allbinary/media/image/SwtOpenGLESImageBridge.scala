/* Generated Code Do Not Modify */
package org.allbinary.media.image

import _root_.javax.microedition.lcdui.Image
import _root_.org.allbinary.graphics.opengles.OpenGLUtil
import _root_.org.allbinary.image.opengles.OpenGLESImage
import _root_.org.allbinary.image.opengles.OpenGLESImageExclusionUtil

/** Shares image operations between the SWT and OpenGL implementations. */
final class SwtOpenGLESImageBridge private() {
    import _root_.org.allbinary.media.image.SwtOpenGLESImageBridge.{*}

}

object SwtOpenGLESImageBridge {
    def addImage(util : OpenGLUtil, image : Image) : Image = {
        return util.addImage(image)
    }

    def isCustomScaling(util : OpenGLESImageExclusionUtil, image : Image) : Boolean = {
        return util.isCustomScaling(image)
    }

    def getOpenGLESImage(image : Image) : OpenGLESImage = {
        return image.asInstanceOf[OpenGLESImage]
    }

    def getBitmapImage(image : OpenGLESImage) : Image = {
        return image.openGLBitmap.getImage()
    }

    def asImage(image : OpenGLESImage) : Image = {
        return image
    }

}


