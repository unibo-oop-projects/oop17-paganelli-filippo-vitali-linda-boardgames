package boardgames.view.game;

import java.awt.GridBagConstraints;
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
        final JPanel panel = factory.cratePanel(Optional.of("Please select the piece to replace with"));
        
        final GridBagConstraints cnst = new GridBagConstraints();
        cnst.fill = GridBagConstraints.HORIZONTAL;
        cnst.gridy = 0;
        panel.add(factory.createButton(Optional.of(e -> this.replaceAction(frame, "Queen")), Optional.of("Queen")), cnst);
        cnst.gridy++;
        panel.add(factory.createButton(Optional.of(e -> this.replaceAction(frame, "Rook")), Optional.of("Rook")), cnst);
        cnst.gridy++;
        panel.add(factory.createButton(Optional.of(e -> this.replaceAction(frame, "Bishop")), Optional.of("Bishop")), cnst);
        cnst.gridy++;
        panel.add(factory.createButton(Optional.of(e -> this.replaceAction(frame, "Knight")), Optional.of("Knight")), cnst);
        return panel;


    }

}
