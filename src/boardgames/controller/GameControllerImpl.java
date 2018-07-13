package boardgames.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import boardgames.model.CheckersGame;
import boardgames.model.ChessGame;
import boardgames.model.Game;
import boardgames.model.Player;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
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
    private Game model;
    private GameView view;
    private Piece startPiece;
    private Board board;
    private Colour turn;
    
    
    private GameControllerImpl() {
        this.turn = Colour.White;
        this.model = null;
        this.board = null;
        this.view = null;
        this.startPiece = null;
        this.gameType = null;
    }
    
    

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
        this.board = model.getBoard();
    }

    @Override
    public Board getGameBoard() {
        return this.board;
    }

    @Override
    public List<Piece> getGamePieces() {
        List<Piece> allPieces = new ArrayList<>();
        allPieces.addAll(this.board.getBlackStartPieces());
        allPieces.addAll(this.board.getWhiteStartPieces());
        return allPieces;

    }

    @Override
    public final void selectGame(final BoardGame game, final boolean isTimed) {
        this.gameType = game;
        this.isTimed = isTimed;
    }

    @Override
    public List<Box> prepareToMove(final Piece p) {
        if (p.getColour() == turn) {
            startPiece = p;
        return p.possibleMoves(this.board);
        } else {
            return Collections.emptyList();
        }
    }

    @Override
    public void movePieceTo(final Box b, final GameView gv) {
        view = gv;
        model.move(turn, startPiece, b); //mi deve tornare true o false se mi posso 
                                         //muovere o meno e bisogna metterlo sia per dama che per scacchi uguale
        view.drawMoves(startPiece.getBox(), b);
        if (turn.equals(Colour.Black)) {
            turn = Colour.White;
        } else {
            turn = Colour.Black;
        }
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
