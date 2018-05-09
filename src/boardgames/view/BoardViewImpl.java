package boardgames.view;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import javax.sound.midi.ControllerEventListener;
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

import boardgames.controller.GameControllerImpl;
import boardgames.controller.MyIcon;
import boardgames.controller.StopwatchImplThread;
import boardgames.model.board.Box;
import boardgames.model.piece.King;
import boardgames.model.piece.Piece;
import boardgames.utility.BoardGame;
import boardgames.utility.Pair;

/**
 * This class creates a simple GUI to settle the BoardGames environment. Common
 * features are used for both a Chess and a Checkers match (either with or
 * without time).
 */
public class BoardViewImpl {
    private static final URL BLACKBISHOPCHESS = MyIcon.class.getResource("/images/BlackBishop(Chess).png");
    private static final URL BLACKKINGCHESS = MyIcon.class.getResource("/images/BlackKing(Chess).png");
    private static final URL BLACKKNIGHTCHESS = MyIcon.class.getResource("/images/BlackKnight(Chess).png");
    private static final URL BLACKPAWNCHESS = MyIcon.class.getResource("/images/BlackPawn(Chess).png");
    private static final URL BLACKQUEENCHESS = MyIcon.class.getResource("/images/BlackQueen(Chess).png");
    private static final URL BLACKROOKCHESS = MyIcon.class.getResource("/images/BlackRook(Chess).png");
    private static final URL WHITEBISHOPCHESS = MyIcon.class.getResource("/images/WhiteBishop(Chess).png");
    private static final URL WHITEKINGCHESS = MyIcon.class.getResource("/images/WhiteKing(Chess).png");
    private static final URL WHITEKNIGHTCHESS = MyIcon.class.getResource("/images/WhiteKnight(Chess).png");
    private static final URL WHITEPAWNCHESS = MyIcon.class.getResource("/images/WhitePawn(Chess).png");
    private static final URL WHITEQUEENCHESS = MyIcon.class.getResource("/images/WhiteQueen(Chess).png");
    private static final URL WHITEROOKCHESS = MyIcon.class.getResource("/images/WhiteRook(Chess).png");

    private static final URL BLACKKINGCHECKERS = MyIcon.class.getResource("/images/BlackKing(Checkers).png");
    private static final URL BLACKMENCHECKERS = MyIcon.class.getResource("/images/BlackMen(Checkers).png");
    private static final URL WHITEKINGCHECKERS = MyIcon.class.getResource("/images/WhiteKing(Checkers).png");
    private static final URL WHITEMENCHECKERS = MyIcon.class.getResource("/images/WhiteMen(Checkers).png");

    private static final double PERC_RESIZE_CONSOLE_WIDTH = 0.005;
    private static final double PERC_RESIZE_CONSOLE_HEIGHT = 0.001;
    private static final double PERC_RESIZE_CHESSBOARD_SIDE = 0.6;
    private static final double CONSOLE_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth()
            * PERC_RESIZE_CONSOLE_WIDTH;
    private static final double CONSOLE_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().getHeight()
            * PERC_RESIZE_CONSOLE_HEIGHT;
    private static final int NUM_BUTTONS = 8;
    private static final double CHESSBOARD_SIDE = Toolkit.getDefaultToolkit().getScreenSize().getHeight()
            * PERC_RESIZE_CHESSBOARD_SIDE;

    private static final String TITLE = "BoardsGames";

    private static final String EXIT_BUTTON = "Exit";
    private static final String GRAVEYARD_P1 = " Player 1: Graveyard ";
    private static final String GRAVEYARD_P2 = " Player 2: Graveyard ";
    private static final String MATCH_TIME = "Match Time:";

    private static final String STARTGAME_STATEMENT1 = "Welcome to BoardGames! A new match begins, ready?"+ 
    " White player moves first";
    
    ImageIcon whiterook = new ImageIcon(WHITEROOKCHESS);
    ImageIcon whiteknight = new ImageIcon(WHITEKNIGHTCHESS);
    ImageIcon whitebishop = new ImageIcon(WHITEBISHOPCHESS);
    ImageIcon whitequeen = new ImageIcon(WHITEQUEENCHESS);
    ImageIcon whiteking = new ImageIcon(WHITEKINGCHESS);
    ImageIcon whitepawn = new ImageIcon(WHITEPAWNCHESS);

