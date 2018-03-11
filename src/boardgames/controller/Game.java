package boardgames.controller;

import boardgames.utility.*;
import boardgames.model.*;

public interface Game {

    /*
     * imposta il tipo di gioco -> getText dal pulsante della schermata principale +
     * stato del checkbox che indica se si gioca a tempo
     */
    public boolean setGame(boolean timeGame);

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
     * regina, torre, alfiere, cavallo dama: il pedone diventa automaticamente una
     * dama
     */
    public void promotion(Piece p);

}
