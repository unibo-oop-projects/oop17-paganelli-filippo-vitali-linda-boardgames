package boardgames.view.game;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Toolkit;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneLayout;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import boardgames.controller.GameControllerImpl;
import boardgames.controller.GameStopwatch;
import boardgames.model.board.Box;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.BoardGame;
import boardgames.utility.Colour;
import boardgames.view.board.BoardView;
import boardgames.view.board.BoardViewImpl;
import boardgames.view.utility.GameFrameFactory;
import boardgames.view.utility.MainFrameFactory;
import boardgames.view.utility.PopUpFactory;

/**
 * This class creates a simple GUI to settle the BoardGames environment. Common
 * features are used for both a Chess and a Checkers match (either with or
 * without time).
 */
public abstract class GameViewImpl implements GameView {

    private static final int CONSOLE_PREF_SIZE = (int) (Toolkit.getDefaultToolkit().getScreenSize().getWidth() * 0.07);

    private static final int GRAVEYARD_PREF_SIZE = (int) (Toolkit.getDefaultToolkit().getScreenSize().getHeight()
            * 0.13);
    private static final double BOARD_SIZE = Toolkit.getDefaultToolkit().getScreenSize().getHeight() * 0.6;
    private static final double PERC_RESIZE_GRAVEYARD_ICON = 0.4;

    private static final String TITLE = "BoardsGames";
    private static final String NEWLINE = "\n";

    private static final String EXIT_BUTTON = "Exit";
    private static final String GRAVEYARD_P1 = "White Graveyard";
    private static final String GRAVEYARD_P2 = "Black Graveyard";
    private static final String TIMER = "timer";

    private static final String STARTGAME_STATEMENT1 = "Welcome to BoardGames! A new match begins, ready?"
            + " White player moves first";

    private static final JTextArea WHITETIMERAREA = MainFrameFactory.createJTextArea(Optional.empty(), false, false);
    private static final JTextArea BLACKTIMERAREA = MainFrameFactory.createJTextArea(Optional.empty(), false, false);
    private static final JTextArea PLAYTIMERAREA = MainFrameFactory.createJTextArea(Optional.empty(), false, false);

    private final JFrame myFrame;
    private final JPanel graveyardBlack;
    private final JPanel graveyardWhite;
    private final JTextArea console;
    private final JScrollPane consoleContainer;
    private final JPanel centralPanel;
    private final GroupLayout centralPanelLayout;

    private final JPanel stopwatchWhitePanel;
    private final JPanel stopwatchBlackPanel;
    private final JPanel playTimePanel;

    private final GameControllerImpl controller;
    private final BoardView boardView;
    private final GameFrameFactory popFactory;
    private static final Logger LOGGER = LogManager.getLogger(GameViewImpl.class.getName());

    // private final ActionListener al;

    /**
     * @param c 
     * @param bv 
     */
    public GameViewImpl(final GameControllerImpl c, final BoardView bv) {
        this.controller = c;
        this.boardView = bv;
        this.popFactory = new PopUpFactory();
        final GameFrameFactory mainFactory = new MainFrameFactory();
        
        this.myFrame = mainFactory.createFrame(Optional.of(TITLE));
        this.graveyardBlack = mainFactory.cratePanel(Optional.of(GRAVEYARD_P2), new FlowLayout(), true);
        this.graveyardWhite = mainFactory.cratePanel(Optional.of(GRAVEYARD_P1), new FlowLayout(), true);
        this.console = MainFrameFactory.createJTextArea(Optional.of(STARTGAME_STATEMENT1), true, false);
        this.consoleContainer = mainFactory.createJScrollPane(console, new ScrollPaneLayout());
        this.centralPanel = mainFactory.cratePanel(Optional.empty(), null, true); /// NULLL
        this.centralPanelLayout = mainFactory.createGroupLayout(centralPanel);
        this.centralPanel.setLayout(centralPanelLayout);


        this.stopwatchWhitePanel = mainFactory.cratePanel(Optional.empty(), new FlowLayout(), false);
        this.stopwatchBlackPanel = mainFactory.cratePanel(Optional.empty(), new FlowLayout(), false);
        this.playTimePanel = mainFactory.cratePanel(Optional.empty(), new FlowLayout(), true);

        stopwatchWhitePanel.add(mainFactory.createJLabel(Optional.of("White " + TIMER + ": ")));
        stopwatchBlackPanel.add(mainFactory.createJLabel(Optional.of("Black " + TIMER + ": ")));
        playTimePanel.add(mainFactory.createJLabel(Optional.of("Play time: ")));

        stopwatchWhitePanel.add(WHITETIMERAREA);
        stopwatchBlackPanel.add(BLACKTIMERAREA);
        playTimePanel.add(PLAYTIMERAREA);

    }


