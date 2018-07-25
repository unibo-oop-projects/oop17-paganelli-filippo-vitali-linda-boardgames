package boardgames.view;

import java.awt.event.ActionListener;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainFrameFactory implements GameFrameFactory{

    @Override
    public JFrame createFrame(Optional<String>  title) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public JPanel cratePanel(Optional<String>  title) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public JButton createButton(Optional<ActionListener>  al, Optional<String>  label) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public JLabel createJLabel(Optional<String>  s) {
        // TODO Auto-generated method stub
        return null;
    }

}
