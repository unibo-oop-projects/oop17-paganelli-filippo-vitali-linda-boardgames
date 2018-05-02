package boardgames.model.board;


import java.util.Optional;

import boardgames.model.piece.Piece;
import boardgames.utility.Pair;


public class Box extends Pair<Integer, Integer> {

    private Optional<Piece> pieceInBox = Optional.empty();
    
    public Box(final Integer x,final Integer y,final Piece currentPiece) {
        super(x, y);
        this.pieceInBox = Optional.ofNullable(currentPiece);
    }

    /*
     * ritorna true se il box è vuoto da un pezzo altrimenti false
     */
    public boolean isEmpty() {
        return !this.pieceInBox.isPresent();
    }

    /*
     * imposta il pezzo passato nel box
     * 
     */
    public void setPiece(final Piece currentPiece) {
        this.pieceInBox = Optional.ofNullable(currentPiece);
    }

    public Pair<Integer, Integer> getPair() {
        return new Pair<>(this.getX(), this.getY());
    }
    
    /*
     * ritorna il pezzo che occupa il box
     * 
     */
    public Piece getPiece() {
        return this.pieceInBox.get();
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
