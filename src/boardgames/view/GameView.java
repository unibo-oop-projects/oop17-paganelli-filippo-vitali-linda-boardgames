package boardgames.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.net.URL;
import java.security.cert.PKIXRevocationChecker.Option;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import boardgames.applauncher.*;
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
import javax.swing.border.Border;

import boardgames.applauncher.ApplicationLauncher;
import boardgames.controller.GameControllerImpl;

import boardgames.controller.StopwatchImplThread;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.King;
import boardgames.model.piece.Piece;
import boardgames.utility.BoardGame;
import boardgames.utility.Colour;
import boardgames.utility.Pair;

/**
 * This class creates a simple GUI to settle the BoardGames environment. Common
 * features are used for both a Chess and a Checkers match (either with or
 * without time).
 */
public class GameView {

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

    private static final String STARTGAME_STATEMENT1 = "Welcome to BoardGames! A new match begins, ready?"
            + " White player moves first";

    private static JTextArea stopwatchArea = new JTextArea("00:00:00");
    private StopwatchImplThread stopwatchThread = new StopwatchImplThread();

    private final JFrame myFrame;
    /*
     * A GridLayout is used to create a 8x8 JButton for the chessboard with two
     * nested if-cycle
     */

    private final JPanel gridPanel = new JPanel(new GridLayout(NUM_BUTTONS, NUM_BUTTONS));

    private final Map<JButton, Box> buttons = new HashMap<>();
    private GameControllerImpl controller;
    private BoardView boardView;

