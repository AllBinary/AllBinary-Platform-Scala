/*  * AllBinary Open License Version 1  * Copyright (c) 2022 AllBinary  *   * By agreeing to this license you and any business entity you represent are  * legally bound to the AllBinary Open License Version 1 legal agreement.  *   * You may obtain the AllBinary Open License Version 1 legal agreement from  * AllBinary or the root directory of AllBinary's AllBinary Platform repository.  *   * Created By: Travis Berthelot  *   */
/* Generated Code Do Not Modify */
package org.allbinary.image.gui

import _root_.java.awt.*
import _root_.java.awt.image.BufferedImage
import _root_.java.awt.image.RenderedImage
import _root_.java.io.File
import _root_.java.io.IOException
import _root_.javax.imageio.ImageIO
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.string.StringMaker
import _root_.org.allbinary.logic.string.StringUtil
import _root_.org.allbinary.media.image.CanvasExpandUtil
import _root_.org.allbinary.media.image.CanvasTrimUtil
import _root_.org.allbinary.media.image.ImageProcessedVisitor
import _root_.org.allbinary.media.image.ImageProcessorInput
import _root_.org.allbinary.media.image.ImageStrings
import _root_.org.allbinary.string.CommonPhoneStrings
import _root_.org.allbinary.string.CommonSeps
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JCheckBox
import _root_.javax.swing.JLabel
import _root_.javax.swing.JPanel
import _root_.javax.swing.JTextField
import _root_.javax.swing.LayoutStyle

/**  *  * @author User  */
class CanvasImageJPanel(param_imageProcessorInput : ImageProcessorInput) extends JPanel() with ImageProcessedVisitor {

    val logUtil : LogUtil = LogUtil.getInstance()

    private val commonStrings : CommonStrings = CommonStrings.getInstance()

    private val commonSeps : CommonSeps = CommonSeps.getInstance()

    private val imageStrings : ImageStrings = ImageStrings.getInstance()

    private var imageProcessorInput : ImageProcessorInput = scala.compiletime.uninitialized

    private var result : BufferedImage = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var generateJButton : JButton = scala.compiletime.uninitialized

    private var heightReductionTextField : JTextField = scala.compiletime.uninitialized

    private var heightReductionTextField1 : JTextField = scala.compiletime.uninitialized

    private var jLabel4 : JLabel = scala.compiletime.uninitialized

    private var jLabel5 : JLabel = scala.compiletime.uninitialized

    private var jLabel6 : JLabel = scala.compiletime.uninitialized

    private var jLabel7 : JLabel = scala.compiletime.uninitialized

    private var jLabel8 : JLabel = scala.compiletime.uninitialized

    private var jPanel1 : JPanel = scala.compiletime.uninitialized

    private var jPanel2 : JPanel = scala.compiletime.uninitialized

    private var widthReductionTextField : JTextField = scala.compiletime.uninitialized

    private var widthReductionTextField1 : JTextField = scala.compiletime.uninitialized

    private var writeOverOriginalJCheckBox : JCheckBox = scala.compiletime.uninitialized

    //Constructor
    {
        val imageProcessorInput : ImageProcessorInput = param_imageProcessorInput
        initComponents()
        this.imageProcessorInput = imageProcessorInput
    }

    def process() : Unit = {
        new Thread {
                override def run() : Unit = {
                    val logUtil : LogUtil = LogUtil.getInstance()
                    try {
                        val canvasTrimUtil : CanvasTrimUtil = CanvasTrimUtil.getInstance()
                        val canvasExpandUtil : CanvasExpandUtil = CanvasExpandUtil.getInstance()
                        val leftReduction : Int = Integer.valueOf(widthReductionTextField1.getText())
                        val topReduction : Int = Integer.valueOf(heightReductionTextField1.getText())
                        val widthReduction : Int = Integer.valueOf(widthReductionTextField.getText())
                        val heightReduction : Int = Integer.valueOf(heightReductionTextField.getText())
                        if ((((leftReduction <= 0) || (topReduction <= 0)) || (widthReduction <= 0)) || (heightReduction <= 0)) {
                            canvasTrimUtil.process(CanvasImageJPanel.this.getImageProcessorInput(), -leftReduction, -topReduction, -widthReduction, -heightReduction, CanvasImageJPanel.this)
                        } else {
                            canvasExpandUtil.process(CanvasImageJPanel.this.getImageProcessorInput(), leftReduction, topReduction, CanvasImageJPanel.this)
                        }
                    } catch {
                        case e : Exception => {
                            logUtil.put(commonStrings.EXCEPTION, this, commonStrings.RUN, e)
                        }
                    }
                }

            }.start()
    }

