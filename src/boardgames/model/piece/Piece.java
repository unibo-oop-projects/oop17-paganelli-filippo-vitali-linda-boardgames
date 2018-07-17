package boardgames.model.piece;

import java.util.*;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.*;

public abstract class Piece {

    protected final static int BOARD_SIZE = 7;
    private Optional<Box> piecePosition = Optional.empty();
    private Optional<Colour> pieceColour = Optional.empty();
    private Optional<String> pieceName = Optional.empty();
    
    public Piece(final Box piecePosition, final Colour pieceColour) {
        this.piecePosition = Optional.of(piecePosition);
        this.pieceColour = Optional.of(pieceColour);
    }
    
    @Override
    public String toString() {
        return piecePosition.get().toString()+", Colour = "+pieceColour.get();
    }

    /*
     * ritorna il box su cui si trova il pezzo, se null significa che è morto
     */
    public Box getBox() {
        return this.piecePosition.get();
    }

    /*
     * imposta il box su cui si trova il pezzo
     * 
     */
    public void setBox(final Box piecePosition) {
        this.piecePosition = Optional.of(piecePosition);
    }

    /*
     * ritorna il colore del pezzo e quindi se è del giocatore 1 o del giocatore 2
     */
    public Colour getColour() {
        return this.pieceColour.get();
    }

    /*
     * 
     */
    public void setColour(final Colour pieceColour) {
        this.pieceColour = Optional.of(pieceColour);
    }

    /*
     * 
     */
    public void setName(final String name) {
        this.pieceName = Optional.of(name);
    }

    /*
     * 
     */
    public String getName() {
        return this.pieceName.get();
    }

    public boolean checkRange(final int x, final int y) {
        return (((x >= 0) && (x <= BOARD_SIZE)) && ((y >= 0) && (y <= BOARD_SIZE)));
    }
      
    public void checkRangeMoves(final List<Box> moves) {
        for (int i = 0; i < moves.size(); i++) {
            if ((moves.get(i).getX() < 0) || (moves.get(i).getX() > BOARD_SIZE) 
                    || (moves.get(i).getY() < 0) || (moves.get(i).getY() > BOARD_SIZE)) {
                moves.remove(i);
                i--;
            }
        }
    }

    public boolean checkOpponent(final int x, final int y, final Colour c, final Board b) {
       if (!b.getBox(x, y).isEmpty()) {
           return b.getBox(x, y).getPiece().get().getColour() != c;
       }
       return true;
    }
    
    // elimina dalle mosse possibili i box contenenti pezzi dello stesso colore di chi sta muovendo
    public void checkBoxMoves(final Piece p, final List<Box> moves, final Board b) {        
        for (int i = 0; i < moves.size(); i++) {
            final Box a = b.getBox(moves.get(i).getX(), moves.get(i).getY());
            
           if ((!a.isEmpty()) && (p.getColour() == a.getPiece().get().getColour())) {
                   moves.remove(i);
                   i--;       
           }
        }
    }
    
    /*
     * 
     */
    public abstract List<Box> possibleMoves(Board b);
    
    /*
     * ritorna true se deve mangiare più volte, false altrimenti
     */
//    public boolean checkersPawnMoves(final Piece p, final List<Box> moves, final Board b) {
//        
//        final int x = this.getBox().getX();
//        final int y = this.getBox().getY();
//            
//        if (this.checkRange(x+1, y+1)){
//            if (!b.getBox(x+1, y+1).isEmpty()) {
//                if (b.getBox(x+1, y+1).getPiece().get().getColour() != this.getColour()) {
//                      
//                }
//            } else {
//                moves.add(new Box(x+1, y+1, Optional.empty()));
//            }
//                
//        }
//        return false;
//    }
}