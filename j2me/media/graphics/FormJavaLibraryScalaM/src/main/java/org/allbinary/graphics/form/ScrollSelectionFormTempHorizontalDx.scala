/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.graphics.form

import _root_.org.allbinary.graphics.form.item.ABCustomItem

class ScrollSelectionFormTempHorizontalDx(param_scrollSelectionForm : ScrollSelectionForm) extends ItemIndexDx {
    import _root_.org.allbinary.graphics.form.ScrollSelectionFormTempHorizontalDx.*

    private var scrollSelectionForm : ScrollSelectionForm = scala.compiletime.uninitialized

    //Constructor
    {
        val scrollSelectionForm : ScrollSelectionForm = param_scrollSelectionForm
        this.scrollSelectionForm = scrollSelectionForm
    }

    override def getDx(index : Int, item : ABCustomItem, dx : Int, dy : Int) : Int = {
        return this.scrollSelectionForm.getSelectedIndexForPointTempHorizontalDx(index, item, dx, dy)
    }

}

object ScrollSelectionFormTempHorizontalDx {
    export ItemIndexDx.{*}
}


