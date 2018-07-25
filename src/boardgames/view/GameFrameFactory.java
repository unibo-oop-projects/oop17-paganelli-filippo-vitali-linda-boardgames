package boardgames.view;

import java.awt.event.ActionListener;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

//abstract factory
/**
 * Interface that models a frame factory.
 *
 */
public interface GameFrameFactory {

    /**
     * @param title 
     *            the name of frame
     * @return a new Frame with specified dimensions
     */
    JFrame createFrame(Optional<String> title);

    /**
     * @param title 
     *            the name of panel
     * @return  new Panel with specified components
     */
    JPanel cratePanel(Optional<String>  title);

    /**
     * @param al 
     * @param label 
     * @return new JButton with specified text and actionListener added
     */
    JButton createButton(Optional<ActionListener> al, Optional<String>  label);

    /**
     * @param s 
     * @return a new JLabel with the specified look
     */
    JLabel createJLabel(Optional<String> s);

}
