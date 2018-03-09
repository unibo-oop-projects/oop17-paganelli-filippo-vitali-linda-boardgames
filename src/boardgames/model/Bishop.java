package boardgames.model;

import java.util.*;
import boardgames.utility.*;

public class Bishop extends PieceImpl {

    public Bishop(Box b, Colour c) {
        this.setBox(b);
        this.setColour(c);
        this.setName("Bishop");
    }

    public List<Box> possibleMoves() {
        int x = this.getBox().getX();
        int y = this.getBox().getY();
        List<Box> moves = new LinkedList<>();

        for (int i = y, x1 = x, x2 = x; i <= 7; i++) {
            moves.add(new Box(++x1, i, null));
            moves.add(new Box(--x2, i, null));
        }

        for (int i = y, x1 = x, x2 = x; i >= 0; i--) {
            moves.add(new Box(++x1, i, null));
            moves.add(new Box(--x2, i, null));
        }

        return checkMoves(moves);
    }

}
