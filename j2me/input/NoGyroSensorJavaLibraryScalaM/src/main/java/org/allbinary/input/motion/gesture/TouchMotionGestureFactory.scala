/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.motion.gesture

import _root_.org.allbinary.game.input.InputFactory
import _root_.org.allbinary.logic.NullUtil

class TouchMotionGestureFactory private() {
    import _root_.org.allbinary.input.motion.gesture.TouchMotionGestureFactory.{*}

    var LEFT : MotionGestureInput = scala.compiletime.uninitialized

    var RIGHT : MotionGestureInput = scala.compiletime.uninitialized

    var UP : MotionGestureInput = scala.compiletime.uninitialized

    var DOWN : MotionGestureInput = scala.compiletime.uninitialized

    var PRESSED : MotionGestureInput = scala.compiletime.uninitialized

    var RELEASED : MotionGestureInput = scala.compiletime.uninitialized

    var DIAGONAL_DOWN_RIGHT : MotionGestureInput = scala.compiletime.uninitialized

    var DIAGONAL_DOWN_LEFT : MotionGestureInput = scala.compiletime.uninitialized

    var DIAGONAL_UP_RIGHT : MotionGestureInput = scala.compiletime.uninitialized

    var DIAGONAL_UP_LEFT : MotionGestureInput = scala.compiletime.uninitialized

    var SCROLL_UP : MotionGestureInput = scala.compiletime.uninitialized

    var SCROLL_DOWN : MotionGestureInput = scala.compiletime.uninitialized

    //public final MotionGestureInput TOUCH = new MotionGestureInput(Input.MAX - 12, "Touch");
    var NO_MOTION : MotionGestureInput = scala.compiletime.uninitialized

    var LAST_MOTION : MotionGestureInput = scala.compiletime.uninitialized

    //Constructor
    {
        var MAX : Int = InputFactory.getInstance().MAX
        this.LEFT = new MotionGestureInput(MAX - 3, "Left Touch")
        this.RIGHT = new MotionGestureInput(MAX - 4, "Right Touch")
        this.UP = new MotionGestureInput(MAX - 5, "Up Touch")
        this.DOWN = new MotionGestureInput(MAX - 6, "Down Touch")
        this.PRESSED = new MotionGestureInput(MAX - 7, "Screen Press")
        this.RELEASED = new MotionGestureInput(MAX - 8, "Released")
        this.DIAGONAL_DOWN_RIGHT = new MotionGestureInput(MAX - 9, "Diagonal Dn R")
        this.DIAGONAL_DOWN_LEFT = new MotionGestureInput(MAX - 10, "Diagonal Dn L")
        this.DIAGONAL_UP_RIGHT = new MotionGestureInput(MAX - 11, "Diagonal Up R")
        this.DIAGONAL_UP_LEFT = new MotionGestureInput(MAX - 12, "Diagonal Up L")
        this.SCROLL_UP = new MotionGestureInput(MAX - 13, "Scroll Up")
        this.SCROLL_DOWN = new MotionGestureInput(MAX - 14, "Scroll Down")
        //TOUCH = new MotionGestureInput(MAX - 12, "Touch");
        this.NO_MOTION = new MotionGestureInput(MAX - 2, "No Motion")
        this.LAST_MOTION = new MotionGestureInput(MAX - 19, "Last Motion")
    }

}

object TouchMotionGestureFactory {
    private var instance : Object = NullUtil.getInstance().NULL_OBJECT

    def getInstance() : TouchMotionGestureFactory = {
        if (TouchMotionGestureFactory.instance eq NullUtil.getInstance().NULL_OBJECT) {
            TouchMotionGestureFactory.instance = new TouchMotionGestureFactory()
        }
        return TouchMotionGestureFactory.instance.asInstanceOf[TouchMotionGestureFactory]
    }

}


