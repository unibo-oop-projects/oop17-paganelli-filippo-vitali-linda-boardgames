package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public class PlayerImpl implements Player {

    private List<Piece> playerPieces;
    private Colour colourOfPlayer;
    
   /* private Piece current;*/
    
    public PlayerImpl(final Colour colourOfPlayer) {
        this.colourOfPlayer = colourOfPlayer;
    }
    
    @Override
    public List<Piece> getPlayerPieces() {
        return this.playerPieces;
    }

    @Override
    public void removePiece(Piece p) {
        if(this.playerPieces.contains(p)) {
            this.playerPieces.remove(p);
        }
    }

    @Override
    public void setPiece(List<Piece> playerPieces) {
        this.playerPieces = playerPieces;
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
