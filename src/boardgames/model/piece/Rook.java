package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class Rook extends PieceImpl{

    private final static int BOARD_SIZE = 8;
    
    public Rook(Box current, Colour c) {
        this.setBox(current);
        this.setColour(c);
        this.setName("Rook");
    }
    
    @Override
    public List<Box> possibleMoves(Board b) {
        int x = this.getBox().getX();
        int y = this.getBox().getY();
        List<Box> moves = new LinkedList<>();

        for(int i = 0; i < BOARD_SIZE; i++ ) {
            moves.add(new Box(i,y, null));
            moves.add(new Box(x,i, null));
        }
     
        checkRangeMoves(moves);
       /* checkPieceBoxMoves(moves, this);*/
       /* checkBoxMoves(moves,b);*/
        return moves;
    }


}
