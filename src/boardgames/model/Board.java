package boardgames.model;

import java.util.List;

public interface Board {
	
	/*	inizializza la schacchiera
	 * 
	 */
	public void reset();
	
	/*	imposta il pezzo sul box avente le coordinate
	 * 	passate
	 */
	public void setBox(Integer x, String y, Piece p);
	
	/*	ritorna il box avente le coordinate passate
	 * 
	 */
	public Box getBox(Integer x, String y);
	
	/*	ritorna il pezzo contenuto sul box avente
	 * 	le coordinate passate
	 */
	public Piece getPiece(Integer x, String y);
	
	/*	ritorna tutti i box della schacchiera
	 * 
	 */
	public List<List<Box>> getAllBoxes();
	
	/*	ritorna le possibile mosse che il pezzo può
	 * 	compiere sulla schacchiera
	 */
	public List<Box> getPossibleMoves(Piece p);
	
}
