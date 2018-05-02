package boardgames.model;

import java.util.List;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public interface Player {

    /*
     * ritorna la lista dei pezzi del giocatore
     * 
     */
    public List<Piece> getAllPieces();

    /*
     * rimuove il pezzo indicato dai pezzi del giocatore
     * 
     */
    public void removePiece(Piece p);

    /*
     * tramite view viene impostato il pezzo selezionato che si vuole muovere
     */
    public void setPiece(Piece current);

    /*
     * tramite view viene passato un altro box: - se = null, mi sposto - se occupata
     * da pezzo avversario mangio ( se posso ) - se occupata da mio pezzo non faccio
     * niente
     * 
     * notifico ogni modifica alla view che modifica la gui spostando i pezzi
     * mangiati nel cimitero
     */
    public Box move(Piece current);
    
    public void addPiece(Piece p);
    
    public Colour getColour();

}
