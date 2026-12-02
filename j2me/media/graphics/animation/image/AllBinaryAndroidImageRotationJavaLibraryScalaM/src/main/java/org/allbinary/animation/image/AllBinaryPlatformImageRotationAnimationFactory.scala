/*  * AllBinary Open License Version 1  * Copyright (c) 2025 AllBinary  *   * By agreeing to this license you and any business entity you represent are  * legally bound to the AllBinary Open License Version 1 legal agreement.  *   * You may obtain the AllBinary Open License Version 1 legal agreement from  * AllBinary or the root directory of AllBinary's AllBinary Platform repository.  *   * Created By: Travis Berthelot  *   */
/* Generated Code Do Not Modify */
package org.allbinary.animation.image

import _root_.javax.microedition.lcdui.Image
import _root_.org.allbinary.animation.AnimationBehaviorFactory

/**  *  * @author User  */
class AllBinaryPlatformImageRotationAnimationFactory(param_image : Image, param_width : Int, param_height : Int, param_angleIncrement : Short, param_animationBehaviorFactory : AnimationBehaviorFactory, param_resizeCanvasForRotation : Boolean) extends AllBinaryAndroidImageRotationAnimationFactory(param_image, param_width, param_height, param_angleIncrement, param_animationBehaviorFactory, param_resizeCanvasForRotation) {
    import _root_.org.allbinary.animation.image.AllBinaryPlatformImageRotationAnimationFactory.*

    //Constructor
    {
        val image : Image = param_image
        val width : Int = param_width
        val height : Int = param_height
        val angleIncrement : Short = param_angleIncrement
        val animationBehaviorFactory : AnimationBehaviorFactory = param_animationBehaviorFactory
        val resizeCanvasForRotation : Boolean = param_resizeCanvasForRotation
    }

}

object AllBinaryPlatformImageRotationAnimationFactory {
    export AllBinaryAndroidImageRotationAnimationFactory.{*}
}


