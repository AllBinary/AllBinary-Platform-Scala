/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.visual.transform.info

import _root_.org.allbinary.data.tree.dom.DomNodeInterface
import _root_.org.w3c.dom.Attr
import _root_.org.w3c.dom.Document
import _root_.org.w3c.dom.NamedNodeMap
import _root_.org.w3c.dom.Node

class TransformInfoDomNodeView protected (jsel_ : Unit, jsel : String, jargs : Array[Any]) extends TransformInfoDomNode((), if (jsel == "TransformInfoInterface|String|") "TransformInfoInterface|String|" else if (jsel == "TransformInfoInterface|") "TransformInfoInterface|" else if (jsel == "String|String|") "String|String|" else if (jsel == "String|") "String|String|" else "", if (jsel == "TransformInfoInterface|String|") { val transformInfoInterface : TransformInfoInterface = jargs(0).asInstanceOf[TransformInfoInterface]; val mapping : String = jargs(1).asInstanceOf[String]; Array[Any](transformInfoInterface, mapping) } else if (jsel == "TransformInfoInterface|") { val transformInfoInterface : TransformInfoInterface = jargs(0).asInstanceOf[TransformInfoInterface]; Array[Any](transformInfoInterface) } else if (jsel == "String|String|") { val name : String = jargs(0).asInstanceOf[String]; val mappedName : String = jargs(1).asInstanceOf[String]; Array[Any](name, mappedName) } else if (jsel == "String|") { val name : String = jargs(0).asInstanceOf[String]; Array[Any](name, null) } else null) with DomNodeInterface {

    //Constructor
    {
    }

    def this(transformInfoInterface : TransformInfoInterface, mapping : String) = {
        this((), "TransformInfoInterface|String|", Array[Any](transformInfoInterface, mapping))
    }

    def this(transformInfoInterface : TransformInfoInterface) = {
        this((), "TransformInfoInterface|", Array[Any](transformInfoInterface))
    }

    def this(name : String, mappedName : String) = {
        this((), "String|String|", Array[Any](name, mappedName))
    }

    def this(name : String) = {
        this((), "String|", Array[Any](name))
    }

    def toXmlNode(document : Document) : Node = {
        var transformInfoData : TransformInfoData = TransformInfoData.getInstance()
        var subViewNode : Node = document.createElement(transformInfoData.NAME)
        var viewNameAttr : Attr = document.createAttribute(transformInfoData.NAME)
        viewNameAttr.setValue(this.getTransformInfoInterface().getName())
        //subViewNode.appendChild(viewNameAttr);
        var componentNodeAttributes : NamedNodeMap = subViewNode.getAttributes()
        componentNodeAttributes.setNamedItem(viewNameAttr)
        if (this.getMappedName() != null) {
            var mappedNameAttr : Attr = document.createAttribute(transformInfoData.MAPPED)
            mappedNameAttr.setValue(this.getMappedName())
            componentNodeAttributes.setNamedItem(mappedNameAttr)
        }
        return subViewNode
    }

}

object TransformInfoDomNodeView {
}


