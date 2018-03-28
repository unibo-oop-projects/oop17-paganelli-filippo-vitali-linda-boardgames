package boardgames.model.piece;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.utility.Colour;

public class TestPiecesMoves {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
       

        Board b = new ChessBoard();
        b.reset();
        
        b.getAllBoxes().get(3).get(3).getPiece().possibleMoves(b).forEach(a -> System.out.println(a.toString()));
        System.out.println(b.getAllBoxes().get(4).get(0).getPiece().toString());
       /* b.whiteStartPieces().forEach(a -> System.out.println(a.getBox().toString()));*/
    }

}
