/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.image.gui

import _root_.java.awt.image.BufferedImage
import _root_.java.io.File
import _root_.javax.swing.*
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.io.file.FileWrapperUtil
import _root_.org.allbinary.logic.string.StringMaker
import _root_.org.allbinary.logic.string.StringUtil
import _root_.org.allbinary.media.image.ImagePersistanceUtil
import _root_.org.allbinary.media.image.ImageProcessorInput
import _root_.org.allbinary.media.image.ImageProcessorInputCompositeInterface
import _root_.org.allbinary.media.image.ImageStrings
import _root_.org.allbinary.media.image.ImageUnifierCell
import _root_.org.allbinary.media.image.ImageUnifierProperties
import _root_.org.allbinary.media.image.ImageUnifierUtil
import _root_.org.allbinary.media.image.ImageUtil
import _root_.org.allbinary.media.image.ImagesRatioUtil
import _root_.org.allbinary.string.CommonPhoneStrings
import _root_.org.allbinary.string.CommonSeps
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.Dimension
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.java.awt.event.KeyAdapter
import _root_.java.awt.event.KeyEvent
import _root_.java.beans.PropertyChangeEvent
import _root_.java.beans.PropertyChangeListener
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JLabel
import _root_.javax.swing.JList
import _root_.javax.swing.JPanel
import _root_.javax.swing.JScrollPane
import _root_.javax.swing.JTextField
import _root_.javax.swing.LayoutStyle

class ImageUnifierJPanel(param_imageProcessorInput : ImageProcessorInput) extends JPanel with ImageProcessorInputCompositeInterface {

    val logUtil : LogUtil = LogUtil.getInstance()

    private val commonStrings : CommonStrings = CommonStrings.getInstance()

    private val imageStrings : ImageStrings = ImageStrings.getInstance()

    private val imagesRatioUtil : ImagesRatioUtil = ImagesRatioUtil.getInstance()

    private var imageProcessorInput : ImageProcessorInput = scala.compiletime.uninitialized

    private var icon : Array[ImageIconUnique] = scala.compiletime.uninitialized

    private var imageUnifierProperties : ImageUnifierProperties = scala.compiletime.uninitialized

    private var result : BufferedImage = scala.compiletime.uninitialized

    private var isImageFillIn : Boolean = true

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var avgRatioJTextField : JTextField = scala.compiletime.uninitialized

    private var cellHeightJTextField : JTextField = scala.compiletime.uninitialized

    private var cellRatioJTextField : JTextField = scala.compiletime.uninitialized

    private var cellWidthJTextField : JTextField = scala.compiletime.uninitialized

    private var columnsJTextField : JTextField = scala.compiletime.uninitialized

    private var downJButton : JButton = scala.compiletime.uninitialized

    private var fudgeItJButton : JButton = scala.compiletime.uninitialized

    private var imageJList : JList[Object] = scala.compiletime.uninitialized

    private var jButton1 : JButton = scala.compiletime.uninitialized

    private var jButton2 : JButton = scala.compiletime.uninitialized

    private var jButtonOrder : JButton = scala.compiletime.uninitialized

    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    private var jLabel2 : JLabel = scala.compiletime.uninitialized

    private var jLabel3 : JLabel = scala.compiletime.uninitialized

    private var jLabel4 : JLabel = scala.compiletime.uninitialized

    private var jLabel5 : JLabel = scala.compiletime.uninitialized

    private var jLabel6 : JLabel = scala.compiletime.uninitialized

    private var jPanel1 : JPanel = scala.compiletime.uninitialized

    private var jScrollPane1 : JScrollPane = scala.compiletime.uninitialized

    private var jScrollPane2 : JScrollPane = scala.compiletime.uninitialized

    private var rowsJTextField : JTextField = scala.compiletime.uninitialized

    private var upJButton : JButton = scala.compiletime.uninitialized

    //Constructor
    {
        val imageProcessorInput : ImageProcessorInput = param_imageProcessorInput
        this.initComponents()
        this.setImageProcessorInput(imageProcessorInput)
    }

