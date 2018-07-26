package boardgames.view;

import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.LayoutManager;
import java.awt.event.ActionListener;
import java.util.NoSuchElementException;
import java.util.Optional;

import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.TitledBorder;

public class MainFrameFactory implements GameFrameFactory{

    @Override
    public JFrame createFrame(final Optional<String>  title) {
        final JFrame jf = new JFrame(title.get());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        return jf;
    }

    @Override
    public JPanel cratePanel(final Optional<String>  title , final LayoutManager lm) {
        final JPanel panel = new JPanel(lm);
        try {
            panel.setBorder(new TitledBorder(title.get()));
        } catch (NoSuchElementException e) {

        }
        return panel;
    }

    @Override
    public JButton createButton(final Optional<ActionListener>  al, Optional<String>  label) {
        final JButton jb = new JButton(label.get());
        jb.addActionListener(al.get());
        return jb;
    }

    @Override
    public JLabel createJLabel(final Optional<String>  s) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public GridBagConstraints createGridBagConstraints() {
        return null;
    }


    public JScrollPane createJScrollPane(final Component c, final LayoutManager l) {
        final JScrollPane jsp = new JScrollPane(c);
        jsp.setLayout(l);
        return jsp;
    }

    
    public JTextArea createJTextArea(final String title) {
        final JTextArea t = new JTextArea();
        t.setBorder(new TitledBorder(title));
        t.setEditable(false);
        return t;
    }
    
    public GroupLayout createGroupLayout(final JPanel panel) {
        final GroupLayout cpl = new GroupLayout(panel);
        cpl.setAutoCreateGaps(true);
        cpl.setAutoCreateContainerGaps(true);
        return cpl;
        
    }

}
