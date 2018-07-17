package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class Bishop extends Piece {

    public Bishop(final Box piecePosition, final Colour pieceColour) {
        super(piecePosition, pieceColour);
        this.setName("Bishop");
    }

    public List<Box> possibleMoves(final Board b) {
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();
   
        /*movimento nord-ovest*/
        for (int i = y + 1, x1 = x - 1; (i <= BOARD_SIZE) && (x1 >= 0); i++, x1--) {
               /*controllo se pezzo sopra è occupato*/
               if (!b.getBox(x1, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo */
                    if (b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x1, i));
                        // non posso scavalcare i pezzi quindi si esce dal ciclo for
                        i = BOARD_SIZE;
                    } else {
                        i = BOARD_SIZE;
                    }         
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x1, i));
                }
        }  
        /*movimento sud-ovest*/
        for (int i = y - 1, x1 = x - 1; (i >= 0) && (x1 >= 0); i--, x1--) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(x1, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo */
                    if (b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x1, i));
                    // non posso scavalcare i pezzi quindi si esce dal ciclo for
                        i = 0;
                    } else {
                        i = 0;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x1, i));
                }
        }            
        /*movimento nord-est*/
        for (int i = y + 1, x1 = x + 1; (i <= BOARD_SIZE) && (x1 <= BOARD_SIZE); i++, x1++) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(x1, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                           moves.add(b.getBox(x1, i));
                        // non posso scavalcare i pezzi quindi si esce dal ciclo for
                        i = BOARD_SIZE;
                    } else {
                        i = BOARD_SIZE;
                    }              
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x1, i));
                }
        }        
        /*movimento sud-est*/
        for (int i = y - 1, x1 = x + 1; (i >= 0) && (x1 <= BOARD_SIZE); i--, x1++) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(x1, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x1, i));
                        // non posso scavalcare i pezzi quindi si esce dal ciclo for
                        i = 0;
                    } else {
                        i = 0;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x1, i));
                }
        }
        this.checkRangeMoves(moves);
        this.checkBoxMoves(this, moves, b);
        return moves;       
    }
}
