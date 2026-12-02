/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.graphics.form

import _root_.javax.microedition.lcdui.Graphics
import _root_.org.allbinary.graphics.paint.Paintable

class MultipleScrollSelectionFormRectPaintable(param_multipleScrollSelectionForm : MultipleScrollSelectionHorizontalForm) extends Paintable {

    private var multipleScrollSelectionForm : MultipleScrollSelectionHorizontalForm = scala.compiletime.uninitialized

    //Constructor
    {
        val multipleScrollSelectionForm : MultipleScrollSelectionHorizontalForm = param_multipleScrollSelectionForm
        this.multipleScrollSelectionForm = multipleScrollSelectionForm
    }

    override def paint(graphics : Graphics) : Unit = {
        this.multipleScrollSelectionForm.fillRect(graphics)
    }

}

object MultipleScrollSelectionFormRectPaintable {
}


