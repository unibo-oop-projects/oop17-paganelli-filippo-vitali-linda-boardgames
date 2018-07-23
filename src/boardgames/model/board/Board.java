package boardgames.model.board;

import java.util.List;

import boardgames.model.piece.Piece;

public interface Board {

    void setBoardType(BoardType type);
    
    void reset();
    
    Box getBox(int x, int y);
    
    List<List<Box>> getAllBoxes();
    
    List<Piece> getWhiteStartPieces();
    
    void addWhitePiece(Piece pw);
        
    List<Piece> getBlackStartPieces();
    
    void addBlackPiece(Piece pb);
}
