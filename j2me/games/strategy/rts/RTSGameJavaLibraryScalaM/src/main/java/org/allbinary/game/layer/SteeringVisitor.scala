/*  * AllBinary Open License Version 1  * Copyright (c) 2003 AllBinary  *   * By agreeing to this license you and any business entity you represent are  * legally bound to the AllBinary Open License Version 1 legal agreement.  *   * You may obtain the AllBinary Open License Version 1 legal agreement from  * AllBinary or the root directory of AllBinary's AllBinary Platform repository.  *   * Created By: Travis Berthelot  *   */
/* Generated Code Do Not Modify */
package org.allbinary.game.layer

import _root_.org.allbinary.util.BasicArrayList
import _root_.org.allbinary.util.BasicArrayListD
import _root_.org.allbinary.logic.util.visitor.Visitor

class SteeringVisitor extends Visitor {
    import _root_.org.allbinary.game.layer.SteeringVisitor.*

    private val list : BasicArrayList = new BasicArrayListD()

    def getList() : BasicArrayList = {
        return this.list
    }

}

object SteeringVisitor {
    export Visitor.{*}
}


