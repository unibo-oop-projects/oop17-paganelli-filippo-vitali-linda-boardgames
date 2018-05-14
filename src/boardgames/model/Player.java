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
    public List<Piece> getPlayerPieces();

    /*
     * rimuove il pezzo indicato dai pezzi del giocatore
     * 
     */
    public void removePiece(Piece p);

    /*
     * imposta la lista iniziale dei pezzi del giocatore
     * whiteStartPieces o blackStartPieces
     */
    public void setPiece(List<Piece> playerPieces);

    public void addPiece(Piece p);
    
    public Colour getColour();

    void promotion(Piece pieceToUpgrade, Piece pieceUpgraded);
}
