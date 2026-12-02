/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package tags

import _root_.javax.servlet.jsp.JspTagException
import _root_.admin.taghelpers.TagHelperFactoryInterface
import _root_.org.allbinary.logic.communication.http.request.AbResponseHandler
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.string.StringMaker
import _root_.org.allbinary.logic.system.security.licensing.LicensingException
import _root_.taghelpers.ViewHelperFactory
import _root_.tags.transform.info.TransformInfoTag
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypeFactory
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypes

class TransformTag protected (jsel_ : Unit, jsel : String, jargs : Array[Any]) extends TransformInfoTag((), if (jsel == "") "TagHelperFactoryInterface|" else if (jsel == "TagHelperFactoryInterface|") "TagHelperFactoryInterface|" else "", if (jsel == "") { Array[Any](new ViewHelperFactory()) } else if (jsel == "TagHelperFactoryInterface|") { val tagHelperFactoryInterface : TagHelperFactoryInterface = jargs(0).asInstanceOf[TagHelperFactoryInterface]; Array[Any](tagHelperFactoryInterface) } else null) {

    val logUtil_TransformTag : LogUtil = LogUtil.getInstance()

    //Constructor
    {
        if (jsel == "") {
            //this.helperObject = null;
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAG)) {
                this.logUtil_TransformTag.putF(this.commonStrings.START, this, this.commonStrings.CONSTRUCTOR)
            }
        }
        if (jsel == "TagHelperFactoryInterface|") {
            val tagHelperFactoryInterface : TagHelperFactoryInterface = jargs(0).asInstanceOf[TagHelperFactoryInterface]
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAG)) {
                this.logUtil_TransformTag.putF(this.commonStrings.START, this, this.commonStrings.CONSTRUCTOR)
            }
        }
    }

    //view object that implements the view interface
    def this() = {
        this((), "", Array[Any]())
    }

    def this(tagHelperFactoryInterface : TagHelperFactoryInterface) = {
        this((), "TagHelperFactoryInterface|", Array[Any](tagHelperFactoryInterface))
    }

    def view() : String = {
        try {
            var result : String = this.getHelper().getClass().getMethod("view", null).invoke(this.getHelper(), null).asInstanceOf[String]
            return result
        } catch {
            case e : Exception => {
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAGERROR)) {
                    this.logUtil_TransformTag.put(this.commonStrings.EXCEPTION, this, "view()", e)
                }
                throw e
            }
        }
        throw new IllegalStateException()
    }

    override def doStartTag() : Int = {
        try {
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAG)) {
                this.logUtil_TransformTag.putF("Creating with: \n" + this.getPropertiesHashMap().toString(), this, tagStrings.DO_START_TAG)
            }
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAG)) {
                var stringBuffer : StringMaker = new StringMaker()
                stringBuffer.append("ViewTag Start For: ")
                stringBuffer.append(this.getName())
                stringBuffer.append("\nViewFile: ")
                stringBuffer.append(this.getObjectFile())
                this.logUtil_TransformTag.putF(stringBuffer.toString(), this, tagStrings.DO_START_TAG)
            }
            this.setHelper()
            pageContext.getOut().print(this.view())
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAG)) {
                this.logUtil_TransformTag.putF("Tag End", this, tagStrings.DO_START_TAG)
            }
            return SKIP_BODY
        } catch {
            case e : LicensingException => {
                AbResponseHandler.sendJspTagLicensingRedirect(this.pageContext, e)
                return SKIP_BODY
            }
            case e : Exception => {
                AbResponseHandler.sendJspTagRedirect(this.pageContext, e)
                return SKIP_BODY
            }
        }
        throw new IllegalStateException()
    }

}

object TransformTag {
}


