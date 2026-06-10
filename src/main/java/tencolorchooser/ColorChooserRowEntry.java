/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tencolorchooser;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JColorChooser;
import javax.swing.JPanel;

/**
 *
 * @author dylan
 */
public class ColorChooserRowEntry extends JPanel implements ActionListener {
  
  private static final String CHOOSE_A__COLOR = "Choose a Color";
  private final JPanel colorPanel;
  private final ColorChooserRowControlPanel controlPanel;
  private static final int NUM_ROW_ENTRY_ROWS = 1;
  private static final int NUM_ROW_ENTRY_COLS = 2;

  public ColorChooserRowEntry(JPanel clrPnl, ColorChooserRowControlPanel ctrlPnl) {
    super(new GridLayout(NUM_ROW_ENTRY_ROWS, NUM_ROW_ENTRY_COLS));
    
    colorPanel = clrPnl;
    controlPanel = ctrlPnl;
    
    controlPanel.getPickerButton().addActionListener(ColorChooserRowEntry.this);
    
    add(colorPanel);
    add(controlPanel);
  }

  public void assignRowEntryColor(Color col) {
    colorPanel.setBackground(controlPanel.handleColorize(col));
    colorPanel.repaint();
    controlPanel.repaint();
  }

  public static ColorChooserRowEntry factory() {
    JPanel pnl = new JPanel();
    pnl.setBackground(TenColorPanel.DEFAULT_COLOR);
    ColorChooserRowControlPanel ctrlPnl = new ColorChooserRowControlPanel(pnl);
    return new ColorChooserRowEntry(pnl, ctrlPnl);
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    Color chosenColor = JColorChooser.showDialog(null, CHOOSE_A__COLOR, colorPanel.getBackground());
    if (chosenColor != null) {
      assignRowEntryColor(chosenColor);
    }
  }
  
  @Override // override paintComponent, although no extra drawing is required
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
  }
} // end class ColorChooserRowEntry