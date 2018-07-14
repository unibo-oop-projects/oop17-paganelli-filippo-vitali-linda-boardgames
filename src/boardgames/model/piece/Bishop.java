package boardgames.model.piece;

import java.util.*;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.*;

public class Bishop extends Piece{

    public Bishop(final Box piecePosition, final Colour pieceColour) {
        super(piecePosition, pieceColour);
        this.setName("Bishop");
    }

    public List<Box> possibleMoves(final Board b) {
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();

        
        /*movimento nord-ovest*/
        for(int i = y+1, x1 = x-1; i <= BOARD_SIZE; i++,x1--) {
            /*controllo se pezzo sopra è occupato*/
            if(!b.getBox(x1, i).isEmpty()) {
                /*se il box è occupato da un pezzo avversario posso fare solo la mossa su di lui
                 * cioè lo mangio*/
                if(b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                    moves.add(new Box(x1,i,Optional.empty()));
                    i = BOARD_SIZE;
                } else {
                    i = BOARD_SIZE;
                }
                
            } else {
                /*il box è libero e quindi posso andarci sopra*/
                moves.add(new Box(x1,i,Optional.empty()));
            }
        }
        

        /*movimento sud-ovest*/
        for(int i = y-1, x1=x-1; i >= 0; i--,x1--) {
            /*controllo se pezzo sopra è occupato*/
            if(!b.getBox(x1, i).isEmpty()) {
                /*se il box è occupato da un pezzo avversario posso fare solo la mossa su di lui
                 * cioè lo mangio*/
                if(b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                    moves.add(new Box(x1,i,Optional.empty()));
                    i = 0;
                } else {
                    i = 0;
                }
            } else {
                /*il box è libero e quindi posso andarci sopra*/
                moves.add(new Box(x1,i,Optional.empty()));
            }
        }
        
        /*movimento nord-est*/
        for(int i = y+1, x1 = x+1; i <= BOARD_SIZE; i++,x1++) {
            /*controllo se pezzo sopra è occupato*/
            if(!b.getBox(x1, i).isEmpty()) {
                /*se il box è occupato da un pezzo avversario posso fare solo la mossa su di lui
                 * cioè lo mangio*/
                if(b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                    moves.add(new Box(x1,i,Optional.empty()));
                    i = BOARD_SIZE;
                } else {
                    i = BOARD_SIZE;
                }
                
            } else {
                /*il box è libero e quindi posso andarci sopra*/
                moves.add(new Box(x1,i,Optional.empty()));
            }
        }
        

        /*movimento sud-ovest*/
        for(int i = y-1, x1=x+1; i >= 0; i--,x1++) {
            /*controllo se pezzo sopra è occupato*/
            if(!b.getBox(x1, i).isEmpty()) {
                /*se il box è occupato da un pezzo avversario posso fare solo la mossa su di lui
                 * cioè lo mangio*/
                if(b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                    moves.add(new Box(x1,i,Optional.empty()));
                    i = 0;
                } else {
                    i = 0;
                }
            } else {
                /*il box è libero e quindi posso andarci sopra*/
                moves.add(new Box(x1,i,Optional.empty()));
            }
        }
       
        checkRangeMoves(moves);
        checkBoxMoves(this,moves,b);
        return moves;
        
    }


}
