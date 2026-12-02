/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.logic.communication.log.config.`type`


class LogConfigType(param_name : String, param_description : String) {

    private var name : String = scala.compiletime.uninitialized

    private var description : String = scala.compiletime.uninitialized

    //public static BasicArrayList availableLogConfigTypes = new BasicArrayListD();
    //Constructor
    {
        val name : String = param_name
        val description : String = param_description
        this.name = name
        this.description = description
    }

    def getName() : String = {
        return this.name
    }

    def getDescription() : String = {
        return this.description
    }

    def setName(value : String) : Unit = {
        this.name = value
    }

    def setDescription(value : String) : Unit = {
        this.description = value
    }

}

object LogConfigType {
}


