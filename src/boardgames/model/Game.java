package boardgames.model;

import boardgames.model.board.Board;
import boardgames.model.board.Box;

/**
 * gestisce il gioco tra dama e scacchi.
 *
 */
public interface Game {

    
    //metodi?
    Board setBoard();    
    
    Box getMove();
    
    boolean getTurn();
}
