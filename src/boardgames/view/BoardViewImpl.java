package boardgames.view;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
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
public class BoardViewImpl {

    private static final int CONSOLE_WIDTH = 6;
    private static final int CONSOLE_HEIGHT = 10;
    private static final int CHESSBOARD_DIMENSION = 500; 
    private static final int CHESSBOARD_SIDE = 8;

    private static final String TITLE = "Board Games";
    private static final String EXIT_BUTTON = "Exit";
    private static final String GRAVEYARD_P1 =  " Player 1: Graveyard ";
    private static final String GRAVEYARD_P2 = " Player 2: Graveyard ";
    private static final String MATCH_TIME = "Match Time:";
    private static final String CHESSBOARD_PICTURE = "/Chessboard 1.png";

    private final JFrame myFrame;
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
     * Constructor for the class.
     */
    public BoardViewImpl() {

        /*Main JLabel for the chessboard, in which a JLabel is used to load a local-saved picture of the chessboard*/
        this.chessboardPicture = new JLabel(new ImageIcon(getClass().getResource(CHESSBOARD_PICTURE)));

        /*Two JTextPane(s) for the players' graveyards, in which the eaten pieces will be stored*/
        this.graveyardPlayer1 = new JTextPane();
        this.graveyardPlayer1.setText(GRAVEYARD_P1);
        this.graveyardPlayer1.setEditable(false); /*Graveyards can't be edited by the users*/

        this.graveyardPlayer2 = new JTextPane();
        this.graveyardPlayer2.setText(GRAVEYARD_P2);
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
        this.exitButton = new JButton(EXIT_BUTTON);

        /*A JLabel used for the game stopwatch (=cronometro)*/
        this.stopwatchLabel = new JLabel(MATCH_TIME);
        //Creare classe stopwatch usando funzione di sistema System.nanoTime() con thread
        //Avvio una nuova istanza dello stopwatch che prende come costruttore un tempo iniziale=0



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
                        .addComponent(this.gridPanel)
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
                        .addComponent(this.gridPanel)
                        .addComponent(this.graveyardPlayer2))
                .addGroup(this.centralPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(this.centralPanelLayout.createSequentialGroup()
                                .addGroup(this.centralPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(this.stopwatchLabel)
                                        .addComponent(this.consoleContainer)
                                        .addComponent(this.exitButton))))
        );



        /*The main frame*/
        this.myFrame = new JFrame(TITLE);
        this.myFrame.getContentPane().add(this.centralPanel);

        this.myFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.myFrame.setVisible(true);
        this.myFrame.pack();
        this.myFrame.setLocationRelativeTo(null); /*Sets the frame at the center of my desktop*/
        this.myFrame.setResizable(false); /*It's not possible to resize the window of the game*/

        /*A WindowAdapter to set the JDialog you get, trying to exit the match*/
        this.myFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(final WindowEvent e) { /*Method invoked while a window is closing*/
                final int isQuitting = JOptionPane.showConfirmDialog(myFrame, "Do you really want to quit this match?", 
                        "Quitting...", JOptionPane.YES_NO_OPTION);
                if (isQuitting == JOptionPane.YES_OPTION) {
                    final MenuView menu = new MenuViewImpl();
                    menu.showMenu();
                    myFrame.setVisible(false); //C'è un altro modo?
                }
            }
        });
    }


    /**
     * @throws java.io.IOException 
     * @param args 
     */
    public static void main(final String[] args) throws java.io.IOException {
        new BoardViewImpl();    /*Main method to start the GUI*/
    }
}
