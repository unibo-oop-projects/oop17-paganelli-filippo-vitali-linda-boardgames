package boardgames.model;

import java.util.List;
import java.util.Optional;
import boardgames.model.board.Board;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public class PlayerImpl implements Player {

    private List<Piece> playerPieces;
    private final Colour colourOfPlayer;
    private final Board board;
    
   /* private Piece current;*/
    
    public PlayerImpl(final Colour colourOfPlayer, final Board board) {
        this.colourOfPlayer = colourOfPlayer;
        this.board = board;
        if(colourOfPlayer == Colour.Black) {
            this.playerPieces = this.board.getBlackStartPieces();
        } else {
            this.playerPieces = this.board.getWhiteStartPieces();
        }
    }
    
    @Override
    public List<Piece> getPlayerPieces() {
        return this.playerPieces;
    }

    @Override
    public void removePiece(final Piece p) {
        if(this.playerPieces.contains(p)) {
            p.getBox().setPiece(Optional.empty());
            this.playerPieces.remove(p);
            
        }
    }

    @Override
    public Colour getColour() {
        return this.colourOfPlayer;
    }

    @Override
    public void addPiece(Piece p) {
        this.playerPieces.add(p);
    }

    
}
