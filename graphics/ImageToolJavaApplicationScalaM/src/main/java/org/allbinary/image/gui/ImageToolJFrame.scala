/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.image.gui

import _root_.java.awt.image.BufferedImage
import _root_.java.io.File
import _root_.java.util.Arrays
import _root_.java.util.Comparator
import _root_.javax.imageio.ImageIO
import _root_.org.allbinary.gui.dialog.FileJDialog
import _root_.org.allbinary.gui.dialog.FileJDialogListenerInterface
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.media.image.ImageProcessorInput
import _root_.org.allbinary.media.image.ImageProcessorInputCompositeInterface
import _root_.org.allbinary.media.image.analysis.ColorRange
import _root_.org.allbinary.media.image.analysis.ColorRangeInterface
import _root_.org.allbinary.media.image.analysis.ImageAnalysis
import _root_.org.allbinary.media.image.analysis.ImageAnalysisResults
import _root_.org.allbinary.string.CommonPhoneStrings
import _root_.org.allbinary.string.CommonStrings
import _root_.java.awt.Dimension
import _root_.java.awt.GridLayout
import _root_.java.awt.event.ActionEvent
import _root_.java.awt.event.ActionListener
import _root_.javax.swing.JButton
import _root_.javax.swing.JDialog
import _root_.javax.swing.JFrame
import _root_.javax.swing.JLabel
import _root_.javax.swing.JMenu
import _root_.javax.swing.JMenuBar
import _root_.javax.swing.JMenuItem
import _root_.javax.swing.JPanel
import _root_.javax.swing.JTextField
import _root_.javax.swing.WindowConstants

class ImageToolJFrame() extends JFrame with FileJDialogListenerInterface {
    import _root_.org.allbinary.image.gui.ImageToolJFrame.{*}

    val logUtil : LogUtil = LogUtil.getInstance()

    private val commonStrings : CommonStrings = CommonStrings.getInstance()

    private var fileJDialog : FileJDialog = scala.compiletime.uninitialized

    private var imageProcessorInput : ImageProcessorInput = scala.compiletime.uninitialized

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var analysisActionJDialog : JDialog = scala.compiletime.uninitialized

    private var analyzeJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var blueJLabel : JLabel = scala.compiletime.uninitialized

    private var colorRangeJLabel : JLabel = scala.compiletime.uninitialized

    private var createStripImageJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var fileJMenu : JMenu = scala.compiletime.uninitialized

    private var generateSpriteSplitterMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var generateRotationMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var generateMirrorSpriteMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var generateRotationSpriteJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var greenJLabel : JLabel = scala.compiletime.uninitialized

    private var jPanel1 : JPanel = scala.compiletime.uninitialized

    private var mainJMenuBar : JMenuBar = scala.compiletime.uninitialized

    private var maxBlueJTextField : JTextField = scala.compiletime.uninitialized

    private var maxGreenJTextField : JTextField = scala.compiletime.uninitialized

    private var maxJLabel : JLabel = scala.compiletime.uninitialized

    private var maxRedJTextField : JTextField = scala.compiletime.uninitialized

    private var minBlueJTextField : JTextField = scala.compiletime.uninitialized

    private var minGreenJTextField : JTextField = scala.compiletime.uninitialized

    private var minJLabel : JLabel = scala.compiletime.uninitialized

    private var minRedJTextField : JTextField = scala.compiletime.uninitialized

    private var mirrorJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var okJButton : JButton = scala.compiletime.uninitialized

    private var openImageJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var processingJMenu : JMenu = scala.compiletime.uninitialized

    private var redJLabel : JLabel = scala.compiletime.uninitialized

    private var scaleImagesJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var canvasImagesJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var createIconImagesJMenuItem : JMenuItem = scala.compiletime.uninitialized

    private var titleJLabel : JLabel = scala.compiletime.uninitialized

