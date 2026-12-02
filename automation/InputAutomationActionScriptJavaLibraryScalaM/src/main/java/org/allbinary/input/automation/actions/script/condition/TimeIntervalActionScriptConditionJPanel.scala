/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.actions.script.condition

import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.Dimension
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JDialog
import _root_.javax.swing.JLabel
import _root_.javax.swing.JPanel
import _root_.javax.swing.JTextField
import _root_.javax.swing.LayoutStyle

/**  *  * @author  USER  */
class TimeIntervalActionScriptConditionJPanel(param_timeIntervalActionScriptConditionInterface : TimeIntervalActionScriptConditionInterface) extends JPanel {

    val logUtil : LogUtil = LogUtil.getInstance()

    val commonStrings : CommonStrings = CommonStrings.getInstance()

    private var timeIntervalActionScriptConditionInterface : TimeIntervalActionScriptConditionInterface = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    private var jLabel2 : JLabel = scala.compiletime.uninitialized

    private var okJButton : JButton = scala.compiletime.uninitialized

    private var timeIntervalActionJButton : JButton = scala.compiletime.uninitialized

    private var timeIntervalActionJDialog : JDialog = scala.compiletime.uninitialized

    private var timeIntervalJTextField : JTextField = scala.compiletime.uninitialized

    private var titleJLabel : JLabel = scala.compiletime.uninitialized

    /** Creates new form ColorAtActionJPanel */
    //Constructor
    {
        val timeIntervalActionScriptConditionInterface : TimeIntervalActionScriptConditionInterface = param_timeIntervalActionScriptConditionInterface
        this.logUtil.putF(this.commonStrings.START, this, this.commonStrings.CONSTRUCTOR)
        this.initComponents()
        this.timeIntervalActionScriptConditionInterface = timeIntervalActionScriptConditionInterface
        this.set()
    }

    private def set() : Unit = {
        this.getTimeIntervalJTextField().setText(Integer.toString(this.timeIntervalActionScriptConditionInterface.getTimeDelayHelper().delay))
        this.timeIntervalActionScriptConditionInterface.log()
    }

    private def update() : Unit = {
        this.timeIntervalActionScriptConditionInterface.getTimeDelayHelper().delay = Integer.valueOf(this.getTimeIntervalJTextField().getText())
        this.timeIntervalActionScriptConditionInterface.log()
    }

    def getTimeIntervalJTextField() : JTextField = {
        return this.timeIntervalJTextField
    }

    def setTimeIntervalJTextField(timeIntervalJTextField : JTextField) : Unit = {
        this.timeIntervalJTextField = timeIntervalJTextField
    }

    def getTimeIntervalActionJDialog() : JDialog = {
        return this.timeIntervalActionJDialog
    }

    def setTimeIntervalActionJDialog(timeIntervalActionJDialog : JDialog) : Unit = {
        this.timeIntervalActionJDialog = timeIntervalActionJDialog
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.timeIntervalActionJDialog = new JDialog()
        this.titleJLabel = new JLabel()
        this.okJButton = new JButton()
        this.jLabel2 = new JLabel()
        this.timeIntervalJTextField = new JTextField()
        this.timeIntervalActionJButton = new JButton()
        this.jLabel1 = new JLabel()
        this.timeIntervalActionJDialog.setMinimumSize(new Dimension(250, 150))
        this.titleJLabel.setText("Time Interval Condition Options")
        this.okJButton.setText("OK")
        this.okJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    okJButtonActionPerformed(evt)
                }

            })
        this.jLabel2.setText("Time (ms):")
        var timeIntervalActionJDialogLayout : GroupLayout = new GroupLayout(this.timeIntervalActionJDialog.getContentPane())
        this.timeIntervalActionJDialog.getContentPane().setLayout(timeIntervalActionJDialogLayout)
        timeIntervalActionJDialogLayout.setHorizontalGroup(timeIntervalActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(timeIntervalActionJDialogLayout.createSequentialGroup().addGroup(timeIntervalActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(GroupLayout.Alignment.LEADING, timeIntervalActionJDialogLayout.createSequentialGroup().addGap(82, 82, 82).addComponent(okJButton)).addGroup(GroupLayout.Alignment.LEADING, timeIntervalActionJDialogLayout.createSequentialGroup().addGap(32, 32, 32).addGroup(timeIntervalActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(timeIntervalActionJDialogLayout.createSequentialGroup().addComponent(jLabel2).addGap(16, 16, 16).addComponent(timeIntervalJTextField, GroupLayout.DEFAULT_SIZE, 85, _root_.java.lang.Short.MAX_VALUE)).addComponent(titleJLabel)))).addContainerGap(36, _root_.java.lang.Short.MAX_VALUE)))
        timeIntervalActionJDialogLayout.setVerticalGroup(timeIntervalActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(timeIntervalActionJDialogLayout.createSequentialGroup().addContainerGap().addComponent(titleJLabel).addGap(20, 20, 20).addGroup(timeIntervalActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel2).addComponent(timeIntervalJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(15, 15, 15).addComponent(okJButton).addContainerGap()))
        setMinimumSize(new Dimension(100, 0))
        this.timeIntervalActionJButton.setText("Edit")
        this.timeIntervalActionJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    timeIntervalActionJButtonActionPerformed(evt)
                }

            })
        this.jLabel1.setText("Time Interval:")
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(jLabel1).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).addComponent(timeIntervalActionJButton)))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(timeIntervalActionJButton)))
    }

    // </editor-fold>//GEN-END:initComponents
    private def okJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.update()
        this.getTimeIntervalActionJDialog().setVisible(false)
    }

    //GEN-LAST:event_okJButtonActionPerformed
    private def timeIntervalActionJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.getTimeIntervalActionJDialog().setVisible(true)
    }

}

object TimeIntervalActionScriptConditionJPanel {
}


