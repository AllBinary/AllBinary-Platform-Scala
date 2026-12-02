/*  * AllBinary Open License Version 1  * Copyright (c) 2022 AllBinary  *   * By agreeing to this license you and any business entity you represent are  * legally bound to the AllBinary Open License Version 1 legal agreement.  *   * You may obtain the AllBinary Open License Version 1 legal agreement from  * AllBinary or the root directory of AllBinary's AllBinary Platform repository.  *   * Created By: Travis Berthelot  *   */
/* Generated Code Do Not Modify */
package org.allbinary.animation


/**  *  * @author User  */
class IndexedAnimationBehavior(param_loopTotal : Int, param_frameDelayTime : Long) extends AnimationBehavior {
    import _root_.org.allbinary.animation.IndexedAnimationBehavior.*

    var frameDelayTime : Long = scala.compiletime.uninitialized

    var loopTotal : Int = scala.compiletime.uninitialized

    var elapsedTime : Long = scala.compiletime.uninitialized

    var loopIndex : Int = scala.compiletime.uninitialized

    //Constructor
    {
        val loopTotal : Int = param_loopTotal
        val frameDelayTime : Long = param_frameDelayTime
        this.loopTotal = loopTotal
        this.frameDelayTime = frameDelayTime
    }

    override def reset() : Unit = {
        this.loopIndex = 0
    }

}

object IndexedAnimationBehavior {
    export AnimationBehavior.{*}
}


