
package boardgames.model;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

/**
 * This interface set the contract for every board games.
 *
 */
public interface Game {

    /**
     * @return initialised board of selected game.
     */
    Board getBoard();

    /**
     * @return true if it's the turn of white player
     */
    Colour getGameTurn();
    
    void move(final Colour player, final Piece pieceToMove, final Box newPosition);
    
    /*
     * 
     */
    void setGameTurn(Colour turn);
        
    public Player getPlayer(final Colour colourOfPlayer);
    
    public void promotion(final Colour player, final Piece toUpgrade, final Piece upgraded);

    public String getWinner();


}

