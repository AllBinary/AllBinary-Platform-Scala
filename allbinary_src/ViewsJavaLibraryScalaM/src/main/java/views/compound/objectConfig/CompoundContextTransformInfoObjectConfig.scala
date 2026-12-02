/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package views.compound.objectConfig

import _root_.java.io.ByteArrayInputStream
import _root_.java.io.InputStream
import _root_.org.allbinary.util.BasicArrayList
import _root_.org.allbinary.util.BasicArrayListD
import _root_.org.allbinary.data.tree.dom.document.DocumentToNode
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.string.StringMaker
import _root_.org.allbinary.logic.string.StringUtil
import _root_.org.allbinary.logic.string.regex.replace.Replace
import _root_.org.allbinary.logic.system.security.licensing.AbeClientInformationInterface
import _root_.org.allbinary.logic.visual.transform.TransformFactory
import _root_.org.allbinary.logic.visual.transform.TransformInterface
import _root_.org.allbinary.logic.visual.transform.info.RootTransformInfoData
import _root_.org.allbinary.logic.visual.transform.info.TransformInfoData
import _root_.org.allbinary.logic.visual.transform.info.TransformInfoDomNode
import _root_.org.allbinary.logic.visual.transform.info.TransformInfoHttpInterface
import _root_.org.allbinary.logic.visual.transform.info.TransformInfoInterface
import _root_.org.allbinary.logic.visual.transform.info.objectConfig.GenericStoreTransformInfoObjectConfig
import _root_.org.allbinary.string.CommonSeps
import _root_.org.w3c.dom.Document
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypeFactory
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypes

class CompoundContextTransformInfoObjectConfig protected (jsel_ : Unit, jsel : String, jargs : Array[Any]) extends GenericStoreTransformInfoObjectConfig((), if (jsel == "AbeClientInformationInterface|TransformInfoInterface|") "AbeClientInformationInterface|TransformInfoInterface|" else if (jsel == "AbeClientInformationInterface|TransformInfoInterface|Document|") "AbeClientInformationInterface|TransformInfoInterface|Document|" else if (jsel == "AbeClientInformationInterface|TransformInfoInterface|String|String|") "AbeClientInformationInterface|TransformInfoInterface|String|String|" else "", if (jsel == "AbeClientInformationInterface|TransformInfoInterface|") { val abeClientInformation : AbeClientInformationInterface = jargs(0).asInstanceOf[AbeClientInformationInterface]; val transformInfoInterface : TransformInfoInterface = jargs(1).asInstanceOf[TransformInfoInterface]; Array[Any](abeClientInformation, transformInfoInterface) } else if (jsel == "AbeClientInformationInterface|TransformInfoInterface|Document|") { val abeClientInformation : AbeClientInformationInterface = jargs(0).asInstanceOf[AbeClientInformationInterface]; val transformInfoInterface : TransformInfoInterface = jargs(1).asInstanceOf[TransformInfoInterface]; val document : Document = jargs(2).asInstanceOf[Document]; Array[Any](abeClientInformation, transformInfoInterface, document) } else if (jsel == "AbeClientInformationInterface|TransformInfoInterface|String|String|") { val abeClientInformation : AbeClientInformationInterface = jargs(0).asInstanceOf[AbeClientInformationInterface]; val transformInfoInterface : TransformInfoInterface = jargs(1).asInstanceOf[TransformInfoInterface]; val name : String = jargs(2).asInstanceOf[String]; val `type` : String = jargs(3).asInstanceOf[String]; Array[Any](abeClientInformation, transformInfoInterface, name, type) } else null) {

    val logUtil_CompoundContextTransformInfoObjectConfig : LogUtil = LogUtil.getInstance()

    //Constructor
    {
        if (jsel == "AbeClientInformationInterface|TransformInfoInterface|Document|") {
            val abeClientInformation : AbeClientInformationInterface = jargs(0).asInstanceOf[AbeClientInformationInterface]
            val transformInfoInterface : TransformInfoInterface = jargs(1).asInstanceOf[TransformInfoInterface]
            val document : Document = jargs(2).asInstanceOf[Document]
            this.setDocument(this.generate(this.toXmlDoc()))
        }
        if (jsel == "AbeClientInformationInterface|TransformInfoInterface|String|String|") {
            val abeClientInformation : AbeClientInformationInterface = jargs(0).asInstanceOf[AbeClientInformationInterface]
            val transformInfoInterface : TransformInfoInterface = jargs(1).asInstanceOf[TransformInfoInterface]
            val name : String = jargs(2).asInstanceOf[String]
            val `type` : String = jargs(3).asInstanceOf[String]
            this.setDocument(this.generate(this.toXmlDoc()))
        }
    }

