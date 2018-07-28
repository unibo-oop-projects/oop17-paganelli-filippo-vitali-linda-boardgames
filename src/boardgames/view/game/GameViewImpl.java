package boardgames.view.game;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Optional;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.ScrollPaneLayout;
import javax.swing.border.TitledBorder;
import boardgames.controller.GameControllerImpl;
import boardgames.controller.GameStopwatch;
import boardgames.model.board.Box;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.Colour;
import boardgames.view.GameFrameFactory;
import boardgames.view.MainFrameFactory;
import boardgames.view.PopUpFactory;
import boardgames.view.board.BoardView;

//SPOSTO QUEI METODI DI MOSSA ECC IN BOARDVIEW ?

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
    private static final String MATCH_TIME = "timer";

    private static final String STARTGAME_STATEMENT1 = "Welcome to BoardGames! A new match begins, ready?"
            + " White player moves first";

    private static JTextArea whiteTimerArea;
    private static JTextArea blackTimerArea;
    private static JTextArea playTimeArea;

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

    private GameControllerImpl controller;
    private BoardView boardView;
    // private final ActionListener al;

    /**
     * @param c 
     * @param bv 
     */
    public GameViewImpl(final GameControllerImpl c, final BoardView bv) {
        this.controller = c;
        this.boardView = bv;

        final GameFrameFactory factory = new MainFrameFactory();
        this.myFrame = factory.createFrame(Optional.of(TITLE));
        this.graveyardBlack = factory.cratePanel(Optional.of(GRAVEYARD_P2), new FlowLayout(), true);
        this.graveyardWhite = factory.cratePanel(Optional.of(GRAVEYARD_P1), new FlowLayout(), true);
        this.console = factory.createJTextArea(Optional.of(STARTGAME_STATEMENT1), true, false);
        this.consoleContainer = factory.createJScrollPane(console, new ScrollPaneLayout());
        this.centralPanel = factory.cratePanel(Optional.empty(), null, true); /// NULLL
        this.centralPanelLayout = factory.createGroupLayout(centralPanel);
        this.centralPanel.setLayout(centralPanelLayout);
        GameViewImpl.whiteTimerArea = factory.createJTextArea(Optional.empty(), false, false);
        GameViewImpl.blackTimerArea = factory.createJTextArea(Optional.empty(), false, false);
        GameViewImpl.playTimeArea = factory.createJTextArea(Optional.empty(), false, false);

        this.stopwatchWhitePanel = factory.cratePanel(Optional.empty(), new FlowLayout(), false);
        this.stopwatchBlackPanel = factory.cratePanel(Optional.empty(), new FlowLayout(), false);
        this.playTimePanel = factory.cratePanel(Optional.empty(), new FlowLayout(), true);

        stopwatchWhitePanel.add(factory.createJLabel(Optional.of("White " + MATCH_TIME + ": ")));
        stopwatchBlackPanel.add(factory.createJLabel(Optional.of("Black " + MATCH_TIME + ": ")));
        playTimePanel.add(factory.createJLabel(Optional.of("Play time: ")));

        stopwatchWhitePanel.add(whiteTimerArea);
        stopwatchBlackPanel.add(blackTimerArea);
        playTimePanel.add(playTimeArea);

    }

    // frame tempo totale di gioco !!!!!!!!!!!!!!!

    @Override
    public final void drawGraphics() {
        
        this.boardView.initBoardGrid(e -> setMovement((JButton) e.getSource()));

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
    public void drawMove(final Box from, final Box to) {
        // System.out.println("drawMoves: " + " From: " + from + " To: " + to);
        console.append("drawMoves: " + " From: " + from + " To: " + to + NEWLINE);

        // rifare con stream
        boardView.getButtons().keySet().forEach(arrivalButton -> {
            if (boardView.getButtons().get(arrivalButton).equals(to)) {
                boardView.getButtons().keySet().forEach(startButton -> {
                    if (boardView.getButtons().get(startButton).equals(from)) {
                        arrivalButton.setIcon(startButton.getIcon());
                        startButton.setIcon(null);
                    }
                });
            }
        });

        // for (final JButton arrivalButton : boardView.getButtons().keySet()) {
        // if (boardView.getButtons().get(arrivalButton).equals(to)) {
        // for (final JButton startButton : boardView.getButtons().keySet()) {
        // if (boardView.getButtons().get(startButton).equals(from)) {
        // arrivalButton.setIcon(startButton.getIcon());
        // startButton.setIcon(null);
        //
        // }
        // }
        //
        // }
        // }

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

            // System.out.println(controller.getPieceToMove() + " mangia " +
            // boardView.getButtons().get(b).getPiece());
            console.append(controller.getPieceToMove().get() + " mangia " + boardView.getButtons().get(b).getPiece()
                    + NEWLINE);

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
     * @param timer
     */
    public static void updateWhiteTimer(final String timer) {
        whiteTimerArea.setText(timer);

    }

    public static void updateBlackTimer(final String timer) {
        blackTimerArea.setText(timer);
    }
    
    public static void updatePlayTime(final String timer) {
        playTimeArea.setText(timer);
    }

    @Override
    public void sendPieceToGraveyard() {
        ImageIcon im = boardView.resizeIcon(controller.getEatedPiece().get().getColour().toString(),
                controller.getEatedPiece().get().getName(), PERC_RESIZE_GRAVEYARD_ICON);

        if (controller.getTurn().equals(Colour.Black)) {
            graveyardWhite.add(new JLabel(im));

        } else {
            graveyardBlack.add(new JLabel(im));

        }
    }

    @Override
    public void updateCheckStatus() {
        final GameFrameFactory factory = new PopUpFactory();
        final JFrame frame = factory.createFrame(Optional.of("King under check"));
        final JPanel panel = factory.cratePanel(
                Optional.of(controller.getOppositePlayerColour() + " king " + "is under check"), new GridBagLayout(),true);
        panel.add(factory.createButton(Optional.of(e -> frame.dispose()), Optional.of("Ok")));
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
   
    }

    @Override
    public void updateWinStatus() {
        final GameFrameFactory factory = new PopUpFactory();
        final JFrame frame = factory.createFrame(Optional.of("The match is over"));
        final JPanel panel = factory.cratePanel(Optional.of("Winning panel"), new GridBagLayout(), true);
        final GridBagConstraints gbc = factory.createGridBagConstraints();
        panel.add(factory.createJLabel(Optional.of(controller.getTurn() + " player won")), gbc);
        gbc.gridy++;
        panel.add(factory.createButton(Optional.of(e -> System.exit(0)), Optional.of(EXIT_BUTTON)), gbc);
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
        final GameFrameFactory factory = new PopUpFactory();
        final JFrame frame = factory.createFrame(Optional.of("Promotion pop-up"));
        frame.add(this.promotionPanel(frame));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

    abstract JPanel promotionPanel(JFrame frame);
    

    protected void replaceAction(final JFrame frame, final String name) {
        controller.doPiecePromotion(name);
        this.replacePromotedPieceIcon(controller.pieceMovedTo().getPiece(), name);
        frame.dispose();
    }

    private void replacePromotedPieceIcon(final Optional<PieceImpl> piece, final String name) {
        boardView.getButtons().keySet().stream()
                .filter(jb -> boardView.getButtons().get(jb).equals(controller.pieceMovedTo())).findFirst().get()
                .setIcon(boardView.resizeIcon(piece.get().getColour().toString(), name, 0.8));

    }

    @Override
    public void timedVictoryPanel() {
        String winner = null;
        final GameFrameFactory factory = new PopUpFactory();
        final JFrame frame = factory.createFrame(Optional.of("The timed match is over"));
        final JPanel panel = factory.cratePanel(Optional.of("Winning panel"), new GridBagLayout(),true);

        final GridBagConstraints gbc = factory.createGridBagConstraints();

        winner = controller.getTimedWinner().equals(Optional.empty()) ? "Parity"
                : controller.getTimedWinner().get().toString() + " is the player with more pieces";

        panel.add(factory.createJLabel(Optional.of(winner)), gbc);
        gbc.gridy++;
        panel.add(factory.createButton(Optional.of(e -> System.exit(0)), Optional.of(EXIT_BUTTON)), gbc);
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void setTimerPanelVisible() {
        this.stopwatchWhitePanel.setVisible(true);
        this.stopwatchBlackPanel.setVisible(true);
        this.playTimePanel.setVisible(false);
        this.console.append("This is a timed match," + NEWLINE
                + "win by checkmate or by eating more pieces then your opponent before the time is up !" + NEWLINE);
    }

    protected GameControllerImpl getController() {
        return this.controller;
    }

}
