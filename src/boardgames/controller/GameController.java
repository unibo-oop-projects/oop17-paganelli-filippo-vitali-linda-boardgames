package boardgames.controller;

import boardgames.utility.*;
import boardgames.model.*;

/**
 * decide se usare model scacchi (Chessboard) o model dama (Checkersboard) 
 * in base al bottone del primo menù che viene cliccato. passa questo dato
 * alla board che dopo lancia l'inizializzazione. 
 * la board dopo parla solo con il boardcontroller (che gestisce il gioco).
 *
 */
public interface GameController {

    /*
     * imposta il tipo di gioco -> getText dal pulsante della schermata principale +
     * stato del checkbox che indica se si gioca a tempo
     */
    public boolean setGame(boolean timeGame);
    
    /*
     * statistiche??
     */
    public void getStatistics();
}
