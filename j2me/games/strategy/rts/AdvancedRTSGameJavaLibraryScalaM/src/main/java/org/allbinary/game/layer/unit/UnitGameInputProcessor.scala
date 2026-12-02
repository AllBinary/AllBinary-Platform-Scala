/*  * AllBinary Open License Version 1  * Copyright (c) 2006 AllBinary  *   * By agreeing to this license you and any business entity you represent are  * legally bound to the AllBinary Open License Version 1 legal agreement.  *   * You may obtain the AllBinary Open License Version 1 legal agreement from  * AllBinary or the root directory of AllBinary's AllBinary Platform repository.  *   * Created By: Travis Berthelot  *   */
/* Generated Code Do Not Modify */
package org.allbinary.game.layer.unit

import _root_.org.allbinary.game.input.GameInputProcessor

class UnitGameInputProcessor(param_unitLayer : UnitLayer) extends GameInputProcessor {
    import _root_.org.allbinary.game.layer.unit.UnitGameInputProcessor.*

    var unitLayer : UnitLayer = scala.compiletime.uninitialized

    //Constructor
    {
        val unitLayer : UnitLayer = param_unitLayer
        this.unitLayer = unitLayer
    }

}

object UnitGameInputProcessor {
    export GameInputProcessor.{*}
}


