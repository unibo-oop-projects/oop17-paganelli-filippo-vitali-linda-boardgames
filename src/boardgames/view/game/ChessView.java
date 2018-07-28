package boardgames.view.game;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.Optional;

import javax.swing.JFrame;
import javax.swing.JPanel;

import boardgames.controller.GameControllerImpl;
import boardgames.view.GameFrameFactory;
import boardgames.view.PopUpFactory;
import boardgames.view.board.BoardView;

public class ChessView extends GameViewImpl{

    public ChessView(GameControllerImpl c, BoardView bv) {
        super(c, bv);
    }

    @Override
    public JPanel promotionPanel(final JFrame frame) {
        final GameFrameFactory factory = new PopUpFactory();
        final JPanel panel = factory.cratePanel(Optional.of("Please select the piece to replace with"), new GridBagLayout(),true);
        final GridBagConstraints gbc = factory.createGridBagConstraints();
        panel.add(factory.createButton(Optional.of(e -> this.replaceAction(frame, "Queen")), Optional.of("Queen")), gbc);
        gbc.gridy++;
        panel.add(factory.createButton(Optional.of(e -> this.replaceAction(frame, "Rook")), Optional.of("Rook")), gbc);
        gbc.gridy++;
        panel.add(factory.createButton(Optional.of(e -> this.replaceAction(frame, "Bishop")), Optional.of("Bishop")), gbc);
        gbc.gridy++;
        panel.add(factory.createButton(Optional.of(e -> this.replaceAction(frame, "Knight")), Optional.of("Knight")), gbc);
        return panel;

    }

}
