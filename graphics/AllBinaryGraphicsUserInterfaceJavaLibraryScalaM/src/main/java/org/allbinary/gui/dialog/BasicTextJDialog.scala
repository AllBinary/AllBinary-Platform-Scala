/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.gui.dialog

import _root_.org.allbinary.thread.ARunnable
import _root_.java.awt.EventQueue
import _root_.java.awt.Frame
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JDialog
import _root_.javax.swing.JFrame
import _root_.javax.swing.JLabel
import _root_.javax.swing.WindowConstants

/**  *  * @author  USER  */
class BasicTextJDialog private (super_1 : Frame, super_2 : Boolean, constructor_ : Unit) extends JDialog(super_1, super_2) {
    import _root_.org.allbinary.gui.dialog.BasicTextJDialog.{*}

    private var closeListenerInterface : CloseJDialogListenerInterface = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var jButton1 : JButton = scala.compiletime.uninitialized

    private var textJLabel : JLabel = scala.compiletime.uninitialized

    /** Creates new form BasicTextJDialog */
    def this(parent : Frame, modal : Boolean, text : String) = {
        this(parent, modal, ())
        this.initComponents()
        this.setText(text)
    }

    def this(text : String) = {
        this(null.asInstanceOf[Frame], false, ())
        this.initComponents()
        this.textJLabel.setText(text)
    }

    def setText(text : String) : Unit = {
        this.textJLabel.setText(text)
    }

    def addCloseListener(closeListenerInterface : CloseJDialogListenerInterface) : Unit = {
        this.closeListenerInterface = closeListenerInterface
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.jButton1 = new JButton()
        this.textJLabel = new JLabel()
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE)
        this.jButton1.setText("OK")
        jButton1.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    jButton1ActionPerformed(evt)
                }

            })
        this.textJLabel.setText("No Text Set")
        var layout : GroupLayout = new GroupLayout(getContentPane())
        getContentPane().setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGap(80, 80, 80).addComponent(jButton1)).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(textJLabel, GroupLayout.DEFAULT_SIZE, 184, _root_.java.lang.Short.MAX_VALUE))).addContainerGap()))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGap(20, 20, 20).addComponent(textJLabel, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE).addGap(30, 30, 30).addComponent(jButton1)))
        pack()
    }

    // </editor-fold>//GEN-END:initComponents
    private def jButton1ActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_jButton1ActionPerformed
        this.setVisible(false)
        if (this.closeListenerInterface != null) {
            this.closeListenerInterface.onClose()
        }
    }

}

object BasicTextJDialog {
    /**      * @param args the command line arguments      */
    def main(args : Array[String]) : Unit = {
        EventQueue.invokeLater(new ARunnable {
                override def run() : Unit = {
                    new BasicTextJDialog(new JFrame(), true, "Test").setVisible(true)
                }

            })
    }

}


