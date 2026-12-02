/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.graphics.j2me.dialog

import _root_.org.allbinary.thread.ARunnable
import _root_.java.util.HashMap
import _root_.org.allbinary.gui.dialog.HashMapJDialogListenerInterface
import _root_.org.allbinary.logic.StdUtil
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.EventQueue
import _root_.java.awt.Frame
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.java.awt.event.WindowAdapter
import _root_.java.awt.event.WindowEvent
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JDialog
import _root_.javax.swing.JFrame
import _root_.javax.swing.JLabel
import _root_.javax.swing.JPanel
import _root_.javax.swing.JTextField
import _root_.javax.swing.LayoutStyle
import _root_.javax.swing.WindowConstants

/**  *  * @author  user  */
class RotateJDialog(param_parent : Frame, param_modal : Boolean) extends JDialog(param_parent, param_modal) {
    import _root_.org.allbinary.graphics.j2me.dialog.RotateJDialog.{*}

    val logUtil : LogUtil = LogUtil.getInstance()

    private var hashMap : HashMap[Object, Object] = StdUtil.getInstance().createHashMap().asInstanceOf[HashMap[Object, Object]]

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var angleIncrementJTextField : JTextField = scala.compiletime.uninitialized

    private var jButton1 : JButton = scala.compiletime.uninitialized

    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    private var jLabel2 : JLabel = scala.compiletime.uninitialized

    private var jPanel1 : JPanel = scala.compiletime.uninitialized

    private var totalRotationJTextField : JTextField = scala.compiletime.uninitialized

    /** Creates new form RotateJDialog */
    //Constructor
    {
        val parent : Frame = param_parent
        val modal : Boolean = param_modal
        this.initComponents()
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        angleIncrementJTextField = new JTextField()
        this.jLabel1 = new JLabel()
        this.totalRotationJTextField = new JTextField()
        this.jLabel2 = new JLabel()
        this.jPanel1 = new JPanel()
        this.jButton1 = new JButton()
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE)
        this.angleIncrementJTextField.setText("36")
        this.jLabel1.setText("Angle Increment:")
        this.totalRotationJTextField.setText("360")
        this.jLabel2.setText("Total Angular Rotation:")
        this.jButton1.setText("OK")
        this.jButton1.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    jButton1ActionPerformed(evt)
                }

            })
        var jPanel1Layout : GroupLayout = new GroupLayout(this.jPanel1)
        this.jPanel1.setLayout(jPanel1Layout)
        jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jPanel1Layout.createSequentialGroup().addGap(62, 62, 62).addComponent(jButton1).addContainerGap(62, _root_.java.lang.Short.MAX_VALUE)))
        jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jButton1))
        var layout : GroupLayout = new GroupLayout(getContentPane())
        getContentPane().setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(jLabel1).addComponent(jLabel2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(totalRotationJTextField, GroupLayout.Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 31, _root_.java.lang.Short.MAX_VALUE).addComponent(angleIncrementJTextField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 31, GroupLayout.PREFERRED_SIZE)).addContainerGap()).addComponent(jPanel1, GroupLayout.Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(angleIncrementJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel1)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(totalRotationJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 16, _root_.java.lang.Short.MAX_VALUE).addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addContainerGap()))
        pack()
    }

    // </editor-fold>//GEN-END:initComponents
    private def jButton1ActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_jButton1ActionPerformed
        try {
            this.hashMap.put(Integer.valueOf(0), Integer.valueOf(this.angleIncrementJTextField.getText()))
            this.hashMap.put(Integer.valueOf(1), Integer.valueOf(this.totalRotationJTextField.getText()))
            (this.getParent().asInstanceOf[HashMapJDialogListenerInterface]).onHashMap(this.hashMap)
            this.setVisible(false)
        } catch {
            case e : Exception => {
                val commonStrings : CommonStrings = CommonStrings.getInstance()
                this.logUtil.putF(commonStrings.EXCEPTION, this, "jButton1ActionPerformed")
            }
        }
    }

}

object RotateJDialog {
    /**      * @param args the command line arguments      */
    def main(args : Array[String]) : Unit = {
        EventQueue.invokeLater(new ARunnable {
                override def run() : Unit = {
                    var dialog : RotateJDialog = new RotateJDialog(new JFrame(), true)
                    dialog.addWindowListener(new WindowAdapter {
                        override def windowClosing(e : WindowEvent) : Unit = {
                            System.exit(0)
                        }

                    })
                    dialog.setVisible(true)
                }

            })
    }

}


