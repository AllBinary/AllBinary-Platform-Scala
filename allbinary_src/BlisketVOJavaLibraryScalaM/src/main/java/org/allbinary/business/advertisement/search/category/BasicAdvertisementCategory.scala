/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.business.advertisement.search.category


class BasicAdvertisementCategory(param_categoryId : String) extends AdvertisementCategoryInterface {

    private var categoryId : String = scala.compiletime.uninitialized

    //Constructor
    {
        val categoryId : String = param_categoryId
        this.categoryId = categoryId
    }

    override def toString() : String = {
        return this.categoryId
    }

}

object BasicAdvertisementCategory {
}


