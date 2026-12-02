/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.game.input

import _root_.org.allbinary.init.Init
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.math.SmallIntegerSingletonFactory

/**  *  * @author user  */
class KeyFactoryInitializer extends Init {

    val logUtil : LogUtil = LogUtil.getInstance()

    override def init() : Unit = {
        this.logUtil.putF(this.commonStrings.START, this, this.commonStrings.INIT)
        SmallIntegerSingletonFactory.getInstance().initWithRange(0x2D0, 6)
    }

}

object KeyFactoryInitializer {
}


