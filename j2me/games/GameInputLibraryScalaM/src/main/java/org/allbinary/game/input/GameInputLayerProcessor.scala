/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.game.input

import _root_.org.allbinary.layer.AllBinaryLayer
import _root_.org.allbinary.layer.AllBinaryLayerManager
import _root_.org.allbinary.layer.LayerProcessor

class GameInputLayerProcessor() extends LayerProcessor(new GameInputLayerManager()) {

    override def processAt(allBinaryLayerManager : AllBinaryLayerManager, layerInterface : AllBinaryLayer, index : Int) : Unit = {
        val gameInputInterface : GameInputInterface = layerInterface.asInstanceOf[GameInputInterface]
        gameInputInterface.processInput(allBinaryLayerManager)
    }

    override def isProcessorLayer(layerInterface : AllBinaryLayer) : Boolean = {
        if (layerInterface.implmentsGameInputInterface()) {
            return true
        } else {
            return false
        }
        throw new IllegalStateException()
    }

}

object GameInputLayerProcessor {
}


