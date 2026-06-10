/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tencolorchooser;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author dylan
 */
public class TenColorPanel extends JPanel {

  // ------------- MEMBER DATA ---------------
  private final static int COLOR_NUM = 10;
  private final static int NUM_PICKER_COLS = 1;
  public final static Color DEFAULT_COLOR = Color.WHITE;

  // constructor for a TenColorPanel
  public TenColorPanel() {
    // vertical list of colors and their associated buttons
    
    this.setLayout(new GridLayout(COLOR_NUM, NUM_PICKER_COLS));
    for (int i = 1; i <= COLOR_NUM; i++) {
      ColorChooserRowEntry rowEntry = ColorChooserRowEntry.factory();
      this.add(rowEntry);
    }
  }

  @Override // override paintComponent, although no extra drawing is required
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
  }
} // end class TenColorPanel
