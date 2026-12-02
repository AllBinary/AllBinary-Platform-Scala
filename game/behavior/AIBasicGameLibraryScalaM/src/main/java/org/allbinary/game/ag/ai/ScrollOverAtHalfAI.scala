/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.game.ag.ai

import _root_.org.allbinary.game.ai.BasicAI
import _root_.org.allbinary.game.input.GameInput
import _root_.org.allbinary.graphics.displayable.DisplayInfoSingleton
import _root_.org.allbinary.layer.AllBinaryLayer
import _root_.org.allbinary.layer.AllBinaryLayerManager

class ScrollOverAtHalfAI(param_ownerLayerInterface : AllBinaryLayer, param_gameInput : GameInput) extends BasicAI(param_ownerLayerInterface, param_gameInput) {
    import _root_.org.allbinary.game.ag.ai.ScrollOverAtHalfAI.*

    //Constructor
    {
        val ownerLayerInterface : AllBinaryLayer = param_ownerLayerInterface
        val gameInput : GameInput = param_gameInput
    }

    override def processAI(allBinaryLayerManager : AllBinaryLayerManager) : Unit = {
        var ownerLayerInterface : AllBinaryLayer = this.getOwnerLayerInterface()
        var x : Int = ownerLayerInterface.getXP()
        var y : Int = ownerLayerInterface.getYP()
        var halfWidth : Int = ownerLayerInterface.getHalfWidth()
        var halfHeight : Int = ownerLayerInterface.getHalfHeight()
        var displayInfo : DisplayInfoSingleton = DisplayInfoSingleton.getInstance()
        if (x > (displayInfo.getLastWidth() - halfWidth)) {
            ownerLayerInterface.setPosition(halfWidth + 1, y, ownerLayerInterface.getZP())
        }
        if (y > (displayInfo.getLastHeight() - halfHeight)) {
            ownerLayerInterface.setPosition(x, halfHeight + 1, ownerLayerInterface.getZP())
        }
        if (x < -halfWidth) {
            ownerLayerInterface.setPosition(displayInfo.getLastWidth() - halfWidth, y, ownerLayerInterface.getZP())
        }
        if (y < -halfHeight) {
            ownerLayerInterface.setPosition(x, displayInfo.getLastHeight() - halfHeight, ownerLayerInterface.getZP())
        }
    }

}

object ScrollOverAtHalfAI {
    export BasicAI.{*}
}


