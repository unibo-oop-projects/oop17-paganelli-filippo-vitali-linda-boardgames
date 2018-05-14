package boardgames.model;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public class PlayerImpl implements Player {

    private List<Piece> playerPieces = null;
    private final Colour colourOfPlayer;
    private final Board board;
    
   /* private Piece current;*/
    
    public PlayerImpl(final Colour colourOfPlayer, final Board board) {
        this.colourOfPlayer = colourOfPlayer;
        this.board = board;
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

    @Override
    public void promotion(Piece pieceToUpgrade, Piece pieceUpgraded) {
        pieceToUpgrade.getBox().setPiece(pieceUpgraded);
        if(pieceToUpgrade.getColour() == Colour.White) {
            this.board.getWhiteStartPieces().remove(pieceToUpgrade);
            this.board.getWhiteStartPieces().add(pieceUpgraded);
        } else {
            this.board.getBlackStartPieces().remove(pieceToUpgrade);
            this.board.getBlackStartPieces().add(pieceUpgraded);
        }

        
    }
    
}
