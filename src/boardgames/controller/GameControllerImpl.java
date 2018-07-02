package boardgames.controller;

import java.util.Collections;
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
    private GameView view ;
    private Piece piece;
    private Colour turn = Colour.White;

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
    public List<Box> prepareMove(final Piece p) {
        if (p.getColour() == turn) {
            piece=p;
        return p.possibleMoves(model.getBoard());
        } else {
            return Collections.emptyList();
        }
    }
    
    @Override
    public void movePieceTo(Box b, GameView gv) {
        view = gv;
        model.move(turn, piece, b);
        view.drawMoves(piece.getBox(),b);
        if(turn.equals(Colour.Black)) {
            turn = Colour.White;
        }else {
            turn = Colour.Black;
        }
    }
    
    @Override
    public void getStatistics() {
        // TODO Auto-generated method stub

    }

    @Override
    public Colour getTurn() {
        return turn;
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
