package boardgames.controller;

import boardgames.model.CheckersGame;
import boardgames.model.ChessGame;
import boardgames.model.Game;
import boardgames.model.Player;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.Piece;
import boardgames.utility.BoardGame;
import boardgames.utility.Colour;

/**
 * This class implement the controller responsible of the game that will be
 * launched.
 *
 */
public class GameControllerImpl implements GameController {

    private static final GameControllerImpl SINGLETON = new GameControllerImpl();
    private BoardGame game;
    private boolean isTimed;
    private boolean ca;
    private Game model = new ChessGame();
  
    
    
    public static GameControllerImpl getGameControllerImpl() {
        return SINGLETON;
    } 

    @Override
    public final void startGame() {
        if (this.game.equals(BoardGame.CHESS)) {
            this.model = new ChessGame(/* this.isTimed */);
           
            
        } else {
            this.model = new CheckersGame(this.isTimed);
        }
    }

    @Override
    public void getStatistics() {
        // TODO Auto-generated method stub

    }

    @Override
    public final void selectGame(final BoardGame game, final boolean isTimed) {
        this.game = game;
        this.isTimed = isTimed;
    }

    @Override
    public final Box getMove() {
        return this.model.getMove();
    }

    @Override
    public Colour getTurn() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void setTurn(Colour turn) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public Player getPlayer(Colour p) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void promotion(Piece p) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void setPlayer(Player p) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public Board getGameBoard() {
        return this.model.getBoard();
    }
    
    
    
    
    
}
