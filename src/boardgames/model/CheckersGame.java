package boardgames.model;

import boardgames.controller.GameController;
import boardgames.controller.GameControllerImpl;
import boardgames.model.board.Board;
//import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.model.board.CheckersBoard;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

/**
 * Class that manages Checkers game.
 *
 */
public class CheckersGame implements Game {
    private boolean timed;
//    private BoardImpl board;
    private Player whitePlayer;
    private Player blackPlayer;
    private GameController gameController;
    private boolean turn = true; // true se è il turno del white player

    /**
     * Constructor of the class that set game with or without time.
     * 
     * @param isTimed 
     */
    public CheckersGame(final boolean isTimed) {
        this.timed = isTimed;
//        this.board = new CheckersBoard();
        this.whitePlayer = new PlayerImpl(Colour.White);
        this.blackPlayer = new PlayerImpl(Colour.Black);
        this.gameController = new GameControllerImpl();
    }

    @Override
    public Board setBoard() {
        this.whitePlayer.getAllPieces();
        this.blackPlayer.getAllPieces();
//        this.board.reset();
//        return this.board;
        return null;
    }

    @Override
    public Box getMove() {
        if (turn) {
            System.out.println("E' il turno del player 1");
            turn = false;
        } else {
            System.out.println("E' il turno del player 2");
            turn = true;
        }
        return null;
    }

    @Override
    public boolean isWhiteTurn() {
        return this.turn;
    }

    @Override
    public Piece promotion() {
        // TODO Auto-generated method stub
        return null;
    }

}
