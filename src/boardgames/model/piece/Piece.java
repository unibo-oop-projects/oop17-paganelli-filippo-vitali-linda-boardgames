package boardgames.model.piece;

import java.util.List;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.*;

public interface Piece {

    /*
     * ritorna il box su cui si trova il pezzo, se null significa che è morto
     */
    public Box getBox();

    /*
     * imposta il box su cui si trova il pezzo
     * 
     */
    public void setBox(Box current);

    /*
     * ritorna il colore del pezzo e quindi se è del giocatore 1 o del giocatore 2
     */
    public Colour getColour();

    /*
     * 
     */
    public void setColour(Colour c);

    /*
     * 
     */
    public void setName(String name);

    /*
     * ritorna il nome del pezzo
     * 
     */
    public String getName();

    /*
     * 
     */
    public void checkRangeMoves(List<Box> moves);
    
    /*
     * 
     */
    public void checkBoxMoves(List<Box> moves, Board b);
    
    /*
     * 
     */
  //  public void checkPieceBoxMoves(List<Box> moves, Piece p);

}
