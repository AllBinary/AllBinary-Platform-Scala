/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.actions.script.condition.processors.input

import _root_.javax.swing.DefaultComboBoxModel
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JComboBox
import _root_.javax.swing.JLabel
import _root_.javax.swing.JPanel
import _root_.javax.swing.LayoutStyle

/**  *  * @author  USER  */
class InputAutomationTypeJPanel() extends JPanel {

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var inputAutomationTypeJComboBox : JComboBox[Object] = scala.compiletime.uninitialized

    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    /** Creates new form InputAutomationTypeJPanel */
    //Constructor
    {
        this.initComponents()
    }

    def getInputAutomationTypeJComboBox() : JComboBox[Object] = {
        return this.inputAutomationTypeJComboBox
    }

    def setInputAutomationTypeJComboBox(inputAutomationTypeJComboBox : JComboBox[Object]) : Unit = {
        this.inputAutomationTypeJComboBox = inputAutomationTypeJComboBox
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.inputAutomationTypeJComboBox = new JComboBox()
        this.jLabel1 = new JLabel()
        this.inputAutomationTypeJComboBox.setModel(new DefaultComboBoxModel[Object](Array[String]("DirectX", "DirectX 8", "Low Level", "Java Robot").asInstanceOf[Array[Object]]))
        this.jLabel1.setText("Input Type:")
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(jLabel1).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(inputAutomationTypeJComboBox, 0, 98, _root_.java.lang.Short.MAX_VALUE)))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(inputAutomationTypeJComboBox, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
    }

}

object InputAutomationTypeJPanel {
}


