package boardgames.model.piece;

import java.util.*;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.*;

public abstract class Piece{

    protected final static int BOARD_SIZE = 7;
    private Box position;
    private String name;
    private Colour colour;
    private Optional<Box> pos = Optional.ofNullable(position);
    private Optional<Colour> col = Optional.ofNullable(colour);
    private Optional<String> pieceName = Optional.ofNullable(name);
    
    /*
     * ritorna il box su cui si trova il pezzo, se null significa che è morto
     */
    public Box getBox() {
        return this.pos.get();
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
        return this.col.get();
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
        return this.pieceName.get();
    }

    public void checkRangeMoves(List<Box> moves) {
  
        for(int i=0;i<moves.size();i++) {
            if((moves.get(i).getX() < 0) || (moves.get(i).getX() > BOARD_SIZE) 
                    || (moves.get(i).getY() < 0) || (moves.get(i).getY() > BOARD_SIZE)) {
                moves.remove(i);
                i--;
            }
        };
    }

    public void checkBoxMoves(Piece p,List<Box> moves, Board b){
        
        for(int i = 0; i < moves.size(); i++) {
            Box a = b.getBox(moves.get(i).getX(), moves.get(i).getY());
            
           if(!a.isEmpty()) {
               if(p.getColour() == a.getPiece().getColour()) {
                   moves.remove(i);
                   i--;
               }
           }
        }
    }
    /*
     * 
     */
    public abstract List<Box> possibleMoves(Board b);

}
