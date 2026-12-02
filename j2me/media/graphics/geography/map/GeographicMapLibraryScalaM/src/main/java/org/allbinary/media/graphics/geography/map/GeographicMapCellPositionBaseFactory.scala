/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.media.graphics.geography.map


class GeographicMapCellPositionBaseFactory {

    //For the Non Caching version - Turning off caching here requires turning of caching of paths as well
    def getInstance(geographicMapInterface : BasicGeographicMap) : BasicGeographicMapCellPositionFactory = {
        return new BasicGeographicMapCellPositionFactory(geographicMapInterface)
    }

}

object GeographicMapCellPositionBaseFactory {
}


