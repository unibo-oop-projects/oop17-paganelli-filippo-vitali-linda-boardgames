package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.piece.Piece;

public abstract class Board {

    protected final static int BOARD_SIZE = 7;
    protected List<List<Box>> allPiecesOnBoard;
    private List<Piece> whiteStartPieces = new LinkedList<>();
    private List<Piece> blackStartPieces = new LinkedList<>();
    
    
    public abstract void reset();
 
    public abstract Piece promotion();
    
    
    public Box getBox(final int x, final int y) {
        this.checkBox(x,y);
        return this.allPiecesOnBoard.get(x).get(y);
    }

    public List<List<Box>> getAllBoxes() {
        return this.allPiecesOnBoard;
    }

    public List<Piece> getWhiteStartPieces() {
        return this.whiteStartPieces;
   }
    

    public void addWhiteStartPiece(final Piece pieceAdded) {
        this.whiteStartPieces.add(pieceAdded);
    }

    public List<Piece> getBlackStartPieces() {
        return this.blackStartPieces;
    }

    public void addBlackStartPiece(final Piece pieceAdded) {
        this.blackStartPieces.add(pieceAdded);
    }
    public boolean checkBox(final int x, final int y) {
        if(((x < 0) || (x > BOARD_SIZE)) || ((y < 0) || (y > BOARD_SIZE))){
            return false;
        }
        return true;
    }

}
