/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package tags

import _root_.java.lang.reflect.Method
import _root_.javax.servlet.http.HttpServletRequest
import _root_.javax.servlet.jsp.JspTagException
import _root_.admin.taghelpers.TagHelperFactoryInterface
import _root_.org.allbinary.logic.communication.http.request.AbResponseHandler
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.string.StringMaker
import _root_.org.allbinary.logic.system.security.licensing.LicensingException
import _root_.org.allbinary.string.CommonStrings
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypeFactory
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypes

class ModifyTag(param_tagHelperFactoryInterface : TagHelperFactoryInterface) extends HelperTag(param_tagHelperFactoryInterface) {

    val logUtil_ModifyTag : LogUtil = LogUtil.getInstance()

    //Constructor
    {
        val tagHelperFactoryInterface : TagHelperFactoryInterface = param_tagHelperFactoryInterface
        if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAG)) {
            this.logUtil_ModifyTag.putF(this.commonStrings.START, this, this.commonStrings.CONSTRUCTOR)
        }
    }

    def this(jsel_ : Unit, jsel : String, jargs : Array[Any]) = {
        this(if (jsel == "TagHelperFactoryInterface|") { val tagHelperFactoryInterface : TagHelperFactoryInterface = jargs(0).asInstanceOf[TagHelperFactoryInterface]; tagHelperFactoryInterface } else null.asInstanceOf[TagHelperFactoryInterface])
    }

    def insert() : String = {
        try {
            var helperClass : Class[?] = this.getHelper().getClass().asInstanceOf[Class[?]]
            var method : Method = helperClass.getMethod("insert", null)
            var result : String = method.invoke(this.getHelper(), null).asInstanceOf[String]
            return result
        } catch {
            case e : Exception => {
                var error : String = "Failed to insert"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil_ModifyTag.put(this.commonStrings.EXCEPTION, this, "insert()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    def delete() : String = {
        try {
            var helperClass : Class[?] = this.getHelper().getClass().asInstanceOf[Class[?]]
            var method : Method = helperClass.getMethod(commonStrings.delete, null)
            var result : String = method.invoke(this.getHelper(), null).asInstanceOf[String]
            return result
        } catch {
            case e : Exception => {
                var error : String = "Failed to delete"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil_ModifyTag.put(this.commonStrings.EXCEPTION, this, "delete()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    def update() : String = {
        try {
            var helperClass : Class[?] = this.getHelper().getClass().asInstanceOf[Class[?]]
            var method : Method = helperClass.getMethod("update", null)
            var result : String = method.invoke(this.getHelper(), null).asInstanceOf[String]
            return result
        } catch {
            case e : Exception => {
                var error : String = "Failed to update"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil_ModifyTag.put(this.commonStrings.EXCEPTION, this, "update()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    def doStartTag() : Int = {
        try {
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAG)) {
                var request : HttpServletRequest = this.pageContext.getRequest().asInstanceOf[HttpServletRequest]
                var stringBuffer : StringMaker = new StringMaker()
                stringBuffer.append("Command: ")
                stringBuffer.append(this.getCommand())
                stringBuffer.append(" Request URI: ")
                stringBuffer.append(request.getRequestURI())
                this.logUtil_ModifyTag.putF(stringBuffer.toString(), this, tagStrings.DO_START_TAG)
            }
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAG)) {
            }
            if (this.getCommand() != null) {
                this.setHelper()
                val commonStrings : CommonStrings = CommonStrings.getInstance()
                if (this.getCommand().compareTo(commonStrings.INSERT) == 0) {
                    var output : String = this.insert()
                    if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAGEXTRAOUTPUT)) {
                        this.pageContext.getOut().print(output + "<br />")
                    }
                } else if (this.getCommand().compareTo(commonStrings.DELETE) == 0) {
                    var output : String = this.delete()
                    if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAGEXTRAOUTPUT)) {
                        this.pageContext.getOut().print(output + "<br />")
                    }
                } else if (this.getCommand().compareTo(commonStrings.UPDATE) == 0) {
                    var output : String = this.update()
                    if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAGEXTRAOUTPUT)) {
                        this.pageContext.getOut().print(output + "<br />")
                    }
                }
            }
            return this.EVAL_BODY_INCLUDE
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

object ModifyTag {
}


