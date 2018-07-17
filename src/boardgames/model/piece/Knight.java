package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class Knight extends Piece {

    public Knight(final Box piecePosition, final Colour pieceColour) {
        super(piecePosition, pieceColour);
        this.setName("Knight");
    }
    
    @Override
    public List<Box> possibleMoves(final Board b) {
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();
        
        if (this.checkRange(x + 2, y - 1) 
                && this.checkOpponent(x + 2, y - 1, this.getColour(), b))  {
            moves.add(b.getBox(x + 2, y - 1));
        }
        if (this.checkRange(x + 2, y + 1)
                && this.checkOpponent(x + 2, y + 1, this.getColour(), b)) {
            moves.add(b.getBox(x + 2, y + 1));
        }
        if (this.checkRange(x + 1, y + 2)
                && this.checkOpponent(x + 1, y + 2, this.getColour(), b)) {
            moves.add(b.getBox(x + 1, y + 2));
        }
        if (this.checkRange(x - 1, y + 2)
                && this.checkOpponent(x - 1, y + 2, this.getColour(), b)) {
            moves.add(b.getBox(x - 1, y + 2));
        }
        if (this.checkRange(x - 2, y + 1)
                && this.checkOpponent(x - 2, y + 1, this.getColour(), b)) {
            moves.add(b.getBox(x - 2, y + 1));
        }
        if (this.checkRange(x - 2, y - 1)
                && this.checkOpponent(x - 2, y - 1, this.getColour(), b)) {
            moves.add(b.getBox(x - 2, y - 1));
        }
        if (this.checkRange(x + 1, y - 2)
                && this.checkOpponent(x + 1, y - 2, this.getColour(), b)) {
            moves.add(b.getBox(x + 1, y - 2));
        }
        if (this.checkRange(x - 1, y - 2)
                && this.checkOpponent(x - 1, y - 2, this.getColour(), b)) {
            moves.add(b.getBox(x - 1, y - 2));
        }
        return moves;
    }	
}
