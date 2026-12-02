/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package org.allbinary.graphics.j2me.workarea.tools

import _root_.java.awt.Font
import _root_.java.awt.GridLayout
import _root_.java.awt.event.MouseAdapter
import _root_.java.awt.event.MouseEvent
import _root_.javax.swing.JButton
import _root_.javax.swing.JList
import _root_.javax.swing.JPanel

class ToolJPanel() extends JPanel {

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private var arcJButton : JButton = scala.compiletime.uninitialized

    private var charJButton : JButton = scala.compiletime.uninitialized

    private var colorJList : JList[Object] = scala.compiletime.uninitialized

    private var colorJPanel : JPanel = scala.compiletime.uninitialized

    private var dottedArcJButton : JButton = scala.compiletime.uninitialized

    private var dottedFillArcJButton : JButton = scala.compiletime.uninitialized

    private var dottedFillRectJButton : JButton = scala.compiletime.uninitialized

    private var dottedFillRountRectJButton : JButton = scala.compiletime.uninitialized

    private var dottedLineJButton : JButton = scala.compiletime.uninitialized

    private var dottedRectButton : JButton = scala.compiletime.uninitialized

    private var fillArcJButton : JButton = scala.compiletime.uninitialized

    private var fillRectJButton : JButton = scala.compiletime.uninitialized

    private var fillRoundRectJButton : JButton = scala.compiletime.uninitialized

    private var imageJButton : JButton = scala.compiletime.uninitialized

    private var lineJButton : JButton = scala.compiletime.uninitialized

    private var rectJButton : JButton = scala.compiletime.uninitialized

    private var roundRectJButton : JButton = scala.compiletime.uninitialized

    private var stringJButton : JButton = scala.compiletime.uninitialized

