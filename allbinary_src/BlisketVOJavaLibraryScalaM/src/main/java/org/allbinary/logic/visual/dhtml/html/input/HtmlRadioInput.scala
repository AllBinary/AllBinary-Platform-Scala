/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.visual.dhtml.html.input

import _root_.org.allbinary.logic.java.bool.BooleanFactory

class HtmlRadioInput(param_before : String, param_name : String, param_value : String, param_after : String) extends HtmlValueInput(param_before, HtmlInputData.getInstance().RADIO, param_name, param_value, param_after) {

    private val CHECKED : String = "checked"

    //Constructor
    {
        val before : String = param_before
        val name : String = param_name
        val value : String = param_value
        val after : String = param_after
    }

    def setSelected() : Unit = {
        super.addAttribute(this.CHECKED, BooleanFactory.getInstance().TRUE_STRING)
    }

}

object HtmlRadioInput {
}


