package boardgames.view;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.LayoutManager;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.WindowConstants;
import javax.swing.border.TitledBorder;

public class PopUpFactory implements GameFrameFactory{

    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    private static final double PERC_RESIZE_MENU = 0.170;

    @Override
    public JFrame createFrame(final Optional<String> title) {
        final JFrame jf = new JFrame(title.get());
        
        jf.setSize((int) (this.screenSize.getWidth() * PERC_RESIZE_MENU),
                (int) (this.screenSize.getHeight() * PERC_RESIZE_MENU));
        jf.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        jf.setLayout(new BorderLayout());
        return jf;
    }

    @Override
    public JPanel cratePanel(final Optional<String> question, final LayoutManager lm , boolean visible) {
        final JPanel jp = new JPanel();
        jp.setLayout(lm);
      if(!question.equals(Optional.empty())) {
            jp.setBorder(new TitledBorder(question.get()));
        }
   
        
        jp.setVisible(visible);
        return jp;
    }

    @Override
    public JButton createButton(final Optional<ActionListener> al, final Optional<String>  label) {
        final JButton jb = new JButton();
        if(!label.equals(Optional.empty())) {
            jb.setText(label.get());
        }
        if(!al.equals(Optional.empty())) {
        jb.addActionListener(al.get());
        }
        return jb;
    }

    @Override
    public JLabel createJLabel(final Optional<String> s) {
        final JLabel jl = new JLabel(s.get());
        return jl;
    }

    @Override
    public GridBagConstraints createGridBagConstraints() {
        final GridBagConstraints cnst = new GridBagConstraints();
        cnst.fill = GridBagConstraints.HORIZONTAL;
        cnst.gridy = 0;
        return cnst;
    }

    @Override
    public GroupLayout createGroupLayout(JPanel panel) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public JTextArea createJTextArea(Optional<String> title,boolean opaque, boolean editable) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public JScrollPane createJScrollPane(Component c, LayoutManager l) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public JCheckBox createCheckBox(Optional<String> title) {
        // TODO Auto-generated method stub
        return null;
    }

}
