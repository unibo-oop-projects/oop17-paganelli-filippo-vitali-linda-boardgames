package boardgames.test;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;

import org.junit.Before;
import org.junit.Test;

import boardgames.model.CheckersGame;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.CheckersBoard;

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
        assertTrue("No moves", game.getBoard().getWhitePieces().get(0).possibleMoves(b).isEmpty());
        assertTrue("No moves", game.getBoard().getWhitePieces().get(2).possibleMoves(b).isEmpty());
        assertTrue("No moves", game.getBoard().getWhitePieces().get(4).possibleMoves(b).isEmpty());
        assertTrue("No moves", game.getBoard().getWhitePieces().get(6).possibleMoves(b).isEmpty());
        assertTrue("No moves", game.getBoard().getWhitePieces().get(8).possibleMoves(b).isEmpty());
        assertTrue("No moves", game.getBoard().getWhitePieces().get(9).possibleMoves(b).isEmpty());
        assertTrue("No moves", game.getBoard().getWhitePieces().get(10).possibleMoves(b).isEmpty());
        assertTrue("No moves", game.getBoard().getWhitePieces().get(11).possibleMoves(b).isEmpty());
        System.out.println("QUUUAAAAAAAAAAAAAAAAAAAAAAAAA" + game.getBoard().getWhitePieces().get(1).possibleMoves(b));
        assertEquals(game.getBoard().getWhitePieces().get(1).possibleMoves(b).size(), 2, "Assert Pawn have 2 moves");
    }

}