    ImageIcon blackrook = new ImageIcon(BLACKROOKCHESS);
    ImageIcon blackknight = new ImageIcon(BLACKKNIGHTCHESS);
    ImageIcon blackbishop = new ImageIcon(BLACKBISHOPCHESS);
    ImageIcon blackqueen = new ImageIcon(BLACKQUEENCHESS);
    ImageIcon blackking = new ImageIcon(BLACKKINGCHESS);
    ImageIcon blackpawn = new ImageIcon(BLACKPAWNCHESS);
    
    private final Map<Pair<Integer,Integer>,JButton> buttons = new HashMap<>();
    
    
    private static JTextArea stopwatchArea = new JTextArea("00:00:00");
    private StopwatchImplThread stopwatchThread = new StopwatchImplThread();

    private final JFrame myFrame;

    private GameControllerImpl controller;

    /**
     * Constructor for the class.
     */
    public BoardViewImpl(GameControllerImpl c) {
        this.controller = c;

        this.myFrame = new JFrame(TITLE);


//        for (int i = 0; i < NUM_BUTTONS; i++) {
//            this.buttons.add(new LinkedList<>());
//        }
//
//        for (int j = 0; j < NUM_BUTTONS; j++) {
//            for (int i = 0; i < NUM_BUTTONS; i++) {
//                this.buttons.get(i).add(new JButton());
//                this.buttons.get(i).get(j).addActionListener(b);
//            }
//        }
//        System.out.println(this.buttons.size());
//        System.out.println(this.buttons.get(7).size());
        /*
         * Two JTextPane(s) for the players' graveyards, in which the eaten pieces will
         * be stored
         */
        final JTextPane graveyardPlayer1 = new JTextPane();
        graveyardPlayer1.setText(GRAVEYARD_P1);
        graveyardPlayer1.setEditable(false);

        final JTextPane graveyardPlayer2 = new JTextPane();
        graveyardPlayer2.setText(GRAVEYARD_P2);
        graveyardPlayer2.setEditable(false);

        /*
         * A bottom JScrollPane for the game console, where the status of the game will
         * be updated. It has a line-wrap method (="andata a capo automatica"), that
         * spilts the sentence if too long. A vertical scrollbar will appear, if
         * necessary, but an horizontal one will NEVER due to the wrap method.
         */
        final JTextArea console = new JTextArea((int) CONSOLE_WIDTH, (int) CONSOLE_HEIGHT);
        console.setEditable(false);
        console.setLineWrap(true);
        console.setWrapStyleWord(true);

        console.setText(" " + STARTGAME_STATEMENT1 + "\n");

        final JScrollPane consoleContainer = new JScrollPane(console);
        consoleContainer.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);

        /*
         * A down-right edge EXIT button, to exit the current game and a down-right edge
         * CANCEL button, to erase the last move
         * 
         * The dispose() method is used to stop ONLY the execution of the current
         * JFrame. That won't shut all the GUI up, but the selected frame only. The
         * method will also clean the OS and set all the closed frame's resources free.
         * A new thread is instatiated below, each time the JFrame closes. That means,
         * when it'll be open again, a new thread will be available to start. Otherwise,
         * the thread will be marked as "STOPPED" or "INTERRUPTED" and an
         * IllegalStateException will be thrown.
         */
        final JButton exitButton = new JButton(EXIT_BUTTON);

        exitButton.addActionListener(jb -> {
            final int isQuitting = JOptionPane.showConfirmDialog(this.myFrame, "Do you really want to quit the match?",
                    "Quitting...", JOptionPane.YES_NO_OPTION);
            if (isQuitting == JOptionPane.YES_OPTION) {
                this.myFrame.dispose();
                stopwatchThread.setCounterOff();
                stopwatchThread = new StopwatchImplThread();
                final MenuView menu = new MenuViewImpl(c);
                menu.showMenu();
            }
        });

