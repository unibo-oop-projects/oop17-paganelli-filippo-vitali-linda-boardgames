package boardgames.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
        assertEquals(game.getBoard().getBlackPieces().size(), 12, "Assert size is 12");
        assertEquals(game.getBoard().getWhitePieces().size(), 12, "Assert size is 12");
    }

    /**
     * 
     */
    @Test
    public void checkersPiecesMovementTest() {
        
    }

}
