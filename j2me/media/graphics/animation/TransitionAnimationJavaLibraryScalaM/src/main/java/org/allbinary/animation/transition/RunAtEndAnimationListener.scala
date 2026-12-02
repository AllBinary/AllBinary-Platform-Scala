/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.animation.transition


class RunAtEndAnimationListener(param_runnable : Runnable) extends AnimationListenerInterface {

    var runnable : Runnable = scala.compiletime.uninitialized

    //Constructor
    {
        val runnable : Runnable = param_runnable
        this.runnable = runnable
    }

    override def onPlatformAnimationStart() : Unit = {
    }

    override def onPlatformAnimationEnd() : Unit = {
    }

    override def onPlatformAnimationRepeat() : Unit = {
    }

}

object RunAtEndAnimationListener {
}


