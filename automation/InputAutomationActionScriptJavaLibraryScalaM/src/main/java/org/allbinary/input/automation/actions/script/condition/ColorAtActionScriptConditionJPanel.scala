/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.actions.script.condition

import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.string.StringValidationUtil
import _root_.org.allbinary.media.image.analysis.ColorRangeInterface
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
class ColorAtActionScriptConditionJPanel(param_colorAtActionScriptConditionInterface : ColorAtActionScriptConditionInterface) extends JPanel {

    val logUtil : LogUtil = LogUtil.getInstance()

    val commonStrings : CommonStrings = CommonStrings.getInstance()

    private var colorAtActionScriptConditionInterface : ColorAtActionScriptConditionInterface = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var blueJLabel : JLabel = scala.compiletime.uninitialized

    private var colorAtActionJButton : JButton = scala.compiletime.uninitialized

    private var colorAtActionJDialog : JDialog = scala.compiletime.uninitialized

    private var colorAtXJTextField : JTextField = scala.compiletime.uninitialized

    private var colorAtYJTextField : JTextField = scala.compiletime.uninitialized

    private var colorRangeJLabel : JLabel = scala.compiletime.uninitialized

    private var greenJLabel : JLabel = scala.compiletime.uninitialized

    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    private var locationJLabel : JLabel = scala.compiletime.uninitialized

    private var maxBlueJTextField : JTextField = scala.compiletime.uninitialized

    private var maxGreenJTextField : JTextField = scala.compiletime.uninitialized

    private var maxJLabel : JLabel = scala.compiletime.uninitialized

    private var maxRedJTextField : JTextField = scala.compiletime.uninitialized

    private var minBlueJTextField : JTextField = scala.compiletime.uninitialized

    private var minGreenJTextField : JTextField = scala.compiletime.uninitialized

    private var minJLabel : JLabel = scala.compiletime.uninitialized

    private var minRedJTextField : JTextField = scala.compiletime.uninitialized

    private var okJButton : JButton = scala.compiletime.uninitialized

    private var redJLabel : JLabel = scala.compiletime.uninitialized

    private var titleJLabel : JLabel = scala.compiletime.uninitialized

    private var xJLabel : JLabel = scala.compiletime.uninitialized

    private var yJLabel : JLabel = scala.compiletime.uninitialized

    /** Creates new form ColorAtActionJPanel */
    //Constructor
    {
        val colorAtActionScriptConditionInterface : ColorAtActionScriptConditionInterface = param_colorAtActionScriptConditionInterface
        this.logUtil.putF(this.commonStrings.START, this, this.commonStrings.CONSTRUCTOR)
        this.initComponents()
        this.colorAtActionScriptConditionInterface = colorAtActionScriptConditionInterface
        this.set()
    }

    private def set() : Unit = {
        var colorRangeInterface : ColorRangeInterface = this.colorAtActionScriptConditionInterface.getColorRangeInterface()
        this.getMinRedJTextField().setText(Integer.toString(colorRangeInterface.getMinRed()))
        this.getMaxRedJTextField().setText(Integer.toString(colorRangeInterface.getMaxRed()))
        this.getMinGreenJTextField().setText(Integer.toString(colorRangeInterface.getMinGreen()))
        this.getMaxGreenJTextField().setText(Integer.toString(colorRangeInterface.getMaxGreen()))
        this.getMinBlueJTextField().setText(Integer.toString(colorRangeInterface.getMinBlue()))
        this.getMaxBlueJTextField().setText(Integer.toString(colorRangeInterface.getMaxBlue()))
        this.getColorAtXJTextField().setText(Integer.toString(this.colorAtActionScriptConditionInterface.getPoint().x))
        this.getColorAtYJTextField().setText(Integer.toString(this.colorAtActionScriptConditionInterface.getPoint().y))
        this.colorAtActionScriptConditionInterface.log()
    }

