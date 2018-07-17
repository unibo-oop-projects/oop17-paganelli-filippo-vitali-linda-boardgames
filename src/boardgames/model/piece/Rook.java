package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class Rook extends Piece {
    
    public Rook(final Box piecePosition, final Colour pieceColour) {
        super(piecePosition, pieceColour);
        this.setName("Rook");
    }
    
    @Override
    public List<Box> possibleMoves(final Board b) {
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();
        
        /*movimento nord*/
        for (int i = y + 1; i <= BOARD_SIZE; i++) {
                /*controllo se il box sopra è occupato*/
                if (!b.getBox(x, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(x, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x, i));
                        //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = BOARD_SIZE;
                    } else {
                        i = BOARD_SIZE;
                    }    
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x, i));
                }
        }
        /*movimento sud*/
        for (int i = y-1; i >= 0; i--) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(x, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(x, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x, i));
                    //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = 0;
                    } else {
                        i = 0;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x, i));
                }
        }
        /*movimento est*/
        for (int i = x + 1; i <= BOARD_SIZE; i++) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(i, y).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(i, y).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(i, y));
                        //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = BOARD_SIZE;
                    } else {
                        i = BOARD_SIZE;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(i, y));
                }
        }     
        /*movimento ovest*/
        for (int i = x - 1; i >= 0; i--) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(i, y).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(i, y).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(i, y));
                    //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = 0;
                    } else {
                        i = 0;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(i, y));
                }
        }
        this.checkRangeMoves(moves);
        this.checkBoxMoves(this, moves, b);
        return moves;
    }


}
