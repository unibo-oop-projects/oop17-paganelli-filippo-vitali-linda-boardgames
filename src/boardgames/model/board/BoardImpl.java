package boardgames.model.board;

import java.util.List;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.PieceUtils;

public class BoardImpl implements Board {

    private List<List<Box>> allPiecesOnBoard;
    private List<PieceImpl> whitePieces;
    private List<PieceImpl> blackPieces;
    private BoardType type;

    public void setBoardType(final BoardType type) {
        this.type = type;
    }
    
    public BoardType getBoardType() {
        return this.type;
    }
    
    public void reset() {
        this.allPiecesOnBoard = this.type.reset();
        this.whitePieces = this.type.getWhiteStartPieces();
        this.blackPieces = this.type.getBlackStartPieces();
    }
    
    public Box getBox(final int x, final int y) {
        if (this.checkBox(x, y)) {
            return this.allPiecesOnBoard.get(x).get(y);
        } else {
            return null;
        }
    }

    public List<List<Box>> getAllBoxes() {
        return this.allPiecesOnBoard;
    }

    public List<PieceImpl> getWhitePieces() {
        return this.whitePieces;
   }
    
    public void addWhitePiece(final PieceImpl pw) {
        this.whitePieces.add(pw);
    }
    
    public void removeWhitePiece(final PieceImpl pb) {
        this.whitePieces.remove(pb);
    }

    public List<PieceImpl> getBlackPieces() {
        return this.blackPieces;
    }
    
    public void addBlackPiece(final PieceImpl pb) {
        this.blackPieces.add(pb);
    }
    
    public void removeBlackPiece(final PieceImpl pb) {
        this.blackPieces.remove(pb);
    }   

    private boolean checkBox(final int x, final int y) {
        return ((x >= 0) && (x <= PieceUtils.BOARD_SIZE)) && ((y >= 0) && (y <= PieceUtils.BOARD_SIZE));      
    }
}
