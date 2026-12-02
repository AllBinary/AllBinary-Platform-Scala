/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.visual.transform.data

import _root_.javax.servlet.http.HttpServletRequest
import _root_.javax.servlet.jsp.PageContext
import _root_.org.allbinary.business.context.modules.storefront.StoreFrontViewFactory
import _root_.org.allbinary.logic.communication.http.request.RequestParams
import _root_.org.allbinary.logic.communication.http.request.session.WeblisketSession
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.control.search.SearchRequest
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypeFactory
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypes

class TransformStoreDocument protected (jsel_ : Unit, jsel : String, jargs : Array[Any]) extends TransformHttpRequestDocument((), if (jsel == "PageContext|WeblisketSession|") "PageContext|WeblisketSession|" else if (jsel == "SearchRequest|") "SearchRequest|" else "", if (jsel == "PageContext|WeblisketSession|") { val pageContext : PageContext = jargs(0).asInstanceOf[PageContext]; val weblisketSession : WeblisketSession = jargs(1).asInstanceOf[WeblisketSession]; Array[Any](pageContext, weblisketSession) } else if (jsel == "SearchRequest|") { val searchRequest : SearchRequest = jargs(0).asInstanceOf[SearchRequest]; Array[Any](searchRequest) } else null) {
    import _root_.org.allbinary.logic.visual.transform.data.TransformStoreDocument.*

    val logUtil_TransformStoreDocument : LogUtil = LogUtil.getInstance()

    //Constructor
    {
        if (jsel == "PageContext|WeblisketSession|") {
            val pageContext : PageContext = jargs(0).asInstanceOf[PageContext]
            val weblisketSession : WeblisketSession = jargs(1).asInstanceOf[WeblisketSession]
            try {
                // UrlGlobalsViewFactory.getInstance().toXmlNode(this.getDoc()));
                var storeName : String = weblisketSession.getStoreName()
                /*          if(StringValidationUtil.isEmpty(storeName))          {             storeName = pageContext.getRequest().getParameter(StoreFrontData.NAME);             if(org.allbinary.logic.communication.log.config.type.LogConfigTypes.LOGGING.contains(org.allbinary.logic.communication.log.config.type.LogConfigTypeFactory.getInstance().VIEW))             {                this.logUtil.putF("Using Request StoreName: " + storeName, this, this.commonStrings.CONSTRUCTOR);             }          }          else          {*/
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEW)) {
                    this.logUtil_TransformStoreDocument.putF("Using Session StoreName: " + storeName, this, this.commonStrings.CONSTRUCTOR)
                }
                //}
                this.getBaseNode().appendChild(StoreFrontViewFactory.getInstance(storeName).toXmlNode(this.getDoc()))
                this.getBaseNode().appendChild(new RequestParams(pageContext.getRequest().asInstanceOf[HttpServletRequest]).toXmlNode(this.getDoc()))
            } catch {
                case e : Exception => {
                    if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEWERROR)) {
                        this.logUtil_TransformStoreDocument.put(this.commonStrings.EXCEPTION, this, this.commonStrings.CONSTRUCTOR, e)
                    }
                    throw e
                }
            }
        }
        if (jsel == "SearchRequest|") {
            val searchRequest : SearchRequest = jargs(0).asInstanceOf[SearchRequest]
            try {
                // UrlGlobalsViewFactory.getInstance().toXmlNode(this.getDoc()));
                this.getBaseNode().appendChild(StoreFrontViewFactory.getInstance(searchRequest.getStoreFront().getName()).toXmlNode(this.getDoc()))
                this.getBaseNode().appendChild(searchRequest.getParams().getParamsNode(this.getDoc()))
            } catch {
                case e : Exception => {
                    if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().VIEWERROR)) {
                        this.logUtil_TransformStoreDocument.put(this.commonStrings.EXCEPTION, this, this.commonStrings.CONSTRUCTOR, e)
                    }
                    throw e
                }
            }
        }
    }

    def this(pageContext : PageContext, weblisketSession : WeblisketSession) = {
        this((), "PageContext|WeblisketSession|", Array[Any](pageContext, weblisketSession))
    }

    //, WeblisketSession weblisketSession
    def this(searchRequest : SearchRequest) = {
        this((), "SearchRequest|", Array[Any](searchRequest))
    }

}

object TransformStoreDocument {
    export TransformHttpRequestDocument.{*}
}


