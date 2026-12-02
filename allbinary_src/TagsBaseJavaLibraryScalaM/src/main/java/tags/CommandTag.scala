/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package tags


class CommandTag() extends CustomTagSupport {

    val tagStrings_CommandTag : TagStrings = TagStrings.getInstance()

    private var command : String = scala.compiletime.uninitialized

    def setCommand(command : String) : Unit = {
        this.command = command
    }

    def getCommand() : String = {
        return this.command
    }

}

object CommandTag {
}


