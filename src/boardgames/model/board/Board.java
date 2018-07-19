package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import boardgames.model.piece.Piece;

public class Board {

    protected final static int BOARD_SIZE = 7;
    final private List<List<Box>> allPiecesOnBoard;
    private List<Piece> whiteStartPieces;
    private List<Piece> blackStartPieces;
    private BoardType type;
    
    public Board() {
        this.allPiecesOnBoard = new LinkedList<>();
        this.whiteStartPieces = new LinkedList<>();
        this.blackStartPieces = new LinkedList<>();
        
        for (int i = 0; i <= BOARD_SIZE; i++) {
            this.allPiecesOnBoard.add(new LinkedList<Box>());
            for (int y = 0; y <= BOARD_SIZE; y++) {
                this.allPiecesOnBoard.get(i).add(new Box(i, y, Optional.empty()));
            }
        }
    }
    
    public void setBoardType(final BoardType type) {
        this.type = type;
    }
    
    public void reset() {
        this.type.reset(this.allPiecesOnBoard);
        this.whiteStartPieces = this.type.getWhiteStartPieces();
        this.blackStartPieces = this.type.getBlackStartPieces();
    }
    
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
    
    public void addWhitePiece(final Piece pw) {
        this.whiteStartPieces.add(pw);
    }

    public List<Piece> getBlackStartPieces() {
        return this.blackStartPieces;
    }
    
    public void addBlackPiece(final Piece pb) {
        this.blackStartPieces.add(pb);
    }

    public boolean checkBox(final int x, final int y) {
        return ((x >= 0) && (x <= BOARD_SIZE)) && ((y >= 0) && (y <= BOARD_SIZE));      
    }
}
