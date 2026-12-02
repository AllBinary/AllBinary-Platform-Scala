/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.bounds.event

import _root_.org.allbinary.graphics.Rectangle
import _root_.org.allbinary.logic.util.event.AllBinaryEventObject

class BoundsChangeEvent(param_rectangle : Rectangle) extends AllBinaryEventObject(param_rectangle) {
    import _root_.org.allbinary.bounds.event.BoundsChangeEvent.*

    //Constructor
    {
        val rectangle : Rectangle = param_rectangle
    }

    def getRectangle() : Rectangle = {
        return this.getSource().asInstanceOf[Rectangle]
    }

}

object BoundsChangeEvent {
    export AllBinaryEventObject.{*}
}


