/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.input.automation.module.generic.configuration

import _root_.org.allbinary.util.BasicArrayList
import _root_.org.allbinary.util.BasicArrayListD
import _root_.org.allbinary.input.automation.module.generic.configuration.profile.GenericProfile
import _root_.org.allbinary.input.automation.module.generic.configuration.profile.GenericProfileDataWorkerType
import _root_.org.allbinary.input.automation.module.generic.configuration.profile.GenericProfiles
import _root_.org.allbinary.input.automation.module.generic.configuration.profile.actions.GenericProfileActions
import _root_.org.allbinary.input.automation.module.generic.configuration.profile.actions.GenericProfileActionsJPanel
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.string.StringUtil
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.Dimension
import _root_.java.awt.GridLayout
import _root_.java.awt.Insets
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.BorderFactory
import _root_.javax.swing.ButtonGroup
import _root_.javax.swing.GroupLayout
import _root_.javax.swing.JButton
import _root_.javax.swing.JCheckBox
import _root_.javax.swing.JDialog
import _root_.javax.swing.JLabel
import _root_.javax.swing.JList
import _root_.javax.swing.JPanel
import _root_.javax.swing.JRadioButton
import _root_.javax.swing.JScrollPane
import _root_.javax.swing.JTabbedPane
import _root_.javax.swing.JTextField
import _root_.javax.swing.LayoutStyle
import _root_.javax.swing.event.ListSelectionEvent
import _root_.javax.swing.event.ListSelectionListener

/**  *  * @author  USER  */
class GenericModuleConfigurationJPanel() extends JPanel with GenericModuleConfigurationInterface {

    val logUtil : LogUtil = LogUtil.getInstance()

    private val stringUtil : StringUtil = StringUtil.getInstance()

    private val commonStrings : CommonStrings = CommonStrings.getInstance()

    private var genericProfiles : GenericProfiles = scala.compiletime.uninitialized

    private var selectedGenericProfile : GenericProfile = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var blankGenericProfileActionsJPanel : JPanel = scala.compiletime.uninitialized

    private var buttonGroup2 : ButtonGroup = scala.compiletime.uninitialized

    private var captureComparisonJCheckBox : JCheckBox = scala.compiletime.uninitialized

    private var captureMotionAnalysisJCheckBox : JCheckBox = scala.compiletime.uninitialized

    private var deleteProfileJButton : JButton = scala.compiletime.uninitialized

    private var genericJTabbedPane : JTabbedPane = scala.compiletime.uninitialized

    private var genericProfilesJList : JList[Object] = scala.compiletime.uninitialized

    private var genericProfilesJPanel : JPanel = scala.compiletime.uninitialized

    private var genericProfilesJScrollPane : JScrollPane = scala.compiletime.uninitialized

    private var jLabel1 : JLabel = scala.compiletime.uninitialized

    private var jLabel2 : JLabel = scala.compiletime.uninitialized

    private var jLabel3 : JLabel = scala.compiletime.uninitialized

    private var jPanel1 : JPanel = scala.compiletime.uninitialized

    private var newProfileJButton : JButton = scala.compiletime.uninitialized

    private var newProfileJDialog : JDialog = scala.compiletime.uninitialized

    private var newProfileNameJLabel : JLabel = scala.compiletime.uninitialized

    private var newProfileNameJTextField : JTextField = scala.compiletime.uninitialized

    private var okNewProfileJButton : JButton = scala.compiletime.uninitialized

    private var savedCaptureJRadioButton : JRadioButton = scala.compiletime.uninitialized

    private var screenCaptureJRadioButton : JRadioButton = scala.compiletime.uninitialized