    //Constructor
    {
        this.initComponents()
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private def initComponents() : Unit = {
        lineJButton = new JButton()
        this.rectJButton = new JButton()
        this.arcJButton = new JButton()
        this.stringJButton = new JButton()
        this.charJButton = new JButton()
        this.roundRectJButton = new JButton()
        this.imageJButton = new JButton()
        this.fillArcJButton = new JButton()
        this.fillRectJButton = new JButton()
        this.fillRoundRectJButton = new JButton()
        this.dottedLineJButton = new JButton()
        this.dottedRectButton = new JButton()
        this.dottedArcJButton = new JButton()
        this.dottedFillRectJButton = new JButton()
        this.dottedFillArcJButton = new JButton()
        this.dottedFillRountRectJButton = new JButton()
        this.colorJPanel = new JPanel()
        this.colorJList = new JList()
        this.setLayout(new GridLayout(17, 1))
        // NOI18N
        lineJButton.setFont(new Font("Dialog", 0, 10))
        lineJButton.setText(LinesGraphicItem.getStaticName())
        lineJButton.addMouseListener(new MouseAdapter {
                def mouseClicked(evt : MouseEvent) : Unit = {
                    lineJButtonMouseClicked(evt)
                }

            })
        add(this.lineJButton)
        this.rectJButton.setFont(new Font("Dialog", 0, 10))
        this.rectJButton.setText("Rect")
        this.rectJButton.addMouseListener(new MouseAdapter {
                def mouseClicked(evt : MouseEvent) : Unit = {
                    rectJButtonMouseClicked(evt)
                }

            })
        add(this.rectJButton)
        this.arcJButton.setFont(new Font("Dialog", 0, 10))
        this.arcJButton.setText("Arc")
        this.arcJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    arcJButtonMousePressed(evt)
                }

            })
        add(this.arcJButton)
        this.stringJButton.setFont(new Font("Dialog", 0, 10))
        this.stringJButton.setText("String")
        this.stringJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    stringJButtonMousePressed(evt)
                }

            })
        add(this.stringJButton)
        this.charJButton.setFont(new Font("Dialog", 0, 10))
        this.charJButton.setText("Char")
        this.charJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    charJButtonMousePressed(evt)
                }

            })
        add(this.charJButton)
        this.roundRectJButton.setFont(new Font("Dialog", 0, 10))
        this.roundRectJButton.setText("Round Rect")
        this.roundRectJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    roundRectJButtonMousePressed(evt)
                }

            })
        add(this.roundRectJButton)
        this.imageJButton.setFont(new Font("Dialog", 0, 10))
        this.imageJButton.setText("Image")
        this.imageJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    imageJButtonMousePressed(evt)
                }

            })
        add(this.imageJButton)
        this.fillArcJButton.setFont(new Font("Dialog", 0, 10))
        this.fillArcJButton.setText("Fill Arc")
        this.fillArcJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    fillArcJButtonMousePressed(evt)
                }

            })
        add(this.fillArcJButton)
        this.fillRectJButton.setFont(new Font("Dialog", 0, 10))
        this.fillRectJButton.setText("Fill Rect")
        this.fillRectJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    fillRectJButtonMousePressed(evt)
                }

            })
        add(this.fillRectJButton)
        this.fillRoundRectJButton.setFont(new Font("Dialog", 0, 10))
        this.fillRoundRectJButton.setText("Fill Rnd Rect")
        this.fillRoundRectJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    fillRoundRectJButtonMousePressed(evt)
                }

            })
        add(this.fillRoundRectJButton)
        this.dottedLineJButton.setFont(new Font("Dialog", 0, 10))
        this.dottedLineJButton.setText("Dot Line")
        this.dottedLineJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    dottedLineJButtonMousePressed(evt)
                }

            })
        add(this.dottedLineJButton)
        this.dottedRectButton.setFont(new Font("Dialog", 0, 10))
        this.dottedRectButton.setText("Dot Rect")
        this.dottedRectButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    dottedRectButtonMousePressed(evt)
                }

            })
        add(this.dottedRectButton)
        this.dottedArcJButton.setFont(new Font("Dialog", 0, 10))
        this.dottedArcJButton.setText("Dot Arc")
        this.dottedArcJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    dottedArcJButtonMousePressed(evt)
                }

            })
        add(this.dottedArcJButton)
        this.dottedFillRectJButton.setFont(new Font("Dialog", 0, 10))
        this.dottedFillRectJButton.setText("Dot Fill Rect")
        this.dottedFillRectJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    dottedFillRectJButtonMousePressed(evt)
                }

            })
        add(this.dottedFillRectJButton)
        this.dottedFillArcJButton.setFont(new Font("Dialog", 0, 10))
        this.dottedFillArcJButton.setText("Dot Fill Arc")
        this.dottedFillArcJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    dottedFillArcJButtonMousePressed(evt)
                }

            })
        add(this.dottedFillArcJButton)
        this.dottedFillRountRectJButton.setFont(new Font("Dialog", 0, 10))
        this.dottedFillRountRectJButton.setText("Dot Fill Rnd Rect")
        this.dottedFillRountRectJButton.addMouseListener(new MouseAdapter {
                def mousePressed(evt : MouseEvent) : Unit = {
                    dottedFillRountRectJButtonMousePressed(evt)
                }

            })
        add(this.dottedFillRountRectJButton)
        this.colorJPanel.setLayout(new GridLayout(1, 1))
        this.colorJPanel.add(this.colorJList)
        add(this.colorJPanel)
    }

    // </editor-fold>//GEN-END:initComponents
    private def dottedFillRountRectJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_dottedFillRountRectJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.dottedFillRountRectJButton.getText())
    }

    //GEN-LAST:event_dottedFillRountRectJButtonMousePressed
    private def dottedFillArcJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_dottedFillArcJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.dottedFillArcJButton.getText())
    }

    //GEN-LAST:event_dottedFillArcJButtonMousePressed
    private def dottedFillRectJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_dottedFillRectJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.dottedFillRectJButton.getText())
    }

    //GEN-LAST:event_dottedFillRectJButtonMousePressed
    private def dottedArcJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_dottedArcJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.dottedArcJButton.getText())
    }

    //GEN-LAST:event_dottedArcJButtonMousePressed
    private def dottedRectButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_dottedRectButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.dottedRectButton.getText())
    }

    //GEN-LAST:event_dottedRectButtonMousePressed
    private def dottedLineJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_dottedLineJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.dottedLineJButton.getText())
    }

    //GEN-LAST:event_dottedLineJButtonMousePressed
    private def fillRoundRectJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_fillRoundRectJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.fillRoundRectJButton.getText())
    }

    //GEN-LAST:event_fillRoundRectJButtonMousePressed
    private def fillRectJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_fillRectJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.fillRectJButton.getText())
    }

    //GEN-LAST:event_fillRectJButtonMousePressed
    private def fillArcJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_fillArcJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.fillArcJButton.getText())
    }

    //GEN-LAST:event_fillArcJButtonMousePressed
    private def imageJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_imageJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.imageJButton.getText())
    }

    //GEN-LAST:event_imageJButtonMousePressed
    private def roundRectJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_roundRectJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.roundRectJButton.getText())
    }

    //GEN-LAST:event_roundRectJButtonMousePressed
    private def charJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_charJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.charJButton.getText())
    }

    //GEN-LAST:event_charJButtonMousePressed
    private def stringJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_stringJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.stringJButton.getText())
    }

    //GEN-LAST:event_stringJButtonMousePressed
    private def arcJButtonMousePressed(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_arcJButtonMousePressed
        ToolFactory.getInstance().setSelectedTool(this.arcJButton.getText())
    }

    //GEN-LAST:event_arcJButtonMousePressed
    private def rectJButtonMouseClicked(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_rectJButtonMouseClicked
        ToolFactory.getInstance().setSelectedTool(this.rectJButton.getText())
    }

    //GEN-LAST:event_rectJButtonMouseClicked
    private def lineJButtonMouseClicked(evt : MouseEvent) : Unit = {
        //GEN-HEADEREND:event_lineJButtonMouseClicked
        ToolFactory.getInstance().setSelectedTool(this.lineJButton.getText())
    }

}

object ToolJPanel {
}


