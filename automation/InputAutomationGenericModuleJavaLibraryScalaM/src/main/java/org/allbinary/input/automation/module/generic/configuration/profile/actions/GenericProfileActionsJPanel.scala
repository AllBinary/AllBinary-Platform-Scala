/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.module.generic.configuration.profile.actions

import _root_.org.allbinary.input.automation.module.DefaultListModelHelper
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.Dimension
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JDialog
import _root_.javax.swing.JLabel
import _root_.javax.swing.JList
import _root_.javax.swing.JPanel
import _root_.javax.swing.JScrollPane
import _root_.javax.swing.JTextField
import _root_.javax.swing.LayoutStyle
import _root_.javax.swing.event.ListSelectionEvent
import _root_.javax.swing.event.ListSelectionListener

/**  *  * @author  USER  */
class GenericProfileActionsJPanel() extends JPanel {

    val logUtil : LogUtil = LogUtil.getInstance()

    private val commonStrings : CommonStrings = CommonStrings.getInstance()

    private var genericProfileActions : GenericProfileActions = scala.compiletime.uninitialized

    private var genericProfileActionJPanel : GenericProfileActionJPanel = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var blankGenericProfileActionJPanel : JPanel = scala.compiletime.uninitialized

    private var deleteActionJButton : JButton = scala.compiletime.uninitialized

    private var genericProfileActionsJList : JList[Object] = scala.compiletime.uninitialized

    private var genericProfileActionsJPanel : JPanel = scala.compiletime.uninitialized

    private var genericProfileActionsJScrollPane : JScrollPane = scala.compiletime.uninitialized

    private var newActionJButton : JButton = scala.compiletime.uninitialized

    private var newProfileActionJDialog : JDialog = scala.compiletime.uninitialized

    private var newProfileActionJLabel : JLabel = scala.compiletime.uninitialized

    private var newProfileActionJTextField : JTextField = scala.compiletime.uninitialized

    private var okNewProfileActionJButton : JButton = scala.compiletime.uninitialized

    private var saveJButton : JButton = scala.compiletime.uninitialized

