package boardgames.model.board;

import java.util.List;

import boardgames.model.piece.PieceImpl;

public interface Board {

    /** 
     * Set the type of Board
     * @param type type of Board
     */
    void setBoardType(BoardType type);
    
    /**
     * Initializes the Board
     */
    void reset();
    
    /**
     * @param x integer indicating the x coordinate
     * @param y integer indicating the y coordinate
     * @return the Box having x and y coordinates
     */
    Box getBox(int x, int y);
    
    /**
     * @return a List of List of Box containing all the Board's Boxes
     */
    List<List<Box>> getAllBoxes();
    
    /**
     * @return a List containing white's pieces
     */
    List<PieceImpl> getWhiteStartPieces();
    
    /**
     * @param pw Piece to add to the white pieces
     */
    void addWhitePiece(PieceImpl pw);
        
    /**
     * @return a List containing black's pieces
     */
    List<PieceImpl> getBlackStartPieces();
    
    /**
     * @param pb Piece to add to the black pieces
     */
    void addBlackPiece(PieceImpl pb);
}