    //Constructor
    {
        this.initComponents()
        val commonPhoneStrings : CommonPhoneStrings = CommonPhoneStrings.getInstance()
        //this.jPanel1.setLayout(new java.awt.FlowLayout());
        this.setSize(640, 480)
        this.getMaxRedJTextField().setText("255")
        this.getMaxGreenJTextField().setText("255")
        this.getMaxBlueJTextField().setText("255")
        this.getMinRedJTextField().setText(commonPhoneStrings.ZERO)
        this.getMinGreenJTextField().setText(commonPhoneStrings.ZERO)
        this.getMinBlueJTextField().setText(commonPhoneStrings.ZERO)
        this.fileJDialog = new FileJDialog()
        this.fileJDialog.addFinishedListener(this)
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        analysisActionJDialog = new JDialog()
        this.titleJLabel = new JLabel()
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
        this.jPanel1 = new JPanel()
        this.mainJMenuBar = new JMenuBar()
        this.fileJMenu = new JMenu()
        this.openImageJMenuItem = new JMenuItem()
        this.processingJMenu = new JMenu()
        this.analyzeJMenuItem = new JMenuItem()
        this.generateSpriteSplitterMenuItem = new JMenuItem()
        this.generateRotationMenuItem = new JMenuItem()
        this.generateMirrorSpriteMenuItem = new JMenuItem()
        this.generateRotationSpriteJMenuItem = new JMenuItem()
        this.createStripImageJMenuItem = new JMenuItem()
        this.mirrorJMenuItem = new JMenuItem()
        this.scaleImagesJMenuItem = new JMenuItem()
        this.canvasImagesJMenuItem = new JMenuItem()
        this.createIconImagesJMenuItem = new JMenuItem()
        this.analysisActionJDialog.setMinimumSize(new Dimension(350, 250))
        this.titleJLabel.setText("              Color At Action Options            ")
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
        var analysisActionJDialogLayout : _root_.org.jdesktop.layout.GroupLayout = new _root_.org.jdesktop.layout.GroupLayout(this.analysisActionJDialog.getContentPane())
        this.analysisActionJDialog.getContentPane().setLayout(analysisActionJDialogLayout)
        analysisActionJDialogLayout.setHorizontalGroup(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(analysisActionJDialogLayout.createSequentialGroup().addContainerGap().add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(analysisActionJDialogLayout.createSequentialGroup().add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(blueJLabel).add(greenJLabel).add(redJLabel).add(colorRangeJLabel)).add(29, 29, 29).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(_root_.org.jdesktop.layout.GroupLayout.TRAILING, minJLabel, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 58, _root_.java.lang.Short.MAX_VALUE).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.TRAILING, false).add(_root_.org.jdesktop.layout.GroupLayout.LEADING, minBlueJTextField).add(_root_.org.jdesktop.layout.GroupLayout.LEADING, minGreenJTextField).add(_root_.org.jdesktop.layout.GroupLayout.LEADING, minRedJTextField, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 42, _root_.java.lang.Short.MAX_VALUE).add(_root_.org.jdesktop.layout.GroupLayout.LEADING, okJButton))).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.TRAILING).add(_root_.org.jdesktop.layout.GroupLayout.LEADING, analysisActionJDialogLayout.createSequentialGroup().add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.TRAILING, false).add(_root_.org.jdesktop.layout.GroupLayout.LEADING, maxRedJTextField).add(_root_.org.jdesktop.layout.GroupLayout.LEADING, analysisActionJDialogLayout.createSequentialGroup().add(1, 1, 1).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(maxBlueJTextField).add(maxGreenJTextField, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 43, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)))).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED, 17, _root_.java.lang.Short.MAX_VALUE)).add(_root_.org.jdesktop.layout.GroupLayout.LEADING, maxJLabel, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, 61, _root_.java.lang.Short.MAX_VALUE)).addContainerGap()).add(_root_.org.jdesktop.layout.GroupLayout.TRAILING, analysisActionJDialogLayout.createSequentialGroup().add(titleJLabel).add(25, 25, 25)))))
        analysisActionJDialogLayout.setVerticalGroup(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.LEADING).add(analysisActionJDialogLayout.createSequentialGroup().add(titleJLabel).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.BASELINE).add(minJLabel).add(colorRangeJLabel).add(maxJLabel)).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.TRAILING).add(redJLabel).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.BASELINE).add(minRedJTextField, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE).add(maxRedJTextField, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.TRAILING).add(greenJLabel).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.BASELINE).add(minGreenJTextField, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE).add(maxGreenJTextField, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))).addPreferredGap(_root_.org.jdesktop.layout.LayoutStyle.RELATED).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.TRAILING).add(blueJLabel).add(analysisActionJDialogLayout.createParallelGroup(_root_.org.jdesktop.layout.GroupLayout.BASELINE).add(minBlueJTextField, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE).add(maxBlueJTextField, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, _root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.org.jdesktop.layout.GroupLayout.PREFERRED_SIZE))).add(16, 16, 16).add(okJButton).addContainerGap(_root_.org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, _root_.java.lang.Short.MAX_VALUE)))
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE)
        getContentPane().setLayout(new GridLayout(1, 0))
        this.jPanel1.setLayout(new GridLayout(1, 0))
        getContentPane().add(this.jPanel1)
        this.fileJMenu.setText("File")
        this.fileJMenu.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    fileJMenuActionPerformed(evt)
                }

            })
        this.openImageJMenuItem.setText("Open")
        this.openImageJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    openImageJMenuItemActionPerformed(evt)
                }

            })
        this.fileJMenu.add(this.openImageJMenuItem)
        this.mainJMenuBar.add(this.fileJMenu)
        this.processingJMenu.setText("Processing")
        this.processingJMenu.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    processingJMenuActionPerformed(evt)
                }

            })
        this.analyzeJMenuItem.setText("Image Analyze")
        this.analyzeJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    analyzeJMenuItemActionPerformed(evt)
                }

            })
        this.processingJMenu.add(this.analyzeJMenuItem)
        this.generateMirrorSpriteMenuItem.setText("Mirror Sprite Generator")
        this.generateMirrorSpriteMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    generateMirrorSpriteMenuItemActionPerformed(evt)
                }

            })
        this.processingJMenu.add(this.generateMirrorSpriteMenuItem)
        this.generateRotationSpriteJMenuItem.setText("Rotation Sprite Generator")
        this.generateRotationSpriteJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    generateRotationSpriteJMenuItemActionPerformed(evt)
                }

            })
        this.processingJMenu.add(this.generateRotationSpriteJMenuItem)
        this.generateSpriteSplitterMenuItem.setText("Sprite Splitter Generator")
        this.generateSpriteSplitterMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    generateSpriteSplitterMenuItemActionPerformed(evt)
                }

            })
        this.processingJMenu.add(this.generateSpriteSplitterMenuItem)
        this.generateRotationMenuItem.setText("Rotate Image Generator")
        this.generateRotationMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    generateRotationMenuItemActionPerformed(evt)
                }

            })
        this.processingJMenu.add(this.generateRotationMenuItem)
        this.createStripImageJMenuItem.setText("Multi Image Unifier")
        this.createStripImageJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    createStripImageJMenuItemActionPerformed(evt)
                }

            })
        this.processingJMenu.add(this.createStripImageJMenuItem)
        this.mirrorJMenuItem.setText("Mirror Image(s)")
        this.mirrorJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    mirrorJMenuItemActionPerformed(evt)
                }

            })
        this.processingJMenu.add(this.mirrorJMenuItem)
        this.scaleImagesJMenuItem.setText("Scale Image(s)")
        this.scaleImagesJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    scaleImagesJMenuItemActionPerformed(evt)
                }

            })
        this.processingJMenu.add(this.scaleImagesJMenuItem)
        this.canvasImagesJMenuItem.setText("Canvas Image(s)")
        this.canvasImagesJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    canvasImagesJMenuItemActionPerformed(evt)
                }

            })
        this.processingJMenu.add(this.canvasImagesJMenuItem)
        this.createIconImagesJMenuItem.setText("Create Icon Image(s)")
        this.createIconImagesJMenuItem.addActionListener(new ActionListener {
                override def actionPerformed(evt : ActionEvent) : Unit = {
                    createIconsJMenuItemActionPerformed(evt)
                }

            })
        this.processingJMenu.add(this.createIconImagesJMenuItem)
        this.mainJMenuBar.add(this.processingJMenu)
        setJMenuBar(this.mainJMenuBar)
        pack()
    }

    // </editor-fold>//GEN-END:initComponents
    private def createStripImageJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_createStripImageJMenuItemActionPerformed
        try {
            var imageUnifierJPanel : ImageUnifierJPanel = new ImageUnifierJPanel(this.imageProcessorInput)
            this.jPanel1.removeAll()
            this.jPanel1.add(imageUnifierJPanel)
            this.jPanel1.updateUI()
            ImageToolJFrame.imageProcessorInputCompositeInterface = imageUnifierJPanel
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "createStripImageJMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_createStripImageJMenuItemActionPerformed
    private def okJButtonActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_okJButtonActionPerformed
        try {
            this.logUtil.putF("Starting", this, "okJButtonActionPerformed")
            val imageAnalysisResultsArray : Array[ImageAnalysisResults] = ImageAnalysis.getInstance().process(this.imageProcessorInput.getBufferedImageArray(), this.getColorRangeInterface())
            this.jPanel1.removeAll()
            this.jPanel1.add(new ImageAnalysisResultsJPanel(imageAnalysisResultsArray))
            this.jPanel1.updateUI()
            this.analysisActionJDialog.setVisible(false)
            ImageToolJFrame.imageProcessorInputCompositeInterface = null
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "okJButtonActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_okJButtonActionPerformed
    private def processingJMenuActionPerformed(evt : ActionEvent) : Unit = {
    }

    //GEN-LAST:event_processingJMenuActionPerformed
    private def openImageJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_openImageJMenuItemActionPerformed
        try {
            this.logUtil.putF("Starting", this, "openImageJMenuItemActionPerformed")
            this.fileJDialog.setVisible(true)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "openImageJMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_openImageJMenuItemActionPerformed
    def onFiles(files : Array[File]) : Unit = {
        try {
            this.logUtil.putF(("Reading " + files.length) + " files.", this, "onFiles")
            Arrays.sort(files, new Comparator[File] {
                    override def compare(file1 : File, file2 : File) : Int = {
                        val fileNameIndexValue1 : Int = extractIndexNumberIfAnyFromFileName(file1.getName())
                        val fileNameIndexValue2 : Int = extractIndexNumberIfAnyFromFileName(file2.getName())
                        return fileNameIndexValue1 - fileNameIndexValue2
                    }

                    private def extractIndexNumberIfAnyFromFileName(name : String) : Int = {
                        var i : Int = 0
                        try {
                            val start : Int = name.lastIndexOf('_') + 1
                            val end : Int = name.lastIndexOf('.')
                            val number : String = name.substring(start, end)
                            i = Integer.parseInt(number)
                        } catch {
                            case e : Exception => {
                                i = 0
                            }
                        }
                        return i
                    }

                })
            val bufferedImageArray : Array[BufferedImage] = new Array[BufferedImage](files.length)

            {
                var index : Int = 0
                while (index < files.length) {
                    bufferedImageArray(index) = ImageIO.read(files(index))
                    if (bufferedImageArray(index) == null) {
                        throw new Exception("Unable to read file: " + files(index).getPath())
                    }
                    index += 1
                }
            }
            this.imageProcessorInput = new ImageProcessorInput(files, bufferedImageArray)
            this.fileJDialog.setVisible(false)
            if (ImageToolJFrame.imageProcessorInputCompositeInterface != null) {
                ImageToolJFrame.imageProcessorInputCompositeInterface.setImageProcessorInput(this.imageProcessorInput)
            }
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "onFiles", e)
            }
        }
    }

    private def fileJMenuActionPerformed(evt : ActionEvent) : Unit = {
    }

    //GEN-LAST:event_fileJMenuActionPerformed
    private def analyzeJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_analyzeJMenuItemActionPerformed
        try {
            this.logUtil.putF("Starting", this, "analyzeJMenuItemActionPerformed")
            this.analysisActionJDialog.setVisible(true)
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "analyzeJMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_analyzeJMenuItemActionPerformed
    private def generateRotationSpriteJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_generateRotationSpriteJMenuItemActionPerformed
        try {
            this.logUtil.putF("Starting", this, "generateRotationSpriteJMenuItemActionPerformed")
            var spriteImageJPanel : RotationSpriteImageJPanel = new RotationSpriteImageJPanel(this.imageProcessorInput)
            this.jPanel1.removeAll()
            this.jPanel1.add(spriteImageJPanel)
            this.jPanel1.updateUI()
            ImageToolJFrame.imageProcessorInputCompositeInterface = spriteImageJPanel
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "generateRotationSpriteJMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_generateRotationSpriteJMenuItemActionPerformed
    private def generateSpriteSplitterMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_generateRotationMenuItemActionPerformed
        try {
            this.logUtil.putF("Starting", this, "generateRotationSpriteJMenuItemActionPerformed")
            var imageJPanel : SpriteSplitterImageJPanel = new SpriteSplitterImageJPanel(this.imageProcessorInput)
            this.jPanel1.removeAll()
            this.jPanel1.add(imageJPanel)
            this.jPanel1.updateUI()
            ImageToolJFrame.imageProcessorInputCompositeInterface = imageJPanel
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "generateRotationMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_generateRotationMenuItemActionPerformed
    private def generateRotationMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-HEADEREND:event_generateRotationMenuItemActionPerformed
        try {
            this.logUtil.putF("Starting", this, "generateRotationSpriteJMenuItemActionPerformed")
            var rotationImageJPanel : RotationImageJPanel = new RotationImageJPanel(this.imageProcessorInput)
            this.jPanel1.removeAll()
            this.jPanel1.add(rotationImageJPanel)
            this.jPanel1.updateUI()
            ImageToolJFrame.imageProcessorInputCompositeInterface = rotationImageJPanel
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "generateRotationMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_generateRotationMenuItemActionPerformed
    private def scaleImagesJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_scaleImagesJMenuItemActionPerformed
        try {
            this.logUtil.putF(this.commonStrings.START, this, "scaleImagesJMenuItemActionPerformed")
            val resizeImageJPanel : ResizeImageJPanel = new ResizeImageJPanel(this.imageProcessorInput)
            this.jPanel1.removeAll()
            this.jPanel1.add(resizeImageJPanel)
            this.jPanel1.updateUI()
            ImageToolJFrame.imageProcessorInputCompositeInterface = resizeImageJPanel
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "scaleImagesJMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_scaleImagesJMenuItemActionPerformed
    private def createIconsJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_createIconsJMenuItemActionPerformed
        try {
            this.logUtil.putF(this.commonStrings.START, this, "createIconsJMenuItemActionPerformed")
            val createIconImagesJPanel : CreateIconImagesJPanel = new CreateIconImagesJPanel(this.imageProcessorInput)
            this.jPanel1.removeAll()
            this.jPanel1.add(createIconImagesJPanel)
            this.jPanel1.updateUI()
            ImageToolJFrame.imageProcessorInputCompositeInterface = createIconImagesJPanel
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "scaleImagesJMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:createIconsJMenuItemActionPerformed
    private def canvasImagesJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_scaleImagesJMenuItemActionPerformed
        try {
            this.logUtil.putF(this.commonStrings.START, this, "canvasImagesJMenuItemActionPerformed")
            val resizeImageJPanel : CanvasImageJPanel = new CanvasImageJPanel(this.imageProcessorInput)
            this.jPanel1.removeAll()
            this.jPanel1.add(resizeImageJPanel)
            this.jPanel1.updateUI()
            ImageToolJFrame.imageProcessorInputCompositeInterface = resizeImageJPanel
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "scaleImagesJMenuItemActionPerformed", e)
            }
        }
    }

    private def generateMirrorSpriteMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_generateMirrorSpriteMenuItemActionPerformed
        try {
            this.logUtil.putF("Starting", this, "generateMirrorSpriteJMenuItemActionPerformed")
            var spriteImageJPanel : MirrorSpriteImageJPanel = new MirrorSpriteImageJPanel(this.imageProcessorInput)
            this.jPanel1.removeAll()
            this.jPanel1.add(spriteImageJPanel)
            this.jPanel1.updateUI()
            ImageToolJFrame.imageProcessorInputCompositeInterface = spriteImageJPanel
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "generateMirrorSpriteJMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_generateMirrorSpriteMenuItemActionPerformed
    private def mirrorJMenuItemActionPerformed(evt : ActionEvent) : Unit = {
        //GEN-FIRST:event_mirrorJMenuItemActionPerformed
        try {
            this.logUtil.putF("Starting", this, "generateMirrorJMenuItemActionPerformed")
            var mirrorImageJPanel : MirrorImageJPanel = new MirrorImageJPanel(this.imageProcessorInput)
            this.jPanel1.removeAll()
            this.jPanel1.add(mirrorImageJPanel)
            this.jPanel1.updateUI()
            ImageToolJFrame.imageProcessorInputCompositeInterface = mirrorImageJPanel
        } catch {
            case e : Exception => {
                this.logUtil.put(this.commonStrings.EXCEPTION, this, "generateMirrorJMenuItemActionPerformed", e)
            }
        }
    }

    //GEN-LAST:event_mirrorJMenuItemActionPerformed
    private def getColorRangeInterface() : ColorRangeInterface = {
        var colorRangeInterface : ColorRangeInterface = (new ColorRange()).asInstanceOf[ColorRangeInterface]
        colorRangeInterface.setMinRed(new Integer(this.getMinRedJTextField().getText()).intValue())
        colorRangeInterface.setMaxRed(new Integer(this.getMaxRedJTextField().getText()).intValue())
        colorRangeInterface.setMinGreen(new Integer(this.getMinGreenJTextField().getText()).intValue())
        colorRangeInterface.setMaxGreen(new Integer(this.getMaxGreenJTextField().getText()).intValue())
        colorRangeInterface.setMinBlue(new Integer(this.getMinBlueJTextField().getText()).intValue())
        colorRangeInterface.setMaxBlue(new Integer(this.getMaxBlueJTextField().getText()).intValue())
        return colorRangeInterface
    }

    def getMaxBlueJTextField() : JTextField = {
        return this.maxBlueJTextField
    }

    def setMaxBlueJTextField(maxBlueJTextField : JTextField) : Unit = {
        this.maxBlueJTextField = this.maxBlueJTextField
    }

    def getMaxGreenJTextField() : JTextField = {
        return this.maxGreenJTextField
    }

    def setMaxGreenJTextField(maxGreenJTextField : JTextField) : Unit = {
        this.maxGreenJTextField = this.maxGreenJTextField
    }

    def getMaxRedJTextField() : JTextField = {
        return this.maxRedJTextField
    }

    def setMaxRedJTextField(maxRedJTextField : JTextField) : Unit = {
        this.maxRedJTextField = this.maxRedJTextField
    }

    def getMinBlueJTextField() : JTextField = {
        return this.minBlueJTextField
    }

    def setMinBlueJTextField(minBlueJTextField : JTextField) : Unit = {
        this.minBlueJTextField = this.minBlueJTextField
    }

    def getMinGreenJTextField() : JTextField = {
        return this.minGreenJTextField
    }

    def setMinGreenJTextField(minGreenJTextField : JTextField) : Unit = {
        this.minGreenJTextField = this.minGreenJTextField
    }

    def getMinRedJTextField() : JTextField = {
        return this.minRedJTextField
    }

    def setMinRedJTextField(minRedJTextField : JTextField) : Unit = {
        this.minRedJTextField = this.minRedJTextField
    }

}

object ImageToolJFrame {
    private var imageProcessorInputCompositeInterface : ImageProcessorInputCompositeInterface = null

}


