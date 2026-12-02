/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.graphics.form.item.validation

import _root_.org.allbinary.logic.java.bool.BooleanFactory
import _root_.org.allbinary.logic.util.visitor.Visitor

class AllCommandsVisitor() extends Visitor {
    import _root_.org.allbinary.graphics.form.item.validation.AllCommandsVisitor.*

    override def visit(anyType : Object) : Object = {
        return BooleanFactory.getInstance().TRUE
    }

}

object AllCommandsVisitor {
    export Visitor.{*}
}


