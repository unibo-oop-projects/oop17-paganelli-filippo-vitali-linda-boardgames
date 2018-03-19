package boardgames.model.board;

import java.util.List;

/**
 * inizializza il gioco in base a quello che gli viene detto da gamecontroller.
 *
 */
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
    
    public boolean checkBox(int x, int y);
}
