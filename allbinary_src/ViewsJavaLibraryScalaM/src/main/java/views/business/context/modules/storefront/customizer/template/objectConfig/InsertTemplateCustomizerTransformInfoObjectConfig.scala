/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package views.business.context.modules.storefront.customizer.template.objectConfig

import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.visual.transform.info.TransformInfoDomNodeView
import _root_.org.allbinary.logic.visual.transform.info.TransformInfoInterface
import _root_.org.allbinary.logic.visual.transform.info.TransformInfosData
import _root_.org.allbinary.logic.visual.transform.info.objectConfig.TransformInfoObjectConfigData
import _root_.org.w3c.dom.Document
import _root_.org.w3c.dom.Node
import _root_.org.w3c.dom.NodeList
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypeFactory
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypes

class InsertTemplateCustomizerTransformInfoObjectConfig protected (jsel_ : Unit, jsel : String, jargs : Array[Any]) extends NoTemplateTransformInfoObjectConfig((), if (jsel == "TransformInfoInterface|") "TransformInfoInterface|" else if (jsel == "TransformInfoInterface|Document|") "TransformInfoInterface|Document|" else if (jsel == "TransformInfoInterface|String|String|") "TransformInfoInterface|String|String|" else "", if (jsel == "TransformInfoInterface|") { val transformInfoInterface : TransformInfoInterface = jargs(0).asInstanceOf[TransformInfoInterface]; Array[Any](transformInfoInterface) } else if (jsel == "TransformInfoInterface|Document|") { val transformInfoInterface : TransformInfoInterface = jargs(0).asInstanceOf[TransformInfoInterface]; val document : Document = jargs(1).asInstanceOf[Document]; Array[Any](transformInfoInterface, document) } else if (jsel == "TransformInfoInterface|String|String|") { val transformInfoInterface : TransformInfoInterface = jargs(0).asInstanceOf[TransformInfoInterface]; val name : String = jargs(1).asInstanceOf[String]; val `type` : String = jargs(2).asInstanceOf[String]; Array[Any](transformInfoInterface, name, type) } else null) {

    val logUtil_InsertTemplateCustomizerTransformInfoObjectConfig : LogUtil = LogUtil.getInstance()

    //Constructor
    {
        if (jsel == "TransformInfoInterface|Document|") {
            val transformInfoInterface : TransformInfoInterface = jargs(0).asInstanceOf[TransformInfoInterface]
            val document : Document = jargs(1).asInstanceOf[Document]
            this.setDocument(this.generate(this.toXmlDoc()))
        }
        if (jsel == "TransformInfoInterface|String|String|") {
            val transformInfoInterface : TransformInfoInterface = jargs(0).asInstanceOf[TransformInfoInterface]
            val name : String = jargs(1).asInstanceOf[String]
            val `type` : String = jargs(2).asInstanceOf[String]
            this.setDocument(this.generate(this.toXmlDoc()))
        }
    }

    def this(transformInfoInterface : TransformInfoInterface) = {
        this((), "TransformInfoInterface|", Array[Any](transformInfoInterface))
    }

    def this(transformInfoInterface : TransformInfoInterface, document : Document) = {
        this((), "TransformInfoInterface|Document|", Array[Any](transformInfoInterface, document))
    }

    def this(transformInfoInterface : TransformInfoInterface, name : String, `type` : String) = {
        this((), "TransformInfoInterface|String|String|", Array[Any](transformInfoInterface, name, `type`))
    }

    //set root component that is the template
    def set(aParentViewName : String) : Unit = {
        if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEW)) {
            this.logUtil_InsertTemplateCustomizerTransformInfoObjectConfig.putF("Setting: " + aParentViewName, this, "set()")
        }
        var document : Document = this.toXmlDoc()
        var parentComponentsNodeList : NodeList = document.getElementsByTagName(TransformInfosData.getInstance().NAME)
        if ((parentComponentsNodeList != null) && (parentComponentsNodeList.getLength() > 0)) {
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEW)) {
                this.logUtil_InsertTemplateCustomizerTransformInfoObjectConfig.putF("Replacing", this, "set()")
            }
            var componentNode : Node = parentComponentsNodeList.item(0).getChildNodes().item(0)
            if (componentNode != null) {
                document.removeChild(componentNode)
            }
            parentComponentsNodeList.item(0).appendChild(new TransformInfoDomNodeView(aParentViewName).toXmlNode(document))
        } else {
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEW)) {
                this.logUtil_InsertTemplateCustomizerTransformInfoObjectConfig.putF("Setting", this, "set()")
            }
            var objectConfigNode : Node = document.getElementsByTagName(TransformInfoObjectConfigData.getInstance().NAME).item(0)
            var parentComponentsNode : Node = document.createElement(TransformInfosData.getInstance().NAME)
            objectConfigNode.appendChild(parentComponentsNode)
            var transformInfoDomNodeView : TransformInfoDomNodeView = new TransformInfoDomNodeView(aParentViewName)
            parentComponentsNode.appendChild(transformInfoDomNodeView.toXmlNode(document))
        }
    }

}

object InsertTemplateCustomizerTransformInfoObjectConfig {
}


