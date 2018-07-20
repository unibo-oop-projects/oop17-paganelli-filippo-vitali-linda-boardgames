package boardgames.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Desktop.Action;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.MenuItem;
import java.awt.PopupMenu;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.awt.image.ImageObserver;
import java.awt.image.ImageProducer;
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
import javax.swing.border.TitledBorder;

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

//SPOSTO QUEI METODI DI MOSSA ECC IN BOARDVIEW ?

/**
 * This class creates a simple GUI to settle the BoardGames environment. Common
 * features are used for both a Chess and a Checkers match (either with or
 * without time).
 */
public class GameViewImpl implements GameView {

    private static final double PERC_RESIZE_CONSOLE_WIDTH = 0.005;
    private static final double PERC_RESIZE_CONSOLE_HEIGHT = 0.001;
    private static final double PERC_RESIZE_CHESSBOARD_SIDE = 0.6;
    private static final double CONSOLE_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth()
            * PERC_RESIZE_CONSOLE_WIDTH;
    private static final double CONSOLE_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().getHeight()
            * PERC_RESIZE_CONSOLE_HEIGHT;
    private static final int GRAVEYARD_DIM = (int)(Toolkit.getDefaultToolkit().getScreenSize().getHeight()*0.13);
    private static final int NUM_BUTTONS = 8;
    private static final double CHESSBOARD_SIDE = Toolkit.getDefaultToolkit().getScreenSize().getHeight()
            * PERC_RESIZE_CHESSBOARD_SIDE;
   

    private static final String TITLE = "BoardsGames";

    private static final String EXIT_BUTTON = "Exit";
    private static final String GRAVEYARD_P1 = "White Graveyard";
    private static final String GRAVEYARD_P2 = "Black Graveyard";
    private static final String MATCH_TIME = "Match Time:";

    private static final String STARTGAME_STATEMENT1 = "Welcome to BoardGames! A new match begins, ready?"
            + " White player moves first";

    private static JTextArea stopwatchArea = new JTextArea("00:00:00");
    private StopwatchImplThread stopwatchThread = new StopwatchImplThread();

    private final JFrame myFrame = new JFrame(TITLE);
    final JPanel graveyardBlack = new JPanel();
    final JPanel graveyardWhite = new JPanel();
    
    // private final JFrame popUpFrame = new JFrame();
    /*
     * A GridLayout is used to create a 8x8 JButton for the chessboard with two
     * nested if-cycle
     */
    // private final JPanel gridPanel = new JPanel(new GridLayout(NUM_BUTTONS,
    // NUM_BUTTONS));

    private GameControllerImpl controller;
    private BoardView boardView;
    final ActionListener al;