    @Override
    public final void drawGraphics() {
        this.boardView.initBoardGrid(e -> setMovement((JButton) e.getSource()));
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
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(graveyardWhite, 0, GRAVEYARD_PREF_SIZE, Short.MAX_VALUE)
                        .addComponent(playTimePanel)
                        .addComponent(stopwatchWhitePanel, 0, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE))

                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(boardView.getGridPanel(), 0, (int) BOARD_SIZE, Short.MAX_VALUE)
                        .addComponent(consoleContainer, 0, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE))
                .addGroup(centralPanelLayout.createSequentialGroup())
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(graveyardBlack, 0, GRAVEYARD_PREF_SIZE, Short.MAX_VALUE)
                        .addComponent(stopwatchBlackPanel, 0, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
                               )

        );

        centralPanelLayout.setVerticalGroup(centralPanelLayout.createSequentialGroup()
                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(graveyardWhite, 0, GRAVEYARD_PREF_SIZE, Short.MAX_VALUE)
                        .addComponent(boardView.getGridPanel(), 0, (int) BOARD_SIZE, Short.MAX_VALUE)
                        .addComponent(graveyardBlack, 0, GRAVEYARD_PREF_SIZE, Short.MAX_VALUE))

                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)

                        .addGroup(centralPanelLayout.createSequentialGroup()
                                .addGroup(centralPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(consoleContainer, 0, CONSOLE_PREF_SIZE, Short.MAX_VALUE))
                                )
                        .addComponent(playTimePanel)
                        .addComponent(stopwatchWhitePanel, 0, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
                        .addComponent(stopwatchBlackPanel, 0, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE)
        ));

        this.myFrame.add(centralPanel, BorderLayout.CENTER);
        this.myFrame.pack();
        this.myFrame.setLocationRelativeTo(null); /* Sets the frame at the center of desktop */
        this.myFrame.setVisible(true);

        this.boardView.arrangeInitPiecesIcon();

    }

    /**
     * @param from
     * @param to
     * @param isEated
     */
    @Override
    public void drawMove(final Optional<Box> from, final Optional<Box> to) {
        if(from == null || to == null) {
            LOGGER.debug("al metodo draw move passati box non esistenti");
            throw new NoSuchElementException();
        }
        // System.out.println("drawMoves: " + " From: " + from + " To: " + to);
        console.append(controller.getPieceToMove().get().getName() + " moves from: " + from.get().getPair() + " to: " + to.get().getPair() + NEWLINE);

        boardView.getButtons().keySet().stream()
                .filter(arrivalButton -> boardView.getButtons().get(arrivalButton).equals(to))
                .forEach(arrivalButton -> boardView.getButtons().keySet().stream()
                        .filter(startButton -> boardView.getButtons().get(startButton).equals(from))
                        .forEach(startButton -> {
                            this.setIconAfterMove(arrivalButton,startButton);
                        }));



        this.boardView.repaintBoard();

        console.append("is now " + controller.getTurn() + " turn" + NEWLINE);
    }

    /**
     * 
     */
    
    protected abstract void setIconAfterMove(final JButton arrival, final JButton start);
    
    protected abstract void setMovement(final JButton b);

    protected JTextArea getConsole() {
        return console;
    }

    protected BoardView getBoardView() {
        return boardView;
    }

    protected GameFrameFactory getPopFactory() {
        return popFactory;
    }

    /**
     * @param jb
     */
    @Override
    public void lightUpPossibleMoves(final JButton jb) {
        final List<Box> moves = controller.getPossibleMoves(boardView.getButtons().get(jb).get().getPiece());
        this.boardView.repaintBoard();
        boardView.getButtons().keySet().stream()
                .filter(button -> moves.stream()
                        .anyMatch(box -> box.getPair().equals(boardView.getButtons().get(button).get().getPair())))
                .forEach(j -> {
                    j.setBackground(Color.cyan);
                    j.setBorderPainted(true);
                });
    }

    /**
     * This method updates the view of the Stopwatch, using the information taken
     * from the model. It has been made static to become thread-safe.
     * 
     * @param timer
     */
    public static void updateWhiteTimer(final String timer) {
        WHITETIMERAREA.setText(timer);

    }

    /**
     * @param timer
     */
    public static void updateBlackTimer(final String timer) {
        BLACKTIMERAREA.setText(timer);
    }
    
    /**
     * @param timer
     */
    public static void updatePlayTime(final String timer) {
        PLAYTIMERAREA.setText(timer);
    }

    @Override
    public void sendPieceToGraveyard() {
        LOGGER.debug("sendPieceToGraveYard " + controller.getEatedPiece());
     
        if (!controller.getEatedPiece().isEmpty()) {
            controller.getEatedPiece().forEach(p -> {
                getConsole().append(p.getColour() + " " + p.getName() + " was eated" + "\n");
            });
        }
        controller.getEatedPiece().forEach(piece->{
            final ImageIcon im = boardView.resizeIcon(piece.getColour().toString(), piece.getName(),
                    PERC_RESIZE_GRAVEYARD_ICON);

            if (controller.getTurn().equals(Colour.Black)) {
                graveyardWhite.add(new JLabel(im));

            } else {
                graveyardBlack.add(new JLabel(im));

            }

        });

    }
    
    @Override
    public void updateCheckStatus() {
        this.popUpImplementation();
    }
    
    abstract void popUpImplementation();

    @Override
    public void updateWinStatus() {
        final JFrame frame = popFactory.createFrame(Optional.of("The match is over"));
        final JPanel panel = popFactory.cratePanel(Optional.of("Winning panel"), new GridBagLayout(), true);
        final GridBagConstraints gbc = popFactory.createGridBagConstraints();
        panel.add(popFactory.createJLabel(Optional.of(controller.getOppositePlayerColour() + " player won")), gbc);
        gbc.gridy++;
        panel.add(popFactory.createButton(Optional.of(e -> System.exit(0)), Optional.of(EXIT_BUTTON)), gbc);
        if (!controller.isTimed()) {
            GameStopwatch.stopPlayTimer();
            System.out.println(GameStopwatch.getPlayTime());
        }
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void updatePromotionStatus() {
        final JFrame frame = popFactory.createFrame(Optional.of("Promotion pop-up"));
        frame.add(this.promotionPanel(frame));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

    protected abstract JPanel promotionPanel(JFrame frame);
    

    protected void replaceAction(final JFrame frame, final String name) {
        controller.doPiecePromotion(name);
        this.replacePromotedPieceIcon(controller.pieceMovedTo().getPiece(), name);
        frame.dispose();
    }

    private void replacePromotedPieceIcon(final Optional<PieceImpl> piece, final String name) {
        boardView.getButtons().keySet().stream()
                .filter(jb -> boardView.getButtons().get(jb).get().equals(controller.pieceMovedTo())).findFirst().get()
                .setIcon(boardView.resizeIcon(piece.get().getColour().toString(), name, 0.8));

    }


    @Override
    public void setTimerPanelVisible() {
        this.stopwatchWhitePanel.setVisible(true);
        this.stopwatchBlackPanel.setVisible(true);
        this.playTimePanel.setVisible(false);
        this.console.append("This is a timed match," + NEWLINE
                + "win by checkmate or by eating more pieces then your opponent before the time is up !" + NEWLINE);
    }
}
