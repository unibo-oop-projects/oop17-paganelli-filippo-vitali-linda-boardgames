package boardgames.view.game;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.Optional;

import javax.sound.midi.ControllerEventListener;
import javax.swing.JFrame;
import javax.swing.JPanel;

import boardgames.controller.GameControllerImpl;
import boardgames.view.GameFrameFactory;
import boardgames.view.PopUpFactory;
import boardgames.view.board.BoardView;

public class CheckersView extends GameViewImpl{

    public CheckersView(GameControllerImpl c, BoardView bv) {
        super(c, bv);
    }

    @Override
    public JPanel promotionPanel(final JFrame frame) {
        final GameFrameFactory factory = new PopUpFactory();
        final JPanel panel = factory.cratePanel(Optional.of(getController().getTurn() + " king"), new GridBagLayout(),true);
        final GridBagConstraints gbc = factory.createGridBagConstraints();
        panel.add(factory.createButton(Optional.of(e -> this.replaceAction(frame, "King")), Optional.of("King")), gbc);

        return panel;
    }

}