    private def update() : Unit = {
        var colorRangeInterface : ColorRangeInterface = this.colorAtActionScriptConditionInterface.getColorRangeInterface()
        colorRangeInterface.setMinRed(Integer.valueOf(this.getMinRedJTextField().getText()).intValue())
        colorRangeInterface.setMaxRed(Integer.valueOf(this.getMaxRedJTextField().getText()).intValue())
        colorRangeInterface.setMinGreen(Integer.valueOf(this.getMinGreenJTextField().getText()).intValue())
        colorRangeInterface.setMaxGreen(Integer.valueOf(this.getMaxGreenJTextField().getText()).intValue())
        colorRangeInterface.setMinBlue(Integer.valueOf(this.getMinBlueJTextField().getText()).intValue())
        colorRangeInterface.setMaxBlue(Integer.valueOf(this.getMaxBlueJTextField().getText()).intValue())
        var xString : String = this.getColorAtXJTextField().getText()
        if (!StringValidationUtil.getInstance().isEmpty(xString) && StringValidationUtil.getInstance().isNumber(xString)) {
            this.colorAtActionScriptConditionInterface.getPoint().x = Integer.parseInt(xString)
        }
        var yString : String = this.getColorAtYJTextField().getText()
        if (!StringValidationUtil.getInstance().isEmpty(yString) && StringValidationUtil.getInstance().isNumber(yString)) {
            this.colorAtActionScriptConditionInterface.getPoint().y = Integer.parseInt(xString)
        }
        this.colorAtActionScriptConditionInterface.log()
    }

    def getColorAtXJTextField() : JTextField = {
        return this.colorAtXJTextField
    }

    def setColorAtXJTextField(colorAtXJTextField : JTextField) : Unit = {
        this.colorAtXJTextField = colorAtXJTextField
    }

    def getColorAtYJTextField() : JTextField = {
        return this.colorAtYJTextField
    }

    def setColorAtYJTextField(colorAtYJTextField : JTextField) : Unit = {
        this.colorAtYJTextField = colorAtYJTextField
    }

    def getMaxBlueJTextField() : JTextField = {
        return this.maxBlueJTextField
    }

    def setMaxBlueJTextField(maxBlueJTextField : JTextField) : Unit = {
        this.maxBlueJTextField = maxBlueJTextField
    }

    def getMaxGreenJTextField() : JTextField = {
        return this.maxGreenJTextField
    }

    def setMaxGreenJTextField(maxGreenJTextField : JTextField) : Unit = {
        this.maxGreenJTextField = maxGreenJTextField
    }

    def getMaxRedJTextField() : JTextField = {
        return this.maxRedJTextField
    }

    def setMaxRedJTextField(maxRedJTextField : JTextField) : Unit = {
        this.maxRedJTextField = maxRedJTextField
    }

    def getMinBlueJTextField() : JTextField = {
        return this.minBlueJTextField
    }

    def setMinBlueJTextField(minBlueJTextField : JTextField) : Unit = {
        this.minBlueJTextField = minBlueJTextField
    }

    def getMinGreenJTextField() : JTextField = {
        return this.minGreenJTextField
    }

    def setMinGreenJTextField(minGreenJTextField : JTextField) : Unit = {
        this.minGreenJTextField = minGreenJTextField
    }

    def getMinRedJTextField() : JTextField = {
        return this.minRedJTextField
    }

    def setMinRedJTextField(minRedJTextField : JTextField) : Unit = {
        this.minRedJTextField = minRedJTextField
    }

    def getYJLabel() : JLabel = {
        return this.yJLabel
    }

    def setYJLabel(yJLabel : JLabel) : Unit = {
        this.yJLabel = yJLabel
    }

    def getColorAtActionJDialog() : JDialog = {
        return this.colorAtActionJDialog
    }

