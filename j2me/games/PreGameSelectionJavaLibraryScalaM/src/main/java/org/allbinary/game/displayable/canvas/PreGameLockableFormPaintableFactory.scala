/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.game.displayable.canvas

import _root_.org.allbinary.graphics.form.ItemPaintable
import _root_.org.allbinary.graphics.form.ItemPaintableFactory
import _root_.org.allbinary.graphics.form.PaintableForm
import _root_.org.allbinary.graphics.form.ScrollCurrentSelectionForm

class PreGameLockableFormPaintableFactory(param_lockedIndex : Int) extends ItemPaintableFactory {
    import _root_.org.allbinary.game.displayable.canvas.PreGameLockableFormPaintableFactory.*

    private var lockedIndex : Int = scala.compiletime.uninitialized

    //Constructor
    {
        val lockedIndex : Int = param_lockedIndex
        this.lockedIndex = lockedIndex
    }

    override def getInstanceItemPaintable(paintableForm : PaintableForm) : ItemPaintable = {
        return new PreGameLockablePaintable(paintableForm.asInstanceOf[ScrollCurrentSelectionForm], this.lockedIndex)
    }

}

object PreGameLockableFormPaintableFactory {
    export ItemPaintableFactory.{*}
}