    /** Creates new form genericProfileActionsJPanel */
    //Constructor
    {
        this.initComponents()
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.newProfileActionJDialog = new JDialog()
        this.newProfileActionJLabel = new JLabel()
        this.okNewProfileActionJButton = new JButton()
        this.newProfileActionJTextField = new JTextField()
        this.genericProfileActionsJPanel = new JPanel()
        this.genericProfileActionsJScrollPane = new JScrollPane()
        this.genericProfileActionsJList = new JList()
        this.newActionJButton = new JButton()
        this.deleteActionJButton = new JButton()
        this.saveJButton = new JButton()
        this.blankGenericProfileActionJPanel = new JPanel()
        this.newProfileActionJDialog.setMinimumSize(new Dimension(250, 150))
        this.newProfileActionJDialog.setResizable(false)
        this.newProfileActionJLabel.setText("New Action Name")
        this.okNewProfileActionJButton.setText("Ok")
        this.okNewProfileActionJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    okNewProfileActionJButtonActionPerformed(evt)
                }

            })
        var newProfileActionJDialogLayout : GroupLayout = new GroupLayout(this.newProfileActionJDialog.getContentPane())
        this.newProfileActionJDialog.getContentPane().setLayout(newProfileActionJDialogLayout)
        newProfileActionJDialogLayout.setHorizontalGroup(newProfileActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(newProfileActionJDialogLayout.createSequentialGroup().addGroup(newProfileActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(newProfileActionJDialogLayout.createSequentialGroup().addGap(93, 93, 93).addComponent(okNewProfileActionJButton)).addGroup(newProfileActionJDialogLayout.createSequentialGroup().addGap(75, 75, 75).addComponent(newProfileActionJLabel)).addGroup(newProfileActionJDialogLayout.createSequentialGroup().addGap(29, 29, 29).addComponent(newProfileActionJTextField, GroupLayout.PREFERRED_SIZE, 178, GroupLayout.PREFERRED_SIZE))).addContainerGap(34, _root_.java.lang.Short.MAX_VALUE)))
        newProfileActionJDialogLayout.setVerticalGroup(newProfileActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, newProfileActionJDialogLayout.createSequentialGroup().addContainerGap().addComponent(newProfileActionJLabel).addGap(21, 21, 21).addComponent(newProfileActionJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 20, _root_.java.lang.Short.MAX_VALUE).addComponent(okNewProfileActionJButton).addContainerGap()))
        this.genericProfileActionsJPanel.setPreferredSize(new Dimension(10000, 10000))
        this.genericProfileActionsJList.addListSelectionListener(new ListSelectionListener {
                override def valueChanged(evt : ListSelectionEvent) : Unit = {
                    genericProfileActionsJListValueChanged(evt)
                }

            })
        this.genericProfileActionsJScrollPane.setViewportView(this.genericProfileActionsJList)
        this.newActionJButton.setText("New")
        this.newActionJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    newActionJButtonActionPerformed(evt)
                }

            })
        this.deleteActionJButton.setText("Delete")
        this.deleteActionJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    deleteActionJButtonActionPerformed(evt)
                }

            })
        this.saveJButton.setText("Save")
        this.saveJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    saveJButtonActionPerformed(evt)
                }

            })
        this.blankGenericProfileActionJPanel.setMinimumSize(new Dimension(500, 300))
        var blankGenericProfileActionJPanelLayout : GroupLayout = new GroupLayout(this.blankGenericProfileActionJPanel)
        this.blankGenericProfileActionJPanel.setLayout(blankGenericProfileActionJPanelLayout)
        blankGenericProfileActionJPanelLayout.setHorizontalGroup(blankGenericProfileActionJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 500, _root_.java.lang.Short.MAX_VALUE))
        blankGenericProfileActionJPanelLayout.setVerticalGroup(blankGenericProfileActionJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 296, _root_.java.lang.Short.MAX_VALUE))
        var genericProfileActionsJPanelLayout : GroupLayout = new GroupLayout(this.genericProfileActionsJPanel)
        this.genericProfileActionsJPanel.setLayout(genericProfileActionsJPanelLayout)
        genericProfileActionsJPanelLayout.setHorizontalGroup(genericProfileActionsJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(genericProfileActionsJPanelLayout.createSequentialGroup().addComponent(genericProfileActionsJScrollPane, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(blankGenericProfileActionJPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE)).addGroup(genericProfileActionsJPanelLayout.createSequentialGroup().addComponent(newActionJButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(deleteActionJButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(saveJButton).addContainerGap()))
        genericProfileActionsJPanelLayout.setVerticalGroup(genericProfileActionsJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(genericProfileActionsJPanelLayout.createSequentialGroup().addGroup(genericProfileActionsJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(newActionJButton).addComponent(deleteActionJButton).addComponent(saveJButton)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(genericProfileActionsJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(blankGenericProfileActionJPanel, 0, 296, _root_.java.lang.Short.MAX_VALUE).addComponent(genericProfileActionsJScrollPane, GroupLayout.DEFAULT_SIZE, 296, _root_.java.lang.Short.MAX_VALUE)).addContainerGap(GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE)))
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(genericProfileActionsJPanel, GroupLayout.PREFERRED_SIZE, 596, GroupLayout.PREFERRED_SIZE).addContainerGap(GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE)))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(genericProfileActionsJPanel, GroupLayout.PREFERRED_SIZE, 336, GroupLayout.PREFERRED_SIZE))
    }

    // </editor-fold>//GEN-END:initComponents
    def setModel() : Unit = {
        var defaultListModelHelper : DefaultListModelHelper = this.getGenericProfileActions().getDefaultListModelHelper()
        if (defaultListModelHelper.getListModel().getSize() > 0) {
            this.genericProfileActionsJList.setModel(defaultListModelHelper.getListModel())
        }
    }

    private def saveJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        try {
            this.getGenericProfileActions().save()
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "saveJButtonActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_saveJButtonActionPerformed
    private def updateProfileActionUI(profileActionNameString : String) : Unit = {
        this.blankGenericProfileActionJPanel.removeAll()
        if (profileActionNameString != null) {
            var genericProfileAction : GenericProfileAction = this.getGenericProfileActions().getAction(profileActionNameString)
            this.setGenericProfileActionJPanel(new GenericProfileActionJPanel())
            this.getGenericProfileActionJPanel().setGenericProfileAction(genericProfileAction)
            this.getGenericProfileActionJPanel().updateProfileActionUI()
            var layout : GroupLayout = this.blankGenericProfileActionJPanel.getLayout().asInstanceOf[GroupLayout]
            layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 395, _root_.java.lang.Short.MAX_VALUE).addComponent(this.getGenericProfileActionJPanel(), GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
            layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 256, _root_.java.lang.Short.MAX_VALUE).addComponent(this.getGenericProfileActionJPanel(), GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
            this.logUtil.putF("Setting Configuration Profile Actions JPanel", this, "genericProfileActionsJListValueChanged")
        }
    }

    private def genericProfileActionsJListValueChanged(evt : ListSelectionEvent) : Unit = {
        // TODO add your handling code here:
        try {
            var profileActionNameString : String = this.genericProfileActionsJList.getSelectedValue().asInstanceOf[String]
            this.updateProfileActionUI(profileActionNameString)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "genericProfileActionsJListValueChanged", e)
            }
        }
    }

    //GEN-LAST:event_genericProfileActionsJListValueChanged
    private def okNewProfileActionJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        try {
            var newActionName : String = this.newProfileActionJTextField.getText()
            this.getGenericProfileActions().add(newActionName)
            this.setModel()
            this.genericProfileActionsJList.setSelectedValue(newActionName, true)
            this.newProfileActionJDialog.setVisible(false)
            this.updateProfileActionUI(newActionName)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "okNewProfileActionJButtonActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_okNewProfileActionJButtonActionPerformed
    private def deleteActionJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        try {
            var anyType : Array[Object] = this.genericProfileActionsJList.getSelectedValues()

            {
                var index : Int = 0
                while (index < anyType.length) {
                    var nextSelectedValueString : String = anyType(index).asInstanceOf[String]
                    this.getGenericProfileActions().remove(nextSelectedValueString)
                    index += 1
                }
            }
            this.selectFirstElement()
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "deleteActionJButtonActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_deleteActionJButtonActionPerformed
    def selectFirstElement() : Unit = {
        this.setModel()
        if (this.genericProfileActionsJList.getModel().getSize() > 0) {
            this.genericProfileActionsJList.setSelectedValue(this.genericProfileActionsJList.getModel().getElementAt(0), true)
            this.updateProfileActionUI(this.genericProfileActionsJList.getModel().getElementAt(0).asInstanceOf[String])
        } else {
            //Clear the action window
            this.blankGenericProfileActionJPanel.removeAll()
            this.blankGenericProfileActionJPanel.repaint()
        }
    }

    def getGenericProfileActionJPanel() : GenericProfileActionJPanel = {
        return this.genericProfileActionJPanel
    }

    def setGenericProfileActionJPanel(genericProfileActionJPanel : GenericProfileActionJPanel) : Unit = {
        this.genericProfileActionJPanel = genericProfileActionJPanel
    }

    def getGenericProfileActions() : GenericProfileActions = {
        return this.genericProfileActions
    }

    def setGenericProfileActions(genericProfileActions : GenericProfileActions) : Unit = {
        this.genericProfileActions = genericProfileActions
    }

    private def newActionJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.newProfileActionJDialog.setVisible(true)
    }

}

object GenericProfileActionsJPanel {
}


