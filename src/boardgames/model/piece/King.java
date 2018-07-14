package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.*;

public class King extends Piece {

    public King(final Box piecePosition, final Colour pieceColour) {
        super(piecePosition, pieceColour);
        this.setName("King");
    }

    
    public List<Box> possibleMoves(final Board b) {
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();

        moves.add(new Box(x+1, y, Optional.empty()));
        moves.add(new Box(x, y+1, Optional.empty()));
        moves.add(new Box(x-1, y, Optional.empty()));
        moves.add(new Box(x, y-1, Optional.empty()));
        moves.add(new Box(x+1, y+1, Optional.empty()));
        moves.add(new Box(x-1, y-1, Optional.empty()));
        moves.add(new Box(x+1, y-1, Optional.empty()));
        moves.add(new Box(x-1, y+1, Optional.empty()));
        
        
        checkRangeMoves(moves);
        checkBoxMoves(this,moves,b);
        return moves;

    }

}
