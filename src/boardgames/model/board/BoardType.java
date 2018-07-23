package boardgames.model.board;

import java.util.List;

import boardgames.model.piece.PieceImpl;

public interface BoardType {

    public List<List<Box>> reset();

    public List<PieceImpl> getWhiteStartPieces();
    
    public List<PieceImpl> getBlackStartPieces();
}
