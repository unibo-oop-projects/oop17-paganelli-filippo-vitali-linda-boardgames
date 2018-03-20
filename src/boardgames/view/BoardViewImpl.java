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

import boardgames.controller.StopwatchImplThread;
import boardgames.model.stopwatch.MatchTimeImpl;


/**
 * This class creates a simple GUI to settle the BoardGames environment. Common
 * features are used for both a Chess and a Checkers match (with or without time).
 */
public class BoardViewImpl {

    private static final int CONSOLE_WIDTH = 6;
    private static final int CONSOLE_HEIGHT = 10;
    private static final int NUM_BUTTONS_PER_ROWS = 9;
    private static final int CHESSBOARD_SIDE = 563;

    private static final String TITLE = "Board Games";
    private static final String EXIT_BUTTON = "Exit";
    private static final String GRAVEYARD_P1 =  " Player 1: Graveyard ";
    private static final String GRAVEYARD_P2 = " Player 2: Graveyard ";
    private static final String MATCH_TIME = "Match Time:";

  /*private static final String BLACK_BISHOP_CHESS_PATH = "/Black Bishop (Chess).png";
    private static final String WHITE_BISHOP_CHESS_PATH = "/White Bishop (Chess).png";
    private static final String BLACK_KING_CHESS_PATH = "/Black King (Chess).png";
    private static final String WHITE_KING_CHESS_PATH = "/White King (Chess).png";
    private static final String BLACK_KNIGHT_CHESS_PATH = "/Black Knight (Chess).png";
    private static final String WHITE_KNIGHT_CHESS_PATH = "/White Knight (Chess).png";
    private static final String BLACK_QUEEN_CHESS_PATH = "/Black Queen (Chess).png";
    private static final String WHITE_QUEEN_CHESS_PATH = "/White Queen (Chess).png";
    private static final String BLACK_ROOK_CHESS_PATH = "/Black Rook (Chess).png";
    private static final String WHITE_ROOK_CHESS_PATH = "/White Rook (Chess).png";
    private static final String BLACK_PAWN_CHESS_PATH = "/Black Pawn (Chess).png";
    private static final String WHITE_PAWN_CHESS_PATH = "/White Pawn (Chess).png";
    private static final String BLACK_MEN_CHECKERS_PATH = "/Black Men (Checkers).png";
    private static final String WHITE_MEN_CHECKERS_PATH = "/White Men (Checkers).png";
    private static final String BLACK_KING_CHECKERS_PATH = "/Black King (Checkers).png";
    private static final String WHITE_KING_CHECKERS_PATH = "/White King (Checkers).png";*/
    
    private static StopwatchImplThread stopwatchThread = new StopwatchImplThread(new MatchTimeImpl(0, 0, 0));
    private static JTextArea stopwatchArea = new JTextArea(stopwatchThread.getCurrentTime().getCurrentMatchTime());
    private final JFrame myFrame;
   
    /**
     * Constructor for the class.
     */
    public BoardViewImpl() {
        
        /*Two JTextPane(s) for the players' graveyards, in which the eaten pieces will be stored*/
        final JTextPane graveyardPlayer1 = new JTextPane();
        graveyardPlayer1.setText(GRAVEYARD_P1);
        graveyardPlayer1.setEditable(false);

        final JTextPane graveyardPlayer2 = new JTextPane();
        graveyardPlayer2.setText(GRAVEYARD_P2);
        graveyardPlayer2.setEditable(false);

        /*A bottom JScrollPane for the game console, where the status of the game will be updated*/
        final JTextArea console = new JTextArea(CONSOLE_WIDTH, CONSOLE_HEIGHT);
        console.setEditable(false); 
        console.setLineWrap(true); /*If the sentence is too long, a line wrap is done (="andata a capo automatica")*/
        console.setWrapStyleWord(true);
        final JScrollPane consoleContainer = new JScrollPane(console);
        consoleContainer.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED); /*If needed, a vertical scrollbar will appear*/

        /*A down-right edge EXIT button, to exit the current game and 
         * a down-right edge CANCEL button, to erase the last move*/
        final JButton exitButton = new JButton(EXIT_BUTTON);
        exitButton.addActionListener(jb -> System.exit(0));

        
        
        ///// /!\WORK IN PROGRESS AREA/!\ /////
        
        /*A JPanel used for the game stopwatch (=cronometro). It contains a
         * JLabel and a JTextAre in which the stopwatch thread is displayed*/
        final JPanel stopwatchPanel = new JPanel(new GridLayout(2, 1));
        stopwatchArea.setOpaque(false); /*Set to make the background area invisible*/
        stopwatchArea.setEditable(false);
        stopwatchPanel.add(new JLabel(MATCH_TIME));
        stopwatchPanel.add(stopwatchArea);
        
        ////// /!\WORK IN PROGRESS AREA/!\ /////
        
        

        /*A GridLayout is used to create a 8x8 JButton for the chessboard with two nested if-cycle*/
        final JPanel gridPanel = new JPanel(new GridLayout(0, NUM_BUTTONS_PER_ROWS));
        setChessboardGrid(gridPanel);

        /*A central panel for all the game components (chessboard, graveyards, 
         * console, stopwatch and button(s). The panel uses a GroupLayout*/
        final JPanel centralPanel = new JPanel();
        final GroupLayout centralPanelLayout = new GroupLayout(centralPanel);
        centralPanel.setLayout(centralPanelLayout);
        centralPanelLayout.setAutoCreateGaps(true); /*Gaps are auto-created between components*/
        centralPanelLayout.setAutoCreateContainerGaps(true);

