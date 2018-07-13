package boardgames.model;

import java.util.LinkedList;
import java.util.List;

import boardgames.controller.GameController;
import boardgames.controller.GameControllerImpl;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.board.CheckersBoard;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

/**
 * Class that manages Checkers game.
 *
 */
public class CheckersGame extends Game {
    private boolean timed;
//    private BoardImpl board;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private Colour turn; // true se è il turno del white player
    private final Board cb;
    private String playerwinner;
    private final List<String> wgraveyard;
    private final List<String> bgraveyard;
    /**
     * Constructor of the class.
     *
     */
    public CheckersGame() {
        this.cb = new CheckersBoard();
        this.timed = timed;
        cb.reset();
        this.whitePlayer = new PlayerImpl(Colour.White, cb);
        this.blackPlayer = new PlayerImpl(Colour.Black, cb);
        this.turn = Colour.White;
        this.wgraveyard = new LinkedList<>();
        this.bgraveyard = new LinkedList<>();
    }


    public Board getBoard() {
        return this.cb;
    }

    public Colour getGameTurn() {
        return this.turn;
    }


    public void setGameTurn(final Colour turn) {
        if(this.turn != turn) {
            this.turn = turn;
        }
    }

    public Player getPlayer(final Colour colourOfPlayer) {
            if(colourOfPlayer == Colour.Black) {
                return this.blackPlayer;
            } else {
                return this.whitePlayer;
            }
    }

    /*
     * esegue la promozione del pezzo passato, che dovrà essere un pedone, schacchi
     * : tramite view viene indicato il nuovo pezzo che prenderà il suo posto fra
     * regina, torre, alfiere, cavallo >> viene visualizzato menù nella view con le opzioni (checkbox)
     * dama: il pedone diventa automaticamente un damone
     */
    @Override
    public void promotion(final Colour player,final Piece toUpgrade,final Piece upgraded) {
        // TODO Auto-generated method stub
        
    }

    public String getWinner() {
        return this.playerwinner;
    }


    @Override
    public boolean move(Colour player, Piece pieceToMove, Box newPosition) {
        // TODO Auto-generated method stub
        return true;
    }


    @Override
    public void eat(Piece hungry, Piece pieceEaten) {
        // TODO Auto-generated method stub
        
    }


    @Override
    public boolean isWinner(Colour player) {
        // TODO Auto-generated method stub
        return false;
    }


   
}
