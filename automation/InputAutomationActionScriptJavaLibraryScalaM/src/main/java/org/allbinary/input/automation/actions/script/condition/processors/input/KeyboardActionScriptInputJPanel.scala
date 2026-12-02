/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.actions.script.condition.processors.input

import _root_.javax.swing.*
import _root_.org.allbinary.input.KeySingletonFactory
import _root_.org.allbinary.input.automation.robot.InputRobot
import _root_.org.allbinary.input.automation.robot.InputRobotFactory
import _root_.org.allbinary.input.automation.robot.TempInputRobotNames
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.string.StringValidationUtil
import _root_.org.allbinary.string.CommonPhoneStrings
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.Dimension
import _root_.java.awt.Insets
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.BorderFactory
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JComboBox
import _root_.javax.swing.JDialog
import _root_.javax.swing.JLabel
import _root_.javax.swing.JPanel
import _root_.javax.swing.JRadioButton
import _root_.javax.swing.JTextField
import _root_.javax.swing.LayoutStyle
import _root_.javax.swing.SwingConstants

/**  *  * @author  USER  */
class KeyboardActionScriptInputJPanel(param_keyActionScriptInputInterface : KeyboardActionScriptInputInterface) extends JPanel {

    val logUtil : LogUtil = LogUtil.getInstance()

    val commonStrings : CommonStrings = CommonStrings.getInstance()

    private var keyActionScriptInputInterface : KeyboardActionScriptInputInterface = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var addKeyJLabel : JLabel = scala.compiletime.uninitialized

    private var delayBetweenJLabel : JLabel = scala.compiletime.uninitialized

    private var delayJTextField : JTextField = scala.compiletime.uninitialized

    private var holdTimeJLabel : JLabel = scala.compiletime.uninitialized

    private var inputAutomationTypeJComboBox : JComboBox[Object] = scala.compiletime.uninitialized

    private var inputTypeJLabel : JLabel = scala.compiletime.uninitialized

    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    private var jPanel1 : JPanel = scala.compiletime.uninitialized

    private var keyActionJButton : JButton = scala.compiletime.uninitialized

    private var keyActionJDialog : JDialog = scala.compiletime.uninitialized

    private var keyIntegerJComboBox : JComboBox[Object] = scala.compiletime.uninitialized

    private var keyNameJComboBox : JComboBox[Object] = scala.compiletime.uninitialized

    private var normalJRadioButton : JRadioButton = scala.compiletime.uninitialized

    private var okJButton : JButton = scala.compiletime.uninitialized

    private var pressJRadioButton : JRadioButton = scala.compiletime.uninitialized

    private var releaseJRadioButton : JRadioButton = scala.compiletime.uninitialized

    private var sequenceJRadioButton : JRadioButton = scala.compiletime.uninitialized

    private var simultaneousJRadioButton : JRadioButton = scala.compiletime.uninitialized

    private var testJLabel : JLabel = scala.compiletime.uninitialized

    private var textJTextField : JTextField = scala.compiletime.uninitialized

    private var timeJTextField : JTextField = scala.compiletime.uninitialized

    private var titleJLabel : JLabel = scala.compiletime.uninitialized

    /** Creates new form ColorAtActionJPanel */
    //Constructor
    {
        val keyActionScriptInputInterface : KeyboardActionScriptInputInterface = param_keyActionScriptInputInterface
        this.logUtil.putF(this.commonStrings.START, this, this.commonStrings.CONSTRUCTOR)
        this.initComponents()
        this.keyActionScriptInputInterface = keyActionScriptInputInterface
        var defaultComboBoxModel : DefaultComboBoxModel[Object] = new DefaultComboBoxModel()
        defaultComboBoxModel.addElement(TempInputRobotNames.DX_NAME)
        defaultComboBoxModel.addElement(InputRobot.NAME)
        this.inputAutomationTypeJComboBox.setModel(defaultComboBoxModel)
        //InputAutomationTypeDefaultComboBoxModelFactory.getInstance());
        this.keyNameJComboBox.setModel(KeyNameDefaultComboBoxModelFactory.getInstance())
        this.keyIntegerJComboBox.setModel(KeyCharDefaultComboBoxModelFactory.getInstance())
        if (this.keyActionScriptInputInterface.isNormal()) {
            this.normalJRadioButton.setSelected(true)
            this.pressJRadioButton.setSelected(false)
            this.releaseJRadioButton.setSelected(false)
        } else if (this.keyActionScriptInputInterface.isPress()) {
            this.normalJRadioButton.setSelected(false)
            this.pressJRadioButton.setSelected(true)
            this.releaseJRadioButton.setSelected(false)
        } else if (this.keyActionScriptInputInterface.isRelease()) {
            this.normalJRadioButton.setSelected(false)
            this.pressJRadioButton.setSelected(false)
            this.releaseJRadioButton.setSelected(true)
        }
        this.set()
    }

