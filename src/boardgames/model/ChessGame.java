package boardgames.model;

import boardgames.model.board.Board;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public class ChessGame implements Game {

    private final Board cb;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private final Colour gameTurn;
    
    public ChessGame() {
        this.cb = new ChessBoard();
        this.cb.reset();
        this.whitePlayer = new PlayerImpl(Colour.White, cb);
        this.whitePlayer.setPiece(this.cb.getWhiteStartPieces());
        this.blackPlayer = new PlayerImpl(Colour.Black, cb);
        this.blackPlayer.setPiece(this.cb.getBlackStartPieces());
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


    

}

