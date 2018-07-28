package boardgames.test;

import org.junit.Test;

import boardgames.controller.GameController;
import boardgames.controller.GameControllerImpl;
import boardgames.model.ChessGame;
import boardgames.model.Game;
import boardgames.model.board.Board;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.BoardType;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.Knight;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.Colour;
import boardgames.utility.PairImpl;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.junit.Assert;


public class ChessLogicTest {

    //testing pieces initial possible moves
    @Test
    public void chessPiecesInitialPossibleMovesTest() {

        final Game game = new ChessGame();
        final BoardImpl b = new BoardImpl();
        b.setBoardType(new ChessBoard());
        b.reset();

        assertEquals(game.getBoard().getBlackPieces().size(), 16);
        assertEquals(game.getBoard().getWhitePieces().size(), 16);

        assertEquals(game.getBoard().getWhitePieces().get(0).getName(), "Pawn");
        assertEquals(game.getBoard().getWhitePieces().get(0).possibleMoves(b).get(0).getPair(), new PairImpl<>(0,3));
        assertEquals(game.getBoard().getWhitePieces().get(0).possibleMoves(b).get(1).getPair(), new PairImpl<>(0,2));

        assertEquals(game.getBoard().getWhitePieces().get(1).getName(), "Pawn");
        assertEquals(game.getBoard().getWhitePieces().get(1).possibleMoves(b).get(0).getPair(), new PairImpl<>(1,3));
        assertEquals(game.getBoard().getWhitePieces().get(1).possibleMoves(b).get(1).getPair(), new PairImpl<>(1,2));

        assertEquals(game.getBoard().getWhitePieces().get(2).getName(), "Pawn");
        assertEquals(game.getBoard().getWhitePieces().get(2).possibleMoves(b).get(0).getPair(), new PairImpl<>(2,3));
        assertEquals(game.getBoard().getWhitePieces().get(2).possibleMoves(b).get(1).getPair(), new PairImpl<>(2,2));

        assertEquals(game.getBoard().getWhitePieces().get(3).getName(), "Pawn");
        assertEquals(game.getBoard().getWhitePieces().get(3).possibleMoves(b).get(0).getPair(), new PairImpl<>(3,3));
        assertEquals(game.getBoard().getWhitePieces().get(3).possibleMoves(b).get(1).getPair(), new PairImpl<>(3,2));

        assertEquals(game.getBoard().getWhitePieces().get(4).getName(), "Pawn");
        assertEquals(game.getBoard().getWhitePieces().get(4).possibleMoves(b).get(0).getPair(), new PairImpl<>(4,3));
        assertEquals(game.getBoard().getWhitePieces().get(4).possibleMoves(b).get(1).getPair(), new PairImpl<>(4,2));

        assertEquals(game.getBoard().getWhitePieces().get(5).getName(), "Pawn");
        assertEquals(game.getBoard().getWhitePieces().get(5).possibleMoves(b).get(0).getPair(), new PairImpl<>(5,3));
        assertEquals(game.getBoard().getWhitePieces().get(5).possibleMoves(b).get(1).getPair(), new PairImpl<>(5,2));

        assertEquals(game.getBoard().getWhitePieces().get(6).getName(), "Pawn");
        assertEquals(game.getBoard().getWhitePieces().get(6).possibleMoves(b).get(0).getPair(), new PairImpl<>(6,3));
        assertEquals(game.getBoard().getWhitePieces().get(6).possibleMoves(b).get(1).getPair(), new PairImpl<>(6,2));

        assertEquals(game.getBoard().getWhitePieces().get(7).getName(), "Pawn");
        assertEquals(game.getBoard().getWhitePieces().get(7).possibleMoves(b).get(0).getPair(), new PairImpl<>(7,3));
        assertEquals(game.getBoard().getWhitePieces().get(7).possibleMoves(b).get(1).getPair(), new PairImpl<>(7,2));

        assertEquals(game.getBoard().getWhitePieces().get(8).getName(), "King");
        assertEquals(game.getBoard().getWhitePieces().get(8).possibleMoves(b), Collections.emptyList());

        assertEquals(game.getBoard().getWhitePieces().get(9).getName(), "Queen");
        assertEquals(game.getBoard().getWhitePieces().get(9).possibleMoves(b), Collections.emptyList());

        assertEquals(game.getBoard().getWhitePieces().get(10).getName(), "Rook");
        assertEquals(game.getBoard().getWhitePieces().get(10).possibleMoves(b), Collections.emptyList());

        assertEquals(game.getBoard().getWhitePieces().get(11).getName(), "Rook");
        assertEquals(game.getBoard().getWhitePieces().get(11).possibleMoves(b), Collections.emptyList());

        assertEquals(game.getBoard().getWhitePieces().get(12).getName(), "Bishop");
        assertEquals(game.getBoard().getWhitePieces().get(12).possibleMoves(b), Collections.emptyList());

        assertEquals(game.getBoard().getWhitePieces().get(13).getName(), "Bishop");
        assertEquals(game.getBoard().getWhitePieces().get(13).possibleMoves(b), Collections.emptyList());

        assertEquals(game.getBoard().getWhitePieces().get(14).getName(), "Knight");
        assertNotEquals(game.getBoard().getWhitePieces().get(14).possibleMoves(b), Collections.emptyList());

        assertEquals(game.getBoard().getWhitePieces().get(14).getName(), "Knight");
        assertNotEquals(game.getBoard().getWhitePieces().get(14).possibleMoves(b), Collections.emptyList());

    }

    @Test
    public void chessPiecesAfterMovementPossibleMovesTest() {
        final Game game = new ChessGame();
        final BoardImpl b = new BoardImpl();
        final GameControllerImpl c = GameControllerImpl.getGameControllerImpl();
        b.setBoardType(new ChessBoard());
        b.reset();
        
//        System.out.println("PLAYERPIECES"+game.getPlayer(Colour.White).getPlayerPieces());
        
        //try to move Pawn 
        assertTrue(game.move(Colour.White ,game.getBoard().getWhitePieces().get(0), b.getBox(0, 3)));
        game.updateMove(game.getBoard().getWhitePieces().get(0), b.getBox(0, 3));

        //Pawn possible moves after move
        assertEquals(game.getBoard().getWhitePieces().get(0).possibleMoves(b).get(0).getPair(), new PairImpl<>(0,4));
        
        //Queen can't move
        assertFalse(game.move(Colour.White ,game.getBoard().getWhitePieces().get(9), b.getBox(3, 1)));
        
        //Pawn move
        assertTrue(game.move(Colour.White ,game.getBoard().getWhitePieces().get(3), b.getBox(3, 3)));
        game.updateMove(game.getBoard().getWhitePieces().get(3), b.getBox(3, 3));
        
        assertEquals(game.getBoard().getWhitePieces().get(3).possibleMoves(b).get(0).getPair(), new PairImpl<>(3,4));

//        System.out.println("QUIIIII"+ game.getPlayer(Colour.White).getPlayerPieces().get(9).possibleMoves(b));

//        System.out.println(game.getBoard().getWhitePieces().get(9).getPieceType().possibleMoves(b, b.getBox(3, 0), Colour.White));
        
        //Queen can move after Pawn move
        assertTrue(game.move(Colour.White, game.getBoard().getWhitePieces().get(9), b.getBox(3, 1)));
        game.updateMove(game.getBoard().getWhitePieces().get(9), b.getBox(3, 1));

        
    }
    
}


