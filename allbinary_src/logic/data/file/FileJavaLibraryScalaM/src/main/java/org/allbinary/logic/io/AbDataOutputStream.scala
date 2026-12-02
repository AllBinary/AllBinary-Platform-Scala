/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.io

import _root_.java.io.DataOutputStream
import _root_.java.io.OutputStream

/**  *  * @author user  */
class AbDataOutputStream(param_out : OutputStream) extends DataOutputStream(param_out) {
    import _root_.org.allbinary.logic.io.AbDataOutputStream.*

    //Constructor
    {
        val out : OutputStream = param_out
    }

}

object AbDataOutputStream {
    export DataOutputStream.{*}
}


