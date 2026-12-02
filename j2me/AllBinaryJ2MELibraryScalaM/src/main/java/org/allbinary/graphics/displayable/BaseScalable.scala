/*  * AllBinary Open License Version 1  * Copyright (c) 2011 AllBinary  *   * By agreeing to this license you and any business entity you represent are  * legally bound to the AllBinary Open License Version 1 legal agreement.  *   * You may obtain the AllBinary Open License Version 1 legal agreement from  * AllBinary or the root directory of AllBinary's AllBinary Platform repository.  *   * Created By: Travis Berthelot  *   */
/* Generated Code Do Not Modify */
package org.allbinary.graphics.displayable


/**  *  * @author user  */
class BaseScalable extends ScalableListener {

    override def getRatio(ratio : Float) : Float = {
        return (1).toFloat
    }

    override def getLeft(xOffset : Int) : Int = {
        return -1
    }

    override def getTop(yOffset : Int) : Int = {
        return -1
    }

    override def scale(ratio : Float) : Unit = {
    }

}

object BaseScalable {
}


