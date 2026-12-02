/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.image.gui

import _root_.org.allbinary.media.image.analysis.ImageAnalysisResults
import _root_.org.allbinary.media.image.analysis.ImageColorRangeResults
import _root_.org.allbinary.media.image.analysis.ImageColorResults
import _root_.org.allbinary.string.CommonPhoneStrings
import _root_.javax.swing.DefaultComboBoxModel
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JComboBox
import _root_.javax.swing.JLabel
import _root_.javax.swing.JPanel
import _root_.javax.swing.JTextField
import _root_.javax.swing.LayoutStyle

class ImageAnalysisResultsJPanel(param_imageAnalysisResultsArray : Array[ImageAnalysisResults]) extends JPanel {

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var avgBlueJTextField : JTextField = scala.compiletime.uninitialized

    private var avgGreenJTextField : JTextField = scala.compiletime.uninitialized

    private var avgRedJTextField : JTextField = scala.compiletime.uninitialized

    private var jComboBox1 : JComboBox[Object] = scala.compiletime.uninitialized

    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    private var jLabel10 : JLabel = scala.compiletime.uninitialized

    private var jLabel11 : JLabel = scala.compiletime.uninitialized

    private var jLabel12 : JLabel = scala.compiletime.uninitialized

    private var jLabel13 : JLabel = scala.compiletime.uninitialized

    private var jLabel2 : JLabel = scala.compiletime.uninitialized

    private var jLabel3 : JLabel = scala.compiletime.uninitialized

    private var jLabel4 : JLabel = scala.compiletime.uninitialized

    private var jLabel5 : JLabel = scala.compiletime.uninitialized

    private var jLabel6 : JLabel = scala.compiletime.uninitialized

    private var jLabel7 : JLabel = scala.compiletime.uninitialized

    private var jLabel8 : JLabel = scala.compiletime.uninitialized

    private var jLabel9 : JLabel = scala.compiletime.uninitialized

    private var matchingPixelsJTextField : JTextField = scala.compiletime.uninitialized

    private var maxBlueJTextField : JTextField = scala.compiletime.uninitialized

    private var maxGreenJTextField : JTextField = scala.compiletime.uninitialized

    private var maxRedJTextField : JTextField = scala.compiletime.uninitialized

    private var minBlueJTextField : JTextField = scala.compiletime.uninitialized

    private var minGreenJTextField : JTextField = scala.compiletime.uninitialized

    private var minRedJTextField : JTextField = scala.compiletime.uninitialized

    private var percentMatchingJTextField : JTextField = scala.compiletime.uninitialized

    private var totalPixelsJTextField : JTextField = scala.compiletime.uninitialized

