package boardgames.controller;

import java.util.List;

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
import boardgames.view.GameView;

/**
 * This class implement the controller responsible of the game that will be
 * launched.
 *
 */
public class GameControllerImpl implements GameController {

    private static final GameControllerImpl SINGLETON = new GameControllerImpl();
    private BoardGame gameType;
    private boolean isTimed;
    private boolean ca;
    private Game model;
    private GameView view;

    public static GameControllerImpl getGameControllerImpl() {
        return SINGLETON;
    } 

    @Override
    public final void startGame() {
        if (this.gameType.equals(BoardGame.CHESS)) {
            this.model = new ChessGame(false);
        } else {
            this.model = new CheckersGame();
        }
    }

    @Override
    public Board getGameBoard() {
        return this.model.getBoard();
    }

    @Override
    public final void selectGame(final BoardGame game, final boolean isTimed) {
        this.gameType = game;
        this.isTimed = isTimed;
    }

    @Override
    public List<Box> prepareMove(Piece p) {
       
     return p.possibleMoves(model.getBoard());
//     System.out.println(p.getName() + p.getColour() + p.getBox().getPair());
    }
    
    @Override
    public void getStatistics() {
        // TODO Auto-generated method stub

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
    public void setPlayer(Player p) {
        // TODO Auto-generated method stub
        
    }

  

}
