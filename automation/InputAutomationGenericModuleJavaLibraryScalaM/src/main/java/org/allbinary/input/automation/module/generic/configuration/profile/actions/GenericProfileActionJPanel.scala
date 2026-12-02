/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.module.generic.configuration.profile.actions

import _root_.org.allbinary.input.automation.actions.script.JTreeInterfaceFactory
import _root_.org.allbinary.input.automation.actions.script.condition.AlwaysActionScriptCondition
import _root_.org.allbinary.input.automation.actions.script.condition.ColorAtActionScriptCondition
import _root_.org.allbinary.input.automation.actions.script.condition.ProfileActionScriptConditionInterface
import _root_.org.allbinary.input.automation.actions.script.condition.TimeIntervalActionScriptCondition
import _root_.org.allbinary.input.automation.module.generic.configuration.profile.actions.script.GenericProfileActionScriptJPanel
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.java.awt.Dimension
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JLabel
import _root_.javax.swing.JPanel
import _root_.javax.swing.JScrollPane
import _root_.javax.swing.LayoutStyle

/**  *  * @author  USER  */
class GenericProfileActionJPanel() extends JPanel {

    val logUtil : LogUtil = LogUtil.getInstance()

    private var genericProfileAction : GenericProfileAction = scala.compiletime.uninitialized

    private var genericProfileActionScriptJPanel : GenericProfileActionScriptJPanel = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var blankProfileActionScriptJPanel : JPanel = scala.compiletime.uninitialized

    private var genericProfileActionScriptJScrollPane : JScrollPane = scala.compiletime.uninitialized

    private var ifJLabel : JLabel = scala.compiletime.uninitialized

    private var newAlwaysJButton : JButton = scala.compiletime.uninitialized

    private var newColorAtJButton : JButton = scala.compiletime.uninitialized

    private var newTimeIntervalJButton : JButton = scala.compiletime.uninitialized

    /** Creates new form GenericProfileActionJPanel */
    //Constructor
    {
        this.initComponents()
    }

    def updateProfileActionUI() : Unit = {
        this.blankProfileActionScriptJPanel.removeAll()
        val genericProfileActionScriptJPanel : GenericProfileActionScriptJPanel = new GenericProfileActionScriptJPanel()
        JTreeInterfaceFactory.getInstance().set(genericProfileActionScriptJPanel)
        this.setGenericProfileActionScriptJPanel(genericProfileActionScriptJPanel)
        this.getGenericProfileActionScriptJPanel().setGenericProfileActionScript(this.getGenericProfileAction().getGenericProfileActionScript())
        this.getGenericProfileActionScriptJPanel().updateJTree()
        var layout : GroupLayout = this.blankProfileActionScriptJPanel.getLayout().asInstanceOf[GroupLayout]
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 395, _root_.java.lang.Short.MAX_VALUE).addComponent(this.getGenericProfileActionScriptJPanel(), GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 256, _root_.java.lang.Short.MAX_VALUE).addComponent(this.getGenericProfileActionScriptJPanel(), GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        this.logUtil.putF("Updated UI", this, "updateUI")
    }

    def getGenericProfileAction() : GenericProfileAction = {
        return this.genericProfileAction
    }

    def setGenericProfileAction(genericProfileAction : GenericProfileAction) : Unit = {
        this.genericProfileAction = genericProfileAction
    }

    def getGenericProfileActionScriptJPanel() : GenericProfileActionScriptJPanel = {
        return this.genericProfileActionScriptJPanel
    }

