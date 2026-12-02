/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.image.gui

import _root_.java.awt.*
import _root_.java.awt.image.BufferedImage
import _root_.java.awt.image.RenderedImage
import _root_.java.io.File
import _root_.javax.imageio.ImageIO
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.string.StringMaker
import _root_.org.allbinary.media.image.ImageJ2SERotationUtil
import _root_.org.allbinary.media.image.ImageProcessorInput
import _root_.org.allbinary.media.image.ImageProcessorInputCompositeInterface
import _root_.org.allbinary.media.image.ImageStrings
import _root_.org.allbinary.string.CommonPhoneStrings
import _root_.org.allbinary.string.CommonSeps
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.DefaultComboBoxModel
import _root_.javax.swing.JButton
import _root_.javax.swing.JCheckBox
import _root_.javax.swing.JComboBox
import _root_.javax.swing.JLabel
import _root_.javax.swing.JPanel

class RotationSpriteImageJPanel(param_imageProcessorInput : ImageProcessorInput) extends JPanel() with ImageProcessorInputCompositeInterface {

    val logUtil : LogUtil = LogUtil.getInstance()

    private val commonStrings : CommonStrings = CommonStrings.getInstance()

    private val imageStrings : ImageStrings = ImageStrings.getInstance()

    private var imageProcessorInput : ImageProcessorInput = scala.compiletime.uninitialized

    private var result : BufferedImage = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var generateJButton : JButton = scala.compiletime.uninitialized

    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    private var jLabel2 : JLabel = scala.compiletime.uninitialized

    private var jLabel3 : JLabel = scala.compiletime.uninitialized

    private var jPanel1 : JPanel = scala.compiletime.uninitialized

    private var jPanel2 : JPanel = scala.compiletime.uninitialized

    private var jPanel3 : JPanel = scala.compiletime.uninitialized

    private var totalAngleJComboBox : JComboBox[Object] = scala.compiletime.uninitialized

    private var totalFramesJComboBox : JComboBox[Object] = scala.compiletime.uninitialized

    private var writeOverOriginalJCheckBox : JCheckBox = scala.compiletime.uninitialized

    //Constructor
    {
        val imageProcessorInput : ImageProcessorInput = param_imageProcessorInput
        this.initComponents()
        this.imageProcessorInput = imageProcessorInput
    }

