package boardgames.model.piece;

import java.util.*;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.*;

public abstract class PieceImpl implements Piece {

    protected final static int BOARD_SIZE = 8;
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

    public void checkRangeMoves(List<Box> moves) {
        for (int i = 0; i < moves.size(); i++) {
          
            if ((moves.get(i).getX() >= BOARD_SIZE) || (moves.get(i).getX() < 0)) {
                moves.remove(i);
            }
            if ((moves.get(i).getY() >= BOARD_SIZE) || (moves.get(i).getY() < 0)) {
                moves.remove(i);
            }

        }
    }

    public void checkBoxMoves(List<Box> moves, Board b){
        
        for(int i = 0; i < moves.size(); i++) {
            Box a = b.getBox(moves.get(i).getX(), moves.get(i).getY());
            
           if(!a.isEmpty()) {
               if(a.getPiece().getColour() == moves.get(i).getPiece().getColour()) {
                   moves.remove(i);
               }
           }
        }
    }
    
    
//    public void checkPieceBoxMoves(List<Box> moves, Piece p) {
//        
//       for(int i =0; i<moves.size();i++) {
//           if((moves.get(i).getX() == p.getBox().getX()) && (moves.get(i).getY() == p.getBox().getY())){
//               moves.remove(i);
//           }
//       }
//    }
    
    /*
     * 
     */
    public abstract List<Box> possibleMoves(Board b);

}
