/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.business.user.modules.admin.store.web.workflow.editor

import _root_.java.util.HashMap
import _root_.org.allbinary.business.user.modules.User
import _root_.org.allbinary.logic.communication.http.request.session.WeblisketSessionInterface

class WorkflowEditorWebStoreAdminUser protected (jsel_ : Unit, jsel : String, jargs : Array[Any]) extends User((), if (jsel == "") "" else if (jsel == "HashMap|") "HashMap|" else "", if (jsel == "") { Array[Any]() } else if (jsel == "HashMap|") { val userHashMap : HashMap[Object, Object] = jargs(0).asInstanceOf[HashMap[Object, Object]]; Array[Any](userHashMap) } else null) {

    //Constructor
    {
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

}

object WorkflowEditorWebStoreAdminUser {
}


