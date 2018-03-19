package boardgames.model.piece;

import java.util.*;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.*;

public class Bishop extends PieceImpl {

    private final static int BOARD_SIZE = 8;
    
    public Bishop(Box b, Colour c) {
        this.setBox(b);
        this.setColour(c);
        this.setName("Bishop");
    }

    public List<Box> possibleMoves(Board b) {
        int x = this.getBox().getX();
        int y = this.getBox().getY();
        List<Box> moves = new LinkedList<>();

        for (int i = y, x1 = x, x2 = x; i < BOARD_SIZE; i++) {
            moves.add(new Box(++x1, i, null));
            moves.add(new Box(--x2, i, null));
        }

        for (int i = y, x1 = x, x2 = x; i >= 0; i--) {
            moves.add(new Box(++x1, i, null));
            moves.add(new Box(--x2, i, null));
        }

        checkRangeMoves(moves);
        checkBoxMoves(moves,b);
        return moves;
        
    }


}
