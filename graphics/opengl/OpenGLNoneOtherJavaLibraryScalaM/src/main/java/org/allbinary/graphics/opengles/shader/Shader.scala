/*  * AllBinary Open License Version 1  * Copyright (c) 2025 AllBinary  *   * By agreeing to this license you and any business entity you represent are  * legally bound to the AllBinary Open License Version 1 legal agreement.  *   * You may obtain the AllBinary Open License Version 1 legal agreement from  * AllBinary or the root directory of AllBinary's AllBinary Platform repository.  *   * Created By: Travis Berthelot  *   */
/* Generated Code Do Not Modify */
package org.allbinary.graphics.opengles.shader

import _root_.org.allbinary.logic.string.StringUtil
import _root_.org.allbinary.util.BasicArrayList
import _root_.org.allbinary.util.BasicArrayListUtil

/**  *  * @author User  */
class Shader {

    var shaderName : String = StringUtil.getInstance().EMPTY_STRING

    var shaderStringList : BasicArrayList = BasicArrayListUtil.getInstance().getImmutableInstance()

    var shaderAsString : String = StringUtil.getInstance().EMPTY_STRING

    var shaderHandle : Int = scala.compiletime.uninitialized

}

object Shader {
}


