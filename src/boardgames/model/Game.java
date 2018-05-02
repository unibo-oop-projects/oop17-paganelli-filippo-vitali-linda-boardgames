package boardgames.model;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;

/**
 * This interface set the contract for every board games.
 *
 */
public interface Game {

    /**
     * @return initialised board of selected game.
     */
    Board setBoard();

    /**
     * @return position of players'move
     */
    Box getMove();

    /**
     * @return true if it's the turn of white player
     */
    boolean isWhiteTurn();
    
    Piece promotion();
}
