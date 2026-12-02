/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package tags.transform.info

import _root_.javax.servlet.jsp.JspTagException
import _root_.admin.taghelpers.TagHelperFactoryInterface
import _root_.org.allbinary.business.context.modules.storefront.StoreFrontData
import _root_.org.allbinary.logic.communication.http.request.AbResponseHandler
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.io.OutputTypeData
import _root_.org.allbinary.logic.visual.transform.info.TransformInfoData
import _root_.taghelpers.transform.info.TransformInfoRequestHelperFactory
import _root_.tags.ModifyTag
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypeFactory
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypes

class TransformInfoTag protected (jsel_ : Unit, jsel : String, jargs : Array[Any]) extends ModifyTag((), if (jsel == "") "TagHelperFactoryInterface|" else if (jsel == "TagHelperFactoryInterface|") "TagHelperFactoryInterface|" else "", if (jsel == "") { Array[Any](new TransformInfoRequestHelperFactory()) } else if (jsel == "TagHelperFactoryInterface|") { val tagHelperFactoryInterface : TagHelperFactoryInterface = jargs(0).asInstanceOf[TagHelperFactoryInterface]; Array[Any](tagHelperFactoryInterface) } else null) {

    val logUtil_TransformInfoTag : LogUtil = LogUtil.getInstance()

    private var name : String = scala.compiletime.uninitialized

    private var storeName : String = scala.compiletime.uninitialized

    //view object that implements the view interface
    private var objectFile : String = scala.compiletime.uninitialized

    private var anyType : String = scala.compiletime.uninitialized

    private var objectConfigFile : String = scala.compiletime.uninitialized

    //inserted into database instead of file path   
    private var objectConfig : String = scala.compiletime.uninitialized

    private var templateFile : String = scala.compiletime.uninitialized

    //inserted into database instead of file path
    private var template : String = scala.compiletime.uninitialized

    private var dataFile : String = scala.compiletime.uninitialized

    //inserted into database instead of file path
    private var data : String = scala.compiletime.uninitialized

    //like jsp, asp, pdf, and so on
    private var `type` : String = scala.compiletime.uninitialized

    //Constructor
    {
    }

    def this() = {
        this((), "", Array[Any]())
    }

    def this(tagHelperFactoryInterface : TagHelperFactoryInterface) = {
        this((), "TagHelperFactoryInterface|", Array[Any](tagHelperFactoryInterface))
    }

    def setName(value : String) : Unit = {
        this.name = value
        this.getPropertiesHashMap().put(TransformInfoData.getInstance().NAME, this.name)
    }

    def setStoreName(value : String) : Unit = {
        this.storeName = value
        this.getPropertiesHashMap().put(StoreFrontData.getInstance().NAME, this.storeName)
    }

    def setObjectFile(value : String) : Unit = {
        this.objectFile = value
        this.getPropertiesHashMap().put(TransformInfoData.getInstance().OBJECTFILENAME, this.objectFile)
    }

    def setObject(value : String) : Unit = {
        this.anyType = value
        this.getPropertiesHashMap().put(TransformInfoData.getInstance().OBJECT, this.anyType)
    }

    def setTemplateFile(value : String) : Unit = {
        this.templateFile = value
        this.getPropertiesHashMap().put(TransformInfoData.getInstance().TEMPLATEFILENAME, this.templateFile)
    }

    def setTemplate(value : String) : Unit = {
        this.template = value
        this.getPropertiesHashMap().put(TransformInfoData.getInstance().TEMPLATE, this.template)
    }

    def setDataFile(value : String) : Unit = {
        this.dataFile = value
        this.getPropertiesHashMap().put(TransformInfoData.getInstance().DATAFILENAME, this.dataFile)
    }

    def setData(value : String) : Unit = {
        this.data = value
        this.getPropertiesHashMap().put(TransformInfoData.getInstance().DATA, this.data)
    }

    def setObjectConfigFile(value : String) : Unit = {
        this.objectConfigFile = value
        this.getPropertiesHashMap().put(TransformInfoData.getInstance().OBJECTCONFIGFILENAME, this.objectConfigFile)
    }

    def setObjectConfig(value : String) : Unit = {
        this.objectConfig = value
        this.getPropertiesHashMap().put(TransformInfoData.getInstance().OBJECTCONFIG, this.objectConfig)
    }

    def setType(value : String) : Unit = {
        this.`type` = value
        this.getPropertiesHashMap().put(OutputTypeData.getInstance().NAME, this.`type`)
        if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().JSPTAG)) {
            this.logUtil_TransformInfoTag.putF("TransformInfoTag type set: " + this.`type`, this, "setType")
        }
    }

    def getName() : String = {
        return this.name
    }

    def getObjectFile() : String = {
        return this.objectFile
    }

    override def doStartTag() : Int = {
        try {
            return super.doStartTag()
        } catch {
            case e : Exception => {
                AbResponseHandler.sendJspTagRedirect(this.pageContext, e)
                return SKIP_BODY
            }
        }
        throw new IllegalStateException()
    }

}

object TransformInfoTag {
}


