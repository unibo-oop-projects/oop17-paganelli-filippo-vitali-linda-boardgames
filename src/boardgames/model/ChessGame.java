package boardgames.model;

import java.util.LinkedList;
import boardgames.model.board.ChessBoard;
import boardgames.utility.Colour;

public class ChessGame extends Game {

    private final static int WHITE_KING_X = 4;
    private final static int WHITE_KING_Y = 0; 
    private final static int BLACK_KING_X = 4;
    private final static int BLACK_KING_Y = 7;  
    private final CheckMateImpl kingW;
    private final CheckMateImpl kingB; 

    public ChessGame(final boolean isTimed) {
        this.board = new ChessBoard();
        this.observers = new LinkedList<>();
        this.timed = isTimed;
        this.board.reset();
        this.whiteGraveyard = new LinkedList<>();
        this.blackGraveyard = new LinkedList<>();
        this.whitePlayer = new PlayerImpl(Colour.White, board);
        this.blackPlayer = new PlayerImpl(Colour.Black, board);
        this.kingW = new CheckMateImpl(this, this.board.getBox(WHITE_KING_X, WHITE_KING_Y).getPiece().get(), this.whitePlayer);
        this.kingB = new CheckMateImpl(this, this.board.getBox(BLACK_KING_X, BLACK_KING_Y).getPiece().get(), this.blackPlayer);
    }

    @Override
    public boolean isWinner(final Colour player) {
        if (player == Colour.White) {
            return this.kingB.isCheckMate();
        } else {
            return this.kingW.isCheckMate();
        }
    }
}

