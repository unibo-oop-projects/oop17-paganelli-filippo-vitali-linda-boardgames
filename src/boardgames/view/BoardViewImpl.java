package boardgames.view;

import java.awt.GridLayout;

import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.TitledBorder;

/**
 * This class creates a simple GUI to settle the BoardGames environment. Common
 * features are used for both a Chess and a Checkers match.
 * 
 */
public class BoardViewImpl extends JFrame {

    private static final long serialVersionUID = -2483043223144694384L;
    private static final int CONSOLE_WIDTH = 6;
    private static final int CONSOLE_HEIGHT = 10;
    private static final int CHESSBOARD_DIMENSION = 500; 
    private static final int CHESSBOARD_SIDE = 8;

    private final JLabel chessboardPicture;
    private final JPanel centralPanel;
    private final JPanel gridPanel;
    private final GroupLayout centralPanelLayout;
    private final JLabel stopwatchLabel;
    private final JButton exitButton;
    private final JScrollPane consoleContainer; /*The layout for the console with a vertical scrollbar*/
    private final JTextArea console; /*The inside of the console: has to be improved!!*/
    private final JTextPane graveyardPlayer1;
    private final JTextPane graveyardPlayer2; /*The graveyards of the players: have to be improved!!*/



    /**
     * 
     */
    public BoardViewImpl() {

        /*Main JLabel for the chessboard, in which a JLabel is used to load a local-saved picture of the chessboard*/
        this.chessboardPicture = new JLabel(new ImageIcon(getClass().getResource("/Chessboard 1.png")));

        /*Two JTextPane(s) for the players' graveyards, in which the eaten pieces will be stored*/
        this.graveyardPlayer1 = new JTextPane();
        this.graveyardPlayer1.setText(" Player 1: Graveyard ");
        this.graveyardPlayer1.setEditable(false); /*Graveyards can't be edited by the users*/

        this.graveyardPlayer2 = new JTextPane();
        this.graveyardPlayer2.setText(" Player 2: Graveyard ");
        this.graveyardPlayer2.setEditable(false); /*Graveyards can't be edited by the users*/

        /*A bottom JScrollPane for the game console, where the status of the game will be updated*/
        this.console = new JTextArea(CONSOLE_WIDTH, CONSOLE_HEIGHT);
        this.console.setEditable(false); /*The console can't be edited by the users*/
        this.console.setLineWrap(true);
        this.console.setWrapStyleWord(true); /*If the sentence is too long, a line wrap is done (="andata a capo automatica")*/
        this.consoleContainer = new JScrollPane(this.console);
        this.consoleContainer.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED); /*If needed, a vertical scrollbar will appear*/

        /*A down-right edge EXIT button, to exit the current game
         * and a down-right edge CANCEL button, to erase the last move*/
        this.exitButton = new JButton("Exit");

        /*A JLabel used for the game stopwatch (=cronometro)*/
        this.stopwatchLabel = new JLabel("Match Time:");
        //Creare classe stopwatch usando funzione di sistema System.nanoTime() con thread



        /*A GridLayout is used to create 64 JButton for the chessboard with two nested if-cycle*/
        this.gridPanel = new JPanel(new GridLayout(CHESSBOARD_SIDE, CHESSBOARD_SIDE));
        this.gridPanel.setSize(CHESSBOARD_DIMENSION, CHESSBOARD_DIMENSION); /*It has fixed dimension to fit the chessboard picture*/
        this.gridPanel.setOpaque(false); /*It has to be transparent, so that buttons could be transparent too*/

        for (int i = 0; i < CHESSBOARD_SIDE; i++) {
            for (int j = 0; j < CHESSBOARD_SIDE; j++) {
                final JButton jb = new JButton("");
                jb.setContentAreaFilled(false); /*To make transparent the buttons...*/
                jb.setOpaque(false);
                jb.setBorder(new TitledBorder("")); /*...with just a border-line to find them*/
              //  jb.setEnabled(true);
                this.gridPanel.add(jb);
                }
            }

        /*Central panel for the chessboard and the graveyards*/
        this.centralPanel = new JPanel();
        this.centralPanelLayout = new GroupLayout(this.centralPanel);
        this.centralPanel.setLayout(this.centralPanelLayout);
        this.centralPanelLayout.setAutoCreateGaps(true); /*Gaps are created between the different pieces*/
        this.centralPanelLayout.setAutoCreateContainerGaps(true);

        /*Generating a GroupLayout to align the chessboard and the two graveyards 
         * above the console and the EXIT button*/
        this.centralPanelLayout.setHorizontalGroup(this.centralPanelLayout.createSequentialGroup()
                .addGroup(this.centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(this.graveyardPlayer1)
                .addComponent(this.stopwatchLabel))
                .addGroup(this.centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(this.chessboardPicture)
                       // .addComponent(this.gridPanel)
                        .addGroup(this.centralPanelLayout.createSequentialGroup())
                        .addGroup(this.centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(this.consoleContainer)))
                .addGroup(this.centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(this.graveyardPlayer2)
                        .addComponent(this.exitButton))
        );

        this.centralPanelLayout.setVerticalGroup(this.centralPanelLayout.createSequentialGroup()
                .addGroup(this.centralPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(this.graveyardPlayer1)
                        .addComponent(this.chessboardPicture)
                      //  .addComponent(this.gridPanel)
                        .addComponent(this.graveyardPlayer2))
                .addGroup(this.centralPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(this.centralPanelLayout.createSequentialGroup()
                                .addGroup(this.centralPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(this.stopwatchLabel)
                                        .addComponent(this.consoleContainer)
                                        .addComponent(this.exitButton))))
        );



        /*The main frame*/
        this.setTitle("Board Games");
        this.getContentPane().add(this.centralPanel);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        this.pack();
        this.setResizable(false); /*It's not possible to resize the window of the game*/
    }


    /**
     * @throws java.io.IOException 
     * @param args 
     */
    public static void main(final String[] args) throws java.io.IOException {
        new BoardViewImpl();    /*Main method to start the GUI*/
    }
}
