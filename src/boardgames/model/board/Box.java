package boardgames.model.board;


import java.util.Optional;

import boardgames.model.piece.Piece;
import boardgames.utility.Pair;


public class Box extends Pair<Integer, Integer> {

    private Piece current;

    private Optional<Piece> cu = Optional.ofNullable(current);
    
    public Box(Integer x, Integer y, Piece p) {
        super(x, y);
        this.current = p;
    }

    /*
     * ritorna true se il box è vuoto da un pezzo altrimenti false
     */
    public boolean isEmpty() {
        return !this.cu.isPresent();
    }

    /*
     * imposta il pezzo passato nel box
     * 
     */
    public void setPiece(Piece p) {
        this.current = p;
    }

    /*
     * ritorna il pezzo che occupa il box
     * 
     */
    public Piece getPiece() {
        return this.cu.get();
    }

    @Override
    public String toString() {
        if (this.isEmpty()) {
            return "Box: x=" + this.getX() + ", y=" + this.getY();
        } else {
            return "Box: x=" + this.getX() + ", y=" + this.getY() + " " + this.getPiece().getName();
        }
    }

}
