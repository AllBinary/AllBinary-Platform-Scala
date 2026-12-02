/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.media.graphics.geography.map.racetrack

import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.game.layer.AllBinaryTiledLayer
import _root_.org.allbinary.logic.NullUtil
import _root_.org.allbinary.logic.string.StringMaker
import _root_.org.allbinary.media.graphics.geography.map.BasicGeographicMap
import _root_.org.allbinary.media.graphics.geography.map.GeographicMapCellPosition
import _root_.org.allbinary.media.graphics.geography.map.GeographicMapCellTypeFactory
import _root_.org.allbinary.media.graphics.geography.pathfinding.PathFindingInfo
import _root_.org.allbinary.media.graphics.geography.pathfinding.PathFindingNode
import _root_.org.allbinary.media.graphics.geography.map.GeographicMapCellPositionFactoryInitVisitorInterface
import _root_.org.allbinary.string.CommonSeps

/**  *  * @author user  */
class BasePathFindingInfoFactory {

    val logUtil : LogUtil = LogUtil.getInstance()

    def init(geographicMapInterface : BasicGeographicMap, pathFindingInfo : PathFindingInfo, mapArray : Array[Array[Int]]) : Unit = {
        //this.logUtil.putF("Map Info: \n").append(ArrayUtil.toString(mapArray), this, this.commonStrings.INIT);
        class RaceTrackGeographicMapCellPositionFactoryInitVisitor(param_pathFindingInfoFactory : BasePathFindingInfoFactory, param_geographicMapInterface : BasicGeographicMap, param_pathFindingInfo : PathFindingInfo, param_mapArray : Array[Array[Int]]) extends GeographicMapCellPositionFactoryInitVisitorInterface {

            private[BasePathFindingInfoFactory] var startLineId : Int = scala.compiletime.uninitialized

            private[BasePathFindingInfoFactory] var finishLineId : Int = scala.compiletime.uninitialized

            private[BasePathFindingInfoFactory] var pathFindingInfoFactory : BasePathFindingInfoFactory = scala.compiletime.uninitialized

            private[BasePathFindingInfoFactory] var geographicMapInterface : BasicGeographicMap = scala.compiletime.uninitialized

            private[BasePathFindingInfoFactory] var pathFindingInfo : PathFindingInfo = scala.compiletime.uninitialized

            private[BasePathFindingInfoFactory] var mapArray : Array[Array[Int]] = scala.compiletime.uninitialized

            //Constructor
            {
                val pathFindingInfoFactory : BasePathFindingInfoFactory = param_pathFindingInfoFactory
                val geographicMapInterface : BasicGeographicMap = param_geographicMapInterface
                val pathFindingInfo : PathFindingInfo = param_pathFindingInfo
                val mapArray : Array[Array[Int]] = param_mapArray
                this.pathFindingInfoFactory = pathFindingInfoFactory
                this.geographicMapInterface = geographicMapInterface
                this.pathFindingInfo = pathFindingInfo
                this.mapArray = mapArray
                val raceTrackGeographicMapCellTypeFactory : GeographicMapCellTypeFactory = geographicMapInterface.getGeographicMapCellTypeFactory()
                this.startLineId = raceTrackGeographicMapCellTypeFactory.getStartType()
                this.finishLineId = raceTrackGeographicMapCellTypeFactory.getEndType()
            }

            override def visit(tiledLayer : AllBinaryTiledLayer, cellPosition : GeographicMapCellPosition) : Unit = {
                val row : Int = cellPosition.getRow()
                val column : Int = cellPosition.getColumn()
                try {
                    //this.cellTypeIdToGeographicMapCellType[allBinaryTiledLayer.getCell(col, row)];
                    val cellTypeId : Int = this.mapArray(row)(column)
                    val geographicCellType : Int = this.geographicMapInterface.getCellTypeFromMapCellTypeInt(cellTypeId)
                    if (geographicCellType == this.startLineId) {
                        this.pathFindingInfoFactory.addStartPathFindingNode(this.pathFindingInfo, cellPosition)
                    }
                    if (geographicCellType == this.finishLineId) {
                        if (geographicCellType == this.startLineId) {
                            this.pathFindingInfoFactory.addEndPathFindingNode(this.pathFindingInfo, this.geographicMapInterface.getGeographicMapCellPositionFactoryInterface().getInstance(this.geographicMapInterface, cellPosition.getColumn(), cellPosition.getRow(), tiledLayer.getColumns(), tiledLayer.getRows(), tiledLayer.getCellWidth(), tiledLayer.getCellHeight()))
                        } else {
                            this.pathFindingInfoFactory.addEndPathFindingNode(this.pathFindingInfo, cellPosition)
                        }
                    }
                    val raceTrackGeographicMapCellTypeFactory : GeographicMapCellTypeFactory = this.geographicMapInterface.getGeographicMapCellTypeFactory()
                    val geographicMapCellTypeFactory : GeographicMapCellTypeFactory = GeographicMapCellTypeFactory.getInstance()
                    // PathFinder/PathFactory results
                    if (raceTrackGeographicMapCellTypeFactory.isPath(geographicMapCellTypeFactory.get(geographicCellType))) {
                        RaceTrackRoadsGeographicMapCellHistoryFactory.getInstance().track(cellPosition)
                    } else {
                    }
                } catch {
                    case e : Exception => {
                        val commonSeps : CommonSeps = CommonSeps.getInstance()
                        this.pathFindingInfoFactory.logUtil.put(new StringMaker().append(commonSeps.BRACKET_OPEN).appendint(row).append(commonSeps.BRACKET_CLOSE).append(commonSeps.BRACKET_OPEN).appendint(column).append("] in [").appendint(this.mapArray.length).append(commonSeps.BRACKET_CLOSE).append(commonSeps.BRACKET_OPEN).appendint(this.mapArray(0).length).append(commonSeps.BRACKET_CLOSE).toString(), this, "visit", e)
                        throw e
                    }
                }
            }

        }

        geographicMapInterface.getGeographicMapCellPositionFactory().visit(new RaceTrackGeographicMapCellPositionFactoryInitVisitor(this, geographicMapInterface, pathFindingInfo, mapArray))
    }

    private def addStartPathFindingNode(pathFindingInfo : PathFindingInfo, startGeographicMapCellPosition : GeographicMapCellPosition) : Unit = {
        //startPathFindingNodeCostInfo.setTotalCost();
        pathFindingInfo.addStartPathFindingNode(new PathFindingNode(NullUtil.getInstance().NULL_OBJECT, startGeographicMapCellPosition))
    }

    private def addEndPathFindingNode(pathFindingInfo : PathFindingInfo, endGeographicMapCellPosition : GeographicMapCellPosition) : Unit = {
        //endPathFindingNodeCostInfo.setTotalCost();
        pathFindingInfo.addEndPathFindingNode(new PathFindingNode(NullUtil.getInstance().NULL_OBJECT, endGeographicMapCellPosition))
    }

    def getInstancePathFindingInfo(geographicMapInterface : BasicGeographicMap, graphArray : Array[Array[Int]]) : PathFindingInfo = {
        throw new RuntimeException()
    }

}

object BasePathFindingInfoFactory {
}