    private def set() : Unit = {
        var inputTypeComboBoxModel : ComboBoxModel[Object] = this.inputAutomationTypeJComboBox.getModel().asInstanceOf[ComboBoxModel[Object]]
        inputTypeComboBoxModel.setSelectedItem(this.keyActionScriptInputInterface.getInputRobotInterface().getName())
        this.textJTextField.setText(this.keyActionScriptInputInterface.getText())
        this.delayJTextField.setText(Integer.toString(this.keyActionScriptInputInterface.getDelayBetweenKeys()))
        this.timeJTextField.setText(Integer.toString(this.keyActionScriptInputInterface.getTime()))
        this.keyActionScriptInputInterface.log()
    }

    private def updateInputType() : Unit = {
        var comboBoxModel : ComboBoxModel[Object] = this.inputAutomationTypeJComboBox.getModel().asInstanceOf[ComboBoxModel[Object]]
        var selectedItem : String = comboBoxModel.getSelectedItem().asInstanceOf[String]
        if (!StringValidationUtil.getInstance().isEmpty(selectedItem)) {
            this.keyActionScriptInputInterface.setInputRobotInterface(InputRobotFactory.getInstance().get(selectedItem))
        }
    }

    private def getSelectedKey() : Integer = {
        var comboBoxModel : ComboBoxModel[Object] = this.keyNameJComboBox.getModel().asInstanceOf[ComboBoxModel[Object]]
        var selectedItem : String = comboBoxModel.getSelectedItem().asInstanceOf[String]
        if (!StringValidationUtil.getInstance().isEmpty(selectedItem)) {
            return KeySingletonFactory.getHashtable().get(selectedItem).asInstanceOf[Integer]
        }
        return null
    }

    private def updateKeys() : Unit = {
        var text : String = this.textJTextField.getText()
        this.keyActionScriptInputInterface.setText(text)
    }

    private def update() : Unit = {
        this.updateInputType()
        this.updateKeys()
        this.keyActionScriptInputInterface.setTime(Integer.valueOf(this.timeJTextField.getText()).intValue())
        this.keyActionScriptInputInterface.log()
    }

    def getKeyActionJDialog() : JDialog = {
        return this.keyActionJDialog
    }

