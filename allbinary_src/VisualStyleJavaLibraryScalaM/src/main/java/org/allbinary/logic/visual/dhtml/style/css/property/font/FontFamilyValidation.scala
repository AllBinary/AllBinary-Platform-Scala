/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.visual.dhtml.style.css.property.font

import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.control.validate.ValidationInterface
import _root_.org.allbinary.logic.string.StringMaker
import _root_.org.w3c.dom.Document
import _root_.org.w3c.dom.Node
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypeFactory
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypes

class FontFamilyValidation protected (jsel_ : Unit, jsel : String, jargs : Array[Any]) extends FontFamilyView((), if (jsel == "") "" else if (jsel == "Node|") "Node|" else "", if (jsel == "") { Array[Any]() } else if (jsel == "Node|") { val node : Node = jargs(0).asInstanceOf[Node]; Array[Any](node) } else null) with ValidationInterface {

    val logUtil : LogUtil = LogUtil.getInstance()

    //Constructor
    {
    }

    def this() = {
        this((), "", Array[Any]())
    }

    def this(node : Node) = {
        this((), "Node|", Array[Any](node))
    }

    /*    public FontFamilyValidation(HashMap hashMap)    {       super(hashMap);    }    */
    def isValid() : _root_.java.lang.Boolean = {
        try {
            var valid : _root_.java.lang.Boolean = _root_.java.lang.Boolean.TRUE
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEW)) {
                this.logUtil.putF("FontFamilyValidation", this, this.commonStrings.IS_VALID)
            }
            /*          if(!StringValidationUtil.isValidRequired(,1,StyleData.NAMEMAXLEN))          {             valid = Boolean.FALSE;          }           */
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEW)) {
                this.logUtil.putF("CssValidation: " + valid, this, this.commonStrings.IS_VALID)
            }
            return valid
        } catch {
            case e : Exception => {
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEWERROR)) {
                    this.logUtil.put("Failed to validate data", this, this.commonStrings.IS_VALID, e)
                }
                return _root_.java.lang.Boolean.FALSE
            }
        }
        throw new IllegalStateException()
    }

    def validationInfo() : String = {
        try {
            var stringBuffer : StringMaker = new StringMaker()
            stringBuffer.append("Css Font Family Property Validation Error")
            return stringBuffer.toString()
        } catch {
            case e : Exception => {
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEWERROR)) {
                    this.logUtil.put("Failed to generate validation info error", this, "validationInfo()", e)
                }
                return "Error Validating Data"
            }
        }
        throw new IllegalStateException()
    }

    def toValidationInfoDoc() : Document = {
        return null
    }

    def toValidationInfoNode(document : Document) : Node = {
        return null
    }

}

object FontFamilyValidation {
}


