package boardgames.model.board;

import java.util.List;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.PieceUtils;

public class BoardImpl implements Board {

    private List<List<Box>> allPiecesOnBoard;
    private List<PieceImpl> whiteStartPieces;
    private List<PieceImpl> blackStartPieces;
    private BoardType type;

    public void setBoardType(final BoardType type) {
        this.type = type;
    }
    
    public void reset() {
        this.allPiecesOnBoard = this.type.reset();
        this.whiteStartPieces = this.type.getWhiteStartPieces();
        this.blackStartPieces = this.type.getBlackStartPieces();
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

    public List<PieceImpl> getWhiteStartPieces() {
        return this.whiteStartPieces;
   }
    
    public void addWhitePiece(final PieceImpl pw) {
        this.whiteStartPieces.add(pw);
    }

    public List<PieceImpl> getBlackStartPieces() {
        return this.blackStartPieces;
    }
    
    public void addBlackPiece(final PieceImpl pb) {
        this.blackStartPieces.add(pb);
    }

    private boolean checkBox(final int x, final int y) {
        return ((x >= 0) && (x <= PieceUtils.BOARD_SIZE)) && ((y >= 0) && (y <= PieceUtils.BOARD_SIZE));      
    }
}
