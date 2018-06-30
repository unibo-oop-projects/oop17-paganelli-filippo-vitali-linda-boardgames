package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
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
    public void removePiece(Piece p) {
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

    @Override
    public void promotion(Piece pieceToUpgrade, Piece pieceUpgraded) {
       
        if(pieceToUpgrade.getColour() == this.colourOfPlayer && pieceUpgraded.getColour() == this.colourOfPlayer) {
            // substitution in the box of the piece that has to be upgraded
            pieceToUpgrade.getBox().setPiece(Optional.of(pieceUpgraded));
            pieceUpgraded.setBox(pieceToUpgrade.getBox());
            this.playerPieces.remove(pieceToUpgrade);
            this.playerPieces.add(pieceUpgraded);
            
        }  
    }
    
}
