/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tencolorchooser;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author dylan
 */
public class ColorChooserRowControlPanel extends JPanel implements ActionListener {
  
  private static final int CTRLPNL_ROWS = 1;
  private static final int CTRLPNL_COLS = 4;
  private static final int ZERO = 0;
  private static final int ONE = 1;
  private static final int TWO = 2;
  private static final int THREE = 3;
  private static final int FOUR = 4;
  private static final String ZEROCHAR = "0";
  private static final String HEX_PREDICATE = ZEROCHAR + "x";
  private static final String CHOOSE = "Choose";
  private static final String DARKEN = "Darken";
  private static final String BRIGHTEN = "Brighten";
  private static final String FONTNAME = "Monospaced";
  private final JTextField colorLabel;
  private final JPanel padPanel;
  private final JPanel managedPanel;
  private final JButton pickerButton;
  private final JButton darkenButton;
  private final JButton brightenButton;

  private Color clr = TenColorPanel.DEFAULT_COLOR;

  public ColorChooserRowControlPanel(JPanel managedPanel) {
    super();
    this.setLayout(new GridLayout(CTRLPNL_ROWS, CTRLPNL_COLS));
    this.pickerButton = new JButton(CHOOSE);
    this.darkenButton = new JButton(DARKEN);
    this.brightenButton = new JButton(BRIGHTEN);
    this.colorLabel = new JTextField(getRowColorString());
    this.managedPanel = managedPanel;

    colorLabel.setEditable(false);
    colorLabel.setBorder(null);
    colorLabel.setOpaque(false);
    colorLabel.setFont(new Font(FONTNAME, Font.BOLD, (int) 12f));
    
    darkenButton.addActionListener(ColorChooserRowControlPanel.this);
    brightenButton.addActionListener(ColorChooserRowControlPanel.this);

    this.padPanel = new JPanel(new GridBagLayout());
    padPanel.add(colorLabel);

    add(pickerButton);
    add(darkenButton);
    add(brightenButton);
    add(padPanel);
  }

  public JButton getPickerButton() {
    return this.pickerButton;
  }

  public Color handleColorize(Color c) {
    this.clr = c;
    updateRow();
    managedPanel.setBackground(c);
    managedPanel.repaint();
    return c;
  }

  private static String hexStr(ByteHexLabel... labels) {
    StringBuilder hexStringAccumulator = new StringBuilder();
    for (ByteHexLabel l : labels) {
      if (l.i8 == ZERO) 
        hexStringAccumulator.append(l.predicate.toString());
      else 
        hexStringAccumulator.append(l.predicate.toString())
                .append(Integer.toHexString(l.i8));
    }
    return HEX_PREDICATE + hexStringAccumulator.toString();
  }

  private String getRowColorString() {
    ByteHexLabel[] bhls = {
      new ByteHexLabel(clr.getRed(), new StringBuilder()),
      new ByteHexLabel(clr.getGreen(), new StringBuilder()),
      new ByteHexLabel(clr.getBlue(), new StringBuilder())
    };

    for (int i = ZERO; i < THREE; i++) {
      int accumulator = ONE, channel = bhls[i].i8, unutilizedDigits = TWO;
      if (channel > ZERO) {
        do {
          --unutilizedDigits;
          accumulator <<= FOUR;
        } while (accumulator - channel <= ZERO);
      }
      for (int d = ZERO; d < unutilizedDigits; d++) {
        bhls[i].predicate.append(ZEROCHAR);
      }
    }

    return hexStr(bhls);
  }

  private void updateRow() {
    colorLabel.setText(getRowColorString());
    colorLabel.repaint();
    managedPanel.repaint();
  }
  
  private Color darken(Color c) {
    return c.darker();
  }
  
  private Color brighten(Color c) {
    return c.brighter();
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == darkenButton) {
      handleColorize(darken(clr));
    } else if (e.getSource() == brightenButton) {
      handleColorize(brighten(clr));
    }
  }

  static class ByteHexLabel {

    protected int i8;
    protected StringBuilder predicate;

    public ByteHexLabel(int r8, StringBuilder p) {
      i8 = clamp255(r8);
      predicate = p;
    }

    private static int clamp255(int val) {
      val &= ~(val >> 0x1F);
      return ((val | ((0xFF - val) >> 0x1F)) & 0xFF);
    }
  }
}