    /**      * This method is called from within the constructor to initialize the form.      * WARNING: Do NOT modify this code. The content of this method is always      * regenerated by the Form Editor.      */
    private def initComponents() : Unit = {
        this.writeOverOriginalJCheckBox = new JCheckBox()
        this.jPanel1 = new JPanel {
                override def paint(graphics : Graphics) : Unit = {
                    if (CanvasImageJPanel.this.result != null) {
                        graphics.drawImage(CanvasImageJPanel.this.result, 0, 0, CanvasImageJPanel.this.result.getWidth(null), CanvasImageJPanel.this.result.getHeight(null), null)
                    }
                }

            }
        this.generateJButton = new JButton()
        this.jLabel4 = new JLabel()
        this.jPanel2 = new JPanel()
        this.jLabel5 = new JLabel()
        this.widthReductionTextField = new JTextField()
        this.jLabel6 = new JLabel()
        this.heightReductionTextField = new JTextField()
        this.widthReductionTextField1 = new JTextField()
        this.jLabel7 = new JLabel()
        this.jLabel8 = new JLabel()
        this.heightReductionTextField1 = new JTextField()
        this.writeOverOriginalJCheckBox.setSelected(true)
        this.writeOverOriginalJCheckBox.setText("Write Over Original")
        this.writeOverOriginalJCheckBox.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    writeOverOriginalJCheckBoxActionPerformed(evt)
                }

            })
        var jPanel1Layout : GroupLayout = new GroupLayout(this.jPanel1)
        this.jPanel1.setLayout(jPanel1Layout)
        jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 0, _root_.java.lang.Short.MAX_VALUE))
        jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 196, _root_.java.lang.Short.MAX_VALUE))
        this.generateJButton.setText("Generate")
        this.generateJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    generateJButtonActionPerformed(evt)
                }

            })
        this.jLabel4.setText("Results:")
        this.jLabel5.setText("Right:")
        this.widthReductionTextField.setText(CommonPhoneStrings.getInstance().ZERO)
        this.widthReductionTextField.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    widthReductionTextFieldActionPerformed(evt)
                }

            })
        this.jLabel6.setText("Bottom")
        this.heightReductionTextField.setText(CommonPhoneStrings.getInstance().ZERO)
        this.widthReductionTextField1.setText(CommonPhoneStrings.getInstance().ZERO)
        this.widthReductionTextField1.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    widthReductionTextField1ActionPerformed(evt)
                }

            })
        this.jLabel7.setText("Top")
        this.jLabel8.setText("Left:")
        this.heightReductionTextField1.setText(CommonPhoneStrings.getInstance().ZERO)
        var jPanel2Layout : GroupLayout = new GroupLayout(this.jPanel2)
        this.jPanel2.setLayout(jPanel2Layout)
        jPanel2Layout.setHorizontalGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jPanel2Layout.createSequentialGroup().addContainerGap().addComponent(jLabel8).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(widthReductionTextField1, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel5).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(widthReductionTextField, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel7).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(heightReductionTextField1, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel6).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(heightReductionTextField, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE).addContainerGap(140, _root_.java.lang.Short.MAX_VALUE)))
        jPanel2Layout.setVerticalGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup().addGap(0, 16, _root_.java.lang.Short.MAX_VALUE).addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel6).addComponent(heightReductionTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel8).addComponent(widthReductionTextField1, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE).addComponent(jLabel7).addComponent(heightReductionTextField1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel5).addComponent(widthReductionTextField, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)))))
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(jPanel2, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).addGap(78, 78, 78)).addGroup(layout.createSequentialGroup().addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE)).addGroup(layout.createSequentialGroup().addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel4).addGroup(layout.createSequentialGroup().addComponent(writeOverOriginalJCheckBox).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(generateJButton))).addGap(0, 0, _root_.java.lang.Short.MAX_VALUE))).addContainerGap()))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(jPanel2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(generateJButton).addComponent(writeOverOriginalJCheckBox)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel4).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE)))
    }

    // </editor-fold>//GEN-END:initComponents
    private def writeOverOriginalJCheckBoxActionPerformed(evt : ActionEvent) : Unit = {
    }

    //GEN-LAST:event_writeOverOriginalJCheckBoxActionPerformed
    private def generateJButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_generateJButtonActionPerformed
        this.process()
    }

    //GEN-LAST:event_generateJButtonActionPerformed
    private def widthReductionTextFieldActionPerformed(evt : ActionEvent) : Unit = {
    }

    //GEN-LAST:event_widthReductionTextFieldActionPerformed
    private def widthReductionTextField1ActionPerformed(evt : ActionEvent) : Unit = {
    }

    // End of variables declaration//GEN-END:variables
    def getImageProcessorInput() : ImageProcessorInput = {
        return this.imageProcessorInput
    }

    def setImageProcessorInput(imageProcessorInput : ImageProcessorInput) : Unit = {
        this.imageProcessorInput = imageProcessorInput
    }

    override def visit(generatedBufferedImage : BufferedImage, name : String, index : Int) : Unit = {
        this.logUtil.putF(this.commonStrings.VISIT, this, this.commonStrings.VISIT)
        this.result = generatedBufferedImage
        //);
        this.getParent().repaint()
        var file : File = this.imageProcessorInput.getFiles()(index)
        if (!this.writeOverOriginalJCheckBox.isSelected()) {
            var filePath : String = file.getAbsolutePath()
            val extensionIndex : Int = filePath.indexOf(this.imageStrings.PNG_EXTENSION)
            filePath = new StringMaker().append(filePath.substring(0, extensionIndex)).append(this.commonSeps.UNDERSCORE).append(name).append(this.imageStrings.PNG_EXTENSION).toString()
            file = new File(filePath)
        }
        val isWritten : Boolean = ImageIO.write(CanvasImageJPanel.this.result.asInstanceOf[RenderedImage], imageStrings.PNG, file)
        this.logUtil.putF(new StringMaker().append("File: ").append(StringUtil.getInstance().toString(file)).append(" Wrote: ").appendboolean(isWritten).toString(), this, this.commonStrings.RUN)
    }

}

object CanvasImageJPanel {
}


