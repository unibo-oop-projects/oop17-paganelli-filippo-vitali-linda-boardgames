package boardgames.model;

import java.util.List;

import boardgames.utility.*;

public abstract class PieceImpl implements Piece{

	private Box position;
	private String name;
	private Colour colour;
	private List<Box> moves;
	
	public Box getBox() {
		
		return null;
	}
	
	/*	imposta il box su cui si trova il pezzo
	 * 
	 */
	public void setBox(Box current) {
		
		
	}
	
	/*	ritorna il colore del pezzo
	 * 	e quindi se è del giocatore 1 o del giocatore 2
	 */
	public Colour getColour() {
		
		return null;
	}
	
	/*	ritorna la lista delle possibili mosse che il pezzo può fare
	 * 
	 */
	public abstract List<Box> getMoves();

	/*	ritorna il nome del pezzo
	 * 
	 */
	public String toString() {
		
		return null;
	}
	
	protected abstract void calcMoves();
}
