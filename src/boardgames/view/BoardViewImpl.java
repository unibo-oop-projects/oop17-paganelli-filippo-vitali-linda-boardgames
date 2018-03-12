package boardgames.view;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.LineBorder;


/**
 * This class creates a simple GUI to settle the BoardGames environment. Common
 * features are used for both a Chess and a Checkers match.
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

    private final JFrame myFrame;
    private final JPanel gridPanel;
    private final JPanel centralPanel;
   
    private final JScrollPane consoleContainer; /*The layout for the console with a vertical scrollbar*/
    private final JTextArea console; /*The inside of the console: HAS TO BE IMPROVED!!*/
    private final JTextPane graveyardPlayer1;
    private final JTextPane graveyardPlayer2; /*The graveyards of the players: HAVE TO BE IMPROVED!!*/


    /**
     * Constructor for the class.
     */
    public BoardViewImpl() {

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
        final JButton exitButton = new JButton(EXIT_BUTTON);

        /*A JLabel used for the game stopwatch (=cronometro)*/
        final JLabel stopwatchLabel = new JLabel(MATCH_TIME);
        //Creare classe stopwatch usando funzione di sistema System.nanoTime() con thread
        //Avvio una nuova istanza dello stopwatch che prende come costruttore un tempo iniziale=0



        /*A GridLayout is used to create 64 JButton for the chessboard with two nested if-cycle*/
        this.gridPanel = new JPanel(new GridLayout(CHESSBOARD_SIDE, CHESSBOARD_SIDE)); /*The layout sets the number of rows and cols*/
        this.gridPanel.setSize(CHESSBOARD_DIMENSION, CHESSBOARD_DIMENSION);
        this.gridPanel.setBorder(new LineBorder(Color.BLACK));
        setChessboardGrid(this.gridPanel);

        /*Central panel for the chessboard and the graveyards*/
        this.centralPanel = new JPanel();
        final GroupLayout centralPanelLayout = new GroupLayout(this.centralPanel);
        this.centralPanel.setLayout(centralPanelLayout);
        centralPanelLayout.setAutoCreateGaps(true); /*Gaps are created between the different pieces*/
        centralPanelLayout.setAutoCreateContainerGaps(true);

        /*Generating a GroupLayout to align the chessboard and the two graveyards 
         * above the console and the EXIT button*/
        centralPanelLayout.setHorizontalGroup(centralPanelLayout.createSequentialGroup()
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(this.graveyardPlayer1)
                .addComponent(stopwatchLabel))
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(this.gridPanel)
                        .addGroup(centralPanelLayout.createSequentialGroup())
                        .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(this.consoleContainer)))
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(this.graveyardPlayer2)
                        .addComponent(exitButton))
        );

        centralPanelLayout.setVerticalGroup(centralPanelLayout.createSequentialGroup()
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(this.graveyardPlayer1)
                        .addComponent(this.gridPanel)
                        .addComponent(this.graveyardPlayer2))
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(centralPanelLayout.createSequentialGroup()
                                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(stopwatchLabel)
                                        .addComponent(this.consoleContainer)
                                        .addComponent(exitButton))))
        );



        /*The main frame*/
        this.myFrame = new JFrame(TITLE);
        this.myFrame.getContentPane().add(this.centralPanel);

        this.myFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.myFrame.setVisible(true);
        this.myFrame.pack();
        this.myFrame.setLocationRelativeTo(null); /*Sets the frame at the center of my desktop*/
        this.myFrame.setResizable(false); /*It's not possible to resize the window of the game*/

        /*A WindowAdapter to set the JDialog you get trying to exit the match*/
        this.myFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(final WindowEvent e) { /*Method invoked while a window is closing*/
                final int isQuitting = JOptionPane.showConfirmDialog(myFrame, "Do you really want to quit the match?", 
                        "Quitting...", JOptionPane.YES_NO_OPTION);
                if (isQuitting == JOptionPane.YES_OPTION) { /*Clicking YES, the main menu is displayed*/
                    final MenuView menu = new MenuViewImpl();
                    menu.showMenu();
                    myFrame.setVisible(false);
                }
            }
        });
    }

    /*This method sets the grid and the JButton's colours*/
    private void setChessboardGrid(final JPanel panel) {
        for (int i = 0; i < CHESSBOARD_SIDE; i++) {
            for (int j = 0; j < CHESSBOARD_SIDE; j++) {
                final JButton jb = new JButton();
                jb.setOpaque(true);
                jb.setBorderPainted(false);
                
                if (((j % 2 == 1) && (i % 2 == 0)) || ((j % 2 == 0) && (i % 2 == 1))) {
                    jb.setBackground(new Color(205, 189, 157));
                } else {
                    jb.setBackground(new Color(45, 29, 4));
                }
                panel.add(jb);
            }
        }
    }


    /**
     * @throws java.io.IOException 
     * @param args 
     */
    public static void main(final String[] args) throws java.io.IOException {
        new BoardViewImpl();    /*Main method to start the GUI*/
    }
}