        /*Generating a GroupLayout to align the chessboard and the two graveyards 
         * above the console, the EXIT button and the stopwatch for the match.
         * 
         * The layout uses two axis: the SequentialGroup places the object on an
         * horizontal-parallel axis; the ParallelGroup places them on a vertical-
         * parallel axis. The GroupLayout.Alignment it's used to align components
         * with different dimensions. Each component has three size in the layout: 
         * the minimum, the preferred one and the maximum. Most of the components
         * will be automatically resized. The Short.MAX_VALUE is used to make the
         * component resize up to an infinite value. 0 means there's no minimum.*/
        centralPanelLayout.setHorizontalGroup(centralPanelLayout.createSequentialGroup()
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(graveyardPlayer1)
                .addComponent(stopwatchPanel, 0, GroupLayout.PREFERRED_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(gridPanel, 0, CHESSBOARD_SIDE, Short.MAX_VALUE) /*HOW???*/
                        .addComponent(consoleContainer))
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                           .addComponent(graveyardPlayer2)
                        .addComponent(exitButton))
        );

        centralPanelLayout.setVerticalGroup(centralPanelLayout.createSequentialGroup()
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                          .addComponent(graveyardPlayer1)
                        .addComponent(gridPanel, 0, CHESSBOARD_SIDE, Short.MAX_VALUE) /*HOW???*/
                          .addComponent(graveyardPlayer2))
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addGroup(centralPanelLayout.createSequentialGroup()
                                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                .addComponent(consoleContainer)))
                            .addComponent(stopwatchPanel, 0, GroupLayout.PREFERRED_SIZE, GroupLayout.PREFERRED_SIZE)
                            .addComponent(exitButton))
        );
        
        
        
        /*The main frame of the game*/
        this.myFrame = new JFrame(TITLE);
        this.myFrame.getContentPane().add(centralPanel);

        this.myFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.myFrame.pack();
        this.myFrame.setVisible(true);
        this.myFrame.setLocationRelativeTo(null); /*Sets the frame at the center of my desktop*/
        this.myFrame.setResizable(false); /*The frame can't be resized*/

        /*A WindowAdapter to set the JDialog you get trying to exit the match*/
        this.myFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(final WindowEvent e) {
                final int isQuitting = JOptionPane.showConfirmDialog(myFrame, "Do you really want to quit the match?", 
                        "Quitting...", JOptionPane.YES_NO_OPTION);
                if (isQuitting == JOptionPane.YES_OPTION) { /*Clicking YES, the main menu is displayed*/
                    myFrame.dispose(); /*Stops ONLY the execution of the current JFrame, cleaning its resources in the OS*/
                    stopwatchThread.setCounterOff();
                    stopwatchThread = new StopwatchImplThread(new MatchTimeImpl(0, 0, 0)); 
                    final MenuView menu = new MenuViewImpl();
                    menu.showMenu();
                }
            }
        });
        
        /* Starts the stopwatch thread. Start() method is used because, 
         * otherwise, with run() method we won't create a new thread to
         * use for the stopwatch; instead we will work on the main one
         * (EDT). That means overlap: the application will likely cause
         * an error. As I will "EXTENDS THREAD" the run() function will 
         * describe how the thread should work, but is start() that will 
         * make it actualy work. This method creates a new control flow:
         * EDT can make each component work on its own, while I'm using
         * a new thread to handle the stopwatch functions.*/
            stopwatchThread.start();
    }
    
    
    /*This method sets the grid and the JButton's colours*/
    private void setChessboardGrid(final JPanel myPanel) {
        int characterToStringASCII = 65; /*Used to set the letters from A to H*/
        
        for (int i = 0; i < NUM_BUTTONS_PER_ROWS; i++) {
            for (int j = 0; j < NUM_BUTTONS_PER_ROWS; j++) {
                final JButton jb = new JButton();
                jb.setOpaque(true);
                jb.setBorderPainted(false);
                
                if (i > 0 && j > 0) { /*I'm NOT in the first row or in the first coloumn*/
                    if ((j % 2 == 0 && i % 2 == 0) || (j % 2 != 0 && i % 2 != 0)) {
                        jb.setBackground(new Color(45, 29, 4));
                    } else {
                        jb.setBackground(new Color(205, 189, 157)); 
                    }
                } else {
                    if (j > 0) { /*I'm in the first row (set to avoid the 0-line)*/
                        jb.setText(Character.toString((char)characterToStringASCII++));
                        jb.setEnabled(false);
                    } else if (i > 0) { /*I'm in the first coloumn (set to avoid the 0-line)*/
                        jb.setText(String.valueOf(i));
                        jb.setEnabled(false);
                    } else if (i == 0 && j == 0) { /*Hides the first button (0; 0)*/
                        jb.setEnabled(false);
                        jb.setOpaque(false);
                    }
                }
                myPanel.add(jb);
            }
        }
    }
    
    /*This method update the stopwatchArea to display the tim. 
     * It has been made static to become thread-safee*/
    public static void updateGUI() {
        stopwatchArea.setText(stopwatchThread.getCurrentTime().getCurrentMatchTime());
    }


    /**
     * @throws java.io.IOException 
     * @param args 
     */
    public static void main(final String[] args) throws java.io.IOException {
        new BoardViewImpl();    /*Main method to start the GUI*/
    }

}