    def process() : Unit = {
        new Thread {
                override def run() : Unit = {
                    val logUtil : LogUtil = LogUtil.getInstance()
                    try {
                        var generatedBufferedImageArray : Array[BufferedImage] = null
                        var imageProcessorInput : ImageProcessorInput = RotationSpriteImageJPanel.this.getImageProcessorInput()
                        var bufferedImageArray : Array[BufferedImage] = imageProcessorInput.getBufferedImageArray()

                        {
                            var index : Int = 0
                            while (index < bufferedImageArray.length) {
                                var totalFrames : Integer = Integer.valueOf(RotationSpriteImageJPanel.this.totalFramesJComboBox.getSelectedItem().asInstanceOf[String])
                                var totalAngle : Integer = Integer.valueOf(RotationSpriteImageJPanel.this.totalAngleJComboBox.getSelectedItem().asInstanceOf[String])
                                generatedBufferedImageArray = ImageJ2SERotationUtil.getInstance().getRotatedImages(bufferedImageArray(index), totalFrames, totalAngle)
                                RotationSpriteImageJPanel.this.result = ImageJ2SERotationUtil.getInstance().createSpriteImage(generatedBufferedImageArray)
                                RotationSpriteImageJPanel.this.getParent().repaint()
                                var file : File = imageProcessorInput.getFiles()(index)
                                if (!RotationSpriteImageJPanel.this.writeOverOriginalJCheckBox.isSelected()) {
                                    var filePath : String = file.getAbsolutePath()
                                    val extensionIndex : Int = filePath.indexOf(imageStrings.PNG_EXTENSION)
                                    filePath = new StringMaker().append(filePath.substring(0, extensionIndex)).append(CommonSeps.getInstance().UNDERSCORE).append("sprite").append(imageStrings.PNG_EXTENSION).toString()
                                    logUtil.putF("New File Path: " + filePath, this, commonStrings.RUN)
                                    file = new File(filePath)
                                }
                                var isWritten : Boolean = ImageIO.write(RotationSpriteImageJPanel.this.result.asInstanceOf[RenderedImage], imageStrings.PNG, file)
                                logUtil.putF((("File: " + file) + " Wrote: ") + isWritten, this, commonStrings.RUN)
                                index += 1
                            }
                        }
                    } catch {
                        case e : Exception => {
                            logUtil.put(commonStrings.EXCEPTION, this, commonStrings.RUN, e)
                        }
                    }
                }

            }.start()
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.jPanel1 = new JPanel {
                override def paint(graphics : Graphics) : Unit = {
                    if (RotationSpriteImageJPanel.this.result != null) {
                        graphics.drawImage(RotationSpriteImageJPanel.this.result, 0, 0, RotationSpriteImageJPanel.this.result.getWidth(null), RotationSpriteImageJPanel.this.result.getHeight(null), null)
                    }
                }

            }
        this.jPanel2 = new JPanel()
        this.totalFramesJComboBox = new JComboBox()
        this.jLabel1 = new JLabel()
        this.generateJButton = new JButton()
        this.totalAngleJComboBox = new JComboBox()
        this.jLabel3 = new JLabel()
        this.writeOverOriginalJCheckBox = new JCheckBox()
        this.jPanel3 = new JPanel()
        this.jLabel2 = new JLabel()
        var jPanel1Layout : _root_.org.jdesktop.layout.GroupLayout = new _root_.org.jdesktop.layout.GroupLayout(this.jPanel1)
        this.jPanel1.setLayout(jPanel1Layout)
        jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(0, 436, _root_.java.lang.Short.MAX_VALUE))
        jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(0, 227, _root_.java.lang.Short.MAX_VALUE))
        this.totalFramesJComboBox.setModel(new DefaultComboBoxModel[Object](Array[String](CommonPhoneStrings.getInstance().FOUR, CommonPhoneStrings.getInstance().NINE, "18", "20", "36").asInstanceOf[Array[Object]]))
        this.jLabel1.setText("Total Frames:")
        this.generateJButton.setText("Generate")
        this.generateJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    generateJButtonActionPerformed(evt)
                }

            })
        this.totalAngleJComboBox.setModel(new DefaultComboBoxModel[Object](Array[String]("360", "90").asInstanceOf[Array[Object]]))
        this.totalAngleJComboBox.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    totalAngleJComboBoxActionPerformed(evt)
                }

            })
        this.jLabel3.setText("Total Angle:")
        //writeOverOriginalJCheckBox.setSelected(true);
        this.writeOverOriginalJCheckBox.setText("Write Over Original")
        var jPanel2Layout : _root_.org.jdesktop.layout.GroupLayout = new _root_.org.jdesktop.layout.GroupLayout(this.jPanel2)
        this.jPanel2.setLayout(jPanel2Layout)
        jPanel2Layout.setHorizontalGroup(jPanel2Layout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(jPanel2Layout.createSequentialGroup().add(8, 8, 8).add(jLabel1).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(totalFramesJComboBox, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(jLabel3).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(totalAngleJComboBox, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(writeOverOriginalJCheckBox).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(generateJButton).addContainerGap(_root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE)))
        jPanel2Layout.setVerticalGroup(jPanel2Layout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(jPanel2Layout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.BASELINE).add(jLabel1).add(totalFramesJComboBox, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE).add(generateJButton).add(totalAngleJComboBox, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE).add(jLabel3).add(writeOverOriginalJCheckBox)))
        this.jLabel2.setText("Results:")
        var jPanel3Layout : _root_.org.jdesktop.layout.GroupLayout = new _root_.org.jdesktop.layout.GroupLayout(this.jPanel3)
        this.jPanel3.setLayout(jPanel3Layout)
        jPanel3Layout.setHorizontalGroup(jPanel3Layout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(jPanel3Layout.createSequentialGroup().add(jLabel2).addContainerGap(377, _root_.java.lang.Short.MAX_VALUE)))
        jPanel3Layout.setVerticalGroup(jPanel3Layout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(jLabel2))
        var layout : _root_.org.jdesktop.layout.GroupLayout = new _root_.org.jdesktop.layout.GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(_root_.org.jdesktop.layout.GroupLayout.TRAILING, jPanel2, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).add(layout.createSequentialGroup().addContainerGap().add(jPanel3, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).addContainerGap()).add(jPanel1, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE))
        layout.setVerticalGroup(layout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(layout.createSequentialGroup().add(jPanel2, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.UNRELATED).add(jPanel3, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(jPanel1, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE)))
    }

    // </editor-fold>//GEN-END:initComponents
    private def generateJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.process()
    }

    //GEN-LAST:event_generateJButtonActionPerformed
    private def totalAngleJComboBoxActionPerformed(evt : ActionEvent) : Unit = {
    }

    // End of variables declaration//GEN-END:variables
    def getImageProcessorInput() : ImageProcessorInput = {
        return this.imageProcessorInput
    }

    def setImageProcessorInput(imageProcessorInput : ImageProcessorInput) : Unit = {
        this.imageProcessorInput = imageProcessorInput
    }

}

object RotationSpriteImageJPanel {
}


