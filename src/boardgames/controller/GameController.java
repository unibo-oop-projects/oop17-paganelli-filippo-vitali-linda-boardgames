package boardgames.controller;

import boardgames.utility.BoardGame;
import boardgames.model.board.Box;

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

    /**
     * method that return to BoardView the new move.
     * 
     * @return box that contains the coordinates
     */
    Box getMove();

    void getStatistics();
}
