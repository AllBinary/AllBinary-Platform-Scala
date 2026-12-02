/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.business.user.modules.customer.affiliate

import _root_.java.util.HashMap
import _root_.org.allbinary.business.advertisement.affiliate.sales.AffiliateSales
import _root_.org.allbinary.business.user.modules.User
import _root_.org.allbinary.logic.communication.http.request.session.WeblisketSessionInterface

class AffiliateUser protected (jsel_ : Unit, jsel : String, jargs : Array[Any]) extends User((), if (jsel == "") "" else if (jsel == "HashMap|") "HashMap|" else "", if (jsel == "") { Array[Any]() } else if (jsel == "HashMap|") { val userHashMap : HashMap[Object, Object] = jargs(0).asInstanceOf[HashMap[Object, Object]]; Array[Any](userHashMap) } else null) {

    //Store Subscriber Info in another table or order
    private var affiliateSales : AffiliateSales = scala.compiletime.uninitialized

    //Constructor
    {
        if (jsel == "") {
            this.affiliateSales = new AffiliateSales()
        }
        if (jsel == "HashMap|") {
            val userHashMap : HashMap[Object, Object] = jargs(0).asInstanceOf[HashMap[Object, Object]]
            this.affiliateSales = new AffiliateSales()
        }
    }

    def this() = {
        this((), "", Array[Any]())
    }

    def this(userHashMap : HashMap[Object, Object]) = {
        this((), "HashMap|", Array[Any](userHashMap))
    }

    override def validateSession(weblisketSession : WeblisketSessionInterface) : Unit = {
        super.validateSession(weblisketSession)
        this.updateSession(weblisketSession)
    }

    override def updateSession(weblisketSession : WeblisketSessionInterface) : Unit = {
        weblisketSession.setStoreName(this.getPermissions())
    }

    override def isSessionValid() : _root_.java.lang.Boolean = {
        return this.affiliateSales.isValid()
    }

}

object AffiliateUser {
}


