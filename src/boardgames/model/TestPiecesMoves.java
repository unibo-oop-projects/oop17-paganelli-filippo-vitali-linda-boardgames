package boardgames.model;

import boardgames.utility.Colour;

public class TestPiecesMoves {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Bishop b = new Bishop(new Box(6,4,null), Colour.Black);
        
        b.possibleMoves().forEach(a -> System.out.println(a));
        System.out.println(b.possibleMoves().size());
    }

}
