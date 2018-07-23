package boardgames.model;

import java.util.List;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.Colour;

public interface Player {

    /**
     * @return the List containing the Player's Pieces
     */
    List<PieceImpl> getPlayerPieces();

    /**
     * @param p Piece to be removed from the Player's Pieces
     */
    void removePiece(PieceImpl p);

    /**
     * @param p Piece to be added to the Player's Pieces
     */
    void addPiece(PieceImpl p);
    
    /**
     * @return the Colour of the Player
     */
    Colour getColour();
}
