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
       
//        for (int i = 0; i < 8; i++) {
//        b.getAllBoxes().get(i).get(1).getPiece().possibleMoves(b).forEach(a -> System.out.println(a.toString()));
//        System.out.println(b.getAllBoxes().get(i).get(1).getPiece().toString());
//        System.out.println(b.getAllBoxes().get(i).get(1).getPiece().possibleMoves(b).size());
//       /* b.whiteStartPieces().forEach(a -> System.out.println(a.getBox().toString()));*/
//        }
        
        for (Piece p : b.getWhiteStartPieces()) {
            System.out.println(p.getBox().getX()+" "+p.getBox().getY());
        }

    }
}
