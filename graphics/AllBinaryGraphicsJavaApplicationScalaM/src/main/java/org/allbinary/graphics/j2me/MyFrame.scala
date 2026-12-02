/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.graphics.j2me

import _root_.java.awt.*
import _root_.java.io.File
import _root_.java.util.HashMap
import _root_.javax.swing.*
import _root_.org.allbinary.data.tree.dom.XslHelper
import _root_.org.allbinary.dom.DomHelper
import _root_.org.allbinary.graphics.j2me.dialog.NewWorkAreaJDialog
import _root_.org.allbinary.graphics.j2me.dialog.RotateJDialog
import _root_.org.allbinary.graphics.j2me.workarea.WorkAreaDom
import _root_.org.allbinary.graphics.j2me.workarea.WorkAreaJPanel
import _root_.org.allbinary.graphics.j2me.workarea.WorkAreaJPanelInterface
import _root_.org.allbinary.graphics.j2me.workarea.canvas.event.MyCanvasEvent
import _root_.org.allbinary.graphics.j2me.workarea.canvas.event.MyCanvasEventService
import _root_.org.allbinary.graphics.j2me.workarea.canvas.event.MyCanvasEventSource
import _root_.org.allbinary.gui.dialog.FileJDialog
import _root_.org.allbinary.gui.dialog.FileJDialogListenerInterface
import _root_.org.allbinary.gui.dialog.HashMapJDialogListenerInterface
import _root_.org.allbinary.log.LOGGING
import _root_.org.allbinary.logic.communication.log.GuiLog
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.math.SmallIntegerSingletonFactory
import _root_.org.allbinary.math.AngleFactory
import _root_.org.allbinary.string.CommonLabels
import _root_.org.allbinary.string.CommonStrings
import _root_.org.w3c.dom.Document
import _root_.java.awt.BorderLayout
import _root_.java.awt.Dimension
import _root_.java.awt.GridLayout
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.java.awt.event.KeyEvent
import _root_.java.awt.event.KeyListener
import _root_.java.awt.event.MouseAdapter
import _root_.java.awt.event.MouseEvent
import _root_.java.awt.event.WindowAdapter
import _root_.java.awt.event.WindowEvent
import _root_.javax.swing.JButton
import _root_.javax.swing.JFrame
import _root_.javax.swing.JLabel
import _root_.javax.swing.JMenu
import _root_.javax.swing.JMenuBar
import _root_.javax.swing.JMenuItem
import _root_.javax.swing.JPanel
import _root_.javax.swing.JTabbedPane
import _root_.javax.swing.JToolBar
import _root_.javax.swing.event.ChangeEvent
import _root_.javax.swing.event.ChangeListener

class MyFrame() extends JFrame with FileJDialogListenerInterface with HashMapJDialogListenerInterface with KeyListener {
    import _root_.org.allbinary.graphics.j2me.MyFrame.{*}

    val logUtil : LogUtil = LogUtil.getInstance()

    private val commonStrings : CommonStrings = CommonStrings.getInstance()

    private val guiLog : GuiLog = GuiLog.getInstance()

    private val xslHelper : XslHelper = XslHelper.getInstance()

    //private final String JAVA_TEMPLATE = "javaExport.xsl";
    private val JAVA_TEMPLATE : String = "svgExport.xsl"

    private val SAVEEXTENSION : String = ".gxml"

    private val JAVAEXTENSION : String = ".javax"

    private var fileJDialog : FileJDialog = scala.compiletime.uninitialized

    private var rotateJDialog : RotateJDialog = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var animateJButton : JButton = scala.compiletime.uninitialized

    private var autoDamageJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var autoExplodeJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var autoGrowJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var autoRotateGenerationJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var autoSheildMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var autoShrinkJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var centerJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var copyJMenuItem1 : JMenuItem = scala.compiletime.uninitialized

    private var exitJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var explodeAllJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var exportJMenuItem1 : JMenuItem = scala.compiletime.uninitialized

