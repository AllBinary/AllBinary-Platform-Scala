/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.actions.script.condition

import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.Dimension
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.DefaultComboBoxModel
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JComboBox
import _root_.javax.swing.JDialog
import _root_.javax.swing.JLabel
import _root_.javax.swing.JPanel
import _root_.javax.swing.LayoutStyle

/**  *  * @author  USER  */
class AlwaysActionScriptConditionJPanel(param_alwaysActionScriptConditionInterface : AlwaysActionScriptConditionInterface) extends JPanel {

    val logUtil : LogUtil = LogUtil.getInstance()

    val commonStrings : CommonStrings = CommonStrings.getInstance()

    private var alwaysActionScriptConditionInterface : AlwaysActionScriptConditionInterface = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var alwaysActionJButton : JButton = scala.compiletime.uninitialized

    private var alwaysActionJDialog : JDialog = scala.compiletime.uninitialized

    private var alwaysJComboBox : JComboBox[Object] = scala.compiletime.uninitialized

    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    private var jLabel2 : JLabel = scala.compiletime.uninitialized

    private var okJButton : JButton = scala.compiletime.uninitialized

    private var titleJLabel : JLabel = scala.compiletime.uninitialized

    /** Creates new form ColorAtActionJPanel */
    //Constructor
    {
        val alwaysActionScriptConditionInterface : AlwaysActionScriptConditionInterface = param_alwaysActionScriptConditionInterface
        this.logUtil.putF(this.commonStrings.START, this, this.commonStrings.CONSTRUCTOR)
        this.initComponents()
        this.alwaysActionScriptConditionInterface = alwaysActionScriptConditionInterface
        this.set()
    }

    private def set() : Unit = {
        if (this.alwaysActionScriptConditionInterface.isIsOn()) {
            this.alwaysJComboBox.setSelectedIndex(0)
        } else {
            this.alwaysJComboBox.setSelectedIndex(1)
        }
        this.alwaysActionScriptConditionInterface.log()
    }

    private def update() : Unit = {
        if (this.alwaysJComboBox.getSelectedIndex() == 0) {
            this.alwaysActionScriptConditionInterface.setIsOn(true)
        } else {
            this.alwaysActionScriptConditionInterface.setIsOn(false)
        }
        this.alwaysActionScriptConditionInterface.log()
    }

    def getAlwaysActionJDialog() : JDialog = {
        return this.alwaysActionJDialog
    }

    def setAlwaysActionJDialog(alwaysActionJDialog : JDialog) : Unit = {
        this.alwaysActionJDialog = alwaysActionJDialog
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.alwaysActionJDialog = new JDialog()
        this.titleJLabel = new JLabel()
        this.okJButton = new JButton()
        this.jLabel2 = new JLabel()
        this.alwaysJComboBox = new JComboBox()
        this.alwaysActionJButton = new JButton()
        this.jLabel1 = new JLabel()
        this.alwaysActionJDialog.setMinimumSize(new Dimension(250, 150))
        this.titleJLabel.setText("Always Condition Options")
        this.okJButton.setText("OK")
        this.okJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    okJButtonActionPerformed(evt)
                }

            })
        this.jLabel2.setText("On:")
        this.alwaysJComboBox.setModel(new DefaultComboBoxModel[Object](Array[String]("true", "false").asInstanceOf[Array[Object]]))
        var alwaysActionJDialogLayout : GroupLayout = new GroupLayout(this.alwaysActionJDialog.getContentPane())
        this.alwaysActionJDialog.getContentPane().setLayout(alwaysActionJDialogLayout)
        alwaysActionJDialogLayout.setHorizontalGroup(alwaysActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(alwaysActionJDialogLayout.createSequentialGroup().addGroup(alwaysActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(alwaysActionJDialogLayout.createSequentialGroup().addGap(47, 47, 47).addGroup(alwaysActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(GroupLayout.Alignment.TRAILING, alwaysActionJDialogLayout.createSequentialGroup().addComponent(jLabel2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).addComponent(alwaysJComboBox, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addComponent(titleJLabel))).addGroup(alwaysActionJDialogLayout.createSequentialGroup().addGap(79, 79, 79).addComponent(okJButton))).addContainerGap(45, _root_.java.lang.Short.MAX_VALUE)))
        alwaysActionJDialogLayout.setVerticalGroup(alwaysActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(alwaysActionJDialogLayout.createSequentialGroup().addContainerGap().addComponent(titleJLabel).addGap(20, 20, 20).addGroup(alwaysActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(alwaysJComboBox, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel2)).addGap(15, 15, 15).addComponent(okJButton).addContainerGap()))
        setMinimumSize(new Dimension(100, 0))
        this.alwaysActionJButton.setText("Edit")
        this.alwaysActionJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    alwaysActionJButtonActionPerformed(evt)
                }

            })
        this.jLabel1.setText("Always:")
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(jLabel1).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 33, _root_.java.lang.Short.MAX_VALUE).addComponent(alwaysActionJButton)))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(alwaysActionJButton)))
    }

    // </editor-fold>//GEN-END:initComponents
    private def okJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.update()
        this.getAlwaysActionJDialog().setVisible(false)
    }

    //GEN-LAST:event_okJButtonActionPerformed
    private def alwaysActionJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.getAlwaysActionJDialog().setVisible(true)
    }

}

object AlwaysActionScriptConditionJPanel {
}


