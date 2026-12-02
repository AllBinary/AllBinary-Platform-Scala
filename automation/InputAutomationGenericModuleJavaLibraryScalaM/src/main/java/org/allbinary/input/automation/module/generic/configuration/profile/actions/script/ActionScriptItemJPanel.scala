/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.module.generic.configuration.profile.actions.script

import _root_.java.awt.Dimension
import _root_.java.awt.GridLayout
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JPanel
import _root_.javax.swing.LayoutStyle

/**  *  * @author  USER  */
class ActionScriptItemJPanel() extends JPanel {

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var childActionScriptConditionJPanel : JPanel = scala.compiletime.uninitialized

    private var newActionScriptConditionJPanel : JPanel = scala.compiletime.uninitialized

    private var newActionScriptInputJPanel : JPanel = scala.compiletime.uninitialized

    private var removeJPanel : JPanel = scala.compiletime.uninitialized

    private var scriptItemJPanel : JPanel = scala.compiletime.uninitialized

    /** Creates new form ActionScriptItemJPanel */
    //Constructor
    {
        this.initComponents()
    }

    def getNewActionScriptInputJPanel() : JPanel = {
        return this.newActionScriptInputJPanel
    }

    def setNewActionScriptInputJPanel(newActionScriptInputJPanel : JPanel) : Unit = {
        this.newActionScriptInputJPanel = newActionScriptInputJPanel
    }

    def getRemoveJPanel() : JPanel = {
        return this.removeJPanel
    }

    def setRemoveJPanel(removeJPanel : JPanel) : Unit = {
        this.removeJPanel = removeJPanel
    }

    def getScriptItemJPanel() : JPanel = {
        return this.scriptItemJPanel
    }

    def setScriptItemJPanel(scriptItemJPanel : JPanel) : Unit = {
        this.scriptItemJPanel = scriptItemJPanel
    }

    def getNewActionScriptConditionJPanel() : JPanel = {
        return this.newActionScriptConditionJPanel
    }

    def setNewActionScriptConditionJPanel(newActionScriptConditionJPanel : JPanel) : Unit = {
        this.newActionScriptConditionJPanel = newActionScriptConditionJPanel
    }

    def getChildActionScriptConditionJPanel() : JPanel = {
        return this.childActionScriptConditionJPanel
    }

    def setChildActionScriptConditionJPanel(childActionScriptConditionJPanel : JPanel) : Unit = {
        this.childActionScriptConditionJPanel = childActionScriptConditionJPanel
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.newActionScriptInputJPanel = new JPanel()
        this.childActionScriptConditionJPanel = new JPanel()
        this.newActionScriptConditionJPanel = new JPanel()
        this.scriptItemJPanel = new JPanel()
        this.removeJPanel = new JPanel()
        this.newActionScriptInputJPanel.setLayout(new GridLayout(1, 0))
        var childActionScriptConditionJPanelLayout : GroupLayout = new GroupLayout(this.childActionScriptConditionJPanel)
        this.childActionScriptConditionJPanel.setLayout(childActionScriptConditionJPanelLayout)
        childActionScriptConditionJPanelLayout.setHorizontalGroup(childActionScriptConditionJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 229, _root_.java.lang.Short.MAX_VALUE))
        childActionScriptConditionJPanelLayout.setVerticalGroup(childActionScriptConditionJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 8, _root_.java.lang.Short.MAX_VALUE))
        this.newActionScriptConditionJPanel.setLayout(new GridLayout(1, 0))
        this.scriptItemJPanel.setLayout(new GridLayout(1, 1))
        this.removeJPanel.setLayout(new GridLayout(1, 1))
        this.removeJPanel.setMinimumSize(new Dimension(30, 20))
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(scriptItemJPanel, GroupLayout.PREFERRED_SIZE, 167, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(removeJPanel, GroupLayout.DEFAULT_SIZE, 56, _root_.java.lang.Short.MAX_VALUE)).addComponent(newActionScriptInputJPanel, GroupLayout.DEFAULT_SIZE, 229, _root_.java.lang.Short.MAX_VALUE).addComponent(newActionScriptConditionJPanel, GroupLayout.DEFAULT_SIZE, 229, _root_.java.lang.Short.MAX_VALUE).addComponent(childActionScriptConditionJPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(scriptItemJPanel, GroupLayout.DEFAULT_SIZE, 31, _root_.java.lang.Short.MAX_VALUE).addComponent(removeJPanel, GroupLayout.Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 31, _root_.java.lang.Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(childActionScriptConditionJPanel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(newActionScriptConditionJPanel, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(newActionScriptInputJPanel, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)))
    }

}

object ActionScriptItemJPanel {
}


