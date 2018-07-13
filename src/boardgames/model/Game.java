
package boardgames.model;

import java.util.List;
import java.util.Optional;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;


public abstract class Game {

    protected Board board;
    protected Player whitePlayer;
    protected Player blackPlayer;
    protected List<String> whiteGraveyard;
    protected List<String> blackGraveyard;
    protected boolean timed;
    protected boolean eated;
    
    /**
     * @return initialised board of selected game.
     */
    public Board getBoard() {
        return this.board;
    }

    public abstract boolean move(final Colour player, final Piece pieceToMove, final Box newPosition);
 
    public abstract void eat(final Piece hungry,Piece pieceEaten);
    
    public Player getPlayer(final Colour colourOfPlayer) {
        if(colourOfPlayer == Colour.Black) {
            return this.blackPlayer;
        } else {
            return this.whitePlayer;
        }
    }
    
    public void promotion(final Colour player, final Piece toUpgrade, final Piece upgraded) {
        this.getPlayer(player).promotion(toUpgrade, upgraded);
    }

    // ritorna true se il giocatore passato ha vinto, altrimenti false
    public abstract boolean isWinner(Colour player);
    
    public boolean isEated() {
        return this.eated;
    }
}

