/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.data.tables.user.commerce.inventory.item.options

import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.string.CommonStrings
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypeFactory
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypes

class BasicOptionItemsEntityFactory private() {
    import _root_.org.allbinary.data.tables.user.commerce.inventory.item.options.BasicOptionItemsEntityFactory.{*}

    val logUtil : LogUtil = LogUtil.getInstance()

    def getBasicOptionItemsEntityInstance() : BasicOptionItemsEntity = {
        try {
            //return (InventoryEntityInterface) InterfaceCastProxy.newInstance(object);
            return new BasicOptionItemsEntity()
        } catch {
            case e : Exception => {
                val commonStrings : CommonStrings = CommonStrings.getInstance()
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().ENTITYFACTORYERROR)) {
                    this.logUtil.put(commonStrings.EXCEPTION, this, commonStrings.GET_INSTANCE, e)
                }
                return null
            }
        }
        throw new IllegalStateException()
    }

}

object BasicOptionItemsEntityFactory {
    private val instance : BasicOptionItemsEntityFactory = new BasicOptionItemsEntityFactory()

    /**      * @return the instance      */
    def getInstance() : BasicOptionItemsEntityFactory = {
        return BasicOptionItemsEntityFactory.instance
    }

}


