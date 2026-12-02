/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.game.layer.special

import _root_.org.allbinary.game.input.GameInputProcessor

class SpecialGameInputInterfaceProcessor(param_collidableDestroyableDamageableLayer : SpecialGameInputInterface) extends GameInputProcessor {
    import _root_.org.allbinary.game.layer.special.SpecialGameInputInterfaceProcessor.*

    var specialGameInputInterface : SpecialGameInputInterface = scala.compiletime.uninitialized

    //Constructor
    {
        val collidableDestroyableDamageableLayer : SpecialGameInputInterface = param_collidableDestroyableDamageableLayer
        this.specialGameInputInterface = collidableDestroyableDamageableLayer
    }

}

object SpecialGameInputInterfaceProcessor {
    export GameInputProcessor.{*}
}


