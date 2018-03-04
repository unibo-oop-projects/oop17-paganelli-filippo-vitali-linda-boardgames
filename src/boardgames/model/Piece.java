package boardgames.model;

import java.util.List;
import boardgames.utility.*;

public interface Piece {

	/*	ritorna il box su cui si trova il pezzo,
	 * 	se null significa che è morto
	 */
	public Box getBox();
	
	/*	imposta il box su cui si trova il pezzo
	 * 
	 */
	public void setBox(Box current);
	
	/*	ritorna il colore del pezzo
	 * 	e quindi se è del giocatore 1 o del giocatore 2
	 */
	public Colour getColour();
	
	/*	ritorna la lista delle possibili mosse che il pezzo può fare
	 * 
	 */
	public List<Box> getMoves();

	/*	ritorna il nome del pezzo
	 * 
	 */
	public String toString();
}
