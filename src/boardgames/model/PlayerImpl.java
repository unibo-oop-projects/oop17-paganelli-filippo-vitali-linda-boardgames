package boardgames.model;

import java.util.List;
import boardgames.model.board.BoardImpl;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.Colour;

public class PlayerImpl implements Player {

    private final List<PieceImpl> playerPieces;
    private final Colour player;
    private final BoardImpl board;

    public PlayerImpl(final Colour player, final BoardImpl board) {
        this.player = player;
        this.board = board;
        if (player == Colour.Black) {
            this.playerPieces = this.board.getBlackStartPieces();
        } else {
            this.playerPieces = this.board.getWhiteStartPieces();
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
        }
    }

    @Override
    public Colour getColour() {
        return this.player;
    }

    @Override
    public void addPiece(final PieceImpl p) {
        this.playerPieces.add(p);
    }  
}
