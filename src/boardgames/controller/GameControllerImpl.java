package boardgames.controller; 


import boardgames.model.CheckersGame;
import boardgames.model.ChessGame;
import boardgames.model.Game;
import boardgames.model.board.Box;
import boardgames.utility.BoardGame;

/**
 * This class implement the controller responsible of the game that will be
 * launched.
 *
 */
public class GameControllerImpl implements GameController {

    private BoardGame game;
    private boolean isTimed;
    private Game model;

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

}

