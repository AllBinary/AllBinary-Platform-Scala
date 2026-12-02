/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.visual.dhtml.html

import _root_.org.allbinary.util.BasicArrayList
import _root_.org.allbinary.util.BasicArrayListD
import _root_.org.allbinary.logic.StdUtil

class HtmlTags() {

    private var htmlTagVector : BasicArrayList = scala.compiletime.uninitialized

    //Constructor
    {
        this.htmlTagVector = new BasicArrayListD()
    }

    def get(index : Int) : HtmlTag = {
        return this.htmlTagVector.get(index).asInstanceOf[HtmlTag]
    }

    def add(htmlTag : HtmlTag) : Unit = {
        this.htmlTagVector.add(htmlTag)
    }

    def size() : Int = {
        return this.htmlTagVector.size()
    }

}

object HtmlTags {
}


