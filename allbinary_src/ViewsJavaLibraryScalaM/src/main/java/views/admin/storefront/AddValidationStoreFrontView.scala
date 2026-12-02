/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package views.admin.storefront

import _root_.javax.servlet.http.HttpServletRequest
import _root_.org.allbinary.business.context.modules.storefront.StoreFront
import _root_.org.allbinary.business.context.modules.storefront.StoreFrontFactory
import _root_.org.allbinary.business.context.modules.storefront.StoreFrontInterface
import _root_.org.allbinary.globals.FREEBLISKET_PATH_GLOBALS
import _root_.org.allbinary.globals.URLGLOBALS
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.control.validate.ValidationComponentInterface
import _root_.org.allbinary.logic.io.file.AbFile
import _root_.org.allbinary.logic.io.path.AbPath
import _root_.org.allbinary.logic.string.StringMaker
import _root_.org.allbinary.logic.string.StringUtil
import _root_.org.allbinary.logic.visual.transform.info.TransformInfoInterface
import _root_.org.w3c.dom.Document
import _root_.org.w3c.dom.Node
import _root_.views.business.context.HttpContextView
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypeFactory
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypes
import _root_.views.ValidationOnlyTempUtil

class AddValidationStoreFrontView(param_transformInfoInterface : TransformInfoInterface) extends HttpContextView(param_transformInfoInterface) with ValidationComponentInterface {

    val logUtil_AddValidationStoreFrontView : LogUtil = LogUtil.getInstance()

    var newStoreFrontInterface : StoreFrontInterface = scala.compiletime.uninitialized

    //Constructor
    {
        val transformInfoInterface : TransformInfoInterface = param_transformInfoInterface
        this.newStoreFrontInterface = (new StoreFront(this.getPageContext().getRequest().asInstanceOf[HttpServletRequest])).asInstanceOf[StoreFrontInterface]
        //or higher can manage a store
        if (this.newStoreFrontInterface.getName() == null) {
            this.newStoreFrontInterface.setName(this.getWeblisketSession().getStoreName())
        }
    }

    def isValid() : _root_.java.lang.Boolean = {
        try {
            var valid : _root_.java.lang.Boolean = _root_.java.lang.Boolean.TRUE
            if (this.newStoreFrontInterface.isValid() == _root_.java.lang.Boolean.FALSE) {
                valid = _root_.java.lang.Boolean.FALSE
            }
            if (StoreFrontFactory.getInstance(this.newStoreFrontInterface.getName()) != null) {
                valid = _root_.java.lang.Boolean.FALSE
            }
            if (AbFile.createAbFileFromAbPath(new AbPath(this.getStoreViewsPath(), StringUtil.getInstance().EMPTY_STRING)).isFile()) {
                valid = _root_.java.lang.Boolean.FALSE
            }
            return valid
        } catch {
            case e : Exception => {
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEWERROR)) {
                    this.logUtil_AddValidationStoreFrontView.put("Failed to validate form", this, this.commonStrings.IS_VALID, e)
                }
                return _root_.java.lang.Boolean.FALSE
            }
        }
        throw new IllegalStateException()
    }

    private def getStoreViewsPath() : String = {
        var stringBuffer : StringMaker = new StringMaker()
        stringBuffer.append(URLGLOBALS.getMainPath())
        stringBuffer.append(FREEBLISKET_PATH_GLOBALS.getInstance().XSLPATH)
        stringBuffer.append(this.newStoreFrontInterface.getName())
        return stringBuffer.toString()
    }

    def validationInfo() : String = {
        try {
            var stringBuffer : StringMaker = new StringMaker()
            if (this.newStoreFrontInterface.isValid() == _root_.java.lang.Boolean.FALSE) {
                stringBuffer.append(this.newStoreFrontInterface.validationInfo())
            }
            if (StoreFrontFactory.getInstance(this.newStoreFrontInterface.getName()) != null) {
                stringBuffer.append("Store name already used<br/>")
            }
            if (AbFile.createAbFileFromAbPath(new AbPath(this.getStoreViewsPath(), StringUtil.getInstance().EMPTY_STRING)).isFile()) {
                stringBuffer.append("Store name clashes with template name<br/>")
            }
            return stringBuffer.toString()
        } catch {
            case e : Exception => {
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEWERROR)) {
                    this.logUtil_AddValidationStoreFrontView.put("Failed to generate validation error info", this, "validationInfo()", e)
                }
                return "Error Validating Form"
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

    override def view() : String = {
        return ValidationOnlyTempUtil.getInstance().view(this)
    }

    //Needed for polyglot do not remove
    override def getTransformInfoInterface() : TransformInfoInterface = {
        return super.getTransformInfoInterface()
    }

}

object AddValidationStoreFrontView {
}