    //Constructor
    {
        val imageAnalysisResultsArray : Array[ImageAnalysisResults] = param_imageAnalysisResultsArray
        this.initComponents()
        /*         for(int index = 0; index < imageAnalysisResultsArray.length; index++)         {         }         */
        val imageAnalysisResults : ImageAnalysisResults = imageAnalysisResultsArray(0)
        this.updateImageColorRangeResults(imageAnalysisResults)
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.jLabel1 = new JLabel()
        this.jLabel2 = new JLabel()
        this.jLabel3 = new JLabel()
        this.percentMatchingJTextField = new JTextField()
        this.totalPixelsJTextField = new JTextField()
        this.matchingPixelsJTextField = new JTextField()
        this.jComboBox1 = new JComboBox()
        this.jLabel4 = new JLabel()
        this.jLabel5 = new JLabel()
        this.jLabel6 = new JLabel()
        this.jLabel7 = new JLabel()
        this.avgRedJTextField = new JTextField()
        this.avgGreenJTextField = new JTextField()
        this.avgBlueJTextField = new JTextField()
        this.minGreenJTextField = new JTextField()
        this.jLabel8 = new JLabel()
        this.jLabel9 = new JLabel()
        this.jLabel10 = new JLabel()
        this.minRedJTextField = new JTextField()
        this.minBlueJTextField = new JTextField()
        this.jLabel11 = new JLabel()
        this.jLabel12 = new JLabel()
        this.jLabel13 = new JLabel()
        this.maxRedJTextField = new JTextField()
        this.maxGreenJTextField = new JTextField()
        this.maxBlueJTextField = new JTextField()
        this.jLabel1.setText("Matching Pixels:")
        this.jLabel2.setText("Total Pixels:")
        this.jLabel3.setText("Percent Matching:")
        this.percentMatchingJTextField.setEditable(false)
        this.totalPixelsJTextField.setEditable(false)
        this.matchingPixelsJTextField.setEditable(false)
        this.jComboBox1.setModel(new DefaultComboBoxModel[Object](Array[String](CommonPhoneStrings.getInstance().ONE).asInstanceOf[Array[Object]]))
        this.jComboBox1.setEnabled(false)
        this.jLabel4.setText("Image:")
        this.jLabel5.setText("Average Red:")
        this.jLabel6.setText("Average Green:")
        this.jLabel7.setText("Average Blue:")
        this.avgRedJTextField.setEditable(false)
        this.avgGreenJTextField.setEditable(false)
        this.avgBlueJTextField.setEditable(false)
        this.minGreenJTextField.setEditable(false)
        this.jLabel8.setText("Min Red:")
        this.jLabel9.setText("Min Green:")
        this.jLabel10.setText("Min Blue:")
        this.minRedJTextField.setEditable(false)
        this.minBlueJTextField.setEditable(false)
        this.jLabel11.setText("Max Red:")
        this.jLabel12.setText("Max Green:")
        this.jLabel13.setText("Max Blue:")
        this.maxRedJTextField.setEditable(false)
        this.maxGreenJTextField.setEditable(false)
        this.maxBlueJTextField.setEditable(false)
        var layout : GroupLayout = new GroupLayout(this)
        this.setLayout(layout)
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel3).addComponent(jLabel2).addComponent(jLabel1).addComponent(jLabel5).addComponent(jLabel6).addComponent(jLabel7).addComponent(jLabel4)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jComboBox1, GroupLayout.PREFERRED_SIZE, 81, GroupLayout.PREFERRED_SIZE).addComponent(avgBlueJTextField, GroupLayout.DEFAULT_SIZE, 81, _root_.java.lang.Short.MAX_VALUE).addComponent(avgGreenJTextField, GroupLayout.DEFAULT_SIZE, 81, _root_.java.lang.Short.MAX_VALUE).addComponent(avgRedJTextField, GroupLayout.DEFAULT_SIZE, 81, _root_.java.lang.Short.MAX_VALUE).addComponent(totalPixelsJTextField, GroupLayout.DEFAULT_SIZE, 81, _root_.java.lang.Short.MAX_VALUE).addComponent(percentMatchingJTextField, GroupLayout.DEFAULT_SIZE, 81, _root_.java.lang.Short.MAX_VALUE).addComponent(matchingPixelsJTextField, GroupLayout.DEFAULT_SIZE, 81, _root_.java.lang.Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel12).addComponent(jLabel13).addComponent(jLabel8).addComponent(jLabel9).addComponent(jLabel10).addComponent(jLabel11)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(minRedJTextField, GroupLayout.PREFERRED_SIZE, 82, GroupLayout.PREFERRED_SIZE).addComponent(maxGreenJTextField, GroupLayout.PREFERRED_SIZE, 82, GroupLayout.PREFERRED_SIZE).addComponent(minGreenJTextField, GroupLayout.PREFERRED_SIZE, 82, GroupLayout.PREFERRED_SIZE).addComponent(minBlueJTextField, GroupLayout.PREFERRED_SIZE, 82, GroupLayout.PREFERRED_SIZE).addComponent(maxRedJTextField, GroupLayout.PREFERRED_SIZE, 82, GroupLayout.PREFERRED_SIZE).addComponent(maxBlueJTextField, GroupLayout.PREFERRED_SIZE, 82, GroupLayout.PREFERRED_SIZE)).addContainerGap(18, _root_.java.lang.Short.MAX_VALUE)))
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel4).addComponent(jComboBox1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(matchingPixelsJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel8).addComponent(minRedJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel2).addComponent(totalPixelsJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel9).addComponent(minGreenJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel3).addComponent(percentMatchingJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel10).addComponent(minBlueJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel5).addComponent(avgRedJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel11).addComponent(maxRedJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel6).addComponent(avgGreenJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(maxGreenJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel12)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel7).addComponent(avgBlueJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel13).addComponent(maxBlueJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))))
    }

    // </editor-fold>//GEN-END:initComponents
    private def updateImageColorRangeResults(imageAnalysisResults : ImageAnalysisResults) : Unit = {
        val imageColorRangeResults : ImageColorRangeResults = imageAnalysisResults.getImageColorRangeResults()
        this.matchingPixelsJTextField.setText(new _root_.java.lang.Long(imageColorRangeResults.getMatchingPixelsChecked()).toString())
        this.totalPixelsJTextField.setText(new _root_.java.lang.Long(imageColorRangeResults.getTotalPixelsChecked()).toString())
        this.percentMatchingJTextField.setText(new _root_.java.lang.Float(imageColorRangeResults.getPercent()).toString())
        var imageColorResults : ImageColorResults = imageAnalysisResults.getImageColorResults()
        this.avgRedJTextField.setText(new _root_.java.lang.Float(imageColorResults.getColorAverage().getAvgRed()).toString())
        this.avgGreenJTextField.setText(new _root_.java.lang.Float(imageColorResults.getColorAverage().getAvgGreen()).toString())
        this.avgBlueJTextField.setText(new _root_.java.lang.Float(imageColorResults.getColorAverage().getAvgBlue()).toString())
        this.minRedJTextField.setText(new _root_.java.lang.Long(imageColorResults.getColorRange().getMinRed()).toString())
        this.minGreenJTextField.setText(new _root_.java.lang.Long(imageColorResults.getColorRange().getMinGreen()).toString())
        this.minBlueJTextField.setText(new _root_.java.lang.Long(imageColorResults.getColorRange().getMinBlue()).toString())
        this.maxRedJTextField.setText(new _root_.java.lang.Long(imageColorResults.getColorRange().getMaxRed()).toString())
        this.maxGreenJTextField.setText(new _root_.java.lang.Long(imageColorResults.getColorRange().getMaxGreen()).toString())
        this.maxBlueJTextField.setText(new _root_.java.lang.Long(imageColorResults.getColorRange().getMaxBlue()).toString())
    }

}

object ImageAnalysisResultsJPanel {
}


