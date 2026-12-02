/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.system.os.windows

import _root_.org.allbinary.logic.system.os.GenericOperatingSystem

class WindowsOS() extends GenericOperatingSystem {

    //Constructor
    {
        this.scalable = true
    }

    override def isAutoHide() : Boolean = {
        return true
    }

}

object WindowsOS {
}


