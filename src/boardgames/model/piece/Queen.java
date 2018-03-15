package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class Queen extends PieceImpl{

    private static final int BOARD_SIZE = 8;
    
    public Queen(Box current, Colour c) {
        this.setBox(current);
        this.setColour(c);
        this.setName("Queen");
    }
  
    @Override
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

        for(int i = 0; i < BOARD_SIZE; i++ ) {
            moves.add(new Box(i,y, null));
            moves.add(new Box(x,i, null));
        }
     
        checkRangeMoves(moves);
       /* checkBoxMoves(moves,b);*/   
        return moves;
    }


}
