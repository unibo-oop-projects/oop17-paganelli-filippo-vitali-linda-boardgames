package boardgames.model.piece;

import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class TestPiecesMoves {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        PieceImpl b = new Knight(new Box(2,4,null), Colour.Black);
        
        b.possibleMoves().forEach(a -> System.out.println(a));
        System.out.println(b.possibleMoves().size());
    }

}
