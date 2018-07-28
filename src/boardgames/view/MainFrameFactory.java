package boardgames.view;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionListener;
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
import javax.swing.border.TitledBorder;

public class MainFrameFactory implements GameFrameFactory{

    @Override
    public JFrame createFrame(final Optional<String>  title) {
        final JFrame jf = new JFrame(title.get());
        jf.setLayout(new BorderLayout());
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        return jf;
    }

    @Override
    public JPanel cratePanel(final Optional<String>  title , final LayoutManager lm, boolean visible) {
        final JPanel panel = new JPanel(lm);
        if(!title.equals(Optional.empty())) {
            panel.setBorder(new TitledBorder(title.get()));
        }
       panel.setVisible(visible);
        return panel;
    }

    @Override
    public JButton createButton(final Optional<ActionListener>  al, Optional<String>  label) {
        JButton jb = new JButton();
        if(!label.equals(Optional.empty())) {
            jb.setText(label.get());
        }
        if(!al.equals(Optional.empty())) {
            jb.addActionListener(al.get());
            }
        return jb;
    }

    @Override
    public JLabel createJLabel(final Optional<String>  s) {
        final JLabel l = new JLabel(s.get());
        return l;
    }

    @Override
    public GridBagConstraints createGridBagConstraints() {
        final GridBagConstraints cnst = new GridBagConstraints();
        cnst.insets = new Insets(3, 3, 3, 3);

        cnst.gridy = 0;
        return cnst;
    }


    public JScrollPane createJScrollPane(final Component c, final LayoutManager l) {
        final JScrollPane jsp = new JScrollPane(c);
        jsp.setLayout(l);
        return jsp;
    }


    public JTextArea createJTextArea(final Optional<String> title,boolean opaque, boolean editable) {
        final JTextArea t = new JTextArea();
        if(!title.equals(Optional.empty())) {
        t.setBorder(new TitledBorder(title.get()));
        }
        t.setOpaque(opaque); /* Set to make the background area invisible */
        t.setEditable(editable);
        return t;
    }

    public GroupLayout createGroupLayout(final JPanel panel) {
        final GroupLayout cpl = new GroupLayout(panel);
        cpl.setAutoCreateGaps(true);
        cpl.setAutoCreateContainerGaps(true);
        return cpl;

    }

    @Override
    public JCheckBox  createCheckBox(Optional<String> title) {
        final JCheckBox  cb = new JCheckBox (title.get());
        return cb;
    }

}