    //Constructor
    {
        this.initComponents()
        this.setGenericProfiles(new GenericProfiles(GenericProfiles.DEFAULT_FILE))
        this.selectFirstElement()
    }

    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        this.newProfileJDialog = new JDialog()
        this.okNewProfileJButton = new JButton()
        this.newProfileNameJLabel = new JLabel()
        this.newProfileNameJTextField = new JTextField()
        this.buttonGroup2 = new ButtonGroup()
        this.genericJTabbedPane = new JTabbedPane()
        this.genericProfilesJPanel = new JPanel()
        this.genericProfilesJScrollPane = new JScrollPane()
        this.genericProfilesJList = new JList()
        this.newProfileJButton = new JButton()
        this.deleteProfileJButton = new JButton()
        this.jPanel1 = new JPanel()
        this.screenCaptureJRadioButton = new JRadioButton()
        this.jLabel1 = new JLabel()
        this.jLabel2 = new JLabel()
        this.savedCaptureJRadioButton = new JRadioButton()
        this.captureMotionAnalysisJCheckBox = new JCheckBox()
        this.captureComparisonJCheckBox = new JCheckBox()
        this.jLabel3 = new JLabel()
        this.blankGenericProfileActionsJPanel = new JPanel()
        this.newProfileJDialog.setMinimumSize(new Dimension(250, 150))
        this.newProfileJDialog.setResizable(false)
        this.okNewProfileJButton.setText("Ok")
        this.okNewProfileJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    okNewProfileJButtonActionPerformed(evt)
                }

            })
        this.newProfileNameJLabel.setText("New Profile Name")
        var newProfileJDialogLayout : GroupLayout = new GroupLayout(this.newProfileJDialog.getContentPane())
        this.newProfileJDialog.getContentPane().setLayout(newProfileJDialogLayout)
        newProfileJDialogLayout.setHorizontalGroup(newProfileJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(newProfileJDialogLayout.createSequentialGroup().addGroup(newProfileJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(newProfileJDialogLayout.createSequentialGroup().addGap(80, 80, 80).addComponent(newProfileNameJLabel)).addGroup(newProfileJDialogLayout.createSequentialGroup().addGap(30, 30, 30).addComponent(newProfileNameJTextField, GroupLayout.PREFERRED_SIZE, 180, GroupLayout.PREFERRED_SIZE)).addGroup(newProfileJDialogLayout.createSequentialGroup().addGap(100, 100, 100).addComponent(okNewProfileJButton))).addContainerGap(35, _root_.java.lang.Short.MAX_VALUE)))
        newProfileJDialogLayout.setVerticalGroup(newProfileJDialogLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(newProfileJDialogLayout.createSequentialGroup().addGap(10, 10, 10).addComponent(newProfileNameJLabel).addGap(16, 16, 16).addComponent(newProfileNameJTextField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addGap(20, 20, 20).addComponent(okNewProfileJButton)))
        setLayout(new GridLayout(1, 0))
        setMinimumSize(new Dimension(400, 300))
        setPreferredSize(new Dimension(700, 700))
        this.genericJTabbedPane.setToolTipText(this.stringUtil.EMPTY_STRING)
        this.genericJTabbedPane.setMinimumSize(new Dimension(800, 600))
        this.genericProfilesJPanel.setMinimumSize(new Dimension(400, 300))
        this.genericProfilesJPanel.setPreferredSize(new Dimension(0, 0))
        this.genericProfilesJList.addListSelectionListener(new ListSelectionListener {
                override def valueChanged(evt : ListSelectionEvent) : Unit = {
                    genericProfilesJListValueChanged(evt)
                }

            })
        this.genericProfilesJScrollPane.setViewportView(this.genericProfilesJList)
        this.newProfileJButton.setText("New")
        this.newProfileJButton.setToolTipText("Creates a new profile")
        this.newProfileJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    newProfileJButtonActionPerformed(evt)
                }

            })
        this.deleteProfileJButton.setText("Delete")
        this.deleteProfileJButton.setToolTipText("Deletes the selected profile")
        this.deleteProfileJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    deleteProfileJButtonActionPerformed(evt)
                }

            })
        this.jPanel1.setPreferredSize(new Dimension(1000, 100))
        this.screenCaptureJRadioButton.setText("Screen Captures")
        this.screenCaptureJRadioButton.setToolTipText("Records the screen into memory for logical processing")
        this.screenCaptureJRadioButton.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.screenCaptureJRadioButton.setMargin(new Insets(0, 0, 0, 0))
        this.screenCaptureJRadioButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    screenCaptureJRadioButtonActionPerformed(evt)
                }

            })
        this.jLabel1.setText("Profile Options")
        this.jLabel2.setText("Process From:")
        this.savedCaptureJRadioButton.setText("Saved Images")
        this.savedCaptureJRadioButton.setToolTipText("Loads images from files for logical processing.  Usually for debugging your profile actions")
        this.savedCaptureJRadioButton.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.savedCaptureJRadioButton.setMargin(new Insets(0, 0, 0, 0))
        this.savedCaptureJRadioButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    savedCaptureJRadioButtonActionPerformed(evt)
                }

            })
        this.captureMotionAnalysisJCheckBox.setText("Motion Analysis")
        this.captureMotionAnalysisJCheckBox.setToolTipText("Uses image comparison and contraints to locate moving objects")
        this.captureMotionAnalysisJCheckBox.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.captureMotionAnalysisJCheckBox.setMargin(new Insets(0, 0, 0, 0))
        this.captureMotionAnalysisJCheckBox.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    captureMotionAnalysisJCheckBoxActionPerformed(evt)
                }

            })
        this.captureComparisonJCheckBox.setText("Comparison")
        this.captureComparisonJCheckBox.setToolTipText("Compares the last two input images for multi image logic")
        this.captureComparisonJCheckBox.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0))
        this.captureComparisonJCheckBox.setMargin(new Insets(0, 0, 0, 0))
        this.captureComparisonJCheckBox.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    captureComparisonJCheckBoxActionPerformed(evt)
                }

            })
        this.jLabel3.setText("Image Processing:")
        this.jLabel3.setToolTipText("Turns on/off various extended image processing")
        var jPanel1Layout : GroupLayout = new GroupLayout(this.jPanel1)
        this.jPanel1.setLayout(jPanel1Layout)
        jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jPanel1Layout.createSequentialGroup().addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(screenCaptureJRadioButton).addComponent(jLabel1).addComponent(jLabel2).addComponent(savedCaptureJRadioButton).addComponent(captureMotionAnalysisJCheckBox).addComponent(captureComparisonJCheckBox).addComponent(jLabel3)).addContainerGap(22, _root_.java.lang.Short.MAX_VALUE)))
        jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jPanel1Layout.createSequentialGroup().addComponent(jLabel1).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel2).addGap(7, 7, 7).addComponent(screenCaptureJRadioButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(savedCaptureJRadioButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jLabel3).addGap(7, 7, 7).addComponent(captureComparisonJCheckBox).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(captureMotionAnalysisJCheckBox).addContainerGap(106, _root_.java.lang.Short.MAX_VALUE)))
        var genericProfilesJPanelLayout : GroupLayout = new GroupLayout(this.genericProfilesJPanel)
        this.genericProfilesJPanel.setLayout(genericProfilesJPanelLayout)
        genericProfilesJPanelLayout.setHorizontalGroup(genericProfilesJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(genericProfilesJPanelLayout.createSequentialGroup().addGroup(genericProfilesJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(genericProfilesJPanelLayout.createSequentialGroup().addComponent(newProfileJButton).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(deleteProfileJButton)).addGroup(genericProfilesJPanelLayout.createSequentialGroup().addComponent(genericProfilesJScrollPane, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, 119, _root_.java.lang.Short.MAX_VALUE))).addContainerGap()))
        genericProfilesJPanelLayout.setVerticalGroup(genericProfilesJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(genericProfilesJPanelLayout.createSequentialGroup().addGroup(genericProfilesJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(newProfileJButton).addComponent(deleteProfileJButton)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(genericProfilesJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, 246, _root_.java.lang.Short.MAX_VALUE).addComponent(genericProfilesJScrollPane, GroupLayout.DEFAULT_SIZE, 246, _root_.java.lang.Short.MAX_VALUE))))
        this.genericJTabbedPane.addTab("Profiles", genericProfilesJPanel)
        var blankGenericProfileActionsJPanelLayout : GroupLayout = new GroupLayout(this.blankGenericProfileActionsJPanel)
        this.blankGenericProfileActionsJPanel.setLayout(blankGenericProfileActionsJPanelLayout)
        blankGenericProfileActionsJPanelLayout.setHorizontalGroup(blankGenericProfileActionsJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 395, _root_.java.lang.Short.MAX_VALUE))
        blankGenericProfileActionsJPanelLayout.setVerticalGroup(blankGenericProfileActionsJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 275, _root_.java.lang.Short.MAX_VALUE))
        this.genericJTabbedPane.addTab("Actions", blankGenericProfileActionsJPanel)
        add(this.genericJTabbedPane)
    }

    // </editor-fold>//GEN-END:initComponents
    private def savedCaptureJRadioButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_savedCaptureJRadioButtonActionPerformed
        try {
            if (this.savedCaptureJRadioButton.isSelected()) {
                this.logUtil.putF("Selected", this, "savedCaptureJRadioButtonActionPerformed")
                this.getSelectedGenericProfile().add(GenericProfileDataWorkerType.SAVED_CAPTURE)
                this.getSelectedGenericProfile().remove(GenericProfileDataWorkerType.SCREEN_CAPTURE)
                this.screenCaptureJRadioButton.setSelected(false)
                this.getGenericProfiles().save()
            }
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "savedCaptureJRadioButtonActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_savedCaptureJRadioButtonActionPerformed
    private def screenCaptureJRadioButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_screenCaptureJRadioButtonActionPerformed
        try {
            if (this.screenCaptureJRadioButton.isSelected()) {
                this.logUtil.putF("Selected", this, "screenCaptureJRadioButtonActionPerformed")
                this.getSelectedGenericProfile().add(GenericProfileDataWorkerType.SCREEN_CAPTURE)
                this.getSelectedGenericProfile().remove(GenericProfileDataWorkerType.SAVED_CAPTURE)
                this.savedCaptureJRadioButton.setSelected(false)
                this.getGenericProfiles().save()
            }
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "screenCaptureJRadioButtonActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_screenCaptureJRadioButtonActionPerformed
    private def captureMotionAnalysisJCheckBoxActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_captureMotionAnalysisJCheckBoxActionPerformed
        try {
            if (this.captureMotionAnalysisJCheckBox.isSelected()) {
                this.getSelectedGenericProfile().add(GenericProfileDataWorkerType.MOTION)
            } else {
                this.getSelectedGenericProfile().remove(GenericProfileDataWorkerType.MOTION)
            }
            this.getGenericProfiles().save()
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "captureComparisonJCheckBoxActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_captureMotionAnalysisJCheckBoxActionPerformed
    private def captureComparisonJCheckBoxActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        try {
            if (this.captureComparisonJCheckBox.isSelected()) {
                this.getSelectedGenericProfile().add(GenericProfileDataWorkerType.COMPARISON)
            } else {
                this.getSelectedGenericProfile().remove(GenericProfileDataWorkerType.COMPARISON)
            }
            this.getGenericProfiles().save()
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "captureComparisonJCheckBoxActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_captureComparisonJCheckBoxActionPerformed
    private def updateProfileUI(profileNameString : String) : Unit = {
        this.getBlankGenericProfileActionsJPanel().removeAll()
        if (profileNameString != null) {
            var genericProfileActionsJPanel : GenericProfileActionsJPanel = new GenericProfileActionsJPanel()
            //Load actions for a given profile
            this.setSelectedGenericProfile(this.getGenericProfiles().get(profileNameString))
            this.getSelectedGenericProfile().setGenericProfileActions(new GenericProfileActions(genericProfileActionsJPanel, profileNameString))
            //this.getSelectedGenericProfile().getGenericProfileActions().addListener(this);
            genericProfileActionsJPanel.setGenericProfileActions(this.getSelectedGenericProfile().getGenericProfileActions())
            genericProfileActionsJPanel.selectFirstElement()
            var layout : GroupLayout = this.getBlankGenericProfileActionsJPanel().getLayout().asInstanceOf[GroupLayout]
            layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 395, _root_.java.lang.Short.MAX_VALUE).addComponent(genericProfileActionsJPanel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
            layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 256, _root_.java.lang.Short.MAX_VALUE).addComponent(genericProfileActionsJPanel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
            //Set selected profile options
            this.updateProfileOptions()
            this.logUtil.putF("Setting Configuration Profile JPanel", this, "updateProfileUI")
        } else {
            this.logUtil.putF("Null Configuration Profile", this, "updateProfileUI")
        }
    }

    private def selectFirstElement() : Unit = {
        this.genericProfilesJList.setModel(this.getGenericProfiles().getDefaultListModelHelper().getListModel())
        if (this.genericProfilesJList.getModel().getSize() > 0) {
            this.genericProfilesJList.setSelectedValue(this.genericProfilesJList.getModel().getElementAt(0), true)
            this.updateProfileUI(this.genericProfilesJList.getModel().getElementAt(0).asInstanceOf[String])
        }
    }

    private def updateProfileOptions() : Unit = {
        this.logUtil.putF(this.commonStrings.START, this, "updateProfileOptions")
        var genericProfile : GenericProfile = this.getSelectedGenericProfile()
        var vector : BasicArrayList = genericProfile.getGenericProfileDataWorkerTypeVector()
        this.screenCaptureJRadioButton.setSelected(false)
        this.savedCaptureJRadioButton.setSelected(false)
        this.captureComparisonJCheckBox.setSelected(false)
        this.captureMotionAnalysisJCheckBox.setSelected(false)
        val size : Int = vector.size()

        {
            var index : Int = 0
            while (index < size) {
                var genericProfileDataWorkerType : GenericProfileDataWorkerType = vector.get(index).asInstanceOf[GenericProfileDataWorkerType]
                this.logUtil.putF((genericProfile.getName() + " has GenericProfileDataWorkerType: ") + genericProfileDataWorkerType.toString(), this, "updateProfileOptions")
                if (genericProfileDataWorkerType eq GenericProfileDataWorkerType.SCREEN_CAPTURE) {
                    this.logUtil.putF("Screen Capture Selected", this, "updateProfileOptions")
                    this.screenCaptureJRadioButton.setSelected(true)
                } else if (genericProfileDataWorkerType eq GenericProfileDataWorkerType.SAVED_CAPTURE) {
                    this.logUtil.putF("Saved Capture Selected", this, "updateProfileOptions")
                    this.savedCaptureJRadioButton.setSelected(true)
                } else if (genericProfileDataWorkerType eq GenericProfileDataWorkerType.COMPARISON) {
                    this.logUtil.putF("Checking Comparison Box", this, "updateProfileOptions")
                    this.captureComparisonJCheckBox.setSelected(true)
                } else if (genericProfileDataWorkerType eq GenericProfileDataWorkerType.MOTION) {
                    this.logUtil.putF("Checking Motion Box", this, "updateProfileOptions")
                    this.captureMotionAnalysisJCheckBox.setSelected(true)
                }
                index += 1
            }
        }
        if (!this.screenCaptureJRadioButton.isSelected() && !this.savedCaptureJRadioButton.isSelected()) {
            this.screenCaptureJRadioButton.setSelected(true)
            this.getSelectedGenericProfile().add(GenericProfileDataWorkerType.SCREEN_CAPTURE)
        }
        this.logUtil.putF(this.commonStrings.END, this, "updateProfileOptions")
    }

    def getBlankGenericProfileActionsJPanel() : JPanel = {
        return this.blankGenericProfileActionsJPanel
    }

    def setBlankGenericProfileActionsJPanel(blankGenericProfileActionsJPanel : JPanel) : Unit = {
        this.blankGenericProfileActionsJPanel = blankGenericProfileActionsJPanel
    }

    private def getGenericProfiles() : GenericProfiles = {
        return this.genericProfiles
    }

    private def setGenericProfiles(genericProfiles : GenericProfiles) : Unit = {
        this.genericProfiles = genericProfiles
    }

    def getSelectedGenericProfile() : GenericProfile = {
        return this.selectedGenericProfile
    }

    def setSelectedGenericProfile(selectedGenericProfile : GenericProfile) : Unit = {
        this.selectedGenericProfile = selectedGenericProfile
    }

    private def genericProfilesJListValueChanged(evt : ListSelectionEvent) : Unit = {
        // TODO add your handling code here:
        try {
            var profileNameString : String = this.genericProfilesJList.getSelectedValue().asInstanceOf[String]
            this.updateProfileUI(profileNameString)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "genericProfilesJListValueChanged", e)
            }
        }
    }

    //GEN-LAST:event_genericProfilesJListValueChanged
    private def deleteProfileJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        try {
            var anyType : Array[Object] = this.genericProfilesJList.getSelectedValues()

            {
                var index : Int = 0
                while (index < anyType.length) {
                    var nextSelectedValueString : String = anyType(index).asInstanceOf[String]
                    this.getGenericProfiles().remove(nextSelectedValueString)
                    index += 1
                }
            }
            this.selectFirstElement()
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "deleteProfileJButtonActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_deleteProfileJButtonActionPerformed
    private def okNewProfileJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        try {
            var newProfileName : String = this.newProfileNameJTextField.getText()
            this.getGenericProfiles().add(newProfileName)
            this.genericProfilesJList.setModel(this.getGenericProfiles().getDefaultListModelHelper().getListModel())
            this.genericProfilesJList.setSelectedValue(newProfileName, true)
            this.newProfileJDialog.setVisible(false)
            this.updateProfileUI(newProfileName)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "okNewProfileJButtonActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_okNewProfileJButtonActionPerformed
    private def newProfileJButtonActionPerformed(evt : ActionEvent) : Unit = {
        // TODO add your handling code here:
        this.newProfileJDialog.setVisible(true)
    }

}

object GenericModuleConfigurationJPanel {
}