    def setKeyActionJDialog(keyActionJDialog : JDialog) : Unit = {
        this.keyActionJDialog = keyActionJDialog
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.keyActionJDialog = new JDialog()
        this.titleJLabel = new JLabel()
        this.addKeyJLabel = new JLabel()
        this.keyNameJComboBox = new JComboBox()
        this.timeJTextField = new JTextField()
        this.holdTimeJLabel = new JLabel()
        this.inputAutomationTypeJComboBox = new JComboBox()
        this.inputTypeJLabel = new JLabel()
        this.delayJTextField = new JTextField()
        this.delayBetweenJLabel = new JLabel()
        this.testJLabel = new JLabel()
        this.textJTextField = new JTextField()
        this.pressJRadioButton = new JRadioButton()
        this.releaseJRadioButton = new JRadioButton()
        this.normalJRadioButton = new JRadioButton()
        this.simultaneousJRadioButton = new JRadioButton()
        this.sequenceJRadioButton = new JRadioButton()
        this.jPanel1 = new JPanel()
        this.okJButton = new JButton()
        this.keyIntegerJComboBox = new JComboBox()
        this.keyActionJButton = new JButton()
        this.jLabel1 = new JLabel()
        this.keyActionJDialog.setMinimumSize(new Dimension(255, 280))
        this.titleJLabel.setHorizontalAlignment(SwingConstants.CENTER)
        this.titleJLabel.setText("Keyboard Input Options")
        this.addKeyJLabel.setText("Add Key:")
        this.keyNameJComboBox.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    keyNameJComboBoxActionPerformed(evt)
                }

            })
        this.timeJTextField.setText(CommonPhoneStrings.getInstance().ZERO)
        this.holdTimeJLabel.setText("Hold Time (ms):")
        this.inputTypeJLabel.setText("Input Type:")
        this.delayJTextField.setText(CommonPhoneStrings.getInstance().ZERO)
        this.delayBetweenJLabel.setText("Delay Between Keys (ms):")
        this.testJLabel.setText("Text:")
        this.textJTextField.setText(CommonPhoneStrings.getInstance().ZERO)
        this.pressJRadioButton.setText("Press")
        this.pressJRadioButton.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.pressJRadioButton.setMargin(new Insets(0, 0, 0, 0))
        this.pressJRadioButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    pressJRadioButtonActionPerformed(evt)
                }

            })
        this.releaseJRadioButton.setText("Release")
        this.releaseJRadioButton.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.releaseJRadioButton.setMargin(new Insets(0, 0, 0, 0))
        this.releaseJRadioButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    releaseJRadioButtonActionPerformed(evt)
                }

            })
        this.normalJRadioButton.setSelected(true)
        this.normalJRadioButton.setText("Normal")
        this.normalJRadioButton.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.normalJRadioButton.setMargin(new Insets(0, 0, 0, 0))
        this.normalJRadioButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    normalJRadioButtonActionPerformed(evt)
                }

            })
        this.simultaneousJRadioButton.setSelected(true)
        this.simultaneousJRadioButton.setText("Simultaneous")
        this.simultaneousJRadioButton.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.simultaneousJRadioButton.setMargin(new Insets(0, 0, 0, 0))
        this.simultaneousJRadioButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    simultaneousJRadioButtonActionPerformed(evt)
                }

            })
        this.sequenceJRadioButton.setText("Sequence")
        this.sequenceJRadioButton.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.sequenceJRadioButton.setMargin(new Insets(0, 0, 0, 0))
        this.sequenceJRadioButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    sequenceJRadioButtonActionPerformed(evt)
                }

            })
        this.okJButton.setText("OK")
        this.okJButton.setHorizontalTextPosition(SwingConstants.CENTER)
        this.okJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    okJButtonActionPerformed(evt)
                }

            })
        this.jPanel1.add(this.okJButton)
        this.keyIntegerJComboBox.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    keyIntegerJComboBoxActionPerformed(evt)
                }

            })
        var keyActionJDialogLayout : GroupLayout = new GroupLayout(this.keyActionJDialog.getContentPane())
        this.keyActionJDialog.getContentPane().setLayout(keyActionJDialogLayout)
        keyActionJDialogLayout.setHorizontalGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(keyActionJDialogLayout.createSequentialGroup().addContainerGap().addGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(keyActionJDialogLayout.createSequentialGroup().addGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(addKeyJLabel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).addComponent(inputTypeJLabel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(inputAutomationTypeJComboBox, 0, 148, _root_.java.lang.Short.MAX_VALUE).addComponent(textJTextField, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 148, _root_.java.lang.Short.MAX_VALUE).addGroup(keyActionJDialogLayout.createSequentialGroup().addComponent(keyNameJComboBox, 0, 101, _root_.java.lang.Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(keyIntegerJComboBox, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE)))).addComponent(testJLabel, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE).addGroup(keyActionJDialogLayout.createSequentialGroup().addComponent(normalJRadioButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(pressJRadioButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(releaseJRadioButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 48, GroupLayout.PREFERRED_SIZE)).addGroup(GroupLayout.Alignment.TRAILING, keyActionJDialogLayout.createSequentialGroup().addComponent(holdTimeJLabel).addGap(22, 22, 22).addComponent(timeJTextField, GroupLayout.DEFAULT_SIZE, 113, _root_.java.lang.Short.MAX_VALUE)).addGroup(keyActionJDialogLayout.createSequentialGroup().addComponent(delayBetweenJLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 15, _root_.java.lang.Short.MAX_VALUE).addComponent(delayJTextField, GroupLayout.PREFERRED_SIZE, 68, GroupLayout.PREFERRED_SIZE)).addGroup(keyActionJDialogLayout.createSequentialGroup().addComponent(simultaneousJRadioButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(sequenceJRadioButton))).addContainerGap()).addComponent(titleJLabel, GroupLayout.Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 229, _root_.java.lang.Short.MAX_VALUE).addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, 229, _root_.java.lang.Short.MAX_VALUE))
        keyActionJDialogLayout.setVerticalGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(keyActionJDialogLayout.createSequentialGroup().addComponent(titleJLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(inputTypeJLabel).addComponent(inputAutomationTypeJComboBox, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(addKeyJLabel).addComponent(keyIntegerJComboBox, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(keyNameJComboBox, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(testJLabel).addComponent(textJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(pressJRadioButton).addComponent(normalJRadioButton).addComponent(releaseJRadioButton)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(holdTimeJLabel).addComponent(timeJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(delayBetweenJLabel).addComponent(delayJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(keyActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(simultaneousJRadioButton).addComponent(sequenceJRadioButton)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addContainerGap()))
        setMinimumSize(new Dimension(100, 0))
        this.keyActionJButton.setText("Edit")
        this.keyActionJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    keyActionJButtonActionPerformed(evt)
                }

            })
        this.jLabel1.setText("Key:")
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(jLabel1).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 49, _root_.java.lang.Short.MAX_VALUE).addComponent(keyActionJButton)))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(keyActionJButton)))
    }

    // </editor-fold>//GEN-END:initComponents
    private def prependText(integer : Integer) : Unit = {
        if (integer != null) {
            var newKey : String = ("&#" + integer.toString()) + ";"
            this.textJTextField.setText(newKey + this.textJTextField.getText())
        }
    }

    private def keyIntegerJComboBoxActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_keyIntegerJComboBoxActionPerformed
        this.keyIntegerJComboBox.getSelectedIndex()
        this.keyNameJComboBox.setSelectedIndex(this.keyIntegerJComboBox.getSelectedIndex())
    }

    //GEN-LAST:event_keyIntegerJComboBoxActionPerformed
    private def sequenceJRadioButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_sequenceJRadioButtonActionPerformed
        if (this.sequenceJRadioButton.isSelected()) {
            this.delayJTextField.setText(CommonPhoneStrings.getInstance().ONE)
            this.simultaneousJRadioButton.setSelected(false)
        }
    }

    //GEN-LAST:event_sequenceJRadioButtonActionPerformed
    private def simultaneousJRadioButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_simultaneousJRadioButtonActionPerformed
        if (this.simultaneousJRadioButton.isSelected()) {
            this.delayJTextField.setText(CommonPhoneStrings.getInstance().ZERO)
            this.sequenceJRadioButton.setSelected(false)
        }
    }

    //GEN-LAST:event_simultaneousJRadioButtonActionPerformed
    private def keyNameJComboBoxActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_keyNameJComboBoxActionPerformed
        var integer : Integer = this.getSelectedKey()
        this.prependText(integer)
        this.keyIntegerJComboBox.setSelectedIndex(this.keyNameJComboBox.getSelectedIndex())
    }

    //GEN-LAST:event_keyNameJComboBoxActionPerformed
    private def okJButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_okJButtonActionPerformed
        try {
            this.update()
            this.getKeyActionJDialog().setVisible(false)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "okButtonActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_okJButtonActionPerformed
    private def keyActionJButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_keyActionJButtonActionPerformed
        this.getKeyActionJDialog().setVisible(true)
    }

    //GEN-LAST:event_keyActionJButtonActionPerformed
    private def normalJRadioButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_normalJRadioButtonActionPerformed
        if (this.normalJRadioButton.isSelected()) {
            this.keyActionScriptInputInterface.setNormal()
            this.pressJRadioButton.setSelected(false)
            this.releaseJRadioButton.setSelected(false)
        }
    }

    private def releaseJRadioButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_releaseJRadioButtonActionPerformed
        if (this.releaseJRadioButton.isSelected()) {
            this.keyActionScriptInputInterface.setRelease(true)
            this.keyActionScriptInputInterface.setPress(false)
            this.pressJRadioButton.setSelected(false)
            this.normalJRadioButton.setSelected(false)
        }
    }

    //GEN-LAST:event_releaseJRadioButtonActionPerformed
    private def pressJRadioButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_pressJRadioButtonActionPerformed
        if (this.pressJRadioButton.isSelected()) {
            this.keyActionScriptInputInterface.setPress(true)
            this.keyActionScriptInputInterface.setRelease(false)
            this.releaseJRadioButton.setSelected(false)
            this.normalJRadioButton.setSelected(false)
        }
    }

}

object KeyboardActionScriptInputJPanel {
}


