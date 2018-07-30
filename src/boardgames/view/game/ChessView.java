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

public class ChessView extends GameViewImpl{

    public ChessView(GameControllerImpl c, BoardView bv) {
        super(c, bv);
    }

    @Override
    public JPanel promotionPanel(final JFrame frame) {
        final JPanel panel = popFactory.cratePanel(Optional.of("Please select the piece to replace with"), new GridBagLayout(),true);
        final GridBagConstraints gbc = popFactory.createGridBagConstraints();
        panel.add(popFactory.createButton(Optional.of(e -> this.replaceAction(frame, "Queen")), Optional.of("Queen")), gbc);
        gbc.gridy++;
        panel.add(popFactory.createButton(Optional.of(e -> this.replaceAction(frame, "Rook")), Optional.of("Rook")), gbc);
        gbc.gridy++;
        panel.add(popFactory.createButton(Optional.of(e -> this.replaceAction(frame, "Bishop")), Optional.of("Bishop")), gbc);
        gbc.gridy++;
        panel.add(popFactory.createButton(Optional.of(e -> this.replaceAction(frame, "Knight")), Optional.of("Knight")), gbc);
        return panel;

    }

}
