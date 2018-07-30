package boardgames.view.game;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import boardgames.controller.GameControllerImpl;
import boardgames.view.board.BoardView;
import boardgames.view.utility.GameFrameFactory;
import boardgames.view.utility.PopUpFactory;

public class ChessView extends GameViewImpl {
    private static final Logger LOGGER = LogManager.getLogger(ChessView.class.getName());

    public ChessView(GameControllerImpl c, BoardView bv) {
        super(c, bv);
    }
    
    
    @Override
    public void popUpImplementation() {
        final JFrame frame = getPopFactory().createFrame(Optional.of("King under check"));
        final JPanel panel = getPopFactory().cratePanel(
                Optional.of(GameControllerImpl.getGameControllerImpl().getTurn() + " king " + "is under check"), new GridBagLayout(),true);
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


    @Override
    public void setMovement(JButton b) {
        // implementare try catch
        if (!getBoardView().getButtons().get(b).getPiece().equals(Optional.empty())
                && !GameControllerImpl.getGameControllerImpl().getPieceToMove().equals(Optional.empty())
                && GameControllerImpl.getGameControllerImpl().getPossibleMoves(GameControllerImpl.getGameControllerImpl().getPieceToMove())
                        .contains(getBoardView().getButtons().get(b).getPiece().get().getBox())) {
LOGGER.debug(GameControllerImpl.getGameControllerImpl().getPieceToMove().get().getColour() + " " + GameControllerImpl.getGameControllerImpl().getPieceToMove().get().getName()
        + " eats " + getBoardView().getButtons().get(b).getPiece().get().getColour() + " "
        + getBoardView().getButtons().get(b).getPiece().get().getName() + "\n");


GameControllerImpl.getGameControllerImpl().movePieceTo(getBoardView().getButtons().get(b));

        } else if (!getBoardView().getButtons().get(b).getPiece().equals(Optional.empty())) {
            GameControllerImpl.getGameControllerImpl().setPieceToMove(getBoardView().getButtons().get(b).getPiece());
            this.lightUpPossibleMoves(b);

        } else if (!GameControllerImpl.getGameControllerImpl().getPieceToMove().equals(Optional.empty())) {
            GameControllerImpl.getGameControllerImpl().movePieceTo(getBoardView().getButtons().get(b));

        }
        
    }


    @Override
    public void setIconAfterMove(final JButton arrival, final JButton start) {
        arrival.setIcon(start.getIcon());
        start.setIcon(null);
        
    }

}
