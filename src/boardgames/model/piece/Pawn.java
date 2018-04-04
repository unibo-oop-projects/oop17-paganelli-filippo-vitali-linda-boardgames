package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class Pawn extends Piece{

    private boolean isFirstMove = true;
    
    public Pawn(Box current, Colour c) {
        this.setBox(current);
        this.setColour(c);
        this.setName("Pawn");
    }

    
    @Override
    public List<Box> possibleMoves(Board b) {
        int x = this.getBox().getX();
        int y = this.getBox().getY();
        List<Box> moves = new LinkedList<>();
        
        if(isFirstMove) {
            if((b.getBox(x, y+2).isEmpty()) && (b.getBox(x, y+1).isEmpty())) {
                moves.add(new Box(x,y+2,null));
                this.isFirstMove = false;
            }
        }
        
        if(b.getBox(x, y+1).isEmpty()) {
            moves.add(new Box(x,y+1,null));
        }
        
       /*  check if there is a piece of the opponent in the 
        *  box north-east of the piece
        */ 
        if(!b.getBox(x+1, y+1).isEmpty()) {
           if( b.getBox(x+1, y+1).getPiece().getColour() != this.getColour()) {
               moves.add(new Box(x+1,y+1,null));
           }
        }
        
        /*  check if there is a piece of the opponent in the 
         *  box north-west of the piece
         */ 
        if(!b.getBox(x-1, y+1).isEmpty()) {
            if( b.getBox(x-1, y+1).getPiece().getColour() != this.getColour()) {
                moves.add(new Box(x-1,y+1,null));
            }
         }
        
        this.checkRangeMoves(moves);
        this.checkBoxMoves(this,moves, b);
        return moves;
    }

	
}
