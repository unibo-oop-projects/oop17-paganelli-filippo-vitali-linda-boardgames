package boardgames.model.piece;

import java.util.*;

import boardgames.model.board.Box;
import boardgames.utility.*;

public abstract class PieceImpl implements Piece {

    private final static int BOARD_SIZE = 7;
    private Box position = null;
    private String name = null;
    private Colour colour = null;

    /*
     * ritorna il box su cui si trova il pezzo, se null significa che è morto
     */
    public Box getBox() {
        return this.position;
    }

    /*
     * imposta il box su cui si trova il pezzo
     * 
     */
    public void setBox(Box current) {
        this.position = current;
    }

    /*
     * ritorna il colore del pezzo e quindi se è del giocatore 1 o del giocatore 2
     */
    public Colour getColour() {
        return colour;
    }

    /*
     * 
     */
    public void setColour(Colour c) {
        this.colour = c;
    }

    /*
     * 
     */
    public void setName(String name) {
        this.name = name;
    }

    /*
     * 
     */
    public String getName() {
        return this.name;
    }

    public List<Box> checkMoves(List<Box> moves) {
        for (int i = 0; i < moves.size(); i++) {
          
            if ((moves.get(i).getX() > BOARD_SIZE) || (moves.get(i).getX() < 0)) {
                moves.remove(i);
            }
            if ((moves.get(i).getY() >= BOARD_SIZE) || (moves.get(i).getY() < 0)) {
                moves.remove(i);
            }

        }

        return moves;
    }

    /*
     * 
     */
    public abstract List<Box> possibleMoves();

}
