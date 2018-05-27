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
    private final Board cb;


    /**
     * Constructor of the class.
     *
     */
    public CheckersGame() {
        this.cb = new CheckersBoard();
        cb.reset();
        this.whitePlayer = new PlayerImpl(Colour.White, cb);
        this.blackPlayer = new PlayerImpl(Colour.Black, cb);
        this.gameController = new GameControllerImpl();
    }


    @Override
    public Board getBoard() {
        // TODO Auto-generated method stub
        return null;
    }


    @Override
    public Colour getGameTurn() {
        // TODO Auto-generated method stub
        return null;
    }


    @Override
    public void setGameTurn(Colour turn) {
        // TODO Auto-generated method stub
        
    }


    @Override
    public Player getPlayer(Colour colourOfPlayer) {
        // TODO Auto-generated method stub
        return null;
    }

    /*
     * esegue la promozione del pezzo passato, che dovrà essere un pedone, schacchi
     * : tramite view viene indicato il nuovo pezzo che prenderà il suo posto fra
     * regina, torre, alfiere, cavallo >> viene visualizzato menù nella view con le opzioni (checkbox)
     * dama: il pedone diventa automaticamente un damone
     */
    @Override
    public void promotion(Colour player, Piece toUpgrade, Piece upgraded) {
        // TODO Auto-generated method stub
        
    }


    @Override
    public String getWinner() {
        // TODO Auto-generated method stub
        return null;
    }

}