    /**
     * Class that set the main view of every games.
     * 
     * @param c
     *            the controller of all games
     * @param bg
     *            the type of game that will be start
     */
    public GameView(final GameControllerImpl c, final BoardGame bg) {

        this.controller = c;
        this.boardView = bg.equals(BoardGame.CHESS) ? new ChessBoardView(buttons, controller)
                : new CheckersBoardView(buttons, controller);

        this.initBoardGrid(gridPanel, bg);

        this.boardView.arrangeInitPiecesIcon();

        this.myFrame = new JFrame(TITLE);

        // FACTORY DI JPANEL ?????

        final JPanel graveyardPlayer1 = new JPanel(new BorderLayout());
        graveyardPlayer1.setBackground(Color.white);
        graveyardPlayer1.add(new JLabel(GRAVEYARD_P1), BorderLayout.NORTH);

        final JPanel graveyardPlayer2 = new JPanel(new BorderLayout());
        graveyardPlayer2.setBackground(Color.white);
        graveyardPlayer2.add(new JLabel(GRAVEYARD_P2), BorderLayout.NORTH);
        graveyardPlayer2.add(new JLabel(new ImageIcon(GameView.class.getResource("/images/BlackKing(Checkers).png"))),
                BorderLayout.AFTER_LAST_LINE);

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
            // final int isQuitting = JOptionPane.showConfirmDialog(this.myFrame, "Do you
            // really want to quit the match?",
            // "Quitting...", JOptionPane.YES_NO_OPTION);
            // if (isQuitting == JOptionPane.YES_OPTION) {
            // stopwatchThread.setCounterOff();
            // stopwatchThread = new StopwatchImplThread();
            // this.myFrame.dispose();

            // final GameControllerImpl controller =
            // GameControllerImpl.getGameControllerImpl();
            // final MenuView v = new MenuViewImpl(controller);
            // v.showMenu();

            // }
            System.exit(0);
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
        this.myFrame.setLocationRelativeTo(null); /* Sets the frame at the center of desktop */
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
    private void initBoardGrid(final JPanel myPanel, final BoardGame bg) {
        for (int j = NUM_BUTTONS - 1; j >= 0; j--) {
            for (int i = 0; i < NUM_BUTTONS; i++) {

                final JButton jb = new JButton(i + "," + j);

                this.setBoxesBackground(i, j, jb);

                jb.addActionListener(e -> this.setMovement((JButton) e.getSource()));

                this.buttons.put(jb, this.controller.getGameBoard().getBox(i, j));

                jb.setBorderPainted(false);

                myPanel.add(jb);
            }

        }
    }

    /**
     * @param from
     * @param to
     * @param isEated
     */
    public void drawMove(final Box from, final Box to, final boolean isEated) {
        // System.out.println("Metodo drawMoves: ");
        // System.out.println("From: " + from);
        // System.out.println("To: " + to);

        for (final JButton arrivalButton : buttons.keySet()) {
            if (buttons.get(arrivalButton).equals(to)) {
                for (final JButton startButton : buttons.keySet()) {
                    if (buttons.get(startButton).equals(from)) {
                        arrivalButton.setIcon(startButton.getIcon());
                        startButton.setIcon(null);
                    }
                }

            }
        }

        this.repaint();
    }

    /**
     * Set the colors of the board that are inverse for checkers and chess.
     * 
     * @param i
     *            first coordinate
     * @param j
     *            second coordinate
     * @param jb
     *            button to color
     */
    private void setBoxesBackground(final int i, final int j, final JButton jb) {
        if ((j % 2 == 0 && i % 2 == 0) || (j % 2 != 0 && i % 2 != 0)) {
            this.boardView.setFirstBoxColor(jb);
        } else {
            this.boardView.setSecondBoxColor(jb);
        }
    }

    /**
     * 
     */
    private void setMovement(final JButton b) {
        // implementare try catch
        if (!buttons.get(b).getPiece().equals(Optional.empty()) && !controller.getPieceToMove().equals(Optional.empty())
                && controller.getPossibleMoves(controller.getPieceToMove())
                        .contains(buttons.get(b).getPiece().get().getBox())) {
            System.out.println("mangio " + buttons.get(b).getPiece());

            controller.setPieceToEat(buttons.get(b).getPiece());
            controller.movePieceTo(buttons.get(b));

        } else if (!buttons.get(b).getPiece().equals(Optional.empty())) {
            controller.setPieceToMove(buttons.get(b).getPiece());
            this.lightUpPossibleMoves(b);

        } else if (!controller.getPieceToMove().equals(Optional.empty())) {
            // System.out.println("Prima di muovere il pezzo, la casella selezionata
            // contiene il pezzo empty: "
            // + buttons.get(b).getPiece() + " box dove muovere: " + buttons.get(b));
            controller.movePieceTo(buttons.get(b));

        }
    }

    /**
     * @param jb
     */
    private void lightUpPossibleMoves(final JButton jb) {

        final List<Box> moves = controller.getPossibleMoves(buttons.get(jb).getPiece());

        this.repaint();

        this.buttons.keySet().stream()
                .filter(button -> moves.stream().anyMatch(box -> box.getPair().equals(buttons.get(button).getPair())))
                .forEach(j -> {
                    j.setBackground(Color.cyan);
                    j.setBorderPainted(true);
                });

        // for (final Box box : moves) {
        // for (final JButton bj : this.buttons.keySet()) {
        // if (box.getPair().equals(buttons.get(bj).getPair())) {
        // bj.setBackground(Color.cyan);
        // bj.setBorderPainted(true);
        // }
        // }
        // }

    }

    /**
     * Method that repaint the board's color after every move.
     */
    private void repaint() {
        this.buttons.keySet().stream().filter(j -> j.getBackground().equals(Color.cyan))
                .peek(j -> j.setBorderPainted(false))
                .forEach(jb -> this.setBoxesBackground(buttons.get(jb).getX(), buttons.get(jb).getY(), jb));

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

    public void updatePieceStatus() {
        // inserire il pezzo mangiato nel cimitero
    }

    public void updateCheckStatus() {

    }

    public void updateCheckMateStatus() {
        // popUp fine gioco
    }

    public void updatePromotionStatus() {
        // popUp con scelta pezzi
    }

    /**
     * This method updates the console below the chessboard grid, with different
     * statements, during the match.
     */
    public static void updateConsoleLog() {
    }

}
