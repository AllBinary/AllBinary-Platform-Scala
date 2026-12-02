/*  * AllBinary Open License Version 1  * Copyright (c) 2026 AllBinary  *   * By agreeing to this license you and any business entity you represent are  * legally bound to the AllBinary Open License Version 1 legal agreement.  *   * You may obtain the AllBinary Open License Version 1 legal agreement from  * AllBinary or the root directory of AllBinary's AllBinary Platform repository.  *   * Created By: Travis Berthelot  *   */
/* Generated Code Do Not Modify */
package org.allbinary.util

import _root_.java.util.HashMap
import _root_.java.util.Map
import _root_.java.util.Set
import _root_.jsinterop.annotations.JsType

/**  *  * @author User  */
@JsType
class ABHashMap[K, V] extends HashMap[K, V] {

    override def size() : Int = {
        return super.size()
    }

    override def isEmpty() : Boolean = {
        return super.isEmpty()
    }

    override def get(key : Object) : V = {
        return super.get(key)
    }

    override def containsKey(key : Object) : Boolean = {
        return super.containsKey(key)
    }

    override def put(key : K, value : V) : V = {
        return super.put(key, value)
    }

    override def putAll(map : Map[? <: K, ? <: V]) : Unit = {
        super.putAll(map)
    }

    override def remove(key : Object) : V = {
        return super.remove(key)
    }

    override def clear() : Unit = {
        super.clear()
    }

    override def containsValue(value : Object) : Boolean = {
        return super.containsValue(value)
    }

    override def keySet() : Set[K] = {
        return super.keySet()
    }

    override def entrySet() : Set[Map.Entry[K, V]] = {
        return super.entrySet()
    }

    override def getOrDefault(key : Object, defaultValue : V) : V = {
        return super.getOrDefault(key, defaultValue)
    }

    override def putIfAbsent(key : K, value : V) : V = {
        return super.putIfAbsent(key, value)
    }

    override def clone() : Object = {
        return super.clone()
    }

}

object ABHashMap {
}