    private var fileJMenu : JMenu = scala.compiletime.uninitialized

    private var frameJMenu : JMenu = scala.compiletime.uninitialized

    private var generateJMenu : JMenu = scala.compiletime.uninitialized

    private var insertAfterJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var insertBeforeJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var jButton1 : JButton = scala.compiletime.uninitialized

    private var jButton2 : JButton = scala.compiletime.uninitialized

    private var jButton3 : JButton = scala.compiletime.uninitialized

    private var jButton4 : JButton = scala.compiletime.uninitialized

    private var jButton41 : JButton = scala.compiletime.uninitialized

    private var jButton5 : JButton = scala.compiletime.uninitialized

    private var jMenu1 : JMenu = scala.compiletime.uninitialized

    private var jMenuItem1 : JMenuItem = scala.compiletime.uninitialized

    private var jPanel1 : JPanel = scala.compiletime.uninitialized

    private var jTabbedPane : JTabbedPane = scala.compiletime.uninitialized

    private var jToolBar1 : JToolBar = scala.compiletime.uninitialized

    private var mainJPanel : JPanel = scala.compiletime.uninitialized

    private var menuJMenuBar : JMenuBar = scala.compiletime.uninitialized

    private var newJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var nextFrameJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var objectJMenu : JMenu = scala.compiletime.uninitialized

    private var openJButton : JButton = scala.compiletime.uninitialized

    private var openJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var playJButton : JButton = scala.compiletime.uninitialized

    private var previousFrameJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var removeJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var saveAsJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var saveJButton : JButton = scala.compiletime.uninitialized

    private var saveJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var statusJPanel : JPanel = scala.compiletime.uninitialized

    private var stopJjButton : JButton = scala.compiletime.uninitialized

    private var viewJMenu : JMenu = scala.compiletime.uninitialized

    private var zoomInJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var zoomOutJMenuItem : JMenuItem = scala.compiletime.uninitialized

