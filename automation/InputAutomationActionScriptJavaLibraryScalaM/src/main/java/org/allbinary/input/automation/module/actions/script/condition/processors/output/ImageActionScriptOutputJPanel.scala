/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.module.actions.script.condition.processors.output

import _root_.org.allbinary.util.BasicArrayList
import _root_.org.allbinary.util.BasicArrayListD
import _root_.javax.swing.*
import _root_.org.allbinary.input.media.image.InputImageType
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.Dimension
import _root_.java.awt.Insets
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.AbstractListModel
import _root_.javax.swing.BorderFactory
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JCheckBox
import _root_.javax.swing.JDialog
import _root_.javax.swing.JLabel
import _root_.javax.swing.JList
import _root_.javax.swing.JPanel
import _root_.javax.swing.JScrollPane
import _root_.javax.swing.LayoutStyle

/**  *  * @author  USER  */
class ImageActionScriptOutputJPanel(param_capturedImageActionScriptOutputInterface : ImageActionScriptOutputInterface) extends JPanel {

    val logUtil : LogUtil = LogUtil.getInstance()

    val commonStrings : CommonStrings = CommonStrings.getInstance()

    private var capturedImageActionScriptOutputInterface : ImageActionScriptOutputInterface = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var capturedImageActionJButton : JButton = scala.compiletime.uninitialized

    private var capturedImageActionJDialog : JDialog = scala.compiletime.uninitialized

    private var displayJCheckBox : JCheckBox = scala.compiletime.uninitialized

    private var itemTypesJList : JList[Object] = scala.compiletime.uninitialized

    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    private var jScrollPane1 : JScrollPane = scala.compiletime.uninitialized

    private var okJButton : JButton = scala.compiletime.uninitialized

    private var saveJCheckBox : JCheckBox = scala.compiletime.uninitialized

    private var titleJLabel : JLabel = scala.compiletime.uninitialized

    /** Creates new form ColorAtActionJPanel */
    //Constructor
    {
        val capturedImageActionScriptOutputInterface : ImageActionScriptOutputInterface = param_capturedImageActionScriptOutputInterface
        this.logUtil.putF(this.commonStrings.START, this, this.commonStrings.CONSTRUCTOR)
        this.initComponents()
        this.capturedImageActionScriptOutputInterface = capturedImageActionScriptOutputInterface
        this.set()
    }

    private def set() : Unit = {
        this.setImageTypeJlistModel()
        var imageTypes : ImageTypes = this.capturedImageActionScriptOutputInterface.getImageTypes()
        var vector : BasicArrayList = imageTypes.getVector()
        var selectedArray : Array[Int] = new Array[Int](vector.size())
        val size : Int = vector.size()

        {
            var index : Int = 0
            while (index < size) {
                var imageType : InputImageType = vector.get(index).asInstanceOf[InputImageType]
                selectedArray({ val value_N77781 = index; index += 1; value_N77781 }) = imageType.getIndex()
                index += 1
            }
        }
        this.itemTypesJList.setSelectedIndices(selectedArray)
        if (this.capturedImageActionScriptOutputInterface.isSaved()) {
            this.saveJCheckBox.setSelected(true)
        }
        if (this.capturedImageActionScriptOutputInterface.isSaved()) {
            this.displayJCheckBox.setSelected(true)
        }
        this.capturedImageActionScriptOutputInterface.log()
    }

    private def update() : Unit = {
        var anyType : Array[Object] = this.itemTypesJList.getSelectedValues()
        var imageTypes : ImageTypes = ImageTypes.valueOf(anyType)
        this.capturedImageActionScriptOutputInterface.setImageTypes(imageTypes)
        if (this.saveJCheckBox.isSelected()) {
            this.capturedImageActionScriptOutputInterface.setSaved(true)
        } else {
            this.capturedImageActionScriptOutputInterface.setSaved(false)
        }
        if (this.displayJCheckBox.isSelected()) {
            this.capturedImageActionScriptOutputInterface.setDisplay(true)
        } else {
            this.capturedImageActionScriptOutputInterface.setDisplay(false)
        }
        this.capturedImageActionScriptOutputInterface.log()
    }

    private def setImageTypeJlistModel() : Unit = {
        var defaultListModel : DefaultListModel[Object] = new DefaultListModel()
        var vector : BasicArrayList = InputImageType.getAllAsVector()
        val size : Int = vector.size()

        {
            var index : Int = 0
            while (index < size) {
                var imageType : InputImageType = vector.get(index).asInstanceOf[InputImageType]
                defaultListModel.addElement(imageType.getName())
                index += 1
            }
        }
        this.itemTypesJList.setModel(defaultListModel)
    }

