/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.system.security.licensing


class LicenseType(param_name : String) {

    private var name : String = scala.compiletime.uninitialized

    //Constructor
    {
        val name : String = param_name
        this.setName(name)
    }

    private def setName(name : String) : Unit = {
        this.name = name
    }

    def getName() : String = {
        return this.name
    }

}

object LicenseType {
}


