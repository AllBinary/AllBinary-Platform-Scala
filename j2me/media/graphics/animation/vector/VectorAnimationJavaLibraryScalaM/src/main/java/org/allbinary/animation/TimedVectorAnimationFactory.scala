/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.animation

import _root_.org.allbinary.graphics.color.BasicColor

/**  *  * @author user  */
class TimedVectorAnimationFactory extends VectorAnimationFactoryInterface {

    override def getInstance(points : Array[Array[Array[Int]]], basicColor : BasicColor) : VectorAnimation = {
        return new TimedVectorAnimation(points, basicColor, AnimationBehavior.getInstance())
    }

}

object TimedVectorAnimationFactory {
}