    //Constructor
    {
        this.initComponents()
        this.setSize(new Dimension(550, 400))
        this.mainJPanel.setSize(new Dimension(550, 400))
        this.jTabbedPane.setSize(new Dimension(550, 400))
        this.fileJDialog = new FileJDialog()
        this.fileJDialog.addFinishedListener(this)
        this.rotateJDialog = new RotateJDialog(this, false)
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        jToolBar1 = new JToolBar()
        this.jButton2 = new JButton()
        this.saveJButton = new JButton()
        this.jButton1 = new JButton()
        this.openJButton = new JButton()
        this.jButton3 = new JButton()
        this.jButton4 = new JButton()
        this.jButton41 = new JButton()
        this.jButton5 = new JButton()
        this.animateJButton = new JButton()
        this.playJButton = new JButton()
        this.stopJjButton = new JButton()
        this.jPanel1 = new JPanel()
        this.mainJPanel = new JPanel()
        this.jTabbedPane = new JTabbedPane()
        this.statusJPanel = new JPanel()
        MyFrame.statusJLabel = new JLabel()
        this.menuJMenuBar = new JMenuBar()
        this.fileJMenu = new JMenu()
        this.newJMenuItem = new JMenuItem()
        this.openJMenuItem = new JMenuItem()
        this.saveJMenuItem = new JMenuItem()
        this.saveAsJMenuItem = new JMenuItem()
        this.exportJMenuItem1 = new JMenuItem()
        this.exitJMenuItem = new JMenuItem()
        this.viewJMenu = new JMenu()
        this.zoomInJMenuItem = new JMenuItem()
        this.zoomOutJMenuItem = new JMenuItem()
        this.objectJMenu = new JMenu()
        this.explodeAllJMenuItem = new JMenuItem()
        this.frameJMenu = new JMenu()
        this.previousFrameJMenuItem = new JMenuItem()
        this.nextFrameJMenuItem = new JMenuItem()
        this.removeJMenuItem = new JMenuItem()
        this.copyJMenuItem1 = new JMenuItem()
        this.insertAfterJMenuItem = new JMenuItem()
        this.insertBeforeJMenuItem = new JMenuItem()
        this.generateJMenu = new JMenu()
        this.centerJMenuItem = new JMenuItem()
        this.autoDamageJMenuItem = new JMenuItem()
        this.autoExplodeJMenuItem = new JMenuItem()
        this.autoGrowJMenuItem = new JMenuItem()
        this.jMenuItem1 = new JMenuItem()
        this.autoRotateGenerationJMenuItem = new JMenuItem()
        this.autoSheildMenuItem = new JMenuItem()
        this.autoShrinkJMenuItem = new JMenuItem()
        this.jMenu1 = new JMenu()
        addWindowListener(new WindowAdapter {
                override def windowClosing(evt : WindowEvent) : Unit = {
                    exitForm(evt)
                }

            })
        this.jButton2.setText("New")
        this.jButton2.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    jButton2ActionPerformed(evt)
                }

            })
        this.jToolBar1.add(this.jButton2)
        this.saveJButton.setText("Save")
        this.saveJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    saveJButtonActionPerformed(evt)
                }

            })
        this.jToolBar1.add(this.saveJButton)
        this.jButton1.setText("Export")
        this.jButton1.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    jButton1ActionPerformed(evt)
                }

            })
        this.jToolBar1.add(this.jButton1)
        this.openJButton.setText("Open")
        this.openJButton.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    openJButtonActionPerformed(evt)
                }

            })
        this.jToolBar1.add(this.openJButton)
        this.jButton3.setText("Copy")
        this.jToolBar1.add(this.jButton3)
        this.jButton4.setText("Insert Before")
        this.jToolBar1.add(this.jButton4)
        this.jButton41.setText("Insert After")
        this.jToolBar1.add(this.jButton41)
        this.jButton5.setText("Delete")
        this.jToolBar1.add(this.jButton5)
        this.animateJButton.setText("AnimateEdit")
        this.jToolBar1.add(this.animateJButton)
        this.playJButton.setText("Play")
        this.playJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    playJButtonMousePressed(evt)
                }

            })
        this.jToolBar1.add(this.playJButton)
        this.stopJjButton.setText("Stop")
        this.stopJjButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    stopJjButtonMousePressed(evt)
                }

            })
        this.jToolBar1.add(this.stopJjButton)
        getContentPane().add(this.jToolBar1, BorderLayout.NORTH)
        this.jPanel1.setLayout(new GridLayout(1, 0))
        this.mainJPanel.setLayout(new GridLayout(1, 0))
        this.jTabbedPane.setMinimumSize(new Dimension(550, 400))
        this.jTabbedPane.addChangeListener(new ChangeListener {
                override def stateChanged(evt : ChangeEvent) : Unit = {
                    jTabbedPaneStateChanged(evt)
                }

            })
        this.mainJPanel.add(this.jTabbedPane)
        this.jPanel1.add(this.mainJPanel)
        getContentPane().add(this.jPanel1, BorderLayout.CENTER)
        this.statusJPanel.setLayout(new GridLayout(1, 0))
        MyFrame.statusJLabel.setText("Status Bar")
        this.statusJPanel.add(MyFrame.statusJLabel)
        getContentPane().add(this.statusJPanel, BorderLayout.SOUTH)
        this.fileJMenu.setText("File")
        this.fileJMenu.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    fileJMenuActionPerformed(evt)
                }

            })
        this.newJMenuItem.setText("New")
        this.newJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    newJMenuItemActionPerformed(evt)
                }

            })
        this.fileJMenu.add(this.newJMenuItem)
        this.openJMenuItem.setText("Open")
        this.openJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    openJMenuItemActionPerformed(evt)
                }

            })
        this.fileJMenu.add(this.openJMenuItem)
        this.saveJMenuItem.setText("Save")
        this.saveJMenuItem.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    saveJMenuItemMousePressed(evt)
                }

            })
        this.fileJMenu.add(this.saveJMenuItem)
        this.saveAsJMenuItem.setText("SaveAs")
        this.fileJMenu.add(this.saveAsJMenuItem)
        this.exportJMenuItem1.setText("Export")
        this.exportJMenuItem1.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    exportJMenuItem1ActionPerformed(evt)
                }

            })
        this.fileJMenu.add(this.exportJMenuItem1)
        this.exitJMenuItem.setText("Exit")
        this.exitJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    exitJMenuItemActionPerformed(evt)
                }

            })
        this.fileJMenu.add(this.exitJMenuItem)
        this.menuJMenuBar.add(this.fileJMenu)
        this.viewJMenu.setText("View")
        this.zoomInJMenuItem.setText("Zoom In")
        this.zoomInJMenuItem.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    zoomInJMenuItemMousePressed(evt)
                }

            })
        this.viewJMenu.add(this.zoomInJMenuItem)
        this.zoomOutJMenuItem.setText("Zoom Out")
        this.zoomOutJMenuItem.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    zoomOutJMenuItemMousePressed(evt)
                }

            })
        this.viewJMenu.add(this.zoomOutJMenuItem)
        this.menuJMenuBar.add(this.viewJMenu)
        this.objectJMenu.setText("Objects")
        this.explodeAllJMenuItem.setText("Explode All")
        this.explodeAllJMenuItem.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    explodeAllJMenuItemMousePressed(evt)
                }

            })
        this.objectJMenu.add(this.explodeAllJMenuItem)
        this.menuJMenuBar.add(this.objectJMenu)
        this.frameJMenu.setText("Frame")
        this.frameJMenu.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    frameJMenuActionPerformed(evt)
                }

            })
        this.previousFrameJMenuItem.setText("Previous")
        this.frameJMenu.add(this.previousFrameJMenuItem)
        this.nextFrameJMenuItem.setText(CommonLabels.getInstance().NEXT)
        this.frameJMenu.add(this.nextFrameJMenuItem)
        this.removeJMenuItem.setText("Remove")
        this.frameJMenu.add(this.removeJMenuItem)
        this.copyJMenuItem1.setText("Copy")
        this.frameJMenu.add(this.copyJMenuItem1)
        this.insertAfterJMenuItem.setText("Ins After")
        this.frameJMenu.add(this.insertAfterJMenuItem)
        this.insertBeforeJMenuItem.setText("Ins Before")
        this.frameJMenu.add(this.insertBeforeJMenuItem)
        this.menuJMenuBar.add(this.frameJMenu)
        this.generateJMenu.setText("Generate")
        this.centerJMenuItem.setText("Center")
        this.centerJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    centerJMenuItemActionPerformed(evt)
                }

            })
        this.generateJMenu.add(this.centerJMenuItem)
        this.autoDamageJMenuItem.setText("Damage")
        this.generateJMenu.add(this.autoDamageJMenuItem)
        this.autoExplodeJMenuItem.setText("Explode")
        this.autoExplodeJMenuItem.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    autoExplodeJMenuItemMousePressed(evt)
                }

            })
        this.generateJMenu.add(this.autoExplodeJMenuItem)
        this.autoGrowJMenuItem.setText("Grow")
        this.generateJMenu.add(this.autoGrowJMenuItem)
        this.jMenuItem1.setText("Mirror")
        this.jMenuItem1.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    jMenuItem1ActionPerformed(evt)
                }

            })
        this.generateJMenu.add(this.jMenuItem1)
        this.autoRotateGenerationJMenuItem.setText("Rotate")
        this.autoRotateGenerationJMenuItem.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    autoRotateGenerationJMenuItemMousePressed(evt)
                }

            })
        this.generateJMenu.add(this.autoRotateGenerationJMenuItem)
        this.autoSheildMenuItem.setText("Shield")
        this.generateJMenu.add(this.autoSheildMenuItem)
        this.autoShrinkJMenuItem.setText("Shrink")
        this.generateJMenu.add(this.autoShrinkJMenuItem)
        this.menuJMenuBar.add(this.generateJMenu)
        this.jMenu1.setText("Help")
        this.menuJMenuBar.add(this.jMenu1)
        setJMenuBar(this.menuJMenuBar)
        pack()
    }

    // </editor-fold>//GEN-END:initComponents
    private def explodeAllJMenuItemMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_explodeAllJMenuItemMousePressed
        try {
            MyCanvasEventService.fire(new MyCanvasEvent((new MyCanvasEventSource(MyCanvasEventService.EXPLODE, null)).asInstanceOf[Object]))
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "explodeAllJMenuItemMousePressed", e)
            }
        }
    }

    //GEN-LAST:event_explodeAllJMenuItemMousePressed
    private def autoExplodeJMenuItemMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_autoExplodeJMenuItemMousePressed
        try {
            MyCanvasEventService.fire(new MyCanvasEvent((new MyCanvasEventSource(MyCanvasEventService.AUTOEXPLODE, null)).asInstanceOf[Object]))
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "autoExplodeJMenuItemMousePressed", e)
            }
        }
    }

    //GEN-LAST:event_autoExplodeJMenuItemMousePressed
    private def stopJjButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_stopJjButtonMousePressed
        this.getSelectedWorkArea().stop()
    }

    //GEN-LAST:event_stopJjButtonMousePressed
    private def playJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_playJButtonMousePressed
        this.getSelectedWorkArea().play()
    }

    //GEN-LAST:event_playJButtonMousePressed
    private def autoRotateGenerationJMenuItemMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_autoRotateGenerationJMenuItemMousePressed
        this.rotateJDialog.setVisible(true)
    }

    //GEN-LAST:event_autoRotateGenerationJMenuItemMousePressed
    private def zoomOutJMenuItemMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_zoomOutJMenuItemMousePressed
        this.getSelectedWorkArea().changeZoom(-1)
    }

    //GEN-LAST:event_zoomOutJMenuItemMousePressed
    private def zoomInJMenuItemMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_zoomInJMenuItemMousePressed
        this.getSelectedWorkArea().changeZoom(1)
    }

    //GEN-LAST:event_zoomInJMenuItemMousePressed
    private def openJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_openJMenuItemActionPerformed
        this.openGraphics()
    }

    //GEN-LAST:event_openJMenuItemActionPerformed
    private def exportJMenuItem1ActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_exportJMenuItem1ActionPerformed
        this.`export`()
    }

    //GEN-LAST:event_exportJMenuItem1ActionPerformed
    private def saveJMenuItemMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_saveJMenuItemMousePressed
        this.save()
    }

    //GEN-LAST:event_saveJMenuItemMousePressed
    private def jTabbedPaneStateChanged(evt : ChangeEvent) : Unit = {
        //GEN-HEADEREND:event_jTabbedPaneStateChanged
        this.updateSelectedWorkArea()
    }

    //GEN-LAST:event_jTabbedPaneStateChanged
    private def frameJMenuActionPerformed(evt : ActionEvent) : Unit = {
    }

    //GEN-LAST:event_frameJMenuActionPerformed
    private def exitJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        // Add your handling code here:
        System.exit(0)
    }

    //GEN-LAST:event_exitJMenuItemActionPerformed
    private def newJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_newJMenuItemActionPerformed
        this.newGraphics()
    }

    //GEN-LAST:event_newJMenuItemActionPerformed
    private def fileJMenuActionPerformed(evt : ActionEvent) : Unit = {
    }

    /** Exit the Application */
    private def exitForm(evt : WindowEvent) : Unit = {
        //GEN-FIRST:event_exitForm
        System.exit(0)
    }

    //GEN-LAST:event_exitForm
    private def openJButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_openJButtonActionPerformed
        this.openGraphics()
    }

    //GEN-LAST:event_openJButtonActionPerformed
    private def jButton2ActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_jButton2ActionPerformed
        this.newGraphics()
    }

    //GEN-LAST:event_jButton2ActionPerformed
    private def centerJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_centerJMenuItemActionPerformed
        try {
            MyCanvasEventService.fire(new MyCanvasEvent((new MyCanvasEventSource(MyCanvasEventService.CENTER, null)).asInstanceOf[Object]))
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "centerJMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_centerJMenuItemActionPerformed
    private def saveJButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_saveJButtonActionPerformed
        this.save()
    }

    //GEN-LAST:event_saveJButtonActionPerformed
    private def jButton1ActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_jButton1ActionPerformed
        this.`export`()
    }

    //GEN-LAST:event_jButton1ActionPerformed
    private def jMenuItem1ActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_jMenuItem1ActionPerformed
        try {
            this.getSelectedWorkArea().autoMirror()
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "centerJMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_jMenuItem1ActionPerformed
    def onFiles(files : Array[File]) : Unit = {
        try {
            this.logUtil.putF("Reading: " + files, this, "onFiles")

            {
                var index : Int = 0
                while (index < files.length) {
                    var document : Document = DomHelper.getInstance().createDocument(files(index))
                    var workAreaJPanel : WorkAreaJPanel = new WorkAreaJPanel(new WorkAreaDom(document), this.getSize())
                    workAreaJPanel.setLayout(new GridLayout(1, 1))
                    this.add(workAreaJPanel.asInstanceOf[WorkAreaJPanelInterface])
                    index += 1
                }
            }
            this.fileJDialog.setVisible(false)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "onFiles", e)
            }
        }
    }

    private def newGraphics() : Unit = {
        try {
            var newName : String = "graphic" + MyFrame.numberOfWorkAreas
            var dim : Dimension = this.getSize()
            var newDialog : NewWorkAreaJDialog = new NewWorkAreaJDialog(this, false, dim, newName)
        } catch {
            case e : Exception => {
                if (LOGGING.contains(LOGGING.MENUEVENT)) {
                    this.guiLog.put(this.commonStrings.EXCEPTION, this, "newJMenuItemActionPerformed", e)
                }
            }
        }
    }

    private def openGraphics() : Unit = {
        try {
            this.logUtil.putF("Starting", this, "openImageJMenuItemActionPerformed")
            this.fileJDialog.setVisible(true)
        } catch {
            case e : Exception => {
                if (LOGGING.contains(LOGGING.MENUEVENT)) {
                    this.guiLog.put(this.commonStrings.EXCEPTION, this, "open", e)
                }
            }
        }
    }

    private def `export`() : Unit = {
        try {
            var workAreaJPanel : WorkAreaJPanelInterface = this.jTabbedPane.getSelectedComponent().asInstanceOf[WorkAreaJPanelInterface]
            var file : File = new File(((_root_.org.allbinary.graphics.j2me.MyFrame.SAVE_PATH + "/") + workAreaJPanel.getName()) + this.JAVAEXTENSION)
            var document : Document = workAreaJPanel.toDocument()
            this.logUtil.putF("Export: " + DomHelper.getInstance().toString(document), this, "exportJMenuItem1ActionPerformed")
            this.xslHelper.`export`(file, (MyFrame.TEMPLATE_EXPORT_PATH + "/") + this.JAVA_TEMPLATE, document)
        } catch {
            case e : Exception => {
                if (LOGGING.contains(LOGGING.MENUEVENT)) {
                    this.guiLog.put(this.commonStrings.EXCEPTION, this, "export", e)
                }
            }
        }
    }

    private def save() : Unit = {
        try {
            var workAreaJPanel : WorkAreaJPanelInterface = this.jTabbedPane.getSelectedComponent().asInstanceOf[WorkAreaJPanelInterface]
            DomHelper.getInstance().save(new File(((_root_.org.allbinary.graphics.j2me.MyFrame.SAVE_PATH + "/") + workAreaJPanel.getName()) + this.SAVEEXTENSION), workAreaJPanel.toDocument())
        } catch {
            case e : Exception => {
                if (LOGGING.contains(LOGGING.MENUEVENT)) {
                    this.guiLog.put(this.commonStrings.EXCEPTION, this, this.commonStrings.SAVE, e)
                }
            }
        }
    }

    def onHashMap(hashMap : HashMap[Object, Object]) : Unit = {
        var angleIncrementInteger : Integer = hashMap.get(Integer.valueOf(0)).asInstanceOf[Integer]
        var totalRotationInteger : Integer = hashMap.get(Integer.valueOf(1)).asInstanceOf[Integer]
        this.getSelectedWorkArea().autoRotate(angleIncrementInteger.intValue(), totalRotationInteger.intValue())
    }

    private def getSelectedWorkArea() : WorkAreaJPanelInterface = {
        return this.jTabbedPane.getSelectedComponent().asInstanceOf[WorkAreaJPanelInterface]
    }

    def updateSelectedWorkArea() : Unit = {
        var numberOfTabs : Int = this.jTabbedPane.getTabCount()

        {
            var index : Int = 0
            while (index < numberOfTabs) {
                var workAreaJPanel : WorkAreaJPanelInterface = this.jTabbedPane.getComponentAt(index).asInstanceOf[WorkAreaJPanelInterface]
                workAreaJPanel.deselect()
                index += 1
            }
        }
        var workAreaJPanel : WorkAreaJPanelInterface = this.jTabbedPane.getSelectedComponent().asInstanceOf[WorkAreaJPanelInterface]
        if (workAreaJPanel != null) {
            workAreaJPanel.select()
        }
    }

    def add(newCanvasInterface : WorkAreaJPanelInterface) : Unit = {
        try {
            _root_.org.allbinary.graphics.j2me.MyFrame.numberOfWorkAreas += 1
            if (_root_.org.allbinary.graphics.j2me.MyFrame.numberOfWorkAreas == MyFrame.MAXWORKAREAS) {
                throw new Exception()
            }
            this.jTabbedPane.addTab(newCanvasInterface.getName(), newCanvasInterface.asInstanceOf[JPanel])
            this.jTabbedPane.setSelectedComponent(newCanvasInterface.asInstanceOf[JPanel])
            //WorkAreaJPanel newCanvas = (WorkAreaJPanelInterface) newCanvasInterface;
            var animationThread : Thread = new Thread(newCanvasInterface.asInstanceOf[Runnable])
            animationThread.start()
            this.updateSelectedWorkArea()
        } catch {
            case e : Exception => {
                if (LOGGING.contains(LOGGING.GRAPHICSCREATION)) {
                    this.guiLog.put(this.commonStrings.EXCEPTION, this, "addNewCanvas", e)
                }
            }
        }
    }

    def keyPressed(keyEvent : KeyEvent) : Unit = {
        this.getSelectedWorkArea().keyPressed(keyEvent)
    }

    def keyReleased(keyEvent : KeyEvent) : Unit = {
    }

    def keyTyped(keyEvent : KeyEvent) : Unit = {
    }

}

object MyFrame {
    private val MAXWORKAREAS : Int = 10

    private var numberOfWorkAreas : Int = 0

    private val PATH : String = "G:/mnt/bc/mydev/work/graphics/AllBinaryGraphicsJavaApplication"

    private val SAVE_PATH : String = MyFrame.PATH + "/save"

    private val TEMPLATE_EXPORT_PATH : String = MyFrame.PATH + "/templates/export"

    def main(args : Array[String]) : Unit = {
        try {
            //.init();
            AngleFactory.getInstance()
            SmallIntegerSingletonFactory.getInstance().init()
            new MyFrame().show()
        } catch {
            case e : Exception => {
                val logUtil : LogUtil = LogUtil.getInstance()
                logUtil.put(CommonStrings.getInstance().EXCEPTION, null, "main", e)
            }
        }
    }

    var statusJLabel : JLabel = null

}


