package boardgames.view.game;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.Optional;

import javax.swing.JFrame;
import javax.swing.JPanel;

import boardgames.controller.GameController;
import boardgames.controller.GameControllerImpl;
import boardgames.view.utility.GameFrameFactory;
import boardgames.view.utility.PopUpFactory;

public class TimedGameViewImpl implements TimedGameView{
    private GameController controller;
  
    public TimedGameViewImpl(final GameControllerImpl c) {
        this.controller = c;
    }

    @Override
    public void timedVictoryPanel() {
        String winner = null;
        GameFrameFactory popFactory = new PopUpFactory();
        final JFrame frame = popFactory.createFrame(Optional.of("The timed match is over"));
        final JPanel panel = popFactory.cratePanel(Optional.of("Winning panel"), new GridBagLayout(), true);

        final GridBagConstraints gbc = popFactory.createGridBagConstraints();

        winner = controller.getTimedWinner().equals(Optional.empty()) ? "Parity"
                : controller.getTimedWinner().get().toString() + " is the player with more pieces";

        panel.add(popFactory.createJLabel(Optional.of(winner)), gbc);
        gbc.gridy++;
        panel.add(popFactory.createButton(Optional.of(e -> System.exit(0)), Optional.of("EXIT")), gbc);
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
    }

}
