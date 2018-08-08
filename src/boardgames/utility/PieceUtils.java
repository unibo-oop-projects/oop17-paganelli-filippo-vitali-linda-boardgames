package boardgames.utility;

import java.util.List;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;

public class PieceUtils {

    public static final int BOARD_SIZE = 7;

    public boolean checkRange(final int x, final int y) {
        return (((x >= 0) && (x <= BOARD_SIZE)) && ((y >= 0) && (y <= BOARD_SIZE)));
    }
 
    public void checkRangeMoves(final List<Box> moves) {
        moves.removeIf(box -> (box.getX() < 0) || (box.getX() > BOARD_SIZE) || (box.getY() < 0) || (box.getY() > BOARD_SIZE));
    }

    public boolean checkOpponent(final int x, final int y, final Colour c, final BoardImpl b) {
       if (!b.getBox(x, y).get().isEmpty()) {
           return b.getBox(x, y).get().getPiece().get().getColour() != c;
       }
       return true;
    }

    // elimina dalle mosse possibili i box contenenti pezzi dello stesso colore di chi sta muovendo
    public void checkBoxMoves(final Colour colour, final List<Box> moves, final BoardImpl b) {
        moves.removeIf(box -> (!box.isEmpty()) && (colour == box.getPiece().get().getColour()));
    }
}
