package boardgames.controller;

import boardgames.utility.*;
import boardgames.model.*;
import boardgames.model.board.Box;

/**
 * decide se usare model scacchi (Chessboard) o model dama (Checkersboard) in
 * base al bottone del primo menù che viene cliccato. passa questo dato alla
 * board che dopo lancia l'inizializzazione. la board dopo parla solo con il
 * boardcontroller (che gestisce il gioco).
 *
 */
public interface GameController {

    void setGame(BoardGames game, boolean isTimed);

    /*
     * imposta il tipo di gioco -> getText dal pulsante della schermata principale +
     * stato del checkbox che indica se si gioca a tempo
     */
    void startGame();

    /**method that return to BoardView the new move.
     * @return box that contains the move
     */
    Box getMove();

    /*
     * statistiche??
     */
    void getStatistics();
}
