/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.system.security.licensing


class LicensingException private (super_1 : String, constructor_ : Unit) extends Exception(super_1) {
    import _root_.org.allbinary.logic.system.security.licensing.LicensingException.{serialVersionUID as _, *}
    def serialVersionUID : Long = _root_.org.allbinary.logic.system.security.licensing.LicensingException.serialVersionUID

    def this(msg : String) = {
        this(msg, ())
    }

    def this() = {
        this(null.asInstanceOf[String], ())
    }

}

object LicensingException {
    val serialVersionUID : Long = 1L

}


