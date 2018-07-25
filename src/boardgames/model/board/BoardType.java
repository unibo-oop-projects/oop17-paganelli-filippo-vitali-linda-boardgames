package boardgames.model.board;

import java.util.List;

import boardgames.model.piece.PieceImpl;

public interface BoardType {

    /**
     * @return a List of List of Box representing the Board initialized
     */
    public List<List<Box>> reset();

    /**
     * @return a List containing white's Pieces
     */
    public List<PieceImpl> getWhiteStartPieces();
    
    /**
     * @return a List containing black's Pieces
     */
    public List<PieceImpl> getBlackStartPieces();
}
