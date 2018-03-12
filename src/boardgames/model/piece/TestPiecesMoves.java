package boardgames.model.piece;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.utility.Colour;

public class TestPiecesMoves {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Board t = new ChessBoard();
        PieceImpl b = new Knight(new Box(2,4,null), Colour.Black);
        
        b.possibleMoves(t).forEach(a -> System.out.println(a));
        System.out.println(b.possibleMoves(t).size());
    }

}
