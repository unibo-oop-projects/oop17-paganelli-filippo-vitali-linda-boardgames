package boardgames.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.LayoutManager;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import javax.swing.border.TitledBorder;

public class PopUpFactory implements GameFrameFactory{
    
    //un factory non simple è quello che specifica le dimensioni anche del panel
    
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    private static final double PERC_RESIZE_MENU = 0.170;

    @Override
    public JFrame createFrame(Optional<String> title) {
        final JFrame jf = new JFrame(title.get());
        jf.setSize((int) (this.screenSize.getWidth() * PERC_RESIZE_MENU),
                (int) (this.screenSize.getHeight() * PERC_RESIZE_MENU));
        jf.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);

        return jf;
    }

    @Override
    public JPanel cratePanel(Optional<String>  question) {
        final JPanel jp = new JPanel();
        jp.setLayout(new GridBagLayout());
        try{
            jp.setBorder(new TitledBorder(question.get()));
        }catch(NoSuchElementException e){
            
        }
//        jp.setBorder(new TitledBorder(question.get()));
        return jp;
    }

    @Override
    public JButton createButton(Optional<ActionListener> al, Optional<String>  label) {
        final JButton jb = new JButton(label.get());
        jb.addActionListener(al.get());
        return jb;
    }

    @Override
    public JLabel createJLabel(Optional<String> s) {
        final JLabel jl = new JLabel(s.get());
        return jl;
    }

 

}
