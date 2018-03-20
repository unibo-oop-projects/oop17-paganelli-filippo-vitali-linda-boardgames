package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.piece.Piece;

public abstract class BoardImpl implements Board {

    protected final static int BOARD_SIZE = 8;
    private List<List<Box>> board;
    private List<Piece> whiteStartPieces = new LinkedList<>();
    private List<Piece> blackStartPieces = new LinkedList<>();
    
    
    public abstract void reset();
 
    public abstract Piece promotion();
    
    
    public Box getBox(int x, int y) {
        this.checkBox(x,y);
        return this.board.get(x).get(y);
    }

    public List<List<Box>> getAllBoxes() {
        return this.board;
    }

    public List<Piece> whiteStartPieces() {
        return this.whiteStartPieces;
   }
    

    public void addWhiteStartPiece(Piece p) {
        this.whiteStartPieces.add(p);
    }

    public List<Piece> blackStartPieces() {
        return this.blackStartPieces;
    }

    public void addBlackStartPiece(Piece p) {
        this.blackStartPieces.add(p);
    }
    public boolean checkBox(int x, int y) {
        if(((x < 0) || (x >= BOARD_SIZE)) || ((y < 0) || (y >= BOARD_SIZE))){
            return false;
        }
        return true;
    }

}
