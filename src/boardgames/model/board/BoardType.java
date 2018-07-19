package boardgames.model.board;

import java.util.List;

import boardgames.model.piece.Piece;

public interface BoardType {

    public void reset(final List<List<Box>> allPiecesOnBoard);

    public List<Piece> getWhiteStartPieces();
    
    public List<Piece> getBlackStartPieces();
}