    def init() : Unit = {
        try {
            val imageProcessorInput : ImageProcessorInput = this.getImageProcessorInput()
            val bufferedImageArray : Array[BufferedImage] = imageProcessorInput.getBufferedImageArray()
            this.icon = new Array[ImageIconUnique](bufferedImageArray.length)
            val defaultListModel : DefaultListModel[Object] = new DefaultListModel()

            {
                var index : Int = 0
                while (index < bufferedImageArray.length) {
                    val width : Double = bufferedImageArray(index).getWidth()
                    val height : Double = bufferedImageArray(index).getHeight()
                    val newWidth : Int = 52
                    val oldRatio : Double = width / height
                    val newHeight : Int = (newWidth / oldRatio).toInt
                    val iconBufferedImage : BufferedImage = ImageUtil.getInstance().createBufferedImage(bufferedImageArray(index), newWidth, newHeight, true)
                    this.icon(index) = new ImageIconUnique(iconBufferedImage, index)
                    defaultListModel.addElement(this.icon(index))
                    index += 1
                }
            }
            this.imageJList.setModel(defaultListModel)
            this.updateOnPropertiesChange()
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, this.commonStrings.INIT, e)
            }
        }
    }

    private def updateImage() : Unit = {
        try {
            val bufferedImageArray : Array[BufferedImage] = this.getImageProcessorInput().getBufferedImageArray()
            val tempBufferedImageArray : Array[BufferedImage] = new Array[BufferedImage](bufferedImageArray.length)

            {
                var index : Int = 0
                while (index < bufferedImageArray.length) {
                    val indexedImageIcon : ImageIconUnique = this.imageJList.getModel().getElementAt(index).asInstanceOf[ImageIconUnique]
                    val bufferedImage : BufferedImage = ImageUtil.getInstance().createBufferedImage(bufferedImageArray(indexedImageIcon.getId()), this.imageUnifierProperties.getImageUnifierCell().getWidth(), this.imageUnifierProperties.getImageUnifierCell().getHeight(), false)
                    tempBufferedImageArray(index) = bufferedImage
                    index += 1
                }
            }
            var totalImages : Int = this.imageUnifierProperties.getRows() * this.imageUnifierProperties.getColumns()
            var averageRatio : Double = this.imagesRatioUtil.getAverage(tempBufferedImageArray, totalImages)
            var averageRatioString : String = new _root_.java.lang.Double(averageRatio).toString()
            if (averageRatioString.length() > 4) {
                averageRatioString = averageRatioString.substring(0, 4)
            }
            this.avgRatioJTextField.setText(averageRatioString)
            //new BasicTextJDialog("Your image ratio average does not match your selected").setVisible(false);
            this.fudgeItJButton.setEnabled(false)
            if (!this.imagesRatioUtil.isEqual(tempBufferedImageArray, totalImages)) {
                //new BasicTextJDialog("Your images have different ratios").setVisible(false);
                if (this.isImageFillIn) {
                    this.fudgeItJButton.setEnabled(true)
                }
            }
            this.updateImage(tempBufferedImageArray)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "updateImage", e)
            }
        }
    }

    private def updateImageWithFudgedImages() : Unit = {
        try {
            val bufferedImageArray : Array[BufferedImage] = this.getImageProcessorInput().getBufferedImageArray()
            val tempBufferedImageArray : Array[BufferedImage] = new Array[BufferedImage](bufferedImageArray.length)

            {
                var index : Int = 0
                while (index < bufferedImageArray.length) {
                    val indexedImageIcon : ImageIconUnique = this.imageJList.getModel().getElementAt(index).asInstanceOf[ImageIconUnique]
                    val bufferedImage : BufferedImage = ImageUtil.getInstance().createBufferedImage(bufferedImageArray(indexedImageIcon.getId()), this.imageUnifierProperties.getImageUnifierCell().getWidth(), this.imageUnifierProperties.getImageUnifierCell().getHeight(), false)
                    tempBufferedImageArray(index) = bufferedImage
                    index += 1
                }
            }
            val totalImages : Int = this.imageUnifierProperties.getRows() * this.imageUnifierProperties.getColumns()
            val averageRatio : Double = this.imagesRatioUtil.getAverage(tempBufferedImageArray, totalImages)
            val fudgedBufferedImageArray : Array[BufferedImage] = imagesRatioUtil.fudge(tempBufferedImageArray, totalImages, averageRatio)
            this.updateImage(fudgedBufferedImageArray)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "updateImageWithFudgedImages", e)
            }
        }
    }

    private def updateImage(tempBufferedImageArray : Array[BufferedImage]) : Unit = {
        this.result = ImageUnifierUtil.getInstance().getImage(tempBufferedImageArray, this.imageUnifierProperties)
        val image : Icon = new ImageIcon(this.result)
        val label : JLabel = new JLabel(image)
        this.jScrollPane2.getViewport().add(label)
        this.updateUI()
    }

    private def updateOnPropertiesChange() : Unit = {
        if ((((this.rowsJTextField.getText().length() > 0) && (this.columnsJTextField.getText().length() > 0)) && (this.cellWidthJTextField.getText().length() > 0)) && (this.cellHeightJTextField.getText().length() > 0)) {
            this.imageUnifierProperties = new ImageUnifierProperties()
            this.imageUnifierProperties.setRows(new Integer(this.rowsJTextField.getText()))
            this.imageUnifierProperties.setColumns(new Integer(this.columnsJTextField.getText()))
            val imageUnifierCell : ImageUnifierCell = new ImageUnifierCell(new Integer(this.cellWidthJTextField.getText()), new Integer(this.cellHeightJTextField.getText()))
            this.imageUnifierProperties.setImageUnifierCell(imageUnifierCell)
            val cellRatio : Double = (imageUnifierCell.getWidth().toDouble / imageUnifierCell.getHeight())
            var cellRatioString : String = new _root_.java.lang.Double(cellRatio).toString()
            if (cellRatioString.length() > 4) {
                cellRatioString = cellRatioString.substring(0, 4)
            }
            this.cellRatioJTextField.setText(cellRatioString)
            this.updateImage()
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        val commonPhoneStrings : CommonPhoneStrings = CommonPhoneStrings.getInstance()
        this.jScrollPane1 = new JScrollPane()
        this.imageJList = new JList()
        this.jScrollPane2 = new JScrollPane()
        this.jPanel1 = new JPanel()
        this.jButton1 = new JButton()
        this.upJButton = new JButton()
        this.downJButton = new JButton()
        this.fudgeItJButton = new JButton()
        this.jLabel2 = new JLabel()
        this.columnsJTextField = new JTextField()
        this.jLabel1 = new JLabel()
        this.rowsJTextField = new JTextField()
        this.jLabel3 = new JLabel()
        this.cellWidthJTextField = new JTextField()
        this.jLabel4 = new JLabel()
        this.cellHeightJTextField = new JTextField()
        this.jLabel5 = new JLabel()
        this.cellRatioJTextField = new JTextField()
        this.jLabel6 = new JLabel()
        this.avgRatioJTextField = new JTextField()
        this.jButton2 = new JButton()
        this.jButtonOrder = new JButton()
        setMinimumSize(new Dimension(500, 375))
        setPreferredSize(new Dimension(0, 0))
        this.imageJList.setMinimumSize(new Dimension(50, 0))
        this.jScrollPane1.setViewportView(this.imageJList)
        this.jButton1.setText("Save")
        this.jButton1.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    jButton1ActionPerformed(evt)
                }

            })
        this.upJButton.setText("Up")
        this.upJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    upJButtonActionPerformed(evt)
                }

            })
        this.downJButton.setText("Down")
        this.downJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    downJButtonActionPerformed(evt)
                }

            })
        this.fudgeItJButton.setText("Fudge It!")
        this.fudgeItJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    fudgeItJButtonActionPerformed(evt)
                }

            })
        this.jLabel2.setText("Columns:")
        this.columnsJTextField.setText(commonPhoneStrings.TWO)
        this.columnsJTextField.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    columnsJTextFieldActionPerformed(evt)
                }

            })
        this.columnsJTextField.addPropertyChangeListener(new PropertyChangeListener {
                override def propertyChange(evt : PropertyChangeEvent) : Unit = {
                    columnsJTextFieldPropertyChange(evt)
                }

            })
        this.columnsJTextField.addKeyListener(new KeyAdapter {
                override def keyPressed(evt : KeyEvent) : Unit = {
                    columnsJTextFieldKeyPressed(evt)
                }

                def keyTyped(evt : KeyEvent) : Unit = {
                    columnsJTextFieldKeyTyped(evt)
                }

            })
        this.jLabel1.setText("Rows:")
        this.rowsJTextField.setText(commonPhoneStrings.TWO)
        this.rowsJTextField.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    rowsJTextFieldActionPerformed(evt)
                }

            })
        this.jLabel3.setText("Cell Width:")
        this.cellWidthJTextField.setText("200")
        this.cellWidthJTextField.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    cellWidthJTextFieldActionPerformed(evt)
                }

            })
        this.jLabel4.setText("Cell Height:")
        this.cellHeightJTextField.setText("150")
        this.cellHeightJTextField.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    cellHeightJTextFieldActionPerformed(evt)
                }

            })
        this.jLabel5.setText("Cell Ratio:")
        this.cellRatioJTextField.setEditable(false)
        this.jLabel6.setText("Avg Image Ratio:")
        this.avgRatioJTextField.setEditable(false)
        this.jButton2.setText(this.commonStrings.UPDATE)
        this.jButton2.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    jButton2ActionPerformed(evt)
                }

            })
        this.jButtonOrder.setText("Order")
        this.jButtonOrder.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    jButtonOrderActionPerformed(evt)
                }

            })
        var jPanel1Layout : GroupLayout = new GroupLayout(this.jPanel1)
        this.jPanel1.setLayout(jPanel1Layout)
        jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup().addContainerGap().addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(jButton1, GroupLayout.DEFAULT_SIZE, 151, _root_.java.lang.Short.MAX_VALUE).addGroup(jPanel1Layout.createSequentialGroup().addComponent(upJButton, GroupLayout.PREFERRED_SIZE, 71, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 10, _root_.java.lang.Short.MAX_VALUE).addComponent(downJButton, GroupLayout.PREFERRED_SIZE, 70, GroupLayout.PREFERRED_SIZE)).addComponent(fudgeItJButton, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 151, _root_.java.lang.Short.MAX_VALUE).addGroup(GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup().addComponent(jLabel3).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 99, GroupLayout.PREFERRED_SIZE)).addGroup(GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup().addComponent(jLabel4).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 96, GroupLayout.PREFERRED_SIZE)).addComponent(avgRatioJTextField, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 151, _root_.java.lang.Short.MAX_VALUE).addComponent(jLabel6, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 151, _root_.java.lang.Short.MAX_VALUE).addComponent(cellRatioJTextField, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 151, _root_.java.lang.Short.MAX_VALUE).addComponent(jLabel5, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 151, _root_.java.lang.Short.MAX_VALUE).addComponent(cellHeightJTextField, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 151, _root_.java.lang.Short.MAX_VALUE).addComponent(cellWidthJTextField, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 151, _root_.java.lang.Short.MAX_VALUE).addComponent(jButton2, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 151, _root_.java.lang.Short.MAX_VALUE).addGroup(GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup().addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel2).addComponent(jLabel1)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(rowsJTextField, GroupLayout.DEFAULT_SIZE, 103, _root_.java.lang.Short.MAX_VALUE).addGroup(jPanel1Layout.createSequentialGroup().addComponent(columnsJTextField, GroupLayout.DEFAULT_SIZE, 102, _root_.java.lang.Short.MAX_VALUE).addGap(1, 1, 1)))).addComponent(jButtonOrder, GroupLayout.DEFAULT_SIZE, 151, _root_.java.lang.Short.MAX_VALUE)).addContainerGap()))
        jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jPanel1Layout.createSequentialGroup().addContainerGap().addComponent(jButton1).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(upJButton).addComponent(downJButton)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jButtonOrder).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(fudgeItJButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel2).addComponent(columnsJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(rowsJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel3).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(cellWidthJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel4).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(cellHeightJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jButton2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel5).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE).addComponent(cellRatioJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addGap(7, 7, 7).addComponent(jLabel6).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(avgRatioJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addGap(66, 66, 66)))
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 84, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jScrollPane2, GroupLayout.DEFAULT_SIZE, 527, _root_.java.lang.Short.MAX_VALUE)))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup().addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(jPanel1, GroupLayout.Alignment.LEADING, 0, 445, _root_.java.lang.Short.MAX_VALUE).addComponent(jScrollPane2, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 445, _root_.java.lang.Short.MAX_VALUE).addComponent(jScrollPane1, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 445, _root_.java.lang.Short.MAX_VALUE)).addContainerGap()))
    }

    // </editor-fold>//GEN-END:initComponents
    private def jButton2ActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_jButton2ActionPerformed
        this.updateOnPropertiesChange()
    }

    //GEN-LAST:event_jButton2ActionPerformed
    private def columnsJTextFieldKeyPressed(evt : KeyEvent) : Unit = {
    }

    //GEN-LAST:event_columnsJTextFieldKeyPressed
    private def columnsJTextFieldKeyTyped(evt : KeyEvent) : Unit = {
    }

    //GEN-LAST:event_columnsJTextFieldKeyTyped
    private def columnsJTextFieldPropertyChange(evt : PropertyChangeEvent) : Unit = {
    }

    //GEN-LAST:event_columnsJTextFieldPropertyChange
    private def fudgeItJButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_fudgeItJButtonActionPerformed
        this.updateImageWithFudgedImages()
    }

    //GEN-LAST:event_fudgeItJButtonActionPerformed
    private def cellHeightJTextFieldActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_cellHeightJTextFieldActionPerformed
        this.updateOnPropertiesChange()
    }

    //GEN-LAST:event_cellHeightJTextFieldActionPerformed
    private def cellWidthJTextFieldActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_cellWidthJTextFieldActionPerformed
        this.updateOnPropertiesChange()
    }

    //GEN-LAST:event_cellWidthJTextFieldActionPerformed
    private def columnsJTextFieldActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_columnsJTextFieldActionPerformed
        this.updateOnPropertiesChange()
    }

    //GEN-LAST:event_columnsJTextFieldActionPerformed
    private def rowsJTextFieldActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_rowsJTextFieldActionPerformed
        this.updateOnPropertiesChange()
    }

    //GEN-LAST:event_rowsJTextFieldActionPerformed
    private def jButton1ActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        try {
            val fileArray : Array[File] = this.imageProcessorInput.getFiles()
            val file : File = fileArray(0)
            var filePath : String = file.getAbsolutePath()
            val extensionIndex : Int = filePath.indexOf(this.imageStrings.PNG_EXTENSION)
            filePath = new StringMaker().append(filePath.substring(0, extensionIndex)).append(CommonSeps.getInstance().UNDERSCORE).appendint(this.imageUnifierProperties.getColumns()).append("_By_").appendint(this.imageUnifierProperties.getRows()).append("_Unified").append(this.imageStrings.PNG_EXTENSION).toString()
            this.logUtil.putF("New File Path: " + filePath, this, StringUtil.getInstance().EMPTY_STRING)
            val outputFile : File = new File(filePath)
            ImagePersistanceUtil.getInstance().saveWithBatik(FileWrapperUtil.wrapFile(outputFile), this.result)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "jButton1ActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_jButton1ActionPerformed
    private def downJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        var index : Int = this.imageJList.getSelectedIndex()
        var defaultListModel : DefaultListModel[Object] = this.imageJList.getModel().asInstanceOf[DefaultListModel[Object]]
        if ((index >= 0) && ((index + 1) < defaultListModel.size())) {
            var indexedImageIcon : ImageIconUnique = defaultListModel.remove(index).asInstanceOf[ImageIconUnique]
            defaultListModel.insertElementAt(indexedImageIcon, index + 1)
            this.imageJList.setSelectedIndex(index + 1)
            this.updateImage()
        }
    }

    //GEN-LAST:event_downJButtonActionPerformed
    private def upJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        var index : Int = this.imageJList.getSelectedIndex()
        if (index > 0) {
            var defaultListModel : DefaultListModel[Object] = this.imageJList.getModel().asInstanceOf[DefaultListModel[Object]]
            var indexedImageIcon : ImageIconUnique = defaultListModel.remove(index).asInstanceOf[ImageIconUnique]
            defaultListModel.insertElementAt(indexedImageIcon, index - 1)
            this.imageJList.setSelectedIndex(index - 1)
            this.updateImage()
        }
    }

    //GEN-LAST:event_upJButtonActionPerformed
    private def jButtonOrderActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_jButtonOrderActionPerformed
        var defaultListModel : DefaultListModel[Object] = this.imageJList.getModel().asInstanceOf[DefaultListModel[Object]]
        var size : Int = defaultListModel.size()
        var last : Int = size - 1

        {
            var index : Int = last
            while (index >= 0) {
                var indexedImageIcon : ImageIconUnique = defaultListModel.remove(last).asInstanceOf[ImageIconUnique]
                defaultListModel.insertElementAt(indexedImageIcon, last - index)
                index -= 1
            }
        }
        if (size > 0) {
            this.imageJList.setSelectedIndex(0)
            this.updateImage()
        }
    }

    // End of variables declaration//GEN-END:variables
    def getImageProcessorInput() : ImageProcessorInput = {
        return this.imageProcessorInput
    }

    def setImageProcessorInput(imageProcessorInput : ImageProcessorInput) : Unit = {
        this.imageProcessorInput = imageProcessorInput
        this.init()
    }

}

object ImageUnifierJPanel {
}