    /**
     * @param c
     * @param bv
     */
    public GameViewImpl(final GameControllerImpl c, final BoardView bv) {

        this.controller = c;
        this.boardView = bv;

        al = new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                setMovement((JButton) e.getSource());
            }
        };
    }

    @Override
    public final void drawGraphics() {
        this.updateCheckMateStatus();
        // !!!SWING PLUGIN!!!
        this.boardView.initBoardGrid(al);

        graveyardWhite.setBorder(new TitledBorder(GRAVEYARD_P1));

//        graveyardWhite.setBackground(Color.white);

       
        graveyardBlack.setBorder(new TitledBorder(GRAVEYARD_P2));
//        graveyardBlack.setBackground(Color.white);

        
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

        exitButton.addActionListener(jb -> System.exit(0));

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
                        .addComponent(graveyardWhite, GroupLayout.PREFERRED_SIZE, GRAVEYARD_DIM, GroupLayout.PREFERRED_SIZE)
                        .addComponent(stopwatchPanel, 0, GroupLayout.PREFERRED_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(this.boardView.getGridPanel(), 0, (int) CHESSBOARD_SIDE, Short.MAX_VALUE)
                        .addComponent(consoleContainer))
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(graveyardBlack,GroupLayout.PREFERRED_SIZE, GRAVEYARD_DIM, GroupLayout.PREFERRED_SIZE)
                        .addComponent(exitButton)));

        centralPanelLayout
                .setVerticalGroup(
                        centralPanelLayout.createSequentialGroup()
                                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(graveyardWhite)
                                        .addComponent(this.boardView.getGridPanel(), 0, (int) CHESSBOARD_SIDE,
                                                Short.MAX_VALUE)
                                        .addComponent(graveyardBlack))
                                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                        .addGroup(centralPanelLayout.createSequentialGroup()
                                                .addGroup(centralPanelLayout
                                                        .createParallelGroup(GroupLayout.Alignment.TRAILING)
                                                        .addComponent(consoleContainer)))
                                        .addComponent(stopwatchPanel, 0, GroupLayout.PREFERRED_SIZE,
                                                GroupLayout.PREFERRED_SIZE)
                                        .addComponent(exitButton)));

        /* The main frame for both games */
        this.myFrame.getContentPane().add(centralPanel);

        this.myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.myFrame.pack();

        this.myFrame.setVisible(true);

        this.boardView.arrangeInitPiecesIcon();

        this.myFrame.setLocationRelativeTo(null); /* Sets the frame at the center of desktop */

        /*
         * Starts the stopwatch thread. Start() method is used because, otherwise, with
         * run() method we won't create a new thread to use for the stopwatch; instead
         * we will work on the main one (EDT). That means overlap: the application will
         * likely cause an error. As I will "EXTENDS THREAD" the run() function will
         * describe how the thread should work, but is start() that will make it
         * actually works. This method creates a new control-flow: EDT can make each
         * component work on its own, while I'm using a new thread to handle the
         * stopwatch functions.
         */
        stopwatchThread.start();

    }

    /**
     * @param from
     * @param to
     * @param isEated
     */
    @Override
    public void drawMove(final Box from, final Box to, final boolean isEated) {
        System.out.println("drawMoves: " + " From: " + from + " To: " + to);

        for (final JButton arrivalButton : boardView.getButtons().keySet()) {
            if (boardView.getButtons().get(arrivalButton).equals(to)) {
                for (final JButton startButton : boardView.getButtons().keySet()) {
                    if (boardView.getButtons().get(startButton).equals(from)) {
                        arrivalButton.setIcon(startButton.getIcon());
                        startButton.setIcon(null);
                        
                    }
                }

            }
        }
       
        this.boardView.repaintBoard();
    }

    /**
     * 
     */
    @Override
    public void setMovement(final JButton b) {
        // implementare try catch
        if (!boardView.getButtons().get(b).getPiece().equals(Optional.empty())
                && !controller.getPieceToMove().equals(Optional.empty())
                && controller.getPossibleMoves(controller.getPieceToMove())
                        .contains(boardView.getButtons().get(b).getPiece().get().getBox())) {

            System.out.println(controller.getPieceToMove() + " mangia " + boardView.getButtons().get(b).getPiece());

            controller.setPieceToEat(boardView.getButtons().get(b).getPiece());
            controller.movePieceTo(boardView.getButtons().get(b));

        } else if (!boardView.getButtons().get(b).getPiece().equals(Optional.empty())) {
            controller.setPieceToMove(boardView.getButtons().get(b).getPiece());
            this.lightUpPossibleMoves(b);

        } else if (!controller.getPieceToMove().equals(Optional.empty())) {
            controller.movePieceTo(boardView.getButtons().get(b));

        }
    }

    /**
     * @param jb
     */
    @Override
    public void lightUpPossibleMoves(final JButton jb) {

        final List<Box> moves = controller.getPossibleMoves(boardView.getButtons().get(jb).getPiece());

        this.boardView.repaintBoard();

        boardView.getButtons().keySet().stream()
                .filter(button -> moves.stream()
                        .anyMatch(box -> box.getPair().equals(boardView.getButtons().get(button).getPair())))
                .forEach(j -> {
                    j.setBackground(Color.cyan);
                    j.setBorderPainted(true);
                });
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

    // e separare game view in classe astratta in modo che chess e checkers
    // implementino diversamente
    // il popup promotion secondo template method

    @Override
    public void updatePieceStatus() {
        if(controller.getEatedPiece()!=null) {
            
        ImageIcon iia = new ImageIcon(GameViewImpl.class.getResource("/images/"+controller.getEatedPiece().get().getColour().toString() +
                controller.getEatedPiece().get().getName() +"(Chess).png"));

        Image resizableImagee = iia.getImage();
        ImageIcon iim = new ImageIcon(resizableImagee.getScaledInstance(35,
                35, Image.SCALE_SMOOTH));
        if(controller.getTurn().equals(Colour.Black)) {

            graveyardWhite.add(new JLabel(iim));
        }else {
            graveyardBlack.add(new JLabel(iim));
        }
        }
        
        // inserire il pezzo mangiato nel cimitero
        // controller->model.geteatedPiece
        
    }

    // mettere i pop up in una classe comune e chiamarli ognuno il suo senza crearli
    // ogni volta ?
    // fare nella factory un metodo per il gridbaglayout anche se noon sarebbe
    // factory?

    @Override
    public void updateCheckStatus() {
        final PopUpFactory factory = new SimplePopUpFactory();
        final JFrame frame = factory.createFrame("King under check");
        final JPanel panel = factory.cratePanel("King " + "color " + " is under check");
        final GridBagConstraints cnst = new GridBagConstraints();
        cnst.gridy = 0;
        panel.add(factory.createButton(e -> frame.dispose(), "Ok"));
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // popup re sotto scacco
        // deve fare per forza quella mossa
    }

    @Override
    public void updateCheckMateStatus() {
        final PopUpFactory factory = new SimplePopUpFactory();
        final JFrame frame = factory.createFrame("The match is over");
        final JPanel panel = factory.cratePanel("The winner is: ");

        final GridBagConstraints cnst = new GridBagConstraints();
        cnst.gridy = 0;
        panel.add(factory.createJLabel("PLAYER " + "COLOR "), cnst);
        cnst.gridy++;
        panel.add(factory.createButton(e -> System.exit(0), "Terminate"), cnst);
        
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        // popUp fine gioco
        // dico chi ha vinto e si chiude il gioco
    }

    @Override
    public void updatePromotionStatus() {
        final PopUpFactory factory = new SimplePopUpFactory();
        final JFrame frame = factory.createFrame("Select Piece");
        final JPanel panel = factory.cratePanel("Please select the piece to replace with");

        final GridBagConstraints cnst = new GridBagConstraints();
        cnst.fill = GridBagConstraints.HORIZONTAL;
        cnst.gridy = 0;
        panel.add(factory.createButton(e -> frame.dispose(), "Queen"), cnst);
        cnst.gridy++;
        panel.add(factory.createButton(e -> frame.dispose(), "Rook"), cnst);
        cnst.gridy++;
        panel.add(factory.createButton(e -> frame.dispose(), "Bishop"),cnst);
        cnst.gridy++;
        panel.add(factory.createButton(e -> frame.dispose(), "Knight"),cnst);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // popUp con scelta pezzi da mettere nella posizione del pezzo che ci è arrivato
    }

    /**
     * This method updates the console below the chessboard grid, with different
     * statements, during the match.
     */
    public static void updateConsoleLog() {
    }


}