    def getCapturedImageActionJDialog() : JDialog = {
        return this.capturedImageActionJDialog
    }

    def setCapturedImageActionJDialog(capturedImageActionJDialog : JDialog) : Unit = {
        this.capturedImageActionJDialog = capturedImageActionJDialog
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.capturedImageActionJDialog = new JDialog()
        this.titleJLabel = new JLabel()
        this.okJButton = new JButton()
        this.saveJCheckBox = new JCheckBox()
        this.displayJCheckBox = new JCheckBox()
        this.jScrollPane1 = new JScrollPane()
        this.itemTypesJList = new JList()
        this.capturedImageActionJButton = new JButton()
        this.jLabel1 = new JLabel()
        this.capturedImageActionJDialog.setMinimumSize(new Dimension(250, 250))
        this.titleJLabel.setText("Image Output Options")
        this.okJButton.setText("OK")
        this.okJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    okJButtonActionPerformed(evt)
                }

            })
        this.saveJCheckBox.setText("Save To File")
        this.saveJCheckBox.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.saveJCheckBox.setMargin(new Insets(0, 0, 0, 0))
        this.displayJCheckBox.setText("Display")
        this.displayJCheckBox.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.displayJCheckBox.setMargin(new Insets(0, 0, 0, 0))
        this.displayJCheckBox.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    displayJCheckBoxActionPerformed(evt)
                }

            })
        this.itemTypesJList.setModel(new AbstractListModel[Object] {
                var strings : Array[String] = Array[String]("Item 1", "Item 2", "Item 3", "Item 4", "Item 5")

                def getSize() : Int = {
                    return strings.length
                }

                def getElementAt(i : Int) : Object = {
                    return strings(i)
                }

            })
        this.jScrollPane1.setViewportView(this.itemTypesJList)
        var capturedImageActionJDialogLayout : GroupLayout = new GroupLayout(this.capturedImageActionJDialog.getContentPane())
        this.capturedImageActionJDialog.getContentPane().setLayout(capturedImageActionJDialogLayout)
        capturedImageActionJDialogLayout.setHorizontalGroup(capturedImageActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(capturedImageActionJDialogLayout.createSequentialGroup().addGroup(capturedImageActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(capturedImageActionJDialogLayout.createSequentialGroup().addGap(61, 61, 61).addComponent(titleJLabel)).addGroup(capturedImageActionJDialogLayout.createSequentialGroup().addContainerGap().addGroup(capturedImageActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(capturedImageActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(displayJCheckBox).addComponent(saveJCheckBox, GroupLayout.Alignment.TRAILING)).addGroup(capturedImageActionJDialogLayout.createSequentialGroup().addGap(84, 84, 84).addComponent(okJButton)))).addGroup(capturedImageActionJDialogLayout.createSequentialGroup().addContainerGap().addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 216, _root_.java.lang.Short.MAX_VALUE))).addContainerGap()))
        capturedImageActionJDialogLayout.setVerticalGroup(capturedImageActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(capturedImageActionJDialogLayout.createSequentialGroup().addComponent(titleJLabel).addGap(5, 5, 5).addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 105, _root_.java.lang.Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(saveJCheckBox).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(displayJCheckBox).addGap(9, 9, 9).addComponent(okJButton).addContainerGap()))
        setMinimumSize(new Dimension(100, 0))
        this.capturedImageActionJButton.setText("Edit")
        this.capturedImageActionJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    capturedImageActionJButtonActionPerformed(evt)
                }

            })
        this.jLabel1.setText("Capture Image:")
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(jLabel1).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).addComponent(capturedImageActionJButton)))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(capturedImageActionJButton)))
    }

    // </editor-fold>//GEN-END:initComponents
    private def displayJCheckBoxActionPerformed(evt : ActionEvent) : Unit = {
    }

    //GEN-LAST:event_displayJCheckBoxActionPerformed
    private def okJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.update()
        this.getCapturedImageActionJDialog().setVisible(false)
    }

    //GEN-LAST:event_okJButtonActionPerformed
    private def capturedImageActionJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.getCapturedImageActionJDialog().setVisible(true)
    }

}

object ImageActionScriptOutputJPanel {
}


