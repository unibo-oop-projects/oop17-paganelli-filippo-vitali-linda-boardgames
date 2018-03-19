package boardgames.model.board;

import boardgames.model.piece.Piece;
import boardgames.utility.Pair;

public class Box extends Pair<Integer, Integer> {

    private final static int BOARD_SIZE = 8;
    private Piece current = null;

    public Box(Integer x, Integer y, Piece p) {
        super(x, y);
        this.current = p;
    }

    /*
     * ritorna true se il box è vuoto da un pezzo altrimenti false
     */
    public boolean isEmpty() {
        if (this.current == null) {
            return true;
        } else {
            return false;
        }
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
        return this.current;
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