    def setGenericProfileActionScriptJPanel(genericProfileActionScriptJPanel : GenericProfileActionScriptJPanel) : Unit = {
        this.genericProfileActionScriptJPanel = genericProfileActionScriptJPanel
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.genericProfileActionScriptJScrollPane = new JScrollPane()
        this.blankProfileActionScriptJPanel = new JPanel()
        this.ifJLabel = new JLabel()
        this.newColorAtJButton = new JButton()
        this.newTimeIntervalJButton = new JButton()
        this.newAlwaysJButton = new JButton()
        setMinimumSize(new Dimension(440, 275))
        setPreferredSize(new Dimension(440, 275))
        this.genericProfileActionScriptJScrollPane.setPreferredSize(new Dimension(474, 270))
        this.blankProfileActionScriptJPanel.setMinimumSize(new Dimension(400, 200))
        var blankProfileActionScriptJPanelLayout : GroupLayout = new GroupLayout(this.blankProfileActionScriptJPanel)
        this.blankProfileActionScriptJPanel.setLayout(blankProfileActionScriptJPanelLayout)
        blankProfileActionScriptJPanelLayout.setHorizontalGroup(blankProfileActionScriptJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 9996, _root_.java.lang.Short.MAX_VALUE))
        blankProfileActionScriptJPanelLayout.setVerticalGroup(blankProfileActionScriptJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 9967, _root_.java.lang.Short.MAX_VALUE))
        this.genericProfileActionScriptJScrollPane.setViewportView(this.blankProfileActionScriptJPanel)
        this.ifJLabel.setText("Conditions:")
        this.newColorAtJButton.setText("Color Range At")
        this.newColorAtJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    newColorAtJButtonActionPerformed(evt)
                }

            })
        this.newTimeIntervalJButton.setText("Time Interval")
        this.newTimeIntervalJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    newTimeIntervalJButtonActionPerformed(evt)
                }

            })
        this.newAlwaysJButton.setText("Always On/Off")
        this.newAlwaysJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    newAlwaysJButtonActionPerformed(evt)
                }

            })
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(ifJLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(newColorAtJButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(newTimeIntervalJButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(newAlwaysJButton).addContainerGap(61, _root_.java.lang.Short.MAX_VALUE)).addComponent(genericProfileActionScriptJScrollPane, GroupLayout.DEFAULT_SIZE, 440, _root_.java.lang.Short.MAX_VALUE))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(ifJLabel, GroupLayout.PREFERRED_SIZE, 14, GroupLayout.PREFERRED_SIZE).addComponent(newColorAtJButton).addComponent(newTimeIntervalJButton).addComponent(newAlwaysJButton)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(genericProfileActionScriptJScrollPane, GroupLayout.DEFAULT_SIZE, 246, _root_.java.lang.Short.MAX_VALUE)))
    }

    // </editor-fold>//GEN-END:initComponents
    private def newTimeIntervalJButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_newTimeIntervalJButtonActionPerformed
        this.logUtil.putF("New Time Interval Action Condition", this, "newTimeIntervalJButtonActionPerformed")
        this.getGenericProfileAction().getGenericProfileActionScript().addCondition((new TimeIntervalActionScriptCondition()).asInstanceOf[ProfileActionScriptConditionInterface])
        this.updateProfileActionUI()
    }

    //GEN-LAST:event_newTimeIntervalJButtonActionPerformed
    private def newAlwaysJButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_newAlwaysJButtonActionPerformed
        this.logUtil.putF("New EveryTime Action Condition", this, "newEveryTimeJButtonActionPerformed")
        this.getGenericProfileAction().getGenericProfileActionScript().addCondition((new AlwaysActionScriptCondition()).asInstanceOf[ProfileActionScriptConditionInterface])
        this.updateProfileActionUI()
    }

    //GEN-LAST:event_newAlwaysJButtonActionPerformed
    private def newColorAtJButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_newColorAtJButtonActionPerformed
        this.logUtil.putF("New Color At Action Condition", this, "newColorAtJButtonActionPerformed")
        this.getGenericProfileAction().getGenericProfileActionScript().addCondition((new ColorAtActionScriptCondition()).asInstanceOf[ProfileActionScriptConditionInterface])
        this.updateProfileActionUI()
    }

}

object GenericProfileActionJPanel {
}


