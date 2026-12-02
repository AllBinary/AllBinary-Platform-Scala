/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.visual.transform.info.objectConfig

import _root_.org.allbinary.logic.system.security.licensing.AbeClientInformationInterface
import _root_.org.allbinary.logic.visual.transform.info.TransformInfoInterface
import _root_.org.w3c.dom.Document

class OverrideStoreTransformInfoObjectConfig protected (jsel_ : Unit, jsel : String, jargs : Array[Any]) extends GenericStoreTransformInfoObjectConfig((), if (jsel == "AbeClientInformationInterface|TransformInfoInterface|") "AbeClientInformationInterface|TransformInfoInterface|" else if (jsel == "AbeClientInformationInterface|TransformInfoInterface|Document|") "AbeClientInformationInterface|TransformInfoInterface|Document|" else if (jsel == "AbeClientInformationInterface|TransformInfoInterface|String|String|") "AbeClientInformationInterface|TransformInfoInterface|String|String|" else "", if (jsel == "AbeClientInformationInterface|TransformInfoInterface|") { val abeClientInformation : AbeClientInformationInterface = jargs(0).asInstanceOf[AbeClientInformationInterface]; val transformInfoInterface : TransformInfoInterface = jargs(1).asInstanceOf[TransformInfoInterface]; Array[Any](abeClientInformation, transformInfoInterface) } else if (jsel == "AbeClientInformationInterface|TransformInfoInterface|Document|") { val abeClientInformation : AbeClientInformationInterface = jargs(0).asInstanceOf[AbeClientInformationInterface]; val transformInfoInterface : TransformInfoInterface = jargs(1).asInstanceOf[TransformInfoInterface]; val document : Document = jargs(2).asInstanceOf[Document]; Array[Any](abeClientInformation, transformInfoInterface, document) } else if (jsel == "AbeClientInformationInterface|TransformInfoInterface|String|String|") { val abeClientInformation : AbeClientInformationInterface = jargs(0).asInstanceOf[AbeClientInformationInterface]; val transformInfoInterface : TransformInfoInterface = jargs(1).asInstanceOf[TransformInfoInterface]; val name : String = jargs(2).asInstanceOf[String]; val `type` : String = jargs(3).asInstanceOf[String]; Array[Any](abeClientInformation, transformInfoInterface, name, type) } else null) {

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

    override def generate(objectConfigDocument : Document) : Document = {
        var newObjectConfigDocument : Document = super.generate(objectConfigDocument)
        return newObjectConfigDocument
    }

}

object OverrideStoreTransformInfoObjectConfig {
}


