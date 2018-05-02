package boardgames.controller;

import boardgames.model.Player;
import boardgames.model.board.Board;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

/**
 * controlla la board e comunica con la BoardViewImpl. gli viene
 * passato dal gamecontroller che tipo di gioco sta giocando. dopo che 
 * la board ha inizializzato il gioco, lo controlla (sapendo che gioco è).
 *
 */
public interface BoardController {


    /*
     * ritorna il colore del giocatore a cui tocca giocare white sempre giocatore 1,
     * black sempre giocatore 2
     */
    public Colour getTurn();

    /*
     * imposta il turno del giocatore tramite il colore, sapendo che white sempre
     * giocatore 1 e black sempre giocatore 2
     */
    public void setTurn(Colour turn);

    /*
     * ritorna il giocatore indicato tramite il colore
     * 
     */
    public Player getPlayer(Colour p);

    /*
     * 
     */
    public void setPlayer(Player p);

    /*
     * 
     */
    public Board getBoard();

    /*
     * 
     */
    public void setBoard(Board b);

    /*
     * esegue la promozione del pezzo passato, che dovrà essere un pedone, schacchi
     * : tramite view viene indicato il nuovo pezzo che prenderà il suo posto fra
     * regina, torre, alfiere, cavallo >> viene visualizzato menù nella view con le opzioni (checkbox)
     * dama: il pedone diventa automaticamente un damone
     */
    public void promotion(Piece p);

}
