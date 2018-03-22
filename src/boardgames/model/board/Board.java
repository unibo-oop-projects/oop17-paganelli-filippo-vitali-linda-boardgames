package boardgames.model.board;

import java.util.List;

import boardgames.model.piece.Piece;

/**
 * inizializza il gioco in base a quello che gli viene detto da gamecontroller.
 *
 */
public interface Board {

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
    
    public List<Piece> whiteStartPieces();
    
    public void addWhiteStartPiece(Piece p);
    
    public List<Piece> blackStartPieces();
    
    public void addBlackStartPiece(Piece p);
    
    public boolean checkBox(int x, int y);
}
