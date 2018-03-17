package boardgames.controller;

import boardgames.model.CheckersGame;
import boardgames.model.ChessGame;
import boardgames.model.Game;
import boardgames.model.board.Box;
import boardgames.utility.BoardGames;

public class GameControllerImpl implements GameController {

    private BoardGames game;
    private boolean isTimed;
    private Game model;
    
    @Override
    public void startGame() {
        if(this.game.equals(BoardGames.CHESS)){
        this.model = new ChessGame(/*this.isTimed*/);
        }else {
            this.model = new CheckersGame(this.isTimed);
        }
    }

    @Override
    public void getStatistics() {
        // TODO Auto-generated method stub

    }

    @Override
    public void setGame(final BoardGames game, final boolean isTimed) {
        this.game = game;
        this.isTimed = isTimed;
    }

    @Override
    public Box getMove() {
        return this.model.getMove();
    }

}
