package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class King extends Piece {

    public King(final Box piecePosition, final Colour pieceColour) {
        super(piecePosition, pieceColour);
        this.setName("King");
    }
  
    public List<Box> possibleMoves(final Board b) {
        
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();

        moves.add(new Box(x+1, y, Optional.empty()));           //est
        moves.add(new Box(x, y+1, Optional.empty()));           //nord
        moves.add(new Box(x-1, y, Optional.empty()));           //ovest
        moves.add(new Box(x, y-1, Optional.empty()));           //sud
        moves.add(new Box(x+1, y+1, Optional.empty()));         //nord-est
        moves.add(new Box(x-1, y-1, Optional.empty()));         //sud-ovest
        moves.add(new Box(x+1, y-1, Optional.empty()));         //sud-est
        moves.add(new Box(x-1, y+1, Optional.empty()));         //nord-ovest
         
        checkRangeMoves(moves);
        checkBoxMoves(this,moves,b);
        return moves;
    }

}
