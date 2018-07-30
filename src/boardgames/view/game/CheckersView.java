package boardgames.view.game;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.Optional;

import javax.swing.JFrame;
import javax.swing.JPanel;

import boardgames.controller.GameControllerImpl;
import boardgames.view.board.BoardView;
import boardgames.view.utility.GameFrameFactory;
import boardgames.view.utility.PopUpFactory;

public class CheckersView extends GameViewImpl{

    public CheckersView(GameControllerImpl c, BoardView bv) {
        super(c, bv);
    }

    @Override
    public JPanel promotionPanel(final JFrame frame) {
        final JPanel panel = getPopFactory().cratePanel(Optional.of(getController().getOppositePlayerColour() + " king"), new GridBagLayout(),true);
        final GridBagConstraints gbc = getPopFactory().createGridBagConstraints();
        panel.add(getPopFactory().createButton(Optional.of(e -> this.replaceAction(frame, "King")), Optional.of("King")), gbc);

        return panel;
    }

    @Override
    void popUpImplementation() {
    }

}