    def setColorAtActionJDialog(colorAtActionJDialog : JDialog) : Unit = {
        this.colorAtActionJDialog = colorAtActionJDialog
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.colorAtActionJDialog = new JDialog()
        this.titleJLabel = new JLabel()
        this.locationJLabel = new JLabel()
        this.colorAtXJTextField = new JTextField()
        this.xJLabel = new JLabel()
        this.yJLabel = new JLabel()
        this.colorAtYJTextField = new JTextField()
        this.colorRangeJLabel = new JLabel()
        this.redJLabel = new JLabel()
        this.minJLabel = new JLabel()
        this.maxJLabel = new JLabel()
        this.greenJLabel = new JLabel()
        this.blueJLabel = new JLabel()
        this.minRedJTextField = new JTextField()
        this.maxRedJTextField = new JTextField()
        this.maxGreenJTextField = new JTextField()
        this.minBlueJTextField = new JTextField()
        this.maxBlueJTextField = new JTextField()
        this.okJButton = new JButton()
        this.minGreenJTextField = new JTextField()
        this.colorAtActionJButton = new JButton()
        this.jLabel1 = new JLabel()
        this.colorAtActionJDialog.setMinimumSize(new Dimension(350, 250))
        this.titleJLabel.setText("              Color At Action Options            ")
        this.locationJLabel.setText("Location:")
        this.xJLabel.setText("X:")
        this.yJLabel.setText("Y:")
        this.colorRangeJLabel.setText("Color Range")
        this.redJLabel.setText("Red:")
        this.minJLabel.setText("Minimum")
        this.maxJLabel.setText("Maximum")
        this.greenJLabel.setText("Green:")
        this.blueJLabel.setText("Blue:")
        this.okJButton.setText("OK")
        this.okJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    okJButtonActionPerformed(evt)
                }

            })
        var colorAtActionJDialogLayout : GroupLayout = new GroupLayout(this.colorAtActionJDialog.getContentPane())
        this.colorAtActionJDialog.getContentPane().setLayout(colorAtActionJDialogLayout)
        colorAtActionJDialogLayout.setHorizontalGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(colorAtActionJDialogLayout.createSequentialGroup().addContainerGap().addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(colorAtActionJDialogLayout.createSequentialGroup().addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(okJButton).addGroup(colorAtActionJDialogLayout.createSequentialGroup().addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(colorAtActionJDialogLayout.createSequentialGroup().addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(blueJLabel).addComponent(greenJLabel).addComponent(redJLabel).addComponent(colorRangeJLabel)).addGap(29, 29, 29)).addGroup(GroupLayout.Alignment.TRAILING, colorAtActionJDialogLayout.createSequentialGroup().addComponent(locationJLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).addComponent(xJLabel).addGap(18, 18, 18))).addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(minBlueJTextField, GroupLayout.DEFAULT_SIZE, 40, _root_.java.lang.Short.MAX_VALUE).addComponent(minGreenJTextField, GroupLayout.DEFAULT_SIZE, 40, _root_.java.lang.Short.MAX_VALUE).addComponent(minJLabel, GroupLayout.Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).addComponent(minRedJTextField, GroupLayout.DEFAULT_SIZE, 40, _root_.java.lang.Short.MAX_VALUE).addComponent(colorAtXJTextField, GroupLayout.DEFAULT_SIZE, 40, _root_.java.lang.Short.MAX_VALUE)).addGap(16, 16, 16))).addGap(6, 6, 6).addComponent(yJLabel).addGap(24, 24, 24).addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(maxJLabel, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).addGroup(GroupLayout.Alignment.LEADING, colorAtActionJDialogLayout.createSequentialGroup().addGap(1, 1, 1).addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(maxBlueJTextField, GroupLayout.Alignment.TRAILING).addComponent(maxRedJTextField, GroupLayout.Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 43, _root_.java.lang.Short.MAX_VALUE).addComponent(maxGreenJTextField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 43, GroupLayout.PREFERRED_SIZE))).addComponent(colorAtYJTextField, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 44, _root_.java.lang.Short.MAX_VALUE)).addGap(22, 22, 22)).addGroup(GroupLayout.Alignment.TRAILING, colorAtActionJDialogLayout.createSequentialGroup().addComponent(titleJLabel).addGap(33, 33, 33)))))
        colorAtActionJDialogLayout.setVerticalGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(colorAtActionJDialogLayout.createSequentialGroup().addContainerGap().addComponent(titleJLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(colorAtActionJDialogLayout.createSequentialGroup().addGap(15, 15, 15).addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(xJLabel).addComponent(locationJLabel).addComponent(colorAtXJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(yJLabel)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(minJLabel).addComponent(colorRangeJLabel)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(minRedJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(redJLabel)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(greenJLabel).addComponent(minGreenJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(colorAtActionJDialogLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(blueJLabel).addComponent(minBlueJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 17, _root_.java.lang.Short.MAX_VALUE).addComponent(okJButton)).addGroup(colorAtActionJDialogLayout.createSequentialGroup().addGap(14, 14, 14).addComponent(colorAtYJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(maxJLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(maxRedJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(maxGreenJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(maxBlueJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))).addContainerGap()))
        setPreferredSize(new Dimension(100, 0))
        this.colorAtActionJButton.setText("Edit")
        this.colorAtActionJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    colorAtActionJButtonActionPerformed(evt)
                }

            })
        this.jLabel1.setText("Color At:")
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(jLabel1).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 15, _root_.java.lang.Short.MAX_VALUE).addComponent(colorAtActionJButton)))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(colorAtActionJButton)))
    }

    // </editor-fold>//GEN-END:initComponents
    private def okJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.update()
        this.getColorAtActionJDialog().setVisible(false)
    }

    //GEN-LAST:event_okJButtonActionPerformed
    private def colorAtActionJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.getColorAtActionJDialog().setVisible(true)
    }

}

object ColorAtActionScriptConditionJPanel {
}


