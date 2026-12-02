/*  * AllBinary Open License Version 1  * Copyright (c) 2022 AllBinary  *   * By agreeing to this license you and any business entity you represent are  * legally bound to the AllBinary Open License Version 1 legal agreement.  *   * You may obtain the AllBinary Open License Version 1 legal agreement from  * AllBinary or the root directory of AllBinary's AllBinary Platform repository.  *   * Created By: Travis Berthelot  *   */
/* Generated Code Do Not Modify */
package org.allbinary.logic.system.security.crypt.jcehelper

import _root_.org.allbinary.init.crypt.jcehelper.CryptInterface

/**  *  * @author User  */
class NoCrypt extends CryptInterface {

    override def encrypt(array : Array[Byte]) : Array[Byte] = {
        return array
    }

    override def decrypt(array : Array[Byte]) : Array[Byte] = {
        return array
    }

}

object NoCrypt {
}


