package boardgames.model;

import boardgames.controller.GameController;
import boardgames.controller.GameControllerImpl;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.board.CheckersBoard;

/**
 * Class that manages Checkers game.
 *
 */
public class CheckersGame implements Game  {
    private boolean timed;
    private Board board;
    private Player player1;
    private Player player2;
    private GameController gameController;
    private boolean turn1 = true; //true se è il turno del player 1

    /** Constructor of the class.
     * @param isTimed
     */
    public CheckersGame(final boolean isTimed) {
        this.timed = isTimed;
        this.board = new CheckersBoard();
        this.gameController = new GameControllerImpl();
    }

    @Override
    public Board setBoard() {
        this.board.reset();
        return this.board;
    }

    @Override
    public Box getMove() {
        if(turn1) {
            System.out.println("E' il turno del player 1");
            turn1 = false;
        }else {
            System.out.println("E' il turno del player 2");
            turn1 = true;
        }
        return null;
    }

    @Override
    public boolean getTurn() {
        return this.turn1;
    }


}
