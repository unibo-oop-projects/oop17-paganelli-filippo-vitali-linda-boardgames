package boardgames.view;

import java.awt.BorderLayout;
import java.awt.ComponentOrientation;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.MenuItem;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

public class ViewImpl implements View{
    
    private static final double MENU_PERC_WIDTH = 0.22;
    private static final double MENU_PERC_HEIGHT = 0.22;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private final JFrame frame = new JFrame("Board Games");
    
    public ViewImpl() {
        final JPanel panel = new JPanel();
        final JLabel label = new JLabel();
        final JCheckBox checkBox =new JCheckBox("Play with time");
        label.setText("Board Games");
        label.setFont(new Font("Base", Font.HANGING_BASELINE, 40));
        final JButton chess = new JButton("Chess");
        final JButton checkers = new JButton("Checkers");
        final JButton stats = new JButton("Statistics");
        final JButton exit = new JButton("Exit");
        panel.setLayout(new GridBagLayout());
       
        this.frame.setSize((int) (screenSize.getWidth() *0.3), (int) (screenSize.getHeight() * 0.3));

        final GridBagConstraints cnst = new GridBagConstraints(); 
        cnst.insets = new Insets(3, 3, 3, 3);

        cnst.gridy = 0;
        panel.add(label, cnst);
        cnst.gridy++; // riga 1
        panel.add(checkBox, cnst);
        cnst.gridy++;
        cnst.anchor=GridBagConstraints.WEST;
        panel.add(chess, cnst);
        cnst.gridx=0;
        cnst.anchor=GridBagConstraints.EAST;
        panel.add(checkers,cnst);
        cnst.fill = GridBagConstraints.HORIZONTAL;
        cnst.gridx=0;
        cnst.gridy++;
        panel.add(stats, cnst);        
        cnst.gridy++;
        panel.add(exit, cnst);
        
        
        this.frame.setResizable(false);
        this.frame.getContentPane().add(panel);
        this.frame.setLocationRelativeTo(null);
    }

    public void showMenu() {
        this.frame.setVisible(true);
    }



}
