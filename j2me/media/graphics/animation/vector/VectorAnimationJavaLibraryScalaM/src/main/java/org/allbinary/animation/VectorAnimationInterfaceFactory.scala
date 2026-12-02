/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *   */
/* Generated Code Do Not Modify */
package org.allbinary.animation

import _root_.org.allbinary.graphics.color.BasicColor
import _root_.org.allbinary.graphics.color.BasicColorFactory
import _root_.org.allbinary.media.ScaleProperties

class VectorAnimationInterfaceFactory(param_currentPoints : Array[Array[Array[Int]]], param_basicColor : BasicColor, param_animationBehaviorFactory : AnimationBehaviorFactory) extends AnimationInterfaceFactoryInterface {

    private var currentPoints : Array[Array[Array[Int]]] = scala.compiletime.uninitialized

    private var basicColor : BasicColor = BasicColorFactory.getInstance().WHITE

    var animationBehaviorFactory : AnimationBehaviorFactory = scala.compiletime.uninitialized

    //Constructor
    {
        val currentPoints : Array[Array[Array[Int]]] = param_currentPoints
        val basicColor : BasicColor = param_basicColor
        val animationBehaviorFactory : AnimationBehaviorFactory = param_animationBehaviorFactory
        this.currentPoints = currentPoints
        this.setBasicColorP(basicColor)
        this.animationBehaviorFactory = animationBehaviorFactory
    }

    override def getInstance(instanceId : Int) : Animation = {
        return new VectorAnimation(this.currentPoints, this.getBasicColorP(), this.animationBehaviorFactory.getOrCreateInstance())
    }

    def setBasicColorP(basicColor : BasicColor) : Unit = {
        this.basicColor = basicColor
    }

    def getBasicColorP() : BasicColor = {
        return this.basicColor
    }

    override def setInitialScale(scaleProperties : ScaleProperties) : Unit = {
    }

}

object VectorAnimationInterfaceFactory {
}


