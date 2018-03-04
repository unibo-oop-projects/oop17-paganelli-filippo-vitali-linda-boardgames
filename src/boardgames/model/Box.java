package boardgames.model;

import boardgames.utility.*;

public interface Box {

	/*	ritorna true se il box è occupato da un pezzo
	 * 	altrimenti false
	 */
	public boolean isEmpty();
	 
	/*	imposta il pezzo passato nel box
	 * 
	 */
	public void setPiece(Piece p);
	
	/*	ritorna il pezzo che occupa il box
	 * 
	 */
	public Piece getPiece();
	

	/*	Ritorna le coordinate del Box
	 * 
	 */
	public Pair<Integer,String> getPosition();
	
}