        /*
         * A JPanel used for the game stopwatch (=cronometro). It contains a JLabel and
         * a JTextArea in which the stopwatch thread is displayed
         */
        final JPanel stopwatchPanel = new JPanel(new GridLayout(2, 1));
        stopwatchArea.setOpaque(false); /* Set to make the background area invisible */
        stopwatchArea.setEditable(false);
        stopwatchPanel.add(new JLabel(MATCH_TIME));
        stopwatchPanel.add(stopwatchArea);

        /*
         * A GridLayout is used to create a 8x8 JButton for the chessboard with two
         * nested if-cycle
         */
        final JPanel gridPanel = new JPanel(new GridLayout(NUM_BUTTONS, NUM_BUTTONS));
        setBoardGrid(gridPanel);
        this.arrangeInitPiecesIcon();
        /*
         * A central panel for all the game components (board, graveyards, console,
         * stopwatch and button(s). The panel uses a GroupLayout
         */
        final JPanel centralPanel = new JPanel();
        final GroupLayout centralPanelLayout = new GroupLayout(centralPanel);
        centralPanel.setLayout(centralPanelLayout);
        centralPanelLayout.setAutoCreateGaps(true); /* Gaps are auto-created between components */
        centralPanelLayout.setAutoCreateContainerGaps(true);

