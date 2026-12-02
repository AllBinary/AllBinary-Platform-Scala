/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.io

import _root_.java.io.FileNotFoundException
import _root_.org.allbinary.logic.io.file.AbFile
import _root_.org.allbinary.logic.io.file.AbFileNativeUtil

class AbFileLocalInputStream(param_file : AbFile) extends AbFileInputStream(AbFileNativeUtil.get(param_file).getPath()) {
    import _root_.org.allbinary.logic.io.AbFileLocalInputStream.*

    //Constructor
    {
        val file : AbFile = param_file
    }

}

object AbFileLocalInputStream {
    export AbFileInputStream.{*}
}


