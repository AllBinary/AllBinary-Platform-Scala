/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.module.configuration

import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JLabel
import _root_.javax.swing.JPanel

class BlankModuleConfigurationJPanel() extends JPanel {

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    //Constructor
    {
        this.initComponents()
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.jLabel1 = new JLabel()
        this.jLabel1.setText("No Configuration Available")
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup().addContainerGap(231, _root_.java.lang.Short.MAX_VALUE).addComponent(jLabel1).addGap(225, 225, 225)))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(jLabel1).addContainerGap(362, _root_.java.lang.Short.MAX_VALUE)))
    }

}

object BlankModuleConfigurationJPanel {
}


