package boardgames.model.piece;

import java.util.*;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.*;

public class CheckersPawn extends Piece{

    public CheckersPawn(final Box piecePosition, final Colour pieceColour) {
        super(piecePosition, pieceColour);
        this.setName("CheckersPawn");
    }
    
    public List<Box> possibleMoves(final Board b) {
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();
        
        //moves: white(up-right) black(up-left)
        moves.add(new Box(x+1,y+1,null));
        //moves: white(up-left) black(up-right)
        moves.add(new Box(x-1, y+1, null));   
        checkRangeMoves(moves);
        checkBoxMoves(this,moves, b);
        return moves;
    }
}
