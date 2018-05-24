package boardgames.model;

import boardgames.model.board.Board;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public class ChessGame implements Game {

    private final Board cb;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private Colour gameTurn;
    
    public ChessGame() {
        this.cb = new ChessBoard();
        this.cb.reset();
        this.whitePlayer = new PlayerImpl(Colour.White, cb);
        this.blackPlayer = new PlayerImpl(Colour.Black, cb);
        this.gameTurn = Colour.White;
    }
    
    @Override
    public Board getBoard() {
        return this.cb;
    }

    @Override
    public Colour getGameTurn() {
        return this.gameTurn;
    }


    public void setGameTurn(final Colour turn) {
        if(this.gameTurn != turn) {
            this.gameTurn = turn;
        }
    }
    
    public void promotion(final Colour player, final Piece toUpgrade, final Piece upgraded) {
        if(player == Colour.Black) {
            this.blackPlayer.promotion(toUpgrade, upgraded);
        } else {
            this.whitePlayer.promotion(toUpgrade, upgraded);
        }
    }

    
    
    
}

