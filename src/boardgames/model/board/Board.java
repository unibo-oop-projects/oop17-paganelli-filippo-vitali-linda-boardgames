package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.piece.Piece;

public abstract class Board {

    protected final static int BOARD_SIZE = 7;
    protected List<List<Box>> allPiecesOnBoard;
    final private List<Piece> whiteStartPieces;
    final private List<Piece> blackStartPieces;
    
    public Board() {
        this.allPiecesOnBoard = new LinkedList<>();
        this.whiteStartPieces = new LinkedList<>();
        this.blackStartPieces = new LinkedList<>();
    }
    
    public abstract void reset();
    
    public Box getBox(final int x, final int y) {
        if(this.checkBox(x,y)) {
            return this.allPiecesOnBoard.get(x).get(y);
        } else {
            return null;
        }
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
        return ((x >= 0) && (x <= BOARD_SIZE)) && ((y >= 0) && (y <= BOARD_SIZE));      
    }
}
