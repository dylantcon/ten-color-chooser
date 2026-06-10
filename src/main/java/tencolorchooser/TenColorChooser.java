/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package tencolorchooser;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;


/**
 *
 * @author dylan
 */
public class TenColorChooser 
{
    // execute the application
    public static void main(String[] args)
    {
      // build the GUI on the Event Dispatch Thread
      SwingUtilities.invokeLater( new Runnable()
      {
        @Override
        public void run()
        {
          // create the frame for our TenColorPanel
          JFrame frame = new JFrame( "Change The Color!" );
          frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );

          TenColorPanel TcP = new TenColorPanel();
          frame.add( TcP );
          frame.setSize( 640, 480 );
          frame.setVisible( true );
        }
      } );
    }
}
