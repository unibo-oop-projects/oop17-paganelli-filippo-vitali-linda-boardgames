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

public class ChessView extends GameViewImpl {

    public ChessView(GameControllerImpl c, BoardView bv) {
        super(c, bv);
    }
    
    
    @Override
    public void popUpImplementation() {
        final JFrame frame = getPopFactory().createFrame(Optional.of("King under check"));
        final JPanel panel = getPopFactory().cratePanel(
                Optional.of(getController().getTurn() + " king " + "is under check"), new GridBagLayout(),true);
        panel.add(getPopFactory().createButton(Optional.of(e -> frame.dispose()), Optional.of("Ok")));
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
   
    }

    @Override
    public JPanel promotionPanel(final JFrame frame) {
        final JPanel panel = getPopFactory().cratePanel(Optional.of("Please select the piece to replace with"), new GridBagLayout(),true);
        final GridBagConstraints gbc = getPopFactory().createGridBagConstraints();
        panel.add(getPopFactory().createButton(Optional.of(e -> this.replaceAction(frame, "Queen")), Optional.of("Queen")), gbc);
        gbc.gridy++;
        panel.add(getPopFactory().createButton(Optional.of(e -> this.replaceAction(frame, "Rook")), Optional.of("Rook")), gbc);
        gbc.gridy++;
        panel.add(getPopFactory().createButton(Optional.of(e -> this.replaceAction(frame, "Bishop")), Optional.of("Bishop")), gbc);
        gbc.gridy++;
        panel.add(getPopFactory().createButton(Optional.of(e -> this.replaceAction(frame, "Knight")), Optional.of("Knight")), gbc);
        return panel;

    }

}
