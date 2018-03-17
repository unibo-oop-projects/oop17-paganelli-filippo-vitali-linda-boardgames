package boardgames.controller;

import boardgames.utility.BoardGames;

public class GameControllerImpl implements GameController {

    private BoardGames game;
    private boolean isTimed;
    

    public GameControllerImpl(BoardGames game, boolean isTimed) {
        this.game = game;
        this.isTimed = isTimed;
    }

    @Override
    public boolean setGame(boolean timeGame) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void getStatistics() {
        // TODO Auto-generated method stub

    }

}