        /*
         * The layout uses two axis: the SequentialGroup places the object on an
         * horizontal-parallel axis; the ParallelGroup places them on a vertical-
         * parallel axis. The GroupLayout.Alignment it's used to align components with
         * different dimensions. Each component has three size in the layout: the
         * minimum, the preferred one and the maximum. Most of the components will be
         * automatically resized. The Short.MAX_VALUE is used to make the component
         * resize up to an infinite value. 0 means there's no minimum.
         */
        centralPanelLayout.setHorizontalGroup(centralPanelLayout.createSequentialGroup()
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(graveyardPlayer1)
                        .addComponent(stopwatchPanel, 0, GroupLayout.PREFERRED_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(gridPanel, 0, (int) CHESSBOARD_SIDE, Short.MAX_VALUE)
                        .addComponent(consoleContainer))
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(graveyardPlayer2).addComponent(exitButton)));

        centralPanelLayout.setVerticalGroup(centralPanelLayout.createSequentialGroup().addGroup(centralPanelLayout
                .createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(graveyardPlayer1)
                .addComponent(gridPanel, 0, (int) CHESSBOARD_SIDE, Short.MAX_VALUE).addComponent(graveyardPlayer2))
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addGroup(centralPanelLayout.createSequentialGroup()
                                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                        .addComponent(consoleContainer)))
                        .addComponent(stopwatchPanel, 0, GroupLayout.PREFERRED_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(exitButton)));

        /* The main frame for both games */
        this.myFrame.getContentPane().add(centralPanel);

        this.myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.myFrame.pack();
        this.myFrame.setVisible(true);
        this.myFrame.setLocationRelativeTo(null); /* Sets the frame at the center of my desktop */
        this.myFrame.setResizable(true);

        /*
         * Starts the stopwatch thread. Start() method is used because, otherwise, with
         * run() method we won't create a new thread to use for the stopwatch; instead
         * we will work on the main one (EDT). That means overlap: the application will
         * likely cause an error. As I will "EXTENDS THREAD" the run() function will
         * describe how the thread should work, but is start() that will make it
         * actually worka. This method creates a new control-flow: EDT can make each
         * component work on its own, while I'm using a new thread to handle the
         * stopwatch functions.
         */
        stopwatchThread.start();
    }

    /**
     * This methods sets the JButtons in the grid (with their colours) and the axis,
     * with numbers and letters, used to define the coordinates for each button.
     * 
     * @param myPanel
     */
    private void setBoardGrid(final JPanel myPanel) {

        for (int i = NUM_BUTTONS - 1; i >= 0; i--) {
            for (int j = 0; j < NUM_BUTTONS; j++) {

                final JButton jb = new JButton();

                this.buttons.put(new Pair<>(j, i), jb);

                if ((j % 2 == 0 && i % 2 == 0) || (j % 2 != 0 && i % 2 != 0)) {

                    jb.setBackground(new Color(174, 125, 39));

                } else {
                    jb.setBackground(new Color(205, 189, 157));
                }
                jb.setBorderPainted(false);

                myPanel.add(jb);
            }

        }
    }
    /**
     * This method updates the view of the Stopwatch, using the information taken
     * from the model. It has been made static to become thread-safe.
     * 
     * @param stopwatchTime
     */
    public static void updateGUI(final String stopwatchTime) {
        stopwatchArea.setText(stopwatchTime);
    }

    private void arrangeInitPiecesIcon() {

        for (int i = 0; i < NUM_BUTTONS; i++) {
            final Pair<Integer, Integer> p = controller.getGameBoard().getBlackStartPieces().get(i).getBox().getPair();
            this.buttons.get(p).setIcon(blackpawn);
        }
        final Pair<Integer, Integer> p = controller.getGameBoard().getBlackStartPieces().get(8).getBox().getPair(); 
        final Pair<Integer, Integer> p1 = controller.getGameBoard().getBlackStartPieces().get(9).getBox().getPair(); 
        final Pair<Integer, Integer> p2 = controller.getGameBoard().getBlackStartPieces().get(10).getBox().getPair();
        final Pair<Integer, Integer> p3 = controller.getGameBoard().getBlackStartPieces().get(11).getBox().getPair(); 
        final Pair<Integer, Integer> p4 = controller.getGameBoard().getBlackStartPieces().get(12).getBox().getPair(); 
        final Pair<Integer, Integer> p5 = controller.getGameBoard().getBlackStartPieces().get(13).getBox().getPair();
        final Pair<Integer, Integer> p6 = controller.getGameBoard().getBlackStartPieces().get(14).getBox().getPair();
        final Pair<Integer, Integer> p7 = controller.getGameBoard().getBlackStartPieces().get(15).getBox().getPair();
        this.buttons.get(p).setIcon(blackking);
        this.buttons.get(p1).setIcon(blackqueen);
        this.buttons.get(p2).setIcon(blackrook);
        this.buttons.get(p3).setIcon(blackrook);
        this.buttons.get(p4).setIcon(blackbishop);
        this.buttons.get(p5).setIcon(blackbishop);
        this.buttons.get(p6).setIcon(blackknight);
        this.buttons.get(p7).setIcon(blackknight);
        
        for (int i = 0; i < NUM_BUTTONS; i++) {
            final Pair<Integer, Integer> pl = controller.getGameBoard().getWhiteStartPieces().get(i).getBox().getPair();
            this.buttons.get(pl).setIcon(whitepawn);
        }

        final Pair<Integer, Integer> p0 = controller.getGameBoard().getWhiteStartPieces().get(8).getBox().getPair();
        final Pair<Integer, Integer> p11 = controller.getGameBoard().getWhiteStartPieces().get(9).getBox().getPair();
        final Pair<Integer, Integer> p22 = controller.getGameBoard().getWhiteStartPieces().get(10).getBox().getPair();
        final Pair<Integer, Integer> p33 = controller.getGameBoard().getWhiteStartPieces().get(11).getBox().getPair();
        final Pair<Integer, Integer> p44 = controller.getGameBoard().getWhiteStartPieces().get(12).getBox().getPair();
        final Pair<Integer, Integer> p55 = controller.getGameBoard().getWhiteStartPieces().get(13).getBox().getPair();
        final Pair<Integer, Integer> p66 = controller.getGameBoard().getWhiteStartPieces().get(14).getBox().getPair();
        final Pair<Integer, Integer> p77 = controller.getGameBoard().getWhiteStartPieces().get(15).getBox().getPair();
        this.buttons.get(p0).setIcon(whiteking);
        this.buttons.get(p11).setIcon(whitequeen);
        this.buttons.get(p22).setIcon(whiterook);
        this.buttons.get(p33).setIcon(whiterook);
        this.buttons.get(p44).setIcon(whitebishop);
        this.buttons.get(p55).setIcon(whitebishop);
        this.buttons.get(p66).setIcon(whiteknight);
        this.buttons.get(p77).setIcon(whiteknight);


    }

    /**
     * This method updates the console below the chessboard grid, with different
     * statements, during the match.
     */
    public static void updateConsoleLog() {
    }

}
