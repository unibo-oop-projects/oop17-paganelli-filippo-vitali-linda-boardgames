package boardgames.utility;

import java.util.List;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;

/**
 * This interface defines the utility functions required by part types.
 */
public interface PieceUtils {

    /**
     * @param x the x coordinate of the box
     * @param y the y coordinate of the box
     * @return true if the coordinates indicated are valid, otherwise false.
     */
    boolean checkRange(int x, int y);
 
    /**
     * Removes from moves all the box that aren't valid.
     * @param moves the List of Box that has to be checked
     */
    void checkRangeMoves(List<Box> moves);

    /**
     * @param x
     * @param y
     * @param c
     * @param b
     * @return
     */
    boolean checkOpponent(int x, int y, Colour c, BoardImpl b);

    // elimina dalle mosse possibili i box contenenti pezzi dello stesso colore di chi sta muovendo
    /**
     * 
     * @param colour
     * @param moves
     * @param b
     */
    void checkBoxMoves(Colour colour, List<Box> moves, BoardImpl b);
}
