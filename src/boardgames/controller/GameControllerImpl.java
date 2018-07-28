package boardgames.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.time.StopWatch;

import boardgames.model.CheckTimedWinner;
import boardgames.model.CheckTimedWinnerImpl;
import boardgames.model.CheckersGame;
import boardgames.model.ChessGame;

import boardgames.model.GameImpl;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.BoardGame;
import boardgames.utility.Colour;
import boardgames.view.board.BoardView;
import boardgames.view.board.CheckersBoardView;
import boardgames.view.board.ChessBoardView;
import boardgames.view.game.CheckersView;
import boardgames.view.game.ChessView;
import boardgames.view.game.GameView;

/**
 * This class implement the controller responsible of the game that will be
 * launched.
 *
 */
public final class GameControllerImpl implements GameController {

    private static final GameControllerImpl SINGLETON = new GameControllerImpl();
    private BoardGame gameType;
    private boolean isTimed;

    private boolean isFirstMove;
    private GameImpl model;
    private GameView gView;
    private Optional<PieceImpl> selectedPiece;
    private Box pieceMovedTo;
    private BoardImpl modelBoard;
    private BoardView boardView;
    private GameStopwatch time;
    private Colour turn;
    private CheckTimedWinner ctw;
    private static final Integer MAX_MINUTES = 1;

    private GameControllerImpl() {
        this.turn = Colour.White;
        this.selectedPiece = Optional.empty();
        this.pieceMovedTo = null;
        this.isFirstMove = true;
    }

    public static GameControllerImpl getGameControllerImpl() {
        return SINGLETON;
    }

    @Override
    public void setGameConfiguration(final BoardGame game, final boolean isTimed) {
        this.gameType = game;
        this.isTimed = isTimed;

        if (this.gameType.equals(BoardGame.CHESS)) {
            this.model = new ChessGame();
            this.boardView = new ChessBoardView(this);
            this.gView = new ChessView(this, this.boardView);
        } else {
            this.model = new CheckersGame();
            this.boardView = new CheckersBoardView(this);
            this.gView = new CheckersView(this, this.boardView);
        }

        this.modelBoard = model.getBoard();

        this.gView.drawGraphics();
        this.model.attach(this.gView);
        this.time = new GameStopwatch(new SimpleDateFormat("mm:ss"), MAX_MINUTES, this.gView);

        if (isTimed) {
            this.gView.setTimerPanelVisible();
            GameStopwatch.wStart();
            this.ctw = new CheckTimedWinnerImpl(this.model);
        } else {
            GameStopwatch.playTimeStart();
        }

    }

    @Override
    public BoardImpl getGameBoard() {
        return this.modelBoard;
    }

    @Override
    public List<PieceImpl> getGamePieces() {
        List<PieceImpl> allPieces = new ArrayList<>();
        allPieces.addAll(this.modelBoard.getBlackPieces());
        allPieces.addAll(this.modelBoard.getWhitePieces());
        return allPieces;

    }

    @Override
    public List<Box> getPossibleMoves(final Optional<PieceImpl> p) {
        if (this.isRightTurn()) {
            return p.get().possibleMoves(model.getBoard());
        } else {
            return Collections.emptyList();
        }
    }

    @Override
    public void setPieceToMove(final Optional<PieceImpl> p) {
        this.selectedPiece = p;

    }

    @Override
    public void setPieceToEat(final Optional<PieceImpl> p) {
        // this.pieceMovedTo = p;

    }

    @Override
    public Optional<PieceImpl> getEatedPiece() {
        return Optional.of(model.getLastPieceEated());

    }

    @Override
    public Optional<PieceImpl> getPieceToMove() {
        return this.selectedPiece;
    }

    @Override
    public boolean isRightTurn() {
        return selectedPiece.get().getColour() == turn;
    }

    @Override
    public void movePieceTo(final Box b) {
        if (this.isRightTurn()) {

            // System.out.println("selectedPiece impostato in precedenza è nel box: " +
            // selectedPiece.get().getBox());
            // System.out.println("Posizione passata da view in cui spostare il pezzo: " +
            // b);

            if (model.move(turn, selectedPiece.get(), b)) {
                gView.drawMove(selectedPiece.get().getBox(), b);
                model.updateMove(selectedPiece.get(), b);
                this.changeTurn();
                this.pieceMovedTo = b;
                setPieceToMove(Optional.empty());
                setPieceToEat(Optional.empty());

            }
        }
    }

    @Override
    public Colour getTurn() {
        return this.turn;
    }

    @Override
    public void changeTurn() {
        if (isTimed) {
            if (isFirstMove) {
                GameStopwatch.bStart();
                GameStopwatch.getWstopwatch().suspend();
                isFirstMove = false;
            } else {
                if (turn.equals(Colour.White)) {
                    GameStopwatch.getWstopwatch().suspend();
                    GameStopwatch.getBstopwatch().resume();
                } else if (turn.equals(Colour.Black)) {
                    GameStopwatch.getWstopwatch().resume();
                    GameStopwatch.getBstopwatch().suspend();
                }
            }
        }
        this.turn = turn.equals(Colour.Black) ? Colour.White : Colour.Black;

    }

    @Override
    public void doPiecePromotion(String upgraded) {
        model.promotion(pieceMovedTo.getPiece().get().getColour(), upgraded);
    }

    public Box pieceMovedTo() {
        return this.pieceMovedTo;
    }

    @Override
    public Colour getOppositePlayerColour() {
        return turn.equals(Colour.Black) ? Colour.White : Colour.Black;
    }

    @Override
    public Optional<Colour> getTimedWinner() {
        return this.ctw.checkPieceNumber();
    }

    public boolean isTimed() {
        return isTimed;
    }

}
