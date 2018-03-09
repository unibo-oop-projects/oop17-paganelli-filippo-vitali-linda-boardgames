package boardgames.model;

import java.util.List;

public interface Board {

    /*
     * inizializza la schacchiera
     * 
     */
    public void reset();

    /*
     * ritorna il box avente le coordinate passate
     * 
     */
    public Box getBox(int x, int y);

    /*
     * ritorna tutti i box della schacchiera
     * 
     */
    public List<List<Box>> getAllBoxes();

    /*
     * ritorna le possibile mosse che il pezzo può compiere sulla schacchiera
     */
    public List<Box> getPossibleMoves(Piece p);

}
