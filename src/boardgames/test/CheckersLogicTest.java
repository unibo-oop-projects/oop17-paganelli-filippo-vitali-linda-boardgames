package boardgames.test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;

import org.junit.Before;
import org.junit.Test;

import boardgames.model.CheckersGame;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.CheckersBoard;
import boardgames.utility.Colour;
import boardgames.utility.PairImpl;

/**
 * Test class for Checkers methods.
 *
 */
public class CheckersLogicTest {
    private CheckersGame game;
    private BoardImpl b;

    /**
     * Initialize Checkers game.
     */
    @Before
    public void setGame() {
        game = new CheckersGame();
        b = new BoardImpl();
        b.setBoardType(new CheckersBoard());
        b.reset();
    }

    /**
     * Black and white player at the beginning have 12 pieces each.
     */
    @Test
    public void initialSize() {
     // CHECKSTYLE: MagicNumber OFF
        assertEquals(game.getBoard().getBlackPieces().size(), 12, "Assert size is 12");
        assertEquals(game.getBoard().getWhitePieces().size(), 12, "Assert size is 12");
    }

    /**
     * Testing pieces initial possible moves.
     */
    @Test
    public void chessPiecesInitialPossibleMovesTest() {
        System.out.println("AAAAA 0 " + game.getBoard().getWhitePieces().get(0));
        assertTrue("Pawn 0 no moves", game.getBoard().getWhitePieces().get(0).possibleMoves(b).isEmpty());
        System.out.println("AAAAA 2" + game.getBoard().getWhitePieces().get(2));
        assertTrue("Pawn 2 no moves", game.getBoard().getWhitePieces().get(2).possibleMoves(b).isEmpty());
        System.out.println("AAAAA 4" + game.getBoard().getWhitePieces().get(4));
        assertTrue("Pawn 4 no moves", game.getBoard().getWhitePieces().get(4).possibleMoves(b).isEmpty());
        System.out.println("AAAAA 6" + game.getBoard().getWhitePieces().get(6));
        assertTrue("Pawn 6 no moves", game.getBoard().getWhitePieces().get(6).possibleMoves(b).isEmpty());
        System.out.println("AAAAA 8" + game.getBoard().getWhitePieces().get(8));
        assertTrue("Pawn 8 no moves", game.getBoard().getWhitePieces().get(8).possibleMoves(b).isEmpty());
        System.out.println("AAAAA 9" + game.getBoard().getWhitePieces().get(9));
        assertTrue("Pawn 9 no moves", game.getBoard().getWhitePieces().get(9).possibleMoves(b).isEmpty());
        System.out.println("AAAAA 10" + game.getBoard().getWhitePieces().get(10));
        assertTrue("Pawn 10 no moves", game.getBoard().getWhitePieces().get(10).possibleMoves(b).isEmpty());
        System.out.println("AAAAA 11" + game.getBoard().getWhitePieces().get(11));
        assertTrue("Pawn 11 no moves", game.getBoard().getWhitePieces().get(11).possibleMoves(b).isEmpty());
        assertEquals(game.getBoard().getWhitePieces().get(1).possibleMoves(b).size(), 2, "Assert Pawn have 2 moves");
        assertEquals(game.getBoard().getWhitePieces().get(3).possibleMoves(b).size(), 2, "Assert Pawn have 2 moves");
        assertEquals(game.getBoard().getWhitePieces().get(5).possibleMoves(b).size(), 2, "Assert Pawn have 2 moves");
        assertEquals(game.getBoard().getWhitePieces().get(7).possibleMoves(b).size(), 1, "Assert Pawn have 1 moves");
    }

    /**
     * Test piece possible moves after movement.
     */
    @Test
    public void chessPiecesAfterMovementPossibleMovesTest() {
        assertTrue("Pawn can move in 6,3", game.move(Colour.White, game.getBoard().getWhitePieces().get(7), b.getBox(6, 3)));
        game.updateMove(game.getBoard().getWhitePieces().get(0), b.getBox(6, 3));
        assertTrue("Pawn now can move in 7,2", game.move(Colour.White, game.getBoard().getWhitePieces().get(11), b.getBox(7, 2)));
        game.updateMove(game.getBoard().getWhitePieces().get(11), b.getBox(7, 2));
        
//        assertEquals(game.getBoard().getWhitePieces().get(0).possibleMoves(b).get(0).getPair(), new PairImpl<>(0, 4), "Pawn can move in 0,4 after move");
//        assertFalse("Queen can't move", game.move(Colour.White, game.getBoard().getWhitePieces().get(9), b.getBox(3, 1)));
//        assertTrue("Pawn can move in 3,3", game.move(Colour.White, game.getBoard().getWhitePieces().get(3), b.getBox(3, 3)));
//        game.updateMove(game.getBoard().getWhitePieces().get(3), b.getBox(3, 3));
//        assertEquals(game.getBoard().getWhitePieces().get(3).possibleMoves(b).get(0).getPair(), new PairImpl<>(3, 4), "Pawn can move in 3,4");
//        assertTrue("Queen can move after Pawn move", game.move(Colour.White, game.getBoard().getWhitePieces().get(9), b.getBox(3, 1)));
//        game.updateMove(game.getBoard().getWhitePieces().get(9), b.getBox(3, 1));

    }
}