    def this(abeClientInformation : AbeClientInformationInterface, transformInfoInterface : TransformInfoInterface) = {
        this((), "AbeClientInformationInterface|TransformInfoInterface|", Array[Any](abeClientInformation, transformInfoInterface))
    }

    def this(abeClientInformation : AbeClientInformationInterface, transformInfoInterface : TransformInfoInterface, document : Document) = {
        this((), "AbeClientInformationInterface|TransformInfoInterface|Document|", Array[Any](abeClientInformation, transformInfoInterface, document))
    }

    def this(abeClientInformation : AbeClientInformationInterface, transformInfoInterface : TransformInfoInterface, name : String, `type` : String) = {
        this((), "AbeClientInformationInterface|TransformInfoInterface|String|String|", Array[Any](abeClientInformation, transformInfoInterface, name, `type`))
    }

    //returns the result of a compound view
    def get() : String = {
        var storeName : String = this.getTransformInfoInterface().getStoreName()
        //by itself unless it is using a objectconfig that specifies preview as the parent
        var httpTransformInfoInterface : TransformInfoHttpInterface = this.getTransformInfoInterface().asInstanceOf[TransformInfoHttpInterface]
        var templateNameOverride : String = StringUtil.getInstance().getNonNull(httpTransformInfoInterface.getPropertiesHashMap().get(TransformInfoData.getInstance().PARTIAL).asInstanceOf[String])
        var stringBuffer : StringMaker = new StringMaker()
        stringBuffer.append(storeName)
        stringBuffer.append(templateNameOverride)
        stringBuffer.append(CommonSeps.getInstance().SPACE)
        stringBuffer.append(RootTransformInfoData.NAME)
        //get parent template 
        var rootComponentInterface : TransformInterface = TransformFactory.getInstance().getInstance(abeClientInformation, stringBuffer.toString(), this.getTransformInfoInterface())
        var viewVector : BasicArrayList = this.getTransformDomNodes()
        if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEW)) {
            this.logUtil_CompoundContextTransformInfoObjectConfig.putF("Root View Called with: " + viewVector.size(), this, "get(transformInfoInterface)")
        }
        var rootView : String = rootComponentInterface.view()
        val startXMLHeader : String = "<xsl:text disable-output-escaping=\"yes\" ><![CDATA["
        val endXMLHeader : String = "]]></xsl:text>"
        //probably should be optimized
        val size : Int = viewVector.size()

        {
            var index : Int = 0
            while (index < size) {
                var objectConfigTransformInfoDomNode : TransformInfoDomNode = viewVector.get(index).asInstanceOf[TransformInfoDomNode]
                var templateKey : String = objectConfigTransformInfoDomNode.getReplaceKey()
                var componentInterface : TransformInterface = TransformFactory.getInstance().getInstance(abeClientInformation, objectConfigTransformInfoDomNode.getTransformInfoInterface().getName(), this.getTransformInfoInterface())
                var replacementViewString : String = componentInterface.view()
                replacementViewString = DocumentToNode.convertDocumentToNodeString(replacementViewString)
                stringBuffer.delete(0, stringBuffer.length())
                stringBuffer.append(startXMLHeader)
                stringBuffer.append(replacementViewString)
                stringBuffer.append(endXMLHeader)
                var templateValue : String = stringBuffer.toString()
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEW)) {
                    stringBuffer.delete(0, stringBuffer.length())
                    stringBuffer.append("Replacing: ")
                    stringBuffer.append(templateKey)
                    stringBuffer.append(" with ")
                    stringBuffer.append(templateValue)
                    this.logUtil_CompoundContextTransformInfoObjectConfig.putF(stringBuffer.toString(), this, "get()")
                }
                var replace : Replace = new Replace(templateKey, templateValue)
                rootView = replace.all(rootView)
                index += 1
            }
        }
        if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEW)) {
            this.logUtil_CompoundContextTransformInfoObjectConfig.putF("End: Result of a compound view: " + rootView, this, "get()")
        }
        return rootView
    }

    def createInputStream() : InputStream = {
        var completeTemplateViewBytes : Array[Byte] = this.get().getBytes()
        var bais : ByteArrayInputStream = new ByteArrayInputStream(completeTemplateViewBytes)
        if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEW)) {
            this.logUtil_CompoundContextTransformInfoObjectConfig.putF("Template: " + new String(completeTemplateViewBytes).toString(), this, "createInputStream()")
        }
        return bais
    }

}

object CompoundContextTransformInfoObjectConfig {
}


