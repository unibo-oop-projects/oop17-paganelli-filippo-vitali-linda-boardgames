package boardgames.view;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

/**
 * This class defines the GridLayout for the chessboard.
 */
public class ChessboardGridImpl extends JFrame {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final int CHESSBOARD_DIMENSION = 500; 
    private static final int CHESSBOARD_SIDE = 8;

    private final JPanel gridPanel;


    /**
     * Constructor for the class.
     */
    public ChessboardGridImpl() {
        /*A GridLayout is used to create 64 JButton for the chessboard with two nested if-cycle*/
        this.gridPanel = new JPanel(new GridLayout(CHESSBOARD_SIDE, CHESSBOARD_SIDE));
        this.gridPanel.setSize(CHESSBOARD_DIMENSION, CHESSBOARD_DIMENSION); /*It has fixed dimension to fit the chessboard picture*/
        this.gridPanel.setBorder(new LineBorder(Color.BLACK));

        for (int i = 0; i < CHESSBOARD_SIDE; i++) {
            for (int j = 0; j < CHESSBOARD_SIDE; j++) {
                JButton jb = new JButton();
                jb.setOpaque(true);
                jb.setBorderPainted(false);

                if (((j % 2 == 1) && (i % 2 == 0)) || ((j % 2 == 0) && (i % 2 == 1))) {
                    jb.setBackground(new Color(205, 189, 157));
                } else {
                    jb.setBackground(new Color(45, 29, 4));
                }
                this.gridPanel.add(jb);
                }
            } 
        this.getContentPane().add(gridPanel);
        this.setSize(CHESSBOARD_DIMENSION, CHESSBOARD_DIMENSION);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }


    /**
     * @throws java.io.IOException 
     * @param args 
     */
    public static void main(final String[] args) throws java.io.IOException {
        new ChessboardGridImpl();    /*Main method to start the GUI*/
    }
}
