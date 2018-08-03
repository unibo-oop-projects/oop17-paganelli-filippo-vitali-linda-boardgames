package boardgames.view.game;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.Optional;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import boardgames.controller.GameController;
import boardgames.controller.GameControllerImpl;
import boardgames.view.utility.GameFrameFactory;
import boardgames.view.utility.MainFrameFactory;
import boardgames.view.utility.PopUpFactory;

public class TimeGameViewImpl implements TimeGameView{
    
    private static final JTextArea WHITETIMERAREA = MainFrameFactory.createJTextArea(Optional.empty(), false, false);
    private static final JTextArea BLACKTIMERAREA = MainFrameFactory.createJTextArea(Optional.empty(), false, false);
    private static final JTextArea PLAYTIMERAREA = MainFrameFactory.createJTextArea(Optional.empty(), false, false);
    private static final String TIMER = "timer";


    private final JPanel stopwatchWhitePanel;
    private final JPanel stopwatchBlackPanel;
    private final JPanel playTimePanel;

    public TimeGameViewImpl() {
        final GameFrameFactory mainFactory = new MainFrameFactory();

        this.stopwatchWhitePanel = mainFactory.cratePanel(Optional.empty(), new FlowLayout(), false);
        this.stopwatchBlackPanel = mainFactory.cratePanel(Optional.empty(), new FlowLayout(), false);
        this.playTimePanel = mainFactory.cratePanel(Optional.empty(), new FlowLayout(), true);

        this.stopwatchWhitePanel.add(mainFactory.createJLabel(Optional.of("White " + TIMER + ": ")));
        this.stopwatchBlackPanel.add(mainFactory.createJLabel(Optional.of("Black " + TIMER + ": ")));
        this.playTimePanel.add(mainFactory.createJLabel(Optional.of("Play time: ")));

        this.stopwatchWhitePanel.add(WHITETIMERAREA);
        this.stopwatchBlackPanel.add(BLACKTIMERAREA);
        this.playTimePanel.add(PLAYTIMERAREA);
    }
    
    @Override
    public JPanel getWhitePanel() {
        return this.stopwatchWhitePanel;
    }




    @Override
    public JPanel getBlackPanel() {
        return this.stopwatchBlackPanel;
    }


    @Override
    public JPanel getPlayPanel() {
        return this.playTimePanel;
    }
    
    @Override
    public void setTimerPanelVisible() {
        this.stopwatchWhitePanel.setVisible(true);
        this.stopwatchBlackPanel.setVisible(true);
        this.playTimePanel.setVisible(false);
//        this.console.append("This is a timed match," + "\n"
//                + "win by checkmate or by eating more pieces then your opponent before the time is up !" + "\n");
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
    
    /**
     * Method that shows the winning panel in a timed match that inform which player has won.
     */
    public static void timedVictoryPanel() {
        String winner = null;
        final GameFrameFactory popFactory = new PopUpFactory();
        final JFrame frame = popFactory.createFrame(Optional.of("The timed match is over"));
        final JPanel panel = popFactory.cratePanel(Optional.of("Winning panel"), new GridBagLayout(), true);

        final GridBagConstraints gbc = popFactory.createGridBagConstraints();

        winner = GameControllerImpl.getController().getTimedWinner().equals(Optional.empty()) ? "Parity"
                : GameControllerImpl.getController().getTimedWinner().get().toString() + " is the player with more pieces";

        panel.add(popFactory.createJLabel(Optional.of(winner)), gbc);
        gbc.gridy++;
        panel.add(popFactory.createButton(Optional.of(e -> System.exit(0)), Optional.of("EXIT")), gbc);
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
    }





}
