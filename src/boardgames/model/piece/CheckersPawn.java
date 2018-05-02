package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class CheckersPawn extends Piece{
    
    public CheckersPawn(Box position, Colour colour) {
        this.setColour(colour);
        this.setBox(position);
        this.setName("Pawn");
    }
    
    public List<Box> possibleMoves(Board b) {
        int x;
        int y;
        x = this.getBox().getX();
        y = this.getBox().getY();        
        
        List<Box> moves = new LinkedList<>();
        
        //moves: white(up-right) black(up-left)
        moves.add(new Box(x+1, y+1, null));
        //moves: white(up-left) black(up-right)
        moves.add(new Box(x-1, y+1, null));   
        
        checkRangeMoves(moves);
        checkBoxMoves(this,moves, b);
        return moves;
        
    }
}
