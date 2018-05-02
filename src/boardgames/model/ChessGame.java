package boardgames.model;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.Piece;

public class ChessGame implements Game {

    private final Board cb;
    
    public ChessGame() {
        this.cb = new ChessBoard();
        this.cb.reset();
    }
    
    @Override
    public Board getBoard() {
        return this.cb;
     
    }

    @Override
    public Box getMove() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean isWhiteTurn() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public Piece promotion() {
        // TODO Auto-generated method stub
        return null;
    }


    

}

