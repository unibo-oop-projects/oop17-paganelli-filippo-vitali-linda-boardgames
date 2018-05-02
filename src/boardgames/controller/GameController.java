
package boardgames.controller;

import boardgames.utility.BoardGame;
import boardgames.utility.Colour;
import boardgames.model.Player;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;

/**
 * This interface model the controller responsible of the game that will be
 * launched.
 *
 */
public interface GameController {

    /**
     * Method that initialises which game will be played.
     * 
     * @param game 
     * @param isTimed 
     */
    void selectGame(BoardGame game, boolean isTimed);

    /**
     * method that actually start which game has been selected.
     */
    void startGame();
    
    
    Board getGameBoard();
    
    

    /**
     * method that return to BoardView the new move.
     * 
     * @return box that contains the coordinates
     */
    Box getMove();

    void getStatistics();
    
    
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
    
    public void setPlayer(Player p);
    /*
     * esegue la promozione del pezzo passato, che dovrà essere un pedone, schacchi
     * : tramite view viene indicato il nuovo pezzo che prenderà il suo posto fra
     * regina, torre, alfiere, cavallo >> viene visualizzato menù nella view con le opzioni (checkbox)
     * dama: il pedone diventa automaticamente un damone
     */
    public void promotion(Piece p);
}

