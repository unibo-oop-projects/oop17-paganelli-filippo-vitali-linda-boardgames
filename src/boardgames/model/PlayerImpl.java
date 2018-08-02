package boardgames.model;

import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import boardgames.model.board.BoardImpl;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.Colour;

public class PlayerImpl implements Player {

    private final List<PieceImpl> playerPieces;
    private final Colour player;
    private final BoardImpl board;
    private static final Logger LOGGER = LogManager.getLogger(PlayerImpl.class.getName());

    public PlayerImpl(final Colour player, final BoardImpl board) {
        this.player = player;
        this.board = board;
        if (player == Colour.Black) {
            this.playerPieces = this.board.getBlackPieces();
        } else {
            this.playerPieces = this.board.getWhitePieces();
        }
    }
    
    @Override
    public List<PieceImpl> getPlayerPieces() {
        return this.playerPieces;
    }

    @Override
    public void removePiece(final PieceImpl p) {
        if (this.playerPieces.contains(p)) {
            this.playerPieces.remove(p);      
        } else {
            LOGGER.debug(player.toString() + " player not contains " + p.getName());
            throw new IllegalArgumentException();
        }
    }

    @Override
    public Colour getColour() {
        return this.player;
    }

    @Override
    public void addPiece(final PieceImpl p) {
        if (p.getColour().equals(player)) {
            this.playerPieces.add(p);
        } else {
            LOGGER.debug(player.toString() + " player can't has a " + p.getColour().toString() + " piece");
            throw new IllegalArgumentException();
        }      
    }  
}
