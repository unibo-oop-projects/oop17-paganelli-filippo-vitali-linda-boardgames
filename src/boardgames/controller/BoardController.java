
package boardgames.controller;

import boardgames.model.CheckersGame;
import boardgames.model.ChessGame;
import boardgames.model.Player;
import boardgames.model.board.Board;
import boardgames.model.piece.Piece;
import boardgames.utility.BoardGame;
import boardgames.utility.Colour;

/**
 * controlla la board e comunica con la BoardViewImpl. gli viene
 * passato dal gamecontroller che tipo di gioco sta giocando. dopo che 
 * la board ha inizializzato il gioco, lo controlla (sapendo che gioco è).
 *
 */
public interface BoardController {
    
    /*
     * 
     */
    public Board getBoard(
            );

    /*
     * 
     */
    public void setBoard(Board b);


}

