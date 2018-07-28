
package boardgames.controller;

import boardgames.utility.BoardGame;
import boardgames.utility.Colour;
import boardgames.view.game.GameViewImpl;

import java.util.List;
import java.util.Optional;

import boardgames.model.CheckTimedWinner;
import boardgames.model.Player;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.model.piece.PieceImpl;
import boardgames.model.piece.PieceType;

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
    void setGameConfiguration(BoardGame game, boolean isTimed);
    
    /**
     * @return
     */
    public List<PieceImpl> getGamePieces();
    
    /**
     * @param b
     */
    void movePieceTo(Box b);

    /**
     * @return
     */
    BoardImpl getGameBoard();
    
    /**
     * @param upgraded
     */
    void doPiecePromotion(String upgraded);
    
    /**
     * @param p
     */
    void setPieceToMove(Optional<PieceImpl> p);

    /**
     * @param p
     */
    void setPieceToEat(Optional<PieceImpl> p);
   
    /**
     * @return
     */
    Optional<PieceImpl> getPieceToMove();
    
    /**
     * @return
     */
    Optional<PieceImpl> getEatedPiece();
    
    /**
     * @return
     */
    boolean isRightTurn();
    
  

    /**Method that sets the start point and the arrival point before moves the piece.
     * @param p 
     * @return list of possible moves of a piece, which the player needs to decide the move
     */
  
    List<Box> getPossibleMoves(Optional<PieceImpl> p);

    /*
     * ritorna il colore del giocatore a cui tocca giocare white sempre giocatore 1,
     * black sempre giocatore 2
     */

    /**
     * @return
     */
    Colour getTurn();

    Colour getOppositePlayerColour();
    
    Optional<Colour> getTimedWinner();


    /*
     * imposta il turno del giocatore tramite il colore, sapendo che white sempre
     * giocatore 1 e black sempre giocatore 2
     */
    /**
     * 
     */
    public void changeTurn();


}

