package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.*;

public class King extends Piece {

    public King(Box current, Colour c) {
        this.setBox(current);
        this.setColour(c);
        this.setName("King");
    }

    public List<Box> possibleMoves(Board b) {
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();

        moves.add(new Box(x + 1, y, null));
        moves.add(new Box(x, y + 1, null));
        moves.add(new Box(x - 1, y, null));
        moves.add(new Box(x, y - 1, null));
        moves.add(new Box(x + 1, y + 1, null));
        moves.add(new Box(x - 1, y - 1, null));
        moves.add(new Box(x + 1, y - 1, null));
        moves.add(new Box(x - 1, y + 1, null));
        
        
        checkRangeMoves(moves);
        checkBoxMoves(this,moves,b);
        return moves;

    }

}
