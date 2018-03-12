package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class Knight extends PieceImpl{

    public Knight(Box b, Colour c) {
        this.setBox(b);
        this.setColour(c);
        this.setName("Knight");
    }
    
    @Override
    public List<Box> possibleMoves() {
        int x = this.getBox().getX();
        int y = this.getBox().getY();
        
        List<Box> moves = new LinkedList<>();
        
        moves.add(new Box(x+2, y+1, null));
        moves.add(new Box(x+2, y-1, null));
        moves.add(new Box(x+1, y+2, null));
        moves.add(new Box(x+1, y-2, null));
        moves.add(new Box(x-2, y+1, null));
        moves.add(new Box(x-2, y-1, null));
        moves.add(new Box(x-1, y+2, null));
        moves.add(new Box(x-1, y-2, null));
        
        return checkMoves(moves);
    }

	
}
