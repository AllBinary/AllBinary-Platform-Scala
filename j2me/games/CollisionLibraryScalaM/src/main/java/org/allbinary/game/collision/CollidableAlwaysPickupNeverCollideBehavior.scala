/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.game.collision

import _root_.org.allbinary.layer.AllBinaryLayer

class CollidableAlwaysPickupNeverCollideBehavior() extends CollidableNeverCollideBehavior(true) {

    /*     public CollidableAlwaysPickupNeverCollideBehavior(CollidableCompositeLayer ownerLayer, boolean collidable)     {         super(ownerLayer, collidable);     }     */
    override def getCollisionTypeWith(layerInterface : AllBinaryLayer) : CollisionType = {
        return CollisionTypeFactory.getInstance().PICKUP
    }

}

object CollidableAlwaysPickupNeverCollideBehavior {
}


